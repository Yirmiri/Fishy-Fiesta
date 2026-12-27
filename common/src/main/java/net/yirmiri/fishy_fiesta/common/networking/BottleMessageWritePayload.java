package net.yirmiri.fishy_fiesta.common.networking;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.yirmiri.fishy_fiesta.common.component.BottleContentComponent;
import net.yirmiri.fishy_fiesta.core.init.FFPayloads;

/**
 * Ported from Frontiers by Artyrian.
 */
public record BottleMessageWritePayload(int slot, String text) implements CustomPacketPayload {
    public static final Type<BottleMessageWritePayload> ID = new Type<>(FFPayloads.MESSAGE_BOTTLE);
    public static final StreamCodec<RegistryFriendlyByteBuf, BottleMessageWritePayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.INT,
            BottleMessageWritePayload::slot,
            ByteBufCodecs.stringUtf8(BottleContentComponent.MAX_TEXT),
            BottleMessageWritePayload::text,
            BottleMessageWritePayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type()
    {
        return ID;
    }
}
