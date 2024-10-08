package net.azurune.fishy_fiesta.entities.fish.tetra;

import net.azurune.fishy_fiesta.registry.FFItems;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.Bucketable;
import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.SchoolingFishEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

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

    @Nullable
    @Override
    public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
        if (spawnReason == SpawnReason.BUCKET) {
            return entityData;
        } else {
            Objects.requireNonNull(this.getAttributeInstance(EntityAttributes.GENERIC_SCALE)).setBaseValue(1.0f + (random.nextFloat() - 0.2f));
            return super.initialize(world, difficulty, spawnReason, entityData);
        }
    }

    public void copyDataToStack(ItemStack stack) {
        Bucketable.copyDataToStack(this, stack);
        NbtComponent.set(DataComponentTypes.BUCKET_ENTITY_DATA, stack, (nbt) -> nbt.putDouble("Scale", Objects.requireNonNull(this.getAttributeInstance(EntityAttributes.GENERIC_SCALE)).getBaseValue()));
    }

    @Override
    public void copyDataFromNbt(NbtCompound nbt) {
        if (nbt.contains("Scale")) {
            Objects.requireNonNull(this.getAttributeInstance(EntityAttributes.GENERIC_SCALE)).setBaseValue(nbt.getDouble("Scale"));
        }
        super.copyDataFromNbt(nbt);
    }

    @Override
    public int getMaxAir() {
        return 100;
    }
}
