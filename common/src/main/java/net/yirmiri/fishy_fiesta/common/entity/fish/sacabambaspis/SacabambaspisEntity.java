package net.yirmiri.fishy_fiesta.common.entity.fish.sacabambaspis;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.FollowFlockLeaderGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.TryFindWaterGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.animal.AbstractSchoolingFish;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.yirmiri.fishy_fiesta.common.entity.fish.mackerel.MackerelEntity;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFEntities;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

public class SacabambaspisEntity extends AbstractSchoolingFish {
    private float previousPitch;
    private float currentPitch;

    public SacabambaspisEntity(EntityType<SacabambaspisEntity> entityType, Level world) {
        super(FFEntities.SACABAMBASPIS.get(), world);
    }

    @Override
    public void tick() {
        super.tick();
        this.previousPitch = this.currentPitch;
        this.currentPitch = Mth.lerp(0.2F, this.currentPitch, (float) Mth.clamp(this.getDeltaMovement().y * 100, -60, 60));
    }

    public float getPitch(float partialTicks) {
        return Mth.lerp(partialTicks, this.previousPitch, this.currentPitch);
    }

    public static boolean canSpawn(EntityType<SacabambaspisEntity> entity, LevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random) {
        Holder<Biome> biome = level.getBiome(pos);
        boolean basicCondition = level.getFluidState(pos.below()).is(FluidTags.WATER) && level.getBlockState(pos.above()).is(Blocks.WATER);
        boolean biomeCondition = biome.is(FFTags.BiomeT.SACABAMBASPIS_SPAWNS_IN);

        return basicCondition && biomeCondition;
    }

    @Override
    public int getMaxSchoolSize() {
        return 3;
    }

    public ItemStack getBucketItemStack() {
        return new ItemStack(FFItems.SACABAMBASPIS_BUCKET.get());
    }

    protected SoundEvent getAmbientSound() {
        return SoundEvents.COD_AMBIENT;
    }

    protected SoundEvent getDeathSound() {
        return SoundEvents.COD_DEATH;
    }

    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.COD_HURT;
    }

    protected SoundEvent getFlopSound() {
        return SoundEvents.COD_FLOP;
    }
}
