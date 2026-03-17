package net.yirmiri.fishy_fiesta.common.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.alchemy.PotionContents;

import java.util.List;

public class EffectItem extends Item {
    public final List<MobEffectInstance> mobEffects;

    public EffectItem(List<MobEffectInstance> mobEffects, Properties settings) {
        super(settings);
        this.mobEffects = mobEffects;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext ctx, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, ctx, tooltip, flag);
        if (mobEffects != null && !mobEffects.isEmpty()) {
            PotionContents.addPotionTooltip(mobEffects, tooltip::add, 1.0F, ctx.tickRate());
        }
    }
}