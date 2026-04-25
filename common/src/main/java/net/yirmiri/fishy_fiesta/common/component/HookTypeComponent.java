package net.yirmiri.fishy_fiesta.common.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public record HookTypeComponent(HookMaterial material) implements TooltipProvider {
    public static final HookTypeComponent DEFAULT = new HookTypeComponent(HookMaterial.IRON);

    public static final Codec<HookTypeComponent> CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                    HookMaterial.CODEC.fieldOf("stage").forGetter(HookTypeComponent::material)).apply(instance, HookTypeComponent::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, HookTypeComponent> STREAM_CODEC =
            StreamCodec.composite(HookMaterial.STREAM_CODEC, HookTypeComponent::material, HookTypeComponent::new);

    public HookMaterial getMaterial() {
        return this.material;
    }

    @Override
    public void addToTooltip(Item.TooltipContext tooltipContext, Consumer<Component> consumer, TooltipFlag tooltipFlag) {
        consumer.accept(CommonComponents.EMPTY);
        consumer.accept(HookComponents.TITLE);
        this.material.getComponents().forEach(compXI -> consumer.accept(CommonComponents.space().append(compXI)));
    }

    public enum HookMaterial {
        DEBUG(() -> new ItemStack(FFItems.DEBUG_HOOK.get()), "debug", ChatFormatting.LIGHT_PURPLE, HookComponents.DEBUG, SoundEvents.ALLAY_AMBIENT_WITH_ITEM, false), //not true so it can fish in water
        IRON(() -> new ItemStack(FFItems.IRON_HOOK.get()), "iron", ChatFormatting.WHITE, HookComponents.IRON, SoundEvents.COPPER_PLACE, false),
        GOLDEN(() -> new ItemStack(FFItems.GOLDEN_HOOK.get()), "golden", ChatFormatting.GOLD, HookComponents.GOLDEN, SoundEvents.COPPER_PLACE, false),
        COPPER(() -> new ItemStack(FFItems.COPPER_HOOK.get()), "copper", ChatFormatting.GOLD, HookComponents.COPPER, SoundEvents.COPPER_PLACE, false),
        ILMENITE(() -> new ItemStack(FFItems.ILMENITE_HOOK.get()), "ilmenite", ChatFormatting.BLUE, HookComponents.ILMENITE, SoundEvents.NETHERITE_BLOCK_PLACE, false),
        ANTIQUE(() -> new ItemStack(FFItems.ANTIQUE_HOOK.get()), "antique", ChatFormatting.GRAY, HookComponents.ANTIQUE, SoundEvents.COPPER_TRAPDOOR_OPEN, false),
        STEELTIDE(() -> new ItemStack(FFItems.STEELTIDE_HOOK.get()), "prismatic", ChatFormatting.AQUA, HookComponents.STEELTIDE, SoundEvents.AMETHYST_BLOCK_PLACE, false),
        OBSIDIAN(() -> new ItemStack(FFItems.OBSIDIAN_HOOK.get()), "obsidian", ChatFormatting.DARK_PURPLE, HookComponents.OBSIDIAN, SoundEvents.STONE_PLACE, true),
        PEARL(() -> new ItemStack(FFItems.PEARL_HOOK.get()), "pearl", ChatFormatting.LIGHT_PURPLE, HookComponents.PEARL, SoundEvents.AMETHYST_BLOCK_PLACE, false),
        EMERALD(() -> new ItemStack(FFItems.EMERALD_HOOK.get()), "emerald", ChatFormatting.DARK_GREEN, HookComponents.EMERALD, SoundEvents.COPPER_PLACE, false),
        DIAMOND(() -> new ItemStack(ItemStack.EMPTY.getItem()), "diamond", ChatFormatting.AQUA, HookComponents.DIAMOND, SoundEvents.AMETHYST_BLOCK_PLACE, false),
        ;

        private final Supplier<ItemStack> hookType;
        private final String tooltip;
        private final ChatFormatting tooltipColor;
        private final List<Component> infoComponents;
        private final SoundEvent soundEvent;
        private final boolean lavaFish;

        HookMaterial(Supplier<ItemStack> hookType, String tooltip, ChatFormatting tooltipColor, List<Component> infoComponents, SoundEvent soundEvent, boolean lavaFish) {
            this.hookType = hookType;
            this.tooltip = tooltip;
            this.tooltipColor = tooltipColor;
            this.soundEvent = soundEvent;
            this.infoComponents = infoComponents;
            this.lavaFish = lavaFish;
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

        public List<Component> getComponents() { return this.infoComponents; }

        public SoundEvent getSoundEvent() {
            return this.soundEvent;
        }

        public boolean canLavaFish() {
            return this.lavaFish;
        }

        public static final Codec<HookMaterial> CODEC = Codec.STRING.xmap(HookMaterial::valueOf, HookMaterial::name);

        public static final StreamCodec<RegistryFriendlyByteBuf, HookMaterial> STREAM_CODEC = StreamCodec.of(FriendlyByteBuf::writeEnum,
                buf -> buf.readEnum(HookMaterial.class));
    }

    private static class HookComponents {
        private static Component plusRate(int value) {
            return Component.translatable("component.fishy_fiesta.hook_effect.plus_catch_rate", String.valueOf(value)).withStyle(ChatFormatting.BLUE);
        }
        private static Component minusRate(int value) {
            return Component.translatable("component.fishy_fiesta.hook_effect.minus_catch_rate", String.valueOf(value)).withStyle(ChatFormatting.RED);
        }
        private static Component plusLuck(int value) {
            return Component.translatable("component.fishy_fiesta.hook_effect.plus_luck", String.valueOf(value)).withStyle(ChatFormatting.BLUE);
        }
        private static Component minusLuck(int value) {
            return Component.translatable("component.fishy_fiesta.hook_effect.minus_luck", String.valueOf(value)).withStyle(ChatFormatting.RED);
        }
        private static Component plusLure(int value) {
            return Component.translatable("component.fishy_fiesta.hook_effect.plus_lure", String.valueOf(value)).withStyle(ChatFormatting.BLUE);
        }
        private static Component minusLure(int value) {
            return Component.translatable("component.fishy_fiesta.hook_effect.minus_lure", String.valueOf(value)).withStyle(ChatFormatting.RED);
        }

        private static final Component TITLE = Component.translatable("item.modifiers.fishy_fiesta.fishing_hook").withStyle(ChatFormatting.GRAY);

        private static final Component WIP = Component.translatable("component.fishy_fiesta.hook_effect.wip").withStyle(ChatFormatting.GRAY);
        private static final Component NO_EFFECT = Component.translatable("component.fishy_fiesta.hook_effect.no_effect").withStyle(ChatFormatting.GRAY);
        private static final Component LAVAPROOF = Component.translatable("component.fishy_fiesta.hook_effect.lavaproof").withStyle(ChatFormatting.GOLD);
        private static final Component REGEN = Component.translatable("component.fishy_fiesta.hook_effect.regeneration").withStyle(ChatFormatting.GOLD);
        private static final Component WARDING = Component.translatable("component.fishy_fiesta.hook_effect.low_spawns").withStyle(ChatFormatting.GOLD);
        private static final Component VANILLA = Component.translatable("component.fishy_fiesta.hook_effect.vanilla_loot").withStyle(ChatFormatting.GOLD);
        private static final Component BONUS_EXP = Component.translatable("component.fishy_fiesta.hook_effect.bonus_exp").withStyle(ChatFormatting.GOLD);
        private static final Component BONUS_ITEM = Component.translatable("component.fishy_fiesta.hook_effect.bonus_item").withStyle(ChatFormatting.GOLD);
        private static final Component BONUS_NIGHT_CRATE = Component.translatable("component.fishy_fiesta.hook_effect.bonus_night_crates").withStyle(ChatFormatting.GOLD);
        private static final Component SKILL_BONUS = Component.translatable("component.fishy_fiesta.hook_effect.skill_bonus").withStyle(ChatFormatting.GOLD);
        private static final Component SKILL_BONUS2 = Component.literal(" ").append(Component.translatable("component.fishy_fiesta.hook_effect.skill_bonus2").withStyle(ChatFormatting.GRAY).withStyle(ChatFormatting.ITALIC));

        private static final List<Component> DEBUG = List.of(
                plusRate(95),
                plusLuck(3),
                plusLure(3),
                LAVAPROOF
        );
        private static final List<Component> IRON = List.of(
                plusRate(7)
        );
        private static final List<Component> GOLDEN = List.of(
                REGEN,
                WARDING
        );
        private static final List<Component> COPPER = List.of(
                plusRate(50),
                minusLuck(4),
                BONUS_EXP
        );
        private static final List<Component> ILMENITE = List.of(
                SKILL_BONUS,
                SKILL_BONUS2
        );
        private static final List<Component> ANTIQUE = List.of(
                VANILLA
        );
        private static final List<Component> STEELTIDE = List.of(
                BONUS_ITEM
        );
        private static final List<Component> OBSIDIAN = List.of(
                LAVAPROOF
        );
        private static final List<Component> PEARL = List.of(
                BONUS_NIGHT_CRATE
        );
        private static final List<Component> EMERALD = List.of(
                plusLuck(2),
                minusRate(6)
        );
        private static final List<Component> DIAMOND = List.of(
                NO_EFFECT
        );
    }
}
