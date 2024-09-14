package net.azurune.fishy_fiesta.entities.fish.parrotfish;

import net.azurune.fishy_fiesta.entities.fish.sacabambaspis.SacabambaspisEntity;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.azurune.fishy_fiesta.util.FFTags;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.SchoolingFishEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;

public class ParrotfishEntity extends SchoolingFishEntity {
    public ParrotfishEntity(EntityType<? extends ParrotfishEntity> entityType, World world) {
        super(entityType, world);
    }

    public static boolean canSpawn(EntityType<? extends SacabambaspisEntity> type, ServerWorldAccess world, SpawnReason reason, BlockPos pos, Random random) {
        return isNearCoral(world, pos) && world.getFluidState(pos.down()).isIn(FluidTags.WATER) && world.getBlockState(pos.up()).isOf(Blocks.WATER);
    }

    protected static boolean isNearCoral(BlockView world, BlockPos pos) {
        Direction[] dir = Direction.values();
        for (Direction direction : dir) {
            if (world.getBlockState(pos.offset(direction, 8)).isIn(BlockTags.CORAL_BLOCKS)) {
                return true;
            }
        }

        return false;
    }

    public int getMaxGroupSize() {
        return 7;
    }

    public ItemStack getBucketItem() {
        return new ItemStack(FFItems.PARROTFISH_BUCKET);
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
//kill me
    @Override
    protected ActionResult interactMob(PlayerEntity player, Hand hand) {
        super.interactMob(player, hand);
        if (player.getMainHandStack().isIn(FFTags.ItemT.PARROTFISH_LARGE_FOODS) || player.getMainHandStack().isIn(FFTags.ItemT.PARROTFISH_SMALL_FOODS)) {
            eatMainHandItem(player);
            if (Math.random() < 0.50F && player.getMainHandStack().isIn(FFTags.ItemT.PARROTFISH_SMALL_FOODS)) {
                dropItem(Items.SAND);
            } else if (player.getMainHandStack().isIn(FFTags.ItemT.PARROTFISH_LARGE_FOODS)) {
                dropItem(Items.SAND);
            }
        } if (player.getMainHandStack().isOf(Items.COOKIE)) { //its funny though..
            eatMainHandItem(player);
            explode();
        }
        return super.interactMob(player, hand);
    }

    public void eatMainHandItem(PlayerEntity player) {
        playSound(SoundEvents.ENTITY_PLAYER_BURP, 1.0F, 1.0F);
        player.getMainHandStack().decrementUnlessCreative(1, player);
    }

    private void explode() {
        if (!getWorld().isClient) {
            dead = true;
            getWorld().createExplosion(this, this.getX(), this.getY(), this.getZ(), 64, World.ExplosionSourceType.MOB);
            onRemoval(RemovalReason.KILLED);
            discard();
        }
    }
}
