package net.azurune.fishy_fiesta.entities.fish.goldfish;

import net.azurune.fishy_fiesta.registry.FFItems;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.SchoolingFishEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class GoldfishEntity extends SchoolingFishEntity {
    public GoldfishEntity(EntityType<? extends GoldfishEntity> entityType, World world) {
        super(entityType, world);
    }

    public int getMaxGroupSize() {
        return 2;
    }

    public ItemStack getBucketItem() {
        return new ItemStack(FFItems.GOLDFISH_BUCKET);
    }

    protected SoundEvent getAmbientSound() {
        return SoundEvents.ENTITY_SALMON_AMBIENT;
    }

    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_SALMON_DEATH;
    }

    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_SALMON_HURT;
    }

    protected SoundEvent getFlopSound() {
        return SoundEvents.ENTITY_SALMON_FLOP;
    }

    @Override
    public void tickMovement() {
        if (Random.create().nextFloat() < 0.02f) {
            verticalCollision = true;
        }
        super.tickMovement();
        verticalCollision = false;
    }

    @Override
    public int getMaxAir() {
        return 800;
    }
}
