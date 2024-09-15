package net.azurune.fishy_fiesta.entities.fish.koi;

import com.mojang.serialization.Codec;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.AxolotlEntity;
import net.minecraft.entity.passive.FishEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Util;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.function.IntFunction;

public class KoiEntity extends FishEntity implements VariantHolder<KoiEntity.Variant> {
    private static final TrackedData<Integer> VARIANT = DataTracker.registerData(KoiEntity.class, TrackedDataHandlerRegistry.INTEGER);
    public KoiEntity(EntityType<? extends KoiEntity> entityType, World world) {
        super(entityType, world);
    }
    public ItemStack getBucketItem() {
        return new ItemStack(FFItems.KOI_BUCKET);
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
        builder.add(VARIANT, 0);
        super.initDataTracker(builder);
    }

    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        nbt.putInt("Variant", this.getVariant().getId());
    }

    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        this.setVariant(KoiEntity.Variant.byId(nbt.getInt("Variant")));
    }

    public void setVariant(KoiEntity.Variant variant) {
        this.dataTracker.set(VARIANT, variant.getId());
    }

    public KoiEntity.Variant getVariant() {
        return KoiEntity.Variant.byId(this.dataTracker.get(VARIANT));
    }

    public void copyDataToStack(ItemStack stack) {
        Bucketable.copyDataToStack(this, stack);
        NbtComponent.set(DataComponentTypes.BUCKET_ENTITY_DATA, stack, (nbt) -> nbt.putInt("Variant", this.getVariant().getId()));
    }

    public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
        if (spawnReason == SpawnReason.BUCKET) {
            return entityData;
        } else {
            Random random = world.getRandom();
            if (entityData instanceof KoiEntity.KoiData) {
            } else {
                entityData = new KoiEntity.KoiData(Variant.getRandom(random), Variant.getRandom(random));
            }

            this.setVariant(((KoiEntity.KoiData)entityData).getRandomVariant(random));

            return super.initialize(world, difficulty, spawnReason, entityData);
        }
    }

    public void copyDataFromNbt(NbtCompound nbt) {
        Bucketable.copyDataFromNbt(this, nbt);
        this.setVariant(KoiEntity.Variant.byId(nbt.getInt("Variant")));
    }

    public static enum Variant implements StringIdentifiable {
        RED_BLACK(0, "red_black"),
        RED(1, "red"),
        ORANGE(2, "orange"),
        ORANGE_WHITE(3, "orange_white"),
        ORANGE_BLACK(4, "orange_black");

        private static final IntFunction<KoiEntity.Variant> BY_ID = ValueLists.createIdToValueFunction(KoiEntity.Variant::getId, values(), ValueLists.OutOfBoundsHandling.ZERO);
        public static final Codec<KoiEntity.Variant> CODEC = StringIdentifiable.createCodec(KoiEntity.Variant::values);
        private final int id;
        private final String name;

        private Variant(final int id, final String name) {
            this.id = id;
            this.name = name;
        }

        public int getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public String asString() {
            return this.name;
        }

        public static KoiEntity.Variant byId(int id) {
            return BY_ID.apply(id);
        }

        private static KoiEntity.Variant getRandom(Random random) {
            KoiEntity.Variant[] variants = Arrays.stream(values()).toArray(Variant[]::new);
            return Util.getRandom(variants, random);
        }
    }

    public static class KoiData extends PassiveEntity.PassiveData {
        public final KoiEntity.Variant[] variants;

        public KoiData(KoiEntity.Variant... variants) {
            super(false);
            this.variants = variants;
        }

        public KoiEntity.Variant getRandomVariant(Random random) {
            return this.variants[random.nextInt(this.variants.length)];
        }
    }
}
