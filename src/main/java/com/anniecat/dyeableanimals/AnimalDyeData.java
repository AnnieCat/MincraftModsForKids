package com.anniecat.dyeableanimals;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;

/**
 * Stores a dye colour on a mob. Forge's persistent data is saved with the entity,
 * so a dyed mob stays dyed across reloads. It is not sent to clients automatically,
 * which is what {@link SyncDyeColorPacket} is for.
 */
public final class AnimalDyeData {
    private static final String KEY = DyeableAnimals.MODID + ":color";

    private AnimalDyeData() {
    }

    /**
     * Every living mob can be dyed, friendly or hostile. This deliberately overrides
     * vanilla behaviour for sheep and wolves. Players and armour stands are excluded:
     * they are technically living, but dyeing them is not what anyone means by "mob".
     */
    public static boolean isDyeable(Entity entity) {
        return entity instanceof LivingEntity
                && !(entity instanceof Player)
                && !(entity instanceof ArmorStand);
    }

    /** The mob's dye colour, or null if it has never been dyed. */
    public static DyeColor getColor(Entity entity) {
        CompoundTag tag = entity.getPersistentData();
        if (!tag.contains(KEY)) {
            return null;
        }
        int id = tag.getIntOr(KEY, -1);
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
