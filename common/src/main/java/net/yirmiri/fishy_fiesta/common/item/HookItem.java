package net.yirmiri.fishy_fiesta.common.item;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.yirmiri.fishy_fiesta.common.advancement.ApplyHookAdvancement;
import net.yirmiri.fishy_fiesta.common.component.HookTypeComponent;
import net.yirmiri.fishy_fiesta.core.registry.FFAdvancements;
import net.yirmiri.fishy_fiesta.core.registry.FFComponents;
import net.yirmiri.fishy_fiesta.core.registry.FFEffects;

public class HookItem extends Item {
    public HookItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean overrideStackedOnOther(ItemStack hookStack, Slot slot, ClickAction action, Player player) {
        ItemStack slotStack = slot.getItem();
        HookTypeComponent.HookMaterial material = hookStack.get(FFComponents.HOOK_TYPE.get()).material();

        if (action != ClickAction.SECONDARY) return false;
        if (!(slotStack.getItem() instanceof FishingRodItem)) return false;
        if (slotStack.has(FFComponents.HOOK_TYPE.get())) return false;

        slotStack.set(FFComponents.HOOK_TYPE.get(), new HookTypeComponent(material));
        hookStack.shrink(1);
        player.playSound(material.getSoundEvent(), 0.8F, 1.0F);

        if (player instanceof ServerPlayer serverPlayer) {
            ((ApplyHookAdvancement) FFAdvancements.APPLY_HOOK.get()).trigger(serverPlayer);
        }

        player.removeEffect(FFEffects.CATCH_BOOST);
        return true;
    }
}
