package net.yirmiri.fishy_fiesta.core.mixin;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.*;
import net.yirmiri.fishy_fiesta.common.component.HookTypeComponent;
import net.yirmiri.fishy_fiesta.common.component.MoldTypeComponent;
import net.yirmiri.fishy_fiesta.common.util.FFSeasonalEvents;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFComponents;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(Item.class)
public abstract class ItemMixin {
    Item item = (Item) (Object) this;

    @Inject(at = @At("TAIL"), method = "appendHoverText")
    private void fishyFiesta$appendTooltip(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag tooltipFlag, CallbackInfo ci) {
        HookTypeComponent hookTypeComponent = stack.get(FFComponents.HOOK_TYPE.get());
        MoldTypeComponent moldTypeComponent = stack.get(FFComponents.MOLD_TYPE.get());

        if (!stack.is(FFTags.ItemT.FISHING_HOOKS) && !stack.is(FFTags.ItemT.MOLDING_TEMPLATES)) {
            if (hookTypeComponent != null || moldTypeComponent != null) {
                tooltip.add(Component.translatable("component.fishy_fiesta.rod.upgrade").withStyle(ChatFormatting.GRAY));
            }

            if (hookTypeComponent != null) {
                tooltip.add(Component.literal(" ").append(Component.translatable("component.fishy_fiesta.hook_type." + hookTypeComponent.getMaterial().getTooltip()))
                        .withStyle(hookTypeComponent.getMaterial().getTooltipColor()));
            }

            if (moldTypeComponent != null) {
                tooltip.add(Component.literal(" ").append(Component.translatable("component.fishy_fiesta.mold_type." + moldTypeComponent.getMaterial().getTooltip()))
                        .withStyle(moldTypeComponent.getMaterial().getTooltipColor()));
            }
        }

        if (stack.is(FFTags.ItemT.MOLDING_TEMPLATES) && moldTypeComponent != null) {
            tooltip.add(Component.translatable("component.fishy_fiesta.mold_type.stage." + moldTypeComponent.getMaterial().getTooltip()).withStyle(ChatFormatting.GRAY));
        }

//        if (stack.is(FFItems.ILMENITE_HELMET.get())) {
//            tooltip.add(Component.translatable("tooltip.fishy_fiesta.ilmenite_helmet").withStyle(ChatFormatting.GOLD));
//        }
//
//        if (stack.is(FFItems.ILMENITE_CHESTPLATE.get())) {
//            tooltip.add(Component.translatable("tooltip.fishy_fiesta.ilmenite_chestplate").withStyle(ChatFormatting.GOLD));
//        }
//
//        if (stack.is(FFItems.ILMENITE_LEGGINGS.get())) {
//            tooltip.add(Component.translatable("tooltip.fishy_fiesta.ilmenite_leggings").withStyle(ChatFormatting.GOLD));
//        }

        if (stack.is(FFItems.ILMENITE_BOOTS.get())) {
            tooltip.add(Component.translatable("tooltip.fishy_fiesta.ilmenite_boots").withStyle(ChatFormatting.GOLD));
        }

        if (stack.is(FFItems.ILMENITE_SWORD.get())) {
            tooltip.add(Component.translatable("tooltip.fishy_fiesta.remove_iframes").withStyle(ChatFormatting.GOLD));
        }

        if (FFSeasonalEvents.isAprilFools() && stack.is(FFTags.ItemT.HAS_APRIL_FOOLS_WEIGHT)) {
            tooltip.add(Component.translatable(stack.getDescriptionId() + ".ff_weight")
                    .withStyle(ChatFormatting.GRAY).withStyle(ChatFormatting.ITALIC));
        }
    }

    @Inject(method = "overrideOtherStackedOnMe", at = @At("HEAD"), cancellable = true)
    private void fishyFiesta$removeHook(ItemStack heldItem, ItemStack cursorStack, Slot slot, ClickAction action, Player player, SlotAccess access, CallbackInfoReturnable<Boolean> cir) {
        HookTypeComponent hookTypeComponent = heldItem.get(FFComponents.HOOK_TYPE.get());
        MoldTypeComponent moldTypeComponent = heldItem.get(FFComponents.MOLD_TYPE.get());

        if ((item instanceof FishingRodItem || item instanceof BowItem) && moldTypeComponent != null && hookTypeComponent == null) { //todo remove when angler table
            if (action != ClickAction.SECONDARY) return;
            if (!cursorStack.isEmpty()) return;
            if (!heldItem.has(FFComponents.MOLD_TYPE.get())) return;

            heldItem.remove(FFComponents.MOLD_TYPE.get());
            access.set(moldTypeComponent.getMaterial().getMoldTemplate().get());
            player.playSound(SoundEvents.VILLAGER_WORK_CARTOGRAPHER, 0.8F, 1.5F);

            cir.setReturnValue(true);
        } else {

            if (item instanceof FishingRodItem && hookTypeComponent != null) {
                if (action != ClickAction.SECONDARY) return;
                if (!cursorStack.isEmpty()) return;
                if (!heldItem.has(FFComponents.HOOK_TYPE.get())) return;

                heldItem.remove(FFComponents.HOOK_TYPE.get());
                if (player.fishing != null) {
                    player.fishing.remove(Entity.RemovalReason.DISCARDED);
                }
                access.set(hookTypeComponent.getMaterial().getHookType().get());
                player.playSound(hookTypeComponent.getMaterial().getSoundEvent(), 0.8F, -1.0F);

                cir.setReturnValue(true);
            }
        }
    }
}