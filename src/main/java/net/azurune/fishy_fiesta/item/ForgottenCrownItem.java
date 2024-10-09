package net.azurune.fishy_fiesta.item;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Equipment;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.Calendar;
import java.util.List;

public class ForgottenCrownItem extends Item implements Equipment {
    public static final boolean lydiasBirthday = Calendar.getInstance().get(Calendar.MONTH) == Calendar.MARCH && Calendar.getInstance().get(Calendar.DAY_OF_MONTH) == 15;

    public ForgottenCrownItem(Settings settings) {
        super(settings);
    }

    @Override
    public EquipmentSlot getSlotType() {
        return EquipmentSlot.HEAD;
    }

    @Override
    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType options) {
        super.appendTooltip(stack, context, tooltip, options);
        if (lydiasBirthday) {
            tooltip.add(ScreenTexts.space().append(Text.translatable("tooltip.item.forgotten_crown_easter_egg").formatted(Formatting.GOLD, Formatting.ITALIC)));
        }
    }
}