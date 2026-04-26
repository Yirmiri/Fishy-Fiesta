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

public record MoldTypeComponent(MoldMaterial material) {
    public static final MoldTypeComponent DEFAULT = new MoldTypeComponent(MoldMaterial.SHARP);

    public static final Codec<MoldTypeComponent> CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                    MoldMaterial.CODEC.fieldOf("stage").forGetter(MoldTypeComponent::material)).apply(instance, MoldTypeComponent::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, MoldTypeComponent> STREAM_CODEC =
            StreamCodec.composite(MoldMaterial.STREAM_CODEC, MoldTypeComponent::material, MoldTypeComponent::new);

    public MoldMaterial getMaterial() {
        return this.material;
    }

    public enum MoldMaterial {
        SHARP(() -> new ItemStack(FFItems.SHARP_MOLDING_TEMPLATE.get()), "sharp", ChatFormatting.LIGHT_PURPLE),
        CLOCKWORK(() -> new ItemStack(FFItems.CLOCKWORK_MOLDING_TEMPLATE.get()), "clockwork", ChatFormatting.GOLD),
        RADIANT(() -> new ItemStack(FFItems.RADIANT_MOLDING_TEMPLATE.get()), "radiant", ChatFormatting.AQUA),
        ANCHOR(() -> new ItemStack(FFItems.ANCHOR_MOLDING_TEMPLATE.get()), "anchor", ChatFormatting.BLUE),
        VENTO(() -> new ItemStack(FFItems.VENTO_MOLDING_TEMPLATE.get()), "vento", ChatFormatting.GOLD),
        ;

        private final Supplier<ItemStack> moldTemplate;
        private final String tooltip;
        private final ChatFormatting tooltipColor;

        MoldMaterial(Supplier<ItemStack> moldTemplate, String tooltip, ChatFormatting tooltipColor) {
            this.moldTemplate = moldTemplate;
            this.tooltip = tooltip;
            this.tooltipColor = tooltipColor;
        }

        public Supplier<ItemStack> getMoldTemplate() {
            return this.moldTemplate;
        }

        public String getTooltip() {
            return this.tooltip;
        }

        public ChatFormatting getTooltipColor() {
            return this.tooltipColor;
        }

        public static final Codec<MoldMaterial> CODEC = Codec.STRING.xmap(MoldMaterial::valueOf, MoldMaterial::name);

        public static final StreamCodec<RegistryFriendlyByteBuf, MoldMaterial> STREAM_CODEC = StreamCodec.of(FriendlyByteBuf::writeEnum,
                buf -> buf.readEnum(MoldMaterial.class));
    }
}
