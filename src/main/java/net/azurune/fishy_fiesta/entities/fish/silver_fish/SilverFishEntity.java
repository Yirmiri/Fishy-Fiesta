package net.azurune.fishy_fiesta.entities.fish.silver_fish;

import net.azurune.fishy_fiesta.registry.FFItems;
import net.azurune.fishy_fiesta.util.FFTags;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.SchoolingFishEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;

public class SilverFishEntity extends SchoolingFishEntity {
    public SilverFishEntity(EntityType<? extends SilverFishEntity> entityType, World world) {
        super(entityType, world);
    }

    public static boolean canSpawn(EntityType<? extends SilverFishEntity> type, ServerWorldAccess world, SpawnReason reason, BlockPos pos, Random random) {
        int i = 48;
        int j = 24;
        return !world.getBiome(pos).isIn(FFTags.BiomeT.SILVER_FISH_CANT_SPAWN_IN) && pos.getY() >= j && pos.getY() <= i && world.getFluidState(pos.down()).isIn(FluidTags.WATER) && world.getBlockState(pos.up()).isOf(Blocks.WATER);
    }

    public int getMaxGroupSize() {
        return 2;
    }

    public ItemStack getBucketItem() {
        return new ItemStack(FFItems.SILVER_FISH_BUCKET);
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
    public void tickMovement() {
        verticalCollision = false;
        super.tickMovement();
    }
}
