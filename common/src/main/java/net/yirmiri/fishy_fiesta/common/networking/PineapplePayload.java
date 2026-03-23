package net.yirmiri.fishy_fiesta.common.networking;

import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.phys.Vec3;
import net.yirmiri.fishy_fiesta.core.registry.FFPayloads;

/** It's one event, it's not worth writing a whole new runic system - artyrian */
public record PineapplePayload(double x, double y, double z, BlockPos hitBlock, int data) implements CustomPacketPayload {
    public static final Type<PineapplePayload> ID = new Type<>(FFPayloads.PINEAPPLE);
    public static final StreamCodec<RegistryFriendlyByteBuf, PineapplePayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.DOUBLE, PineapplePayload::x,
            ByteBufCodecs.DOUBLE, PineapplePayload::y,
            ByteBufCodecs.DOUBLE, PineapplePayload::z,
            BlockPos.STREAM_CODEC, PineapplePayload::hitBlock,
            ByteBufCodecs.INT, PineapplePayload::data,
            PineapplePayload::new
    );

    @Override public Type<? extends CustomPacketPayload> type() { return ID; }
}
