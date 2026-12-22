package net.yirmiri.fishy_fiesta.common.entity.fish.silver_fish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.animal.AbstractFish;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.yirmiri.fishy_fiesta.common.entity.fish.AbstractCoolerFish;
import net.yirmiri.fishy_fiesta.common.entity.fish.FFSmoothSwimmingMoveControl;
import net.yirmiri.fishy_fiesta.common.util.BiomeFishing;
import net.yirmiri.fishy_fiesta.core.registry.FFEntities;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

public class SilverFishEntity extends AbstractCoolerFish {
    public SilverFishEntity(EntityType<SilverFishEntity> entityType, Level world) {
        super(60, FFEntities.SILVER_FISH.get(), world);
        moveControl = new FFSmoothSwimmingMoveControl(this, 85, 10, 0.05F, 0.1F, true);
        lookControl = new SmoothSwimmingLookControl(this, 10);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return AbstractFish.createAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.4)
                ;
    }

    public static boolean canSpawn(EntityType<SilverFishEntity> entity, LevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random) {
        Holder<Biome> biome = level.getBiome(pos);
        boolean basicCondition = level.getFluidState(pos.below()).is(FluidTags.WATER) && level.getBlockState(pos.above()).is(Blocks.WATER);
        boolean biomeCondition = biome.is(BiomeTags.IS_OVERWORLD) && !biome.is(BiomeTags.IS_OCEAN);
        boolean yCondition = pos.getY() <= BiomeFishing.CAVERN_START && pos.getY() >= BiomeFishing.DEEPSLATE_START;

        return basicCondition && biomeCondition && yCondition && !level.canSeeSky(pos);
    }

    @Override
    public void aiStep() {
        verticalCollision = false;
        super.aiStep();
    }

    @Override
    public int getMaxSchoolSize() {
        return 1;
    }

    public ItemStack getBucketItemStack() {
        return new ItemStack(FFItems.SILVER_FISH_BUCKET.get());
    }

    protected SoundEvent getAmbientSound() {
        return SoundEvents.SALMON_AMBIENT;
    }

    protected SoundEvent getDeathSound() {
        return SoundEvents.SALMON_DEATH;
    }

    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.SALMON_HURT;
    }

    protected SoundEvent getFlopSound() {
        return SoundEvents.SALMON_FLOP;
    }
}
