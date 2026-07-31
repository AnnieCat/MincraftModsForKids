package com.anniecat.dyeableanimals;

import com.mojang.logging.LogUtils;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.renderstate.RegisterRenderStateModifiersEvent;
import org.slf4j.Logger;

import java.util.function.BiConsumer;

@EventBusSubscriber(modid = DyeableAnimals.MODID, value = Dist.CLIENT)
public class ClientSetup {

    private static final Logger LOGGER = LogUtils.getLogger();

    /** Adds the dye tint to every mob that has one of the standard living renderers. */
    @SubscribeEvent
    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void onAddLayers(EntityRenderersEvent.AddLayers event) {
        int added = 0;

        for (EntityType<?> type : event.getEntityTypes()) {
            EntityRenderer<?, ?> renderer;
            try {
                renderer = event.getRenderer((EntityType) type);
            } catch (Exception e) {
                // A mod with an unusual renderer should not stop the rest from working.
                continue;
            }

            if (renderer instanceof LivingEntityRenderer livingRenderer) {
                livingRenderer.addLayer(new DyeTintLayer(livingRenderer));
                added++;
            }
        }

        LOGGER.info("Dye tint added to {} mob renderers", added);
    }

    /**
     * Copies each mob's dye colour out of the entity and into its render state, which is
     * the only thing the renderer gets to see.
     */
    @SubscribeEvent
    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void onRegisterRenderStateModifiers(RegisterRenderStateModifiersEvent event) {
        // The modifier is keyed on the renderer class, not the entity class, so this
        // covers every mob drawn by the standard living renderer.
        event.registerEntityModifier(
                (Class) LivingEntityRenderer.class,
                (BiConsumer<LivingEntity, LivingEntityRenderState>) (entity, state) ->
                        state.setRenderData(DyeRenderState.DYE_COLOR, AnimalDyeData.getColor(entity)));
    }
}
