package net.yirmiri.fishy_fiesta.common.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

public record FishingHook(Item material, Component description) {
    public static final Codec<FishingHook> CODEC = RecordCodecBuilder.create(
            (instance) -> instance.group(
                    ResourceLocation.CODEC.fieldOf("material").xmap(BuiltInRegistries.ITEM::get, BuiltInRegistries.ITEM::getKey).forGetter(FishingHook::material),
                    ComponentSerialization.CODEC.fieldOf("description").forGetter(FishingHook::description)
            ).apply(instance, FishingHook::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, FishingHook> STREAM_CODEC = ByteBufCodecs.fromCodecWithRegistries(FishingHook.CODEC);

    public static FishingHook create(Item ingredient, Component description) {
        return new FishingHook(ingredient, description);
    }
}
