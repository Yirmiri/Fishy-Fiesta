package net.azurune.fishy_fiesta.entities.fish.red_snapper;

import net.azurune.fishy_fiesta.registry.FFItems;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.SchoolingFishEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class RedSnapperEntity extends SchoolingFishEntity {
    public RedSnapperEntity(EntityType<? extends RedSnapperEntity> entityType, World world) {
        super(entityType, world);
    }

    public int getMaxGroupSize() {
        return 4;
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
}
