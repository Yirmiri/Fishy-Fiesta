package net.yirmiri.fishy_fiesta.common.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class FireFoodItem extends Item {
    public FireFoodItem(Properties properties) {
        super(properties);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        if (!livingEntity.fireImmune()) {
            livingEntity.igniteForTicks(70 + livingEntity.getRemainingFireTicks());
        }
        return super.finishUsingItem(stack, level, livingEntity);
    }
}
