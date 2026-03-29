package net.yirmiri.fishy_fiesta.common.entity.fish.magmafin;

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
import net.yirmiri.fishy_fiesta.common.entity.fish.AbstractLavaFish;
import net.yirmiri.fishy_fiesta.common.util.FFUtil;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFEntities;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

public class MagmafinEntity extends AbstractLavaFish {
    public MagmafinEntity(EntityType<MagmafinEntity> entityType, Level level) {
        super(60, FFEntities.MAGMAFIN.get(), level);
    }

    public static boolean canSpawn(EntityType<MagmafinEntity> entity, LevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random) {
        Holder<Biome> biome = level.getBiome(pos);
        boolean basicCondition = level.getFluidState(pos.below()).is(FluidTags.LAVA) && level.getBlockState(pos.above()).is(Blocks.LAVA);
        boolean biomeCondition = biome.is(FFTags.BiomeT.MAGMAFIN_SPAWNS_IN);

        return basicCondition && biomeCondition;
    }

    public ItemStack getBucketItemStack() {
        return new ItemStack(FFItems.MAGMAFIN_BUCKET.get());
    }

    protected SoundEvent getAmbientSound() {
        return SoundEvents.COD_AMBIENT;
    }

    protected SoundEvent getDeathSound() {
        return SoundEvents.COD_DEATH;
    }

    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return SoundEvents.COD_HURT;
    }

    protected SoundEvent getFlopSound() {
        return SoundEvents.MAGMA_CUBE_SQUISH;
    }
}
