package net.yirmiri.fishy_fiesta.common.entity.fish.mackerel;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.animal.AbstractSchoolingFish;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFEntities;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

public class MackerelEntity extends AbstractSchoolingFish {
    private float previousPitch;
    private float currentPitch;

    public MackerelEntity(EntityType<MackerelEntity> entityType, Level level) {
        super(FFEntities.MACKEREL.get(), level);
    }

    @Override
    public void tick() {
        super.tick();
        this.previousPitch = this.currentPitch;
        this.currentPitch = Mth.lerp(0.2F, this.currentPitch, (float) Mth.clamp(this.getDeltaMovement().y * 100, -45, 45));
    }

    public float getPitch(float partialTicks) {
        return Mth.lerp(partialTicks, this.previousPitch, this.currentPitch);
    }

    public static boolean canSpawn(EntityType<MackerelEntity> entity, LevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random) {
        return level.getFluidState(pos.below()).is(FluidTags.WATER) && level.getBlockState(pos.above()).is(Blocks.WATER)
                && (level.getBiome(pos).is(FFTags.BiomeT.MACKEREL_SPAWNS_IN));
    }

    public ItemStack getBucketItemStack() {
        return new ItemStack(FFItems.MACKEREL_BUCKET.get());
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
        return SoundEvents.COD_FLOP;
    }
}
