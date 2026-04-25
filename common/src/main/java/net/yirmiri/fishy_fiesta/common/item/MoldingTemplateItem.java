package net.yirmiri.fishy_fiesta.common.item;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.yirmiri.fishy_fiesta.common.advancement.ApplyMoldAdvancement;
import net.yirmiri.fishy_fiesta.common.component.MoldTypeComponent;
import net.yirmiri.fishy_fiesta.core.registry.FFAdvancements;
import net.yirmiri.fishy_fiesta.core.registry.FFComponents;

public class MoldingTemplateItem extends Item {
    public MoldingTemplateItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean overrideStackedOnOther(ItemStack stack, Slot slot, ClickAction action, Player player) {
        ItemStack slotStack = slot.getItem();
        MoldTypeComponent.MoldMaterial material = stack.get(FFComponents.MOLD_TYPE.get()).material();

        if (action != ClickAction.SECONDARY) return false;
        if (slotStack.getItem() instanceof FishingRodItem || slotStack.getItem() instanceof BowItem) {
            if (slotStack.has(FFComponents.MOLD_TYPE.get())) return false;

            slotStack.set(FFComponents.MOLD_TYPE.get(), new MoldTypeComponent(material));
            stack.shrink(1);
            player.playSound(SoundEvents.VILLAGER_WORK_CARTOGRAPHER, 0.8F, 1.5F);

            if (player instanceof ServerPlayer serverPlayer) {
                ((ApplyMoldAdvancement) FFAdvancements.APPLY_MOLD.get()).trigger(serverPlayer);
            }
            return true;
        }
        else return false;
    }
}
