package com.anniecat.dyeableanimals;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.DyeColor;

import java.util.Set;

/**
 * Stores a dye colour on an animal. Forge's persistent data is saved with the entity,
 * so a dyed animal stays dyed across reloads. It is not sent to clients automatically,
 * which is what {@link SyncDyeColorPacket} is for.
 */
public final class AnimalDyeData {
    private static final String KEY = DyeableAnimals.MODID + ":color";

    /**
     * Animals that accept dye. Sheep and wolves are left out because vanilla already
     * dyes them (wool and collars); overriding that would take away existing behaviour.
     */
    private static final Set<EntityType<?>> DYEABLE = Set.of(
            EntityType.PIG,
            EntityType.COW,
            EntityType.CHICKEN,
            EntityType.RABBIT,
            EntityType.CAT
    );

    private AnimalDyeData() {
    }

    public static boolean isDyeable(Entity entity) {
        return DYEABLE.contains(entity.getType());
    }

    /** The animal's dye colour, or null if it has never been dyed. */
    public static DyeColor getColor(Entity entity) {
        CompoundTag tag = entity.getPersistentData();
        if (!tag.contains(KEY)) {
            return null;
        }
        int id = tag.getInt(KEY);
        if (id < 0 || id >= DyeColor.values().length) {
            return null;
        }
        return DyeColor.byId(id);
    }

    public static void setColor(Entity entity, DyeColor color) {
        if (color == null) {
            entity.getPersistentData().remove(KEY);
        } else {
            entity.getPersistentData().putInt(KEY, color.getId());
        }
    }
}
