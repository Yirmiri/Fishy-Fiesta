package net.azurune.fishy_fiesta.entities.shrimp;

import net.azurune.fishy_fiesta.registry.FFItems;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.SchoolingFishEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class ShrimpEntity extends SchoolingFishEntity {
    public ShrimpEntity(EntityType<? extends ShrimpEntity> entityType, World world) {
        super(entityType, world);
    }

    public int getMaxGroupSize() {
        return 32;
    }

    public ItemStack getBucketItem() {
        return new ItemStack(FFItems.MACKEREL_BUCKET);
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

    @Override
    public void tickMovement() {
        if(!this.isTouchingWater() && this.isOnGround() && this.verticalCollision) {
            this.verticalCollision = false;
        }
        super.tickMovement();
    }
}
