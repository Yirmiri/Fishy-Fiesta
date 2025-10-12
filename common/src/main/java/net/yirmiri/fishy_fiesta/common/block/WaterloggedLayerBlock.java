package net.yirmiri.fishy_fiesta.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.ParticleUtils;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Fallable;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;

public class WaterloggedLayerBlock extends SnowLayerBlock implements SimpleWaterloggedBlock//, Fallable
{
    private static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

    public WaterloggedLayerBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return state.is(BlockTags.SNOW_LAYER_CAN_SURVIVE_ON) || Block.isFaceFull(state.getCollisionShape(level, pos.below()), Direction.UP)
                || state.is(this) && state.getValue(LAYERS) == 8;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {

    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return super.getStateForPlacement(ctx)
                .setValue(WATERLOGGED, Boolean.valueOf(ctx.getLevel().getFluidState(ctx.getClickedPos()).getType() == Fluids.WATER));
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState state1, LevelAccessor level, BlockPos currentPos, BlockPos facingPos) {
        //level.scheduleTick(currentPos, this, this.getDelayAfterPlace());
        if (state.getValue(WATERLOGGED)) {
            level.scheduleTick(currentPos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        return super.updateShape(state, direction, state1, level, currentPos, facingPos);
    }

    @Override
    public FluidState getFluidState(BlockState state) {
        super.getFluidState(state);
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    public void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(WATERLOGGED, LAYERS);
    }

//    @Override
//    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean isMoving) {
//        level.scheduleTick(pos, this, this.getDelayAfterPlace());
//    }
//
//    @Override
//    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
//        if (isFree(level.getBlockState(pos.below())) && pos.getY() >= level.getMinBuildHeight()) {
//            FallingBlockEntity fallingblockentity = FallingBlockEntity.fall(level, pos, state);
//            this.falling(fallingblockentity);
//        }
//    }
//
//    protected void falling(FallingBlockEntity entity) {
//    }
//
//    protected int getDelayAfterPlace() {
//        return 2;
//    }
//
//    public static boolean isFree(BlockState state) {
//        return state.isAir() || state.is(BlockTags.FIRE) || state.liquid() || state.canBeReplaced();
//    }
//
//    @Override
//    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
//        if (random.nextInt(16) == 0) {
//            BlockPos blockpos = pos.below();
//            if (isFree(level.getBlockState(blockpos))) {
//                ParticleUtils.spawnParticleBelow(level, pos, random, new BlockParticleOption(ParticleTypes.FALLING_DUST, state));
//            }
//        }
//    }
}
