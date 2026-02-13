package net.yirmiri.fishy_fiesta.core.mixin;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.yirmiri.fishy_fiesta.common.component.HookTypeComponent;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFComponents;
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
    private void urbanDecor$appendTooltip(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag tooltipFlag, CallbackInfo ci) {
        HookTypeComponent component = stack.get(FFComponents.HOOK_TYPE.get());

        if (component != null && !stack.is(FFTags.ItemT.FISHING_HOOKS)) {
            tooltip.add(Component.translatable("component.fishy_fiesta.hook_type.material").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.literal(" ").append(Component.translatable("component.fishy_fiesta.hook_type." + component.getMaterial().getTooltip()))
                    .withStyle(component.getMaterial().getTooltipColor()));
        }

        if (component != null && stack.is(FFTags.ItemT.FISHING_HOOKS)) {
            tooltip.add(Component.translatable("component.fishy_fiesta.hook_type.effect").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.literal(" ").append(Component.translatable("component.fishy_fiesta.hook_type.effect." + component.getMaterial().getTooltip()))
                    .withStyle(component.getMaterial().getTooltipColor()));
        }
    }

    @Inject(method = "overrideOtherStackedOnMe", at = @At("HEAD"), cancellable = true)
    private void fishy_fiesta$removeHook(ItemStack fishingRod, ItemStack cursorStack, Slot slot, ClickAction action, Player player, SlotAccess access, CallbackInfoReturnable<Boolean> cir) {
        if (item instanceof FishingRodItem) {
            HookTypeComponent component = fishingRod.get(FFComponents.HOOK_TYPE.get());

            if (action != ClickAction.SECONDARY) return;
            if (!cursorStack.isEmpty()) return;
            if (!fishingRod.has(FFComponents.HOOK_TYPE.get())) return;
            if (component == null) return;

            fishingRod.remove(FFComponents.HOOK_TYPE.get());
            access.set(component.getMaterial().getHookType().get());
            player.playSound(component.getMaterial().getSoundEvent(), 0.8F, -1.0F);

            cir.setReturnValue(true);
        }
    }
}