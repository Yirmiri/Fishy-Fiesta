package net.azurune.fishy_fiesta.entities.fish.cornetfish;

import net.azurune.fishy_fiesta.entities.fish.koi.KoiEntity;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.Bucketable;
import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.PassiveEntity;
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

public class CornetfishEntity extends SchoolingFishEntity {
    private static final TrackedData<Integer> LENGTH = DataTracker.registerData(CornetfishEntity.class, TrackedDataHandlerRegistry.INTEGER);
    public CornetfishEntity(EntityType<? extends CornetfishEntity> entityType, World world) {
        super(entityType, world);
    }

    public int getMaxGroupSize() {
        return 8;
    }

    public ItemStack getBucketItem() {
        return new ItemStack(FFItems.CORNETFISH_BUCKET);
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
    protected void initDataTracker(DataTracker.Builder builder) {
        builder.add(LENGTH, 0);
        super.initDataTracker(builder);
    }

    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        nbt.putInt("Length", this.getLength());
    }

    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        this.setLength(nbt.getInt("Length"));
    }

    public void setLength(int i) {
        this.dataTracker.set(LENGTH, i);
    }

    public int getLength() {
        return this.dataTracker.get(LENGTH);
    }

    public void copyDataToStack(ItemStack stack) {
        Bucketable.copyDataToStack(this, stack);
        NbtComponent.set(DataComponentTypes.BUCKET_ENTITY_DATA, stack, (nbt) -> nbt.putInt("Length", this.getLength()));
    }

    public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
        if (spawnReason == SpawnReason.BUCKET) {
            return entityData;
        } else {
            Random random = world.getRandom();
//            if (entityData instanceof KoiEntity.KoiData) {
//            } else {
//                entityData = new KoiEntity.KoiData(KoiEntity.Variant.getRandom(random), KoiEntity.Variant.getRandom(random));
//            }

            this.setLength(getRandomLength(random));

            return super.initialize(world, difficulty, spawnReason, entityData);
        }
    }

    public void copyDataFromNbt(NbtCompound nbt) {
        Bucketable.copyDataFromNbt(this, nbt);
        this.setLength(nbt.getInt("Length"));
    }

    public int getRandomLength(Random random) {
        return random.nextFloat() < 0.01f ? 5 : random.nextBetween(0, 2);
    }
}
