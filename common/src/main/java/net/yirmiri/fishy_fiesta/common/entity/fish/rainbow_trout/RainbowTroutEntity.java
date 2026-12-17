package net.yirmiri.fishy_fiesta.common.entity.fish.rainbow_trout;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.yirmiri.fishy_fiesta.common.entity.fish.AbstractCoolerFish;
import net.yirmiri.fishy_fiesta.common.util.BiomeFishing;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFEntities;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

public class RainbowTroutEntity extends AbstractCoolerFish {
    public RainbowTroutEntity(EntityType<RainbowTroutEntity> entityType, Level world) {
        super(45, FFEntities.RAINBOW_TROUT.get(), world);
    }

    public static boolean canSpawn(EntityType<RainbowTroutEntity> entity, LevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random) {
        Holder<Biome> biome = level.getBiome(pos);
        boolean basicCondition = level.getFluidState(pos.below()).is(FluidTags.WATER) && level.getBlockState(pos.above()).is(Blocks.WATER);
        boolean biomeCondition = biome.is(FFTags.BiomeT.RAINBOW_TROUT_SPAWNS_IN);
        boolean yCondition = pos.getY() >= BiomeFishing.CAVERN_START && pos.getY() <= BiomeFishing.SKY_START;
        boolean needsSky = level.canSeeSky(pos);

        return basicCondition && biomeCondition && yCondition && needsSky;
    }

    @Override
    public int getMaxSchoolSize() {
        return 4;
    }

    public ItemStack getBucketItemStack() {
        return new ItemStack(FFItems.RAINBOW_TROUT_BUCKET.get());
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
