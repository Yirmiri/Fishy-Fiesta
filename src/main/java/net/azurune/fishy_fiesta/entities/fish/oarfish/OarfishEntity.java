package net.azurune.fishy_fiesta.entities.fish.oarfish;

import net.azurune.fishy_fiesta.registry.FFItems;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.SchoolingFishEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class OarfishEntity extends SchoolingFishEntity {
    public OarfishEntity(EntityType<? extends OarfishEntity> entityType, World world) {
        super(entityType, world);
    }
// TODO: Make oarfish attack shrimp
//    TODO: Make placeable cooked oarfish block
    public int getMaxGroupSize() {
        return 2;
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
