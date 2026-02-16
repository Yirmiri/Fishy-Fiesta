package net.yirmiri.fishy_fiesta.common.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

import java.util.function.Supplier;

public record OxidationComponent(OxidationLevel stage) {
    public static final OxidationComponent DEFAULT = new OxidationComponent(OxidationLevel.NORMAL);

    public static final Codec<OxidationComponent> CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                    OxidationLevel.CODEC.fieldOf("stage").forGetter(OxidationComponent::stage)).apply(instance, OxidationComponent::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, OxidationComponent> STREAM_CODEC =
            StreamCodec.composite(OxidationLevel.STREAM_CODEC, OxidationComponent::stage, OxidationComponent::new);

    public OxidationLevel getStage() {
        return this.stage;
    }

    public enum OxidationLevel {
        NORMAL,
        EXPOSED,
        WEATHERED,
        OXIDIZED
        ;

        public static final Codec<OxidationLevel> CODEC = Codec.STRING.xmap(OxidationLevel::valueOf, OxidationLevel::name);

        public static final StreamCodec<RegistryFriendlyByteBuf, OxidationLevel> STREAM_CODEC = StreamCodec.of(FriendlyByteBuf::writeEnum,
                buf -> buf.readEnum(OxidationLevel.class));
    }
}
