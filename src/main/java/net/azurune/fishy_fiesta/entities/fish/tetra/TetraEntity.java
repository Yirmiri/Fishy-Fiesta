package net.azurune.fishy_fiesta.entities.fish.tetra;

import net.azurune.fishy_fiesta.registry.FFItems;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.SchoolingFishEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class TetraEntity extends SchoolingFishEntity {
    public TetraEntity(EntityType<? extends TetraEntity> entityType, World world) {
        super(entityType, world);
    }

    public int getMaxGroupSize() {
        return 16;
    }

    public ItemStack getBucketItem() {
        return new ItemStack(FFItems.TETRA_BUCKET);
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

    public void tickMovement() {
        if (!this.isTouchingWater() && this.isOnGround() && this.verticalCollision) {
            this.setVelocity(this.getVelocity().add((this.random.nextFloat() * 2.0F - 1.0F) * 0.05F, 0.25, (this.random.nextFloat() * 2.0F - 1.0F) * 0.05F));
            this.setOnGround(false);
            this.velocityDirty = false;
            this.playSound(this.getFlopSound());
        }

        super.tickMovement();
        this.velocityDirty = true;
    }

    @Override
    public int getMaxAir() {
        return 100;
    }
}
