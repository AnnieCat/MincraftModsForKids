package com.anniecat.dyeableanimals;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/**
 * Server -> client: this entity now has this dye colour (-1 means undyed).
 *
 * <p>Modern Minecraft networking is built on payload records with a stream codec,
 * replacing the hand-written encode and decode methods this mod used on 1.20.1.
 */
public record SyncDyeColorPacket(int entityId, int colorId) implements CustomPacketPayload {

    public static final Type<SyncDyeColorPacket> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(DyeableAnimals.MODID, "sync_dye_color"));

    // colorId uses a plain int rather than a varint because it can be -1, which varints
    // encode badly.
    public static final StreamCodec<ByteBuf, SyncDyeColorPacket> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.VAR_INT, SyncDyeColorPacket::entityId,
                    ByteBufCodecs.INT, SyncDyeColorPacket::colorId,
                    SyncDyeColorPacket::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
