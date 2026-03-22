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
        SHARP(() -> new ItemStack(FFItems.SHARP_MOLDING_TEMPLATE.get()), () -> new ItemStack(Items.AMETHYST_SHARD), "sharp", ChatFormatting.LIGHT_PURPLE),
        CLOCKWORK(() -> new ItemStack(FFItems.CLOCKWORK_MOLDING_TEMPLATE.get()), () -> new ItemStack(Items.COPPER_INGOT), "clockwork", ChatFormatting.GOLD),
        RADIANT(() -> new ItemStack(FFItems.RADIANT_MOLDING_TEMPLATE.get()), () -> ItemStack.EMPTY, "radiant", ChatFormatting.AQUA),
        ANCHOR(() -> new ItemStack(FFItems.ANCHOR_MOLDING_TEMPLATE.get()), () -> new ItemStack(FFItems.ILMENITE_INGOT.get()), "anchor", ChatFormatting.BLUE),
        ;

        private final Supplier<ItemStack> moldTemplate;
        private final Supplier<ItemStack> moldIngredient;
        private final String tooltip;
        private final ChatFormatting tooltipColor;

        MoldMaterial(Supplier<ItemStack> moldTemplate, Supplier<ItemStack> moldIngredient, String tooltip, ChatFormatting tooltipColor) {
            this.moldTemplate = moldTemplate;
            this.moldIngredient = moldIngredient;
            this.tooltip = tooltip;
            this.tooltipColor = tooltipColor;
        }

        public Supplier<ItemStack> getMoldTemplate() {
            return this.moldTemplate;
        }

        public Supplier<ItemStack> getMoldIngredient() {
            return this.moldIngredient;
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
