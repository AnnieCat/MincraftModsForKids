package com.anniecat.dyeableanimals;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;

/**
 * Redraws the mob's own model in its dye colour, on top of the normal pass.
 *
 * <p>The renderer is kept as a field because the layer needs to ask it which texture this
 * mob uses; the base class does not expose its parent renderer, only the model.
 */
public class DyeTintLayer<S extends LivingEntityRenderState, M extends EntityModel<? super S>>
        extends RenderLayer<S, M> {

    private final LivingEntityRenderer<?, S, M> parent;

    public DyeTintLayer(LivingEntityRenderer<?, S, M> parent) {
        super(parent);
        this.parent = parent;
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int lightCoords,
                       S state, float yRot, float xRot) {
        DyeColor color = state.getRenderData(DyeRenderState.DYE_COLOR);
        if (color == null || state.isInvisible) {
            return;
        }

        Identifier texture = parent.getTextureLocation(state);

        // order 1 puts this after the mob's own pass, matching what vanilla's collar and
        // saddle layers do.
        renderColoredCutoutModel(getParentModel(), texture, poseStack, collector, lightCoords,
                state, color.getTextureDiffuseColor(), 1);
    }
}
