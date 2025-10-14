package net.yirmiri.fishy_fiesta.common.block;

import net.azurune.runiclib.common.publicized.PublicHalfTransparentBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.yirmiri.fishy_fiesta.common.block.enums.ConnectionType;

public class EnameledGlassBlock extends PublicHalfTransparentBlock implements SimpleWaterloggedBlock {
    public static final EnumProperty<ConnectionType> CONNECTION = EnumProperty.create("connection", ConnectionType.class);
    private static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

    public EnameledGlassBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(CONNECTION, ConnectionType.SINGLE).setValue(WATERLOGGED, false));
    }

    private BlockState updateConnectionState(BlockState state, LevelAccessor level, BlockPos pos) {
        boolean above = level.getBlockState(pos.above()).getBlock() instanceof EnameledGlassBlock;
        boolean below = level.getBlockState(pos.below()).getBlock() instanceof EnameledGlassBlock;
        ConnectionType connectionType;

        if (above && below) {
            connectionType = ConnectionType.MIDDLE;
        } else if (above) {
            connectionType = ConnectionType.BOTTOM;
        } else if (below) {
            connectionType = ConnectionType.TOP;
        } else {
            connectionType = ConnectionType.SINGLE;
        }
        return this.defaultBlockState().setValue(CONNECTION, connectionType).setValue(WATERLOGGED, state.getValue(WATERLOGGED));
    }

    @Override
    public int getLightBlock(BlockState state, BlockGetter world, BlockPos pos) {
        return world.getMaxLightLevel() / 4;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        BlockState newState = super.getStateForPlacement(ctx);
        newState = newState.setValue(WATERLOGGED, ctx.getLevel().getFluidState(ctx.getClickedPos()).getType() == Fluids.WATER);

        return updateConnectionState(newState, ctx.getLevel(), ctx.getClickedPos());
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        BlockState newState = state;
        newState = updateConnectionState(newState, level, pos);

        if (newState.getValue(WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        return newState;
    }

    @Override
    public FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    public void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(WATERLOGGED, CONNECTION);
    }
}