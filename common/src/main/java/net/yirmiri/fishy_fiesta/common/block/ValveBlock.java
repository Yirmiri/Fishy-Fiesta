package net.yirmiri.fishy_fiesta.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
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
import net.yirmiri.fishy_fiesta.core.registry.FFSounds;

public class ValveBlock extends Block {
    public static final MapCodec<ValveBlock> CODEC = simpleCodec(ValveBlock::new);
    public static final DirectionProperty FACING = BlockStateProperties.FACING;
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    public static final IntegerProperty POWER = BlockStateProperties.POWER;
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;

    public ValveBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState()
                .setValue(WATERLOGGED, false)
                .setValue(FACING, Direction.NORTH)
                .setValue(POWER, 0)
                .setValue(POWERED, false)
        );
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext ctx) {
        return switch (state.getValue(FACING)) {
            case NORTH -> Shapes.join(Block.box(0, 0, 8, 16, 16, 10),
                    Block.box(6, 6, 10, 10, 10, 16), BooleanOp.OR);

            case UP -> Shapes.join(Block.box(0, 6, 0, 16, 8, 16),
                    Block.box(6, 0, 6, 10, 6, 10), BooleanOp.OR);

            case DOWN -> Shapes.join(Block.box(0, 8, 0, 16, 10, 16),
                    Block.box(6, 10, 6, 10, 16, 10), BooleanOp.OR);

            case SOUTH -> Shapes.join(Block.box(0, 0, 6, 16, 16, 8),
                    Block.box(6, 6, 4, 10, 10, 10), BooleanOp.OR);

            case WEST -> Shapes.join(Block.box(8, 0, 0, 10, 16, 16),
                    Block.box(8, 6, 8, 14, 10, 12), BooleanOp.OR);

            case EAST -> Shapes.join(Block.box(6, 0, 0, 8, 16, 16),
                    Block.box(2, 6, 8, 8, 10, 12), BooleanOp.OR);
        };
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return this.defaultBlockState().setValue(FACING, ctx.getClickedFace()).setValue(WATERLOGGED, ctx.getLevel().getFluidState(ctx.getClickedPos()).getType() == Fluids.WATER);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (state.getValue(WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        return super.updateShape(state, direction, neighborState, level, pos, neighborPos);
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide) {
            level.scheduleTick(pos, this, 1);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void attack(BlockState state, Level level, BlockPos pos, Player player) {
        if (!level.isClientSide) {
            level.scheduleTick(pos, this, 1);
        }
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int power = state.getValue(POWER);
        boolean playerHolding = false;

        for (Player player : level.players()) {
            if (player.isUsingItem()) continue;

            if (player.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) < 25) {
                if (player.swinging && player.getMainHandItem().isEmpty()) {
                    playerHolding = true;
                    break;
                }
            }
        }

        if (playerHolding) {
            if (power < 15) {
                power++;
                level.setBlock(pos, state, 3);
                this.updateNeighbours(state, level, pos);
                level.playSound(null, pos, FFSounds.VALVE_TURN.value(), SoundSource.BLOCKS,
                        0.7F + random.nextFloat(), random.nextFloat() * 0.7F + 0.6F);
            }
        } else {
            if (power > 0) {
                power--;
                level.setBlock(pos, state, 3);
                this.updateNeighbours(state, level, pos);
                level.playSound(null, pos, FFSounds.VALVE_TURN.value(), SoundSource.BLOCKS,
                        0.7F + random.nextFloat(), random.nextFloat() * 0.1F + 0.2F);
            }
        }

        level.setBlock(pos, state.setValue(POWER, power).setValue(POWERED, power > 0), 3);
        level.updateNeighborsAt(pos.relative(state.getValue(FACING)).relative(state.getValue(FACING)), this);

        if (power > 0 || playerHolding) {
            level.scheduleTick(pos, this, 20);
        }
    }

    private void updateNeighbours(BlockState state, Level level, BlockPos pos) {
        level.updateNeighborsAt(pos, this);
        level.updateNeighborsAt(pos.relative(getConnectedDirection(state).getOpposite()), this);
    }

    protected static Direction getConnectedDirection(BlockState state) {
        return state.getValue(FACING);
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        if (!isMoving && !state.is(newState.getBlock())) {
            if (state.getValue(POWERED)) {
                this.updateNeighbours(state, level, pos);
            }
            super.onRemove(state, level, pos, newState, isMoving);
        }
    }

    @Override
    public int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return state.getValue(POWER);
    }

    @Override
    protected int getDirectSignal(BlockState state, BlockGetter blockAccess, BlockPos pos, Direction side) {
        return state.getValue(POWER);
    }

    @Override
    public boolean isSignalSource(BlockState state) {
        return true;
    }

    @Override
    protected boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    @Override
    protected int getAnalogOutputSignal(BlockState state, Level world, BlockPos pos) {
        return state.getValue(POWER);
    }

    @Override
    public void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, POWERED, WATERLOGGED, POWER);
    }
}