package net.yirmiri.fishy_fiesta.common.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class UseTimeItem extends Item {
    private final int useTime;

    public UseTimeItem(int useTime, Properties properties) {
        super(properties);
        this.useTime = useTime;
    }

    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return useTime;
    }
}
