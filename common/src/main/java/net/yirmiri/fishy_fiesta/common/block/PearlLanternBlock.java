package net.yirmiri.fishy_fiesta.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.yirmiri.fishy_fiesta.common.block.entity.PearlLanternBlockEntity;
import net.yirmiri.fishy_fiesta.core.registry.FFBlockEntities;

import java.util.function.ToIntFunction;

public class PearlLanternBlock extends BaseEntityBlock implements SimpleWaterloggedBlock {
    public static final IntegerProperty LUMINANCE = IntegerProperty.create("luminance", 0, 15);
    public static final ToIntFunction<BlockState> STATE_TO_LUMINANCE = state -> state.getValue(LUMINANCE);
    public static final DirectionProperty FACING = BlockStateProperties.FACING;
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    public static final MapCodec<PearlLanternBlock> CODEC = simpleCodec(PearlLanternBlock::new);

    public PearlLanternBlock(Properties settings) {
        super(settings);
        this.registerDefaultState(this.getStateDefinition().any()
                .setValue(FACING, Direction.UP)
                .setValue(WATERLOGGED, false)
        );
    }

    @Override
    protected MapCodec<? extends PearlLanternBlock> codec() {
        return CODEC;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext ctx) {
        return switch (state.getValue(FACING)) {
            case DOWN -> Shapes.join(Block.box(5, 3, 5, 11, 9, 11), Block.box(7, 9, 7, 9, 16, 9), BooleanOp.OR);
            case UP -> Shapes.join(Block.box(5, 7, 5, 11, 13, 11), Block.box(7, 0, 7, 9, 7, 9), BooleanOp.OR);
            case NORTH -> Shapes.join(Block.box(5, 5, 3, 11, 11, 9), Block.box(7, 7, 9, 9, 9, 16), BooleanOp.OR);
            case SOUTH -> Shapes.join(Block.box(5, 5, 7, 11, 11, 13), Block.box(7, 7, 0, 9, 9, 7), BooleanOp.OR);
            case WEST -> Shapes.join(Block.box(3, 5, 5, 9, 11, 11), Block.box(9, 7, 7, 16, 9, 9), BooleanOp.OR);
            case EAST -> Shapes.join(Block.box(7, 5, 5, 13, 11, 11), Block.box(0, 7, 7, 7, 9, 9), BooleanOp.OR);
        };
    }

    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        boolean bl = ctx.getLevel().getFluidState(ctx.getClickedPos()).getType() == Fluids.WATER;
        return this.defaultBlockState().setValue(FACING, ctx.getClickedFace()).setValue(WATERLOGGED, bl);
    }

    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor world, BlockPos pos, BlockPos neighborPos) {
        if (state.getValue(WATERLOGGED)) {
            world.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(world));
        }
        return super.updateShape(state, direction, neighborState, world, pos, neighborPos);
    }

    protected FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, WATERLOGGED, LUMINANCE);
        super.createBlockStateDefinition(builder);
    }

    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level world, BlockState state, BlockEntityType<T> type) {
        return createTickerHelper(type, FFBlockEntities.PEARL_LANTERN.get(), PearlLanternBlockEntity::tick);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new PearlLanternBlockEntity(pos, state);
    }

    protected boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    protected int getAnalogOutputSignal(BlockState state, Level world, BlockPos pos) {
        return world.getBlockState(pos).getValue(LUMINANCE);
    }

    public static void lightLevelFromMoonPhase(Level world, BlockState state, BlockPos pos) {
        if (world.dimensionType().hasSkyLight()) {
            switch (world.getMoonPhase()) {
                case 0 -> world.setBlockAndUpdate(pos, state.setValue(LUMINANCE, 15)); //full moon
                case 1, 7 -> world.setBlockAndUpdate(pos, state.setValue(LUMINANCE, 13));
                case 2, 6 -> world.setBlockAndUpdate(pos, state.setValue(LUMINANCE, 11));
                case 3, 5 -> world.setBlockAndUpdate(pos, state.setValue(LUMINANCE, 9));
                case 4 -> world.setBlockAndUpdate(pos, state.setValue(LUMINANCE, 7)); //new moon
                default -> world.setBlockAndUpdate(pos, state.setValue(LUMINANCE, 8)); //fallback
            }
        } else {
            world.setBlockAndUpdate(pos, state.setValue(LUMINANCE, 8));
        }
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }
}
