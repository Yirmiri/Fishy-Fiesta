package net.azurune.fishy_fiesta.block;

import com.mojang.serialization.MapCodec;
import net.azurune.fishy_fiesta.registry.FFSounds;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.GlazedTerracottaBlock;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.Items;
import net.minecraft.particle.ItemStackParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Property;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

public class PufferBlockBlock extends HorizontalFacingBlock {
    public PufferBlockBlock(Settings settings) {
        super(settings);
    }

    public static final MapCodec<PufferBlockBlock> CODEC = createCodec(PufferBlockBlock::new);

    @Override
    protected MapCodec<? extends HorizontalFacingBlock> getCodec() {
        return CODEC;
    }

    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    public BlockState getPlacementState(ItemPlacementContext ctx) {
        return this.getDefaultState().with(FACING, ctx.getHorizontalPlayerFacing().getOpposite());
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        Hand hand = player.getActiveHand();
        if (player.getStackInHand(player.getActiveHand()).isOf(Items.CARROT) || player.getStackInHand(player.getActiveHand()).isOf(Items.GOLDEN_CARROT)) {
            world.playSound(null, pos, FFSounds.PUFFER_BLOCK_BURP, SoundCategory.BLOCKS, 0.6f, 0.9f + world.random.nextFloat() / 2);
            if (state.get(FACING) == Direction.NORTH) {
                for (int i = 0; i < 4 + world.random.nextBetween(0, 4); i++) {
                    world.addParticle(new ItemStackParticleEffect(ParticleTypes.ITEM, player.getStackInHand(hand)),
                            pos.getX() + world.random.nextGaussian() / 12 + 0.5,
                            pos.getY() + 0.45,
                            pos.getZ() + world.random.nextGaussian() / 12 -0.1,
                            (world.random.nextFloat() - 0.5) / 6,
                            (world.random.nextFloat() - 0.5) / 8,
                            (world.random.nextFloat() - 0.5) / 16);
                }
            }
            if (state.get(FACING) == Direction.SOUTH) {
                for (int i = 0; i < 4 + world.random.nextBetween(0, 4); i++) {
                    world.addParticle(new ItemStackParticleEffect(ParticleTypes.ITEM, player.getStackInHand(hand)),
                            pos.getX() + world.random.nextGaussian() / 12 + 0.5,
                            pos.getY() + 0.45,
                            pos.getZ() + world.random.nextGaussian() / 12 + 1.1,
                            (world.random.nextFloat() - 0.5) / 6,
                            (world.random.nextFloat() - 0.5) / 8,
                            (world.random.nextFloat() - 0.5) / 16);
                }
            }
            if (state.get(FACING) == Direction.WEST) {
                for (int i = 0; i < 4 + world.random.nextBetween(0, 4); i++) {
                    world.addParticle(new ItemStackParticleEffect(ParticleTypes.ITEM, player.getStackInHand(hand)),
                            pos.getX() + world.random.nextGaussian() / 12 - 0.1,
                            pos.getY() + 0.45,
                            pos.getZ() + world.random.nextGaussian() / 12 + 0.5,
                            (world.random.nextFloat() - 0.5) / 6,
                            (world.random.nextFloat() - 0.5) / 8,
                            (world.random.nextFloat() - 0.5) / 16);
                }
            }
            if (state.get(FACING) == Direction.EAST) {
                for (int i = 0; i < 4 + world.random.nextBetween(0, 4); i++) {
                    world.addParticle(new ItemStackParticleEffect(ParticleTypes.ITEM, player.getStackInHand(hand)),
                            pos.getX() + world.random.nextGaussian() / 12 + 1.1,
                            pos.getY() + 0.45,
                            pos.getZ() + world.random.nextGaussian() / 12 + 0.5,
                            (world.random.nextFloat() - 0.5) / 6,
                            (world.random.nextFloat() - 0.5) / 8,
                            (world.random.nextFloat() - 0.5) / 16);
                }
            }
            if (!player.isCreative()) {
                player.getStackInHand(hand).decrement(1);
            }
            return ActionResult.SUCCESS;
        }
        return super.onUse(state, world, pos, player, hit);
    }
}
