package net.yirmiri.fishy_fiesta.common.entity.fish.goldfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.animal.AbstractFish;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.yirmiri.fishy_fiesta.common.entity.fish.AbstractCoolerFish;
import net.yirmiri.fishy_fiesta.common.entity.fish.FFSmoothSwimmingMoveControl;
import net.yirmiri.fishy_fiesta.common.util.BiomeFishing;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFEntities;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

public class GoldfishEntity extends AbstractCoolerFish {
    public GoldfishEntity(EntityType<GoldfishEntity> entityType, Level level) {
        super(60, FFEntities.GOLDFISH.get(), level);
        moveControl = new FFSmoothSwimmingMoveControl(this, 85, 10, 0.05F, 0.1F, true);
        lookControl = new SmoothSwimmingLookControl(this, 10);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return AbstractFish.createAttributes()
                .add(Attributes.MAX_HEALTH, 8.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.4)
                .add(Attributes.SCALE, 1.0)
                .add(Attributes.MOVEMENT_SPEED, 0.55)
                ;
    }

    public static boolean canSpawn(EntityType<GoldfishEntity> entity, LevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random) {
        Holder<Biome> biome = level.getBiome(pos);
        boolean basicCondition = level.getFluidState(pos.below()).is(FluidTags.WATER) && level.getBlockState(pos.above()).is(Blocks.WATER);
        boolean biomeCondition = biome.is(FFTags.BiomeT.GOLDFISH_SPAWNS_IN);
        boolean yCondition = BiomeFishing.canSurfaceFishSpawn((Level) level, pos);

        return basicCondition && biomeCondition && yCondition;
    }

    @Override
    public int getMaxSchoolSize() {
        return 2;
    }

    @Override
    public ItemStack getBucketItemStack() {
        return new ItemStack(FFItems.GOLDFISH_BUCKET.get());
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.SALMON_AMBIENT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.SALMON_DEATH;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.SALMON_HURT;
    }

    @Override
    protected SoundEvent getFlopSound() {
        return SoundEvents.SALMON_FLOP;
    }

    @Override
    public void aiStep() {
        if (RandomSource.create().nextFloat() < 0.02F) {
            verticalCollision = true;
        }
        super.aiStep();
        verticalCollision = false;
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType spawnReason, SpawnGroupData entityData) {
        if (spawnReason == MobSpawnType.BUCKET) {
            return entityData;
        } else if (this.getAttribute(Attributes.SCALE) != null) {
            float scale;

            if (random.nextInt(10007) == 0) {
                scale = 10.0F;
            } else {
                scale = 1.0F;

                while (random.nextFloat() < 0.5F && scale > 0.5F && scale < 2.0F) {
                    float step = 0.1F * (random.nextBoolean() ? 1.0F : -1.0F);

                    if (scale + step < 0.5F || scale + step > 2.0F) {
                        break;
                    }
                    scale += step;
                }
            }

            this.getAttribute(Attributes.SCALE).setBaseValue(scale);
            return super.finalizeSpawn(world, difficulty, spawnReason, entityData);
        } else {
            return super.finalizeSpawn(world, difficulty, spawnReason, entityData);
        }
    }

    @Override
    public void saveToBucketTag(ItemStack stack) {
        super.saveToBucketTag(stack);
        if (this.getAttribute(Attributes.SCALE) != null) {
            CustomData.update(DataComponents.BUCKET_ENTITY_DATA, stack, (tag) -> tag.putInt("Scale", (int) this.getAttribute(Attributes.SCALE).getValue()));
        }
    }

    @Override
    public void loadFromBucketTag(CompoundTag tag) {
        super.loadFromBucketTag(tag);
        if (tag.contains("Scale")) {
            this.getAttribute(Attributes.SCALE).setBaseValue(tag.getDouble("Scale"));
        }
    }

    @Override
    public int getMaxAirSupply() {
        return 800;
    }
}
