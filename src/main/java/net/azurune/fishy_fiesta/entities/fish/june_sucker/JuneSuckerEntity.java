package net.azurune.fishy_fiesta.entities.fish.june_sucker;

import net.azurune.fishy_fiesta.registry.FFItems;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.SchoolingFishEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class JuneSuckerEntity extends SchoolingFishEntity {
    public JuneSuckerEntity(EntityType<? extends JuneSuckerEntity> entityType, World world) {
        super(entityType, world);
    }

    public int getMaxGroupSize() {
        return 5;
    }

    public ItemStack getBucketItem() {
        return new ItemStack(FFItems.JUNE_SUCKER_BUCKET);
    }

    protected SoundEvent getAmbientSound() {
        return SoundEvents.ENTITY_COD_AMBIENT;
    }

    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_COD_DEATH;
    }

    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_COD_HURT;
    }

    protected SoundEvent getFlopSound() {
        return SoundEvents.ENTITY_COD_FLOP;
    }
}
