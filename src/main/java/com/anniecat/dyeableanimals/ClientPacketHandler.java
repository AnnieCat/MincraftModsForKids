package com.anniecat.dyeableanimals;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.DyeColor;

/**
 * Client-only packet handling. Only ever reached through DistExecutor, so the
 * dedicated server never classloads it.
 */
public final class ClientPacketHandler {

    private ClientPacketHandler() {
    }

    public static void handleSyncDyeColor(SyncDyeColorPacket packet) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) {
            return;
        }
        Entity entity = level.getEntity(packet.entityId());
        if (entity == null) {
            return;
        }
        int id = packet.colorId();
        AnimalDyeData.setColor(entity, id < 0 ? null : DyeColor.byId(id));
    }
}
