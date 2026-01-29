package net.yirmiri.fishy_fiesta.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;
import net.yirmiri.fishy_fiesta.core.registry.FFSounds;

public class PufferBlock extends HorizontalDirectionalBlock {
    public static final MapCodec<PufferBlock> CODEC = simpleCodec(PufferBlock::new);

    public PufferBlock(Properties settings) {
        super(settings);
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return this.defaultBlockState().setValue(FACING, ctx.getHorizontalDirection().getOpposite());
    }

    @Override
    public ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult result) {
        if (player.getItemInHand(player.getUsedItemHand()).is(Items.CARROT) || player.getItemInHand(player.getUsedItemHand()).is(Items.GOLDEN_CARROT)) {
            level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), FFSounds.PUFFER_BLOCK_BURP, SoundSource.BLOCKS, 0.6F, 0.9F + level.random.nextFloat() / 2);
            if (state.getValue(FACING) == Direction.NORTH) {
                for (int i = 0; i < 4 + level.random.nextInt(0, 4); i++) {
                    level.addParticle(new ItemParticleOption(ParticleTypes.ITEM, player.getItemInHand(hand)),
                            pos.getX() + level.random.nextGaussian() / 12 + 0.5,
                            pos.getY() + 0.45,
                            pos.getZ() + level.random.nextGaussian() / 12 -0.1,
                            (level.random.nextFloat() - 0.5) / 6,
                            (level.random.nextFloat() - 0.5) / 8,
                            (level.random.nextFloat() - 0.5) / 16);
                }
            }
            if (state.getValue(FACING) == Direction.SOUTH) {
                for (int i = 0; i < 4 + level.random.nextInt(0, 4); i++) {
                    level.addParticle(new ItemParticleOption(ParticleTypes.ITEM, player.getItemInHand(hand)),
                            pos.getX() + level.random.nextGaussian() / 12 + 0.5,
                            pos.getY() + 0.45,
                            pos.getZ() + level.random.nextGaussian() / 12 + 1.1,
                            (level.random.nextFloat() - 0.5) / 6,
                            (level.random.nextFloat() - 0.5) / 8,
                            (level.random.nextFloat() - 0.5) / 16);
                }
            }
            if (state.getValue(FACING) == Direction.WEST) {
                for (int i = 0; i < 4 + level.random.nextInt(0, 4); i++) {
                    level.addParticle(new ItemParticleOption(ParticleTypes.ITEM, player.getItemInHand(hand)),
                            pos.getX() + level.random.nextGaussian() / 12 - 0.1,
                            pos.getY() + 0.45,
                            pos.getZ() + level.random.nextGaussian() / 12 + 0.5,
                            (level.random.nextFloat() - 0.5) / 6,
                            (level.random.nextFloat() - 0.5) / 8,
                            (level.random.nextFloat() - 0.5) / 16);
                }
            }
            if (state.getValue(FACING) == Direction.EAST) {
                for (int i = 0; i < 4 + level.random.nextInt(0, 4); i++) {
                    level.addParticle(new ItemParticleOption(ParticleTypes.ITEM, player.getItemInHand(hand)),
                            pos.getX() + level.random.nextGaussian() / 12 + 1.1,
                            pos.getY() + 0.45,
                            pos.getZ() + level.random.nextGaussian() / 12 + 0.5,
                            (level.random.nextFloat() - 0.5) / 6,
                            (level.random.nextFloat() - 0.5) / 8,
                            (level.random.nextFloat() - 0.5) / 16);
                }
            }
            if (!player.isCreative()) {
                player.getItemInHand(hand).shrink(1);
            }
            return ItemInteractionResult.SUCCESS;
        }
        return super.useItemOn(stack, state, level, pos, player, hand, result);
    }
}
