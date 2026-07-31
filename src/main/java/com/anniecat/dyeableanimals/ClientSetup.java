package com.anniecat.dyeableanimals;

import com.mojang.logging.LogUtils;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.slf4j.Logger;

@Mod.EventBusSubscriber(modid = DyeableAnimals.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {

    private static final Logger LOGGER = LogUtils.getLogger();

    /**
     * Adds the dye tint to every mob that has one of the standard living renderers.
     * The event cannot list entity types itself, so they come from the registry.
     */
    @SubscribeEvent
    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void onAddLayers(EntityRenderersEvent.AddLayers event) {
        int added = 0;

        for (EntityType<?> type : ForgeRegistries.ENTITY_TYPES) {
            EntityRenderer<?> renderer;
            try {
                renderer = event.getEntityRenderer((EntityType) type);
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
}
