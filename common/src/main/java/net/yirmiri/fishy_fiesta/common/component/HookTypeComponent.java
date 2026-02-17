package net.yirmiri.fishy_fiesta.common.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

import java.util.function.Supplier;

public record HookTypeComponent(HookMaterial material) {
    public static final HookTypeComponent DEFAULT = new HookTypeComponent(HookMaterial.IRON);

    public static final Codec<HookTypeComponent> CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                    HookMaterial.CODEC.fieldOf("stage").forGetter(HookTypeComponent::material)).apply(instance, HookTypeComponent::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, HookTypeComponent> STREAM_CODEC =
            StreamCodec.composite(HookMaterial.STREAM_CODEC, HookTypeComponent::material, HookTypeComponent::new);

    public HookMaterial getMaterial() {
        return this.material;
    }

    public enum HookMaterial {
        CREATIVE(() -> new ItemStack(FFItems.CREATIVE_HOOK.get()), "creative", ChatFormatting.LIGHT_PURPLE, SoundEvents.ALLAY_AMBIENT_WITH_ITEM),
        IRON(() -> new ItemStack(FFItems.IRON_HOOK.get()), "iron", ChatFormatting.WHITE, SoundEvents.COPPER_PLACE),
        GOLDEN(() -> new ItemStack(FFItems.GOLDEN_HOOK.get()), "golden", ChatFormatting.GOLD, SoundEvents.COPPER_PLACE),
        COPPER(() -> new ItemStack(FFItems.COPPER_HOOK.get()), "copper", ChatFormatting.GOLD, SoundEvents.COPPER_PLACE),
        ILMENITE(() -> new ItemStack(FFItems.ILMENITE_HOOK.get()), "ilmenite", ChatFormatting.BLUE, SoundEvents.NETHERITE_BLOCK_PLACE),
        CORRODED(() -> new ItemStack(FFItems.CORRODED_HOOK.get()), "corroded", ChatFormatting.GRAY, SoundEvents.COPPER_TRAPDOOR_OPEN),
        AMETHYST(() -> new ItemStack(FFItems.AMETHYST_HOOK.get()), "amethyst", ChatFormatting.LIGHT_PURPLE, SoundEvents.AMETHYST_BLOCK_PLACE),
        PRISMATIC(() -> new ItemStack(FFItems.PRISMATIC_HOOK.get()), "prismatic", ChatFormatting.AQUA, SoundEvents.AMETHYST_BLOCK_PLACE),
        OBSIDIAN(() -> new ItemStack(FFItems.OBSIDIAN_HOOK.get()), "obsidian", ChatFormatting.DARK_PURPLE, SoundEvents.STONE_PLACE),
        PEARL(() -> new ItemStack(FFItems.PEARL_HOOK.get()), "pearl", ChatFormatting.LIGHT_PURPLE, SoundEvents.AMETHYST_BLOCK_PLACE),
        ;

        private final Supplier<ItemStack> hookType;
        private final String tooltip;
        private final ChatFormatting tooltipColor;
        private final SoundEvent soundEvent;

        HookMaterial(Supplier<ItemStack> hookType, String tooltip, ChatFormatting tooltipColor, SoundEvent soundEvent) {
            this.hookType = hookType;
            this.tooltip = tooltip;
            this.tooltipColor = tooltipColor;
            this.soundEvent = soundEvent;
        }

        public Supplier<ItemStack> getHookType() {
            return this.hookType;
        }

        public String getTooltip() {
            return this.tooltip;
        }

        public ChatFormatting getTooltipColor() {
            return this.tooltipColor;
        }

        public SoundEvent getSoundEvent() {
            return this.soundEvent;
        }

        public static final Codec<HookMaterial> CODEC = Codec.STRING.xmap(HookMaterial::valueOf, HookMaterial::name);

        public static final StreamCodec<RegistryFriendlyByteBuf, HookMaterial> STREAM_CODEC = StreamCodec.of(FriendlyByteBuf::writeEnum,
                buf -> buf.readEnum(HookMaterial.class));
    }
}
