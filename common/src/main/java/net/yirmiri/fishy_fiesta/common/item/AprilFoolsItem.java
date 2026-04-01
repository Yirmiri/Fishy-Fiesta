package net.yirmiri.fishy_fiesta.common.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.yirmiri.fishy_fiesta.common.util.FFSeasonalEvents;

import java.util.List;

public class AprilFoolsItem extends Item {
    public AprilFoolsItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext ctx, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, ctx, tooltip, flag);
        if (!FFSeasonalEvents.isAprilFools()) {
            tooltip.add(Component.translatable("fishy_fiesta.april_fools.bearer_of_bad_news").withStyle(ChatFormatting.RED));
        }
    }

    @Override
    public boolean isEnabled(FeatureFlagSet flagSet) {
        return FFSeasonalEvents.isAprilFools();
    }
}
