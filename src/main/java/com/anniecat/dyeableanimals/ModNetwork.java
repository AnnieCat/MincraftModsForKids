package com.anniecat.dyeableanimals;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.DyeColor;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

public final class ModNetwork {
    private static final String PROTOCOL = "1";

    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(DyeableAnimals.MODID, "main"),
            () -> PROTOCOL,
            PROTOCOL::equals,
            PROTOCOL::equals);

    private ModNetwork() {
    }

    public static void register() {
        CHANNEL.registerMessage(0, SyncDyeColorPacket.class,
                SyncDyeColorPacket::encode, SyncDyeColorPacket::decode, SyncDyeColorPacket::handle);
    }

    /** Tell everyone who can see this animal what colour it is. */
    public static void syncToTracking(Entity entity) {
        DyeColor color = AnimalDyeData.getColor(entity);
        int id = color == null ? -1 : color.getId();
        CHANNEL.send(PacketDistributor.TRACKING_ENTITY.with(() -> entity),
                new SyncDyeColorPacket(entity.getId(), id));
    }

    /** Tell one player about an animal that just came into view. */
    public static void syncToPlayer(Entity entity, ServerPlayer player) {
        DyeColor color = AnimalDyeData.getColor(entity);
        if (color == null) {
            return;
        }
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player),
                new SyncDyeColorPacket(entity.getId(), color.getId()));
    }
}
