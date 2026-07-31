package com.anniecat.dyeableanimals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.DyeColor;

/**
 * Redraws the animal's own model in its dye colour. Drawing the same geometry a second
 * time is safe because the depth test passes on equal depth, so the tinted pass simply
 * covers the original instead of z-fighting with it.
 */
public class DyeTintLayer<T extends LivingEntity, M extends EntityModel<T>> extends RenderLayer<T, M> {

    public DyeTintLayer(RenderLayerParent<T, M> parent) {
        super(parent);
    }

    @Override
    public void render(PoseStack pose, MultiBufferSource buffer, int packedLight, T entity,
                       float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks,
                       float netHeadYaw, float headPitch) {
        DyeColor color = AnimalDyeData.getColor(entity);
        if (color == null || entity.isInvisible()) {
            return;
        }

        ResourceLocation texture = getTextureLocation(entity);
        VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(texture));
        float[] rgb = color.getTextureDiffuseColors();

        getParentModel().renderToBuffer(pose, consumer, packedLight,
                LivingEntityRenderer.getOverlayCoords(entity, 0.0F),
                rgb[0], rgb[1], rgb[2], 1.0F);
    }
}
