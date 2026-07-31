package com.anniecat.dyeableanimals;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Server -> client: this entity now has this dye colour (-1 means undyed). */
public class SyncDyeColorPacket {
    private final int entityId;
    private final int colorId;

    public SyncDyeColorPacket(int entityId, int colorId) {
        this.entityId = entityId;
        this.colorId = colorId;
    }

    public int entityId() {
        return entityId;
    }

    public int colorId() {
        return colorId;
    }

    public static void encode(SyncDyeColorPacket packet, FriendlyByteBuf buf) {
        buf.writeVarInt(packet.entityId);
        buf.writeVarInt(packet.colorId + 1);
    }

    public static SyncDyeColorPacket decode(FriendlyByteBuf buf) {
        int entityId = buf.readVarInt();
        int colorId = buf.readVarInt() - 1;
        return new SyncDyeColorPacket(entityId, colorId);
    }

    public static void handle(SyncDyeColorPacket packet, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();
        context.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(
                Dist.CLIENT, () -> () -> ClientPacketHandler.handleSyncDyeColor(packet)));
        context.setPacketHandled(true);
    }
}
