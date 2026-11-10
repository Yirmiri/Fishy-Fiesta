package net.yirmiri.fishy_fiesta.common.networking;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.item.ItemStack;
import net.yirmiri.fishy_fiesta.core.init.FFPayloads;

public record UltrakillReferencePayload(ItemStack stack) implements CustomPacketPayload {
    public static final Type<UltrakillReferencePayload> ID = new Type<>(FFPayloads.ULTRAKILL_REFERENCE);
    public static final StreamCodec<RegistryFriendlyByteBuf, UltrakillReferencePayload> CODEC = StreamCodec.composite(
            ItemStack.STREAM_CODEC, UltrakillReferencePayload::stack,
            UltrakillReferencePayload::new
    );

    @Override public Type<? extends CustomPacketPayload> type() { return ID; }
}
