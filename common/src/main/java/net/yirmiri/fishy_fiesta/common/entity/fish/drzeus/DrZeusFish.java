package net.yirmiri.fishy_fiesta.common.entity.fish.drzeus;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.yirmiri.fishy_fiesta.common.entity.fish.AbstractCoolerFish;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

public class DrZeusFish extends AbstractCoolerFish {
    public DrZeusFish(EntityType<? extends AbstractCoolerFish> entityType, Level level) {
        super(90, entityType, level);
    }

    @Override
    protected SoundEvent getFlopSound() {
        return SoundEvents.LIGHTNING_BOLT_IMPACT;
    }

    @Override
    public ItemStack getBucketItemStack() {
        return null;//FFItems.DRZEUS_BUCKET.get().getDefaultInstance();
    }
}
