package com.anniecat.dyeableanimals;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.DyeColor;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public final class ModNetwork {
    private static final String PROTOCOL = "1";

    private ModNetwork() {
    }

    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar(PROTOCOL);

        // The handler is written as a lambda rather than a method reference on purpose.
        // A method reference would be resolved as soon as this runs, loading the
        // client-only handler class on dedicated servers too. Inside a lambda body it is
        // only resolved when the body actually runs, which never happens on a server.
        registrar.playToClient(
                SyncDyeColorPacket.TYPE,
                SyncDyeColorPacket.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(
                        () -> ClientPacketHandler.handleSyncDyeColor(payload)));
    }

    /** Tell everyone who can see this mob what colour it is. */
    public static void syncToTracking(Entity entity) {
        DyeColor color = AnimalDyeData.getColor(entity);
        int id = color == null ? -1 : color.getId();
        PacketDistributor.sendToPlayersTrackingEntity(entity, new SyncDyeColorPacket(entity.getId(), id));
    }

    /** Tell one player about a mob that just came into view. */
    public static void syncToPlayer(Entity entity, ServerPlayer player) {
        DyeColor color = AnimalDyeData.getColor(entity);
        if (color == null) {
            return;
        }
        PacketDistributor.sendToPlayer(player, new SyncDyeColorPacket(entity.getId(), color.getId()));
    }
}
