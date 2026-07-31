package com.anniecat.dyeableanimals;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DyeableAnimals.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {

    @SubscribeEvent
    public static void onAddLayers(EntityRenderersEvent.AddLayers event) {
        addDyeLayer(event, EntityType.PIG);
        addDyeLayer(event, EntityType.COW);
        addDyeLayer(event, EntityType.CHICKEN);
        addDyeLayer(event, EntityType.RABBIT);
        addDyeLayer(event, EntityType.CAT);
    }

    private static <T extends LivingEntity, M extends EntityModel<T>> void addDyeLayer(
            EntityRenderersEvent.AddLayers event, EntityType<? extends T> type) {
        LivingEntityRenderer<T, M> renderer = event.getRenderer(type);
        if (renderer != null) {
            renderer.addLayer(new DyeTintLayer<>(renderer));
        }
    }
}
