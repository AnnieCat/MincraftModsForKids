package com.anniecat.dyeableanimals;

import net.minecraft.resources.Identifier;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.item.DyeColor;

/**
 * Modern Minecraft renders from a "render state" snapshot rather than from the entity
 * itself, so the renderer never sees the mob. Anything rendering needs has to be copied
 * into that snapshot first. This key is where the dye colour rides along.
 *
 * @see ClientSetup#onRegisterRenderStateModifiers
 */
public final class DyeRenderState {

    public static final ContextKey<DyeColor> DYE_COLOR =
            new ContextKey<>(Identifier.fromNamespaceAndPath(DyeableAnimals.MODID, "dye_color"));

    private DyeRenderState() {
    }
}
