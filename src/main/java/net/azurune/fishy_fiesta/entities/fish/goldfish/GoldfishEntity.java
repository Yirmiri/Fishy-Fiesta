package net.azurune.fishy_fiesta.entities.fish.goldfish;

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
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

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

    @Nullable
    @Override
    public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
        if (spawnReason == SpawnReason.BUCKET) {
            return entityData;
        } else {
            Objects.requireNonNull(this.getAttributeInstance(EntityAttributes.GENERIC_SCALE)).setBaseValue(1.0f + (random.nextFloat() < 0.1f ? 1.0f : 0.0f));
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
        return 800;
    }
}
