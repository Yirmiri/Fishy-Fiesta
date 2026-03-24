package net.yirmiri.fishy_fiesta.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.block.entity.ValveBlockEntity;
import net.yirmiri.fishy_fiesta.core.registry.FFBlockEntities;
import net.yirmiri.fishy_fiesta.core.registry.FFSounds;

public class ValveBlock extends BaseEntityBlock {
    private static final VoxelShape[] SHAPES = new VoxelShape[]{
            Shapes.join(Block.box(0, 0, 8, 16, 16, 10), Block.box(6, 6, 10, 10, 10, 16), BooleanOp.OR),
            Shapes.join(Block.box(0, 6, 0, 16, 8, 16),Block.box(6, 0, 6, 10, 6, 10), BooleanOp.OR),
            Shapes.join(Block.box(0, 8, 0, 16, 10, 16),Block.box(6, 10, 6, 10, 16, 10), BooleanOp.OR),
            Shapes.join(Block.box(0, 0, 6, 16, 16, 8),Block.box(6, 6, 0, 10, 10, 6), BooleanOp.OR),
            Shapes.join(Block.box(8, 0, 0, 10, 16, 16),Block.box(8, 6, 6, 16, 10, 10), BooleanOp.OR),
            Shapes.join(Block.box(6, 0, 0, 8, 16, 16),Block.box(0, 6, 6, 8, 10, 10), BooleanOp.OR)
    };

    public static final MapCodec<ValveBlock> CODEC = simpleCodec(ValveBlock::new);
    public static final DirectionProperty FACING = BlockStateProperties.FACING;
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

    public ValveBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState()
                .setValue(WATERLOGGED, false)
                .setValue(FACING, Direction.NORTH)
        );
    }

    @Override protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }
    @Override public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) { return new ValveBlockEntity(blockPos, blockState); }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level world, BlockState state, BlockEntityType<T> type) {
        return createTickerHelper(type, FFBlockEntities.VALVE.get(), world.isClientSide ? ValveBlockEntity::clientTick : ValveBlockEntity::serverTick);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext ctx) {
        return switch (state.getValue(FACING)) {
            case NORTH -> SHAPES[0];
            case UP -> SHAPES[1];
            case DOWN -> SHAPES[2];
            case SOUTH -> SHAPES[3];
            case WEST -> SHAPES[4];
            case EAST -> SHAPES[5];
        };
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return this.defaultBlockState().setValue(FACING, ctx.getClickedFace()).setValue(WATERLOGGED, ctx.getLevel().getFluidState(ctx.getClickedPos()).getType() == Fluids.WATER);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (state.getValue(WATERLOGGED)) level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        return super.updateShape(state, direction, neighborState, level, pos, neighborPos);
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (level.getBlockEntity(pos) instanceof ValveBlockEntity valve) {
            valve.setTwisted();
            if (!level.isClientSide) this.updateNeighbours(state, level, pos);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        if (!isMoving && !state.is(newState.getBlock())) this.updateNeighbours(state, level, pos);
        super.onRemove(state, level, pos, newState, isMoving);
    }

    @Override public boolean isSignalSource(BlockState state) {return true;}
    @Override protected boolean hasAnalogOutputSignal(BlockState state) {return true;}
    @Override public int getSignal(BlockState state, BlockGetter blockAccess, BlockPos pos, Direction direction) { return this.getBlockEntitySignal(blockAccess, pos); }
    @Override protected int getDirectSignal(BlockState state, BlockGetter blockAccess, BlockPos pos, Direction side) {
        return side == getConnectedDirection(state) ? this.getBlockEntitySignal(blockAccess, pos) : 0;
    }
    @Override protected int getAnalogOutputSignal(BlockState state, Level world, BlockPos pos) { return this.getBlockEntityAnalog(world, pos); }

    @Override public void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) { builder.add(FACING, WATERLOGGED); }

    public void updateNeighbours(BlockState state, Level level, BlockPos pos) {
        level.updateNeighborsAt(pos, this);
        level.updateNeighborsAt(pos.relative(getConnectedDirection(state).getOpposite()), this);
    }

    protected static Direction getConnectedDirection(BlockState state) { return state.getValue(FACING); }

    protected int getBlockEntitySignal(BlockGetter blockAccess, BlockPos pos) { return (blockAccess.getBlockEntity(pos) instanceof ValveBlockEntity valve) ? valve.getSignal() : 0; }
    protected int getBlockEntityAnalog(BlockGetter blockAccess, BlockPos pos) { return (blockAccess.getBlockEntity(pos) instanceof ValveBlockEntity valve) ? valve.getAnalog() : 0; }
}