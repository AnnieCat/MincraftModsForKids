package com.anniecat.dyeableanimals;

import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLivingEvent;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Makes friendly mobs look babylike by enlarging the head just before it is drawn.
 * Eyes are painted onto the head texture, so a bigger head means bigger eyes.
 *
 * <p>Models are shared between every mob of a type, so anything changed here has to be
 * put back afterwards. Mobs can also be drawn inside one another (a parrot on a
 * shoulder, a mob riding another), so the saved values are kept on a stack.
 */
@EventBusSubscriber(modid = DyeableAnimals.MODID, value = Dist.CLIENT)
public class CuteMobs {

    /** How much bigger heads get. 1.0 is vanilla; much above 1.6 starts to clip badly. */
    private static final float HEAD_SCALE = 1.5F;

    /**
     * Mobs are only ever drawn a few deep. Anything beyond this means frames are not
     * being cleaned up, so we reset rather than let head sizes multiply every frame.
     */
    private static final int MAX_NESTING = 8;

    private static final Deque<Frame> STACK = new ArrayDeque<>();

    private record SavedScale(ModelPart part, float x, float y, float z) {
        void restore() {
            part.xScale = x;
            part.yScale = y;
            part.zScale = z;
        }
    }

    private record Frame(EntityRenderState state, List<SavedScale> saved) {
    }

    @SubscribeEvent
    public static void onRenderPre(RenderLivingEvent.Pre<?, ?, ?> event) {
        if (STACK.size() >= MAX_NESTING) {
            drain();
        }

        List<SavedScale> saved = new ArrayList<>();
        EntityRenderState state = event.getRenderState();

        // Mobs that keep their normal head still get a frame, empty though it is, so that
        // every Pre is matched by a Post and the stack stays balanced.
        if (shouldBeCute(state.entityType)) {
            for (ModelPart part : headPartsOf(event.getRenderer().getModel())) {
                saved.add(new SavedScale(part, part.xScale, part.yScale, part.zScale));
                part.xScale *= HEAD_SCALE;
                part.yScale *= HEAD_SCALE;
                part.zScale *= HEAD_SCALE;
            }
        }

        STACK.push(new Frame(state, saved));
    }

    @SubscribeEvent
    public static void onRenderPost(RenderLivingEvent.Post<?, ?, ?> event) {
        // Another mod cancelling a Pre would leave its frame behind, so unwind until we
        // reach the mob we are actually finishing. Restoring extra frames is harmless.
        while (!STACK.isEmpty()) {
            Frame frame = STACK.pop();
            frame.saved().forEach(SavedScale::restore);
            if (frame.state() == event.getRenderState()) {
                return;
            }
        }
    }

    /**
     * Hostile mobs and the iron golem keep their normal heads, so they stay imposing
     * rather than looking like toys. MobCategory.MONSTER is Minecraft's own grouping for
     * hostile mobs and covers slimes and ghasts too. The iron golem is not hostile, so it
     * has to be named directly.
     */
    private static boolean shouldBeCute(EntityType<?> type) {
        return type != null
                && type.getCategory() != MobCategory.MONSTER
                && type != EntityType.IRON_GOLEM;
    }

    /** Puts every outstanding model part back to the size it started at. */
    private static void drain() {
        while (!STACK.isEmpty()) {
            STACK.pop().saved().forEach(SavedScale::restore);
        }
    }

    /**
     * Nearly every mob model has a part literally named "head", so asking the model's
     * root for that child covers farm animals, humanoids and birds alike. HeadedModel is
     * the fallback for the few that expose a head some other way.
     */
    private static Iterable<ModelPart> headPartsOf(Model<?> model) {
        ModelPart root = model.root();
        if (root.hasChild("head")) {
            return List.of(root.getChild("head"));
        }
        if (model instanceof HeadedModel headed) {
            return List.of(headed.getHead());
        }
        return List.of();
    }
}
