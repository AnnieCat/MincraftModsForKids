package com.anniecat.dyeableanimals;

import net.minecraft.client.model.AgeableListModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Makes every mob look babylike by enlarging its head just before it is drawn.
 * Eyes are painted onto the head texture, so a bigger head means bigger eyes.
 *
 * <p>Models are shared between every mob of a type, so anything changed here has to be
 * put back afterwards. Mobs can also be drawn inside one another (a parrot on a
 * shoulder, a mob riding another), so the saved values are kept on a stack rather than
 * in a single slot.
 */
@Mod.EventBusSubscriber(modid = DyeableAnimals.MODID, value = Dist.CLIENT)
public class CuteMobs {

    /** How much bigger heads get. 1.0 is vanilla; much above 1.6 starts to clip badly. */
    private static final float HEAD_SCALE = 1.5F;

    private static final Deque<Frame> STACK = new ArrayDeque<>();

    private record SavedScale(ModelPart part, float x, float y, float z) {
        void restore() {
            part.xScale = x;
            part.yScale = y;
            part.zScale = z;
        }
    }

    private record Frame(Entity entity, List<SavedScale> saved) {
    }

    /**
     * Mobs are only ever drawn a few deep (a mob riding a mob, a parrot on a shoulder).
     * Anything beyond this means frames are not being cleaned up, so we bail out and
     * reset rather than let head sizes multiply again every frame.
     */
    private static final int MAX_NESTING = 8;

    @SubscribeEvent
    public static void onRenderPre(RenderLivingEvent.Pre<?, ?> event) {
        if (STACK.size() >= MAX_NESTING) {
            drain();
        }

        List<SavedScale> saved = new ArrayList<>();

        // Mobs that keep their normal head still get a frame, empty though it is, so that
        // every Pre is matched by a Post and the stack stays balanced.
        if (shouldBeCute(event.getEntity())) {
            for (ModelPart part : headPartsOf(event.getRenderer().getModel())) {
                saved.add(new SavedScale(part, part.xScale, part.yScale, part.zScale));
                part.xScale *= HEAD_SCALE;
                part.yScale *= HEAD_SCALE;
                part.zScale *= HEAD_SCALE;
            }
        }

        STACK.push(new Frame(event.getEntity(), saved));
    }

    @SubscribeEvent
    public static void onRenderPost(RenderLivingEvent.Post<?, ?> event) {
        // Another mod cancelling a Pre would leave its frame behind, so unwind until we
        // reach the entity we are actually finishing. Restoring extra frames is harmless.
        while (!STACK.isEmpty()) {
            Frame frame = STACK.pop();
            frame.saved().forEach(SavedScale::restore);
            if (frame.entity() == event.getEntity()) {
                return;
            }
        }
    }

    /**
     * Hostile mobs and the iron golem keep their normal heads, so they stay imposing
     * rather than looking like toys.
     *
     * <p>Enemy is the marker Minecraft puts on every hostile mob. It catches slimes and
     * ghasts too, which are hostile without extending Monster. The iron golem is not
     * hostile at all, so it has to be named directly.
     */
    private static boolean shouldBeCute(Entity entity) {
        return !(entity instanceof Enemy) && !(entity instanceof IronGolem);
    }

    /** Puts every outstanding model part back to the size it started at. */
    private static void drain() {
        while (!STACK.isEmpty()) {
            STACK.pop().saved().forEach(SavedScale::restore);
        }
    }

    /**
     * Most mobs, farm animals and humanoids alike, extend AgeableListModel, which already
     * separates head parts from body parts so vanilla can draw babies. An access
     * transformer makes that list readable. A few models only implement HeadedModel.
     */
    private static Iterable<ModelPart> headPartsOf(EntityModel<?> model) {
        if (model instanceof AgeableListModel<?> ageable) {
            return ageable.headParts();
        }
        if (model instanceof HeadedModel headed) {
            return List.of(headed.getHead());
        }
        return List.of();
    }
}
