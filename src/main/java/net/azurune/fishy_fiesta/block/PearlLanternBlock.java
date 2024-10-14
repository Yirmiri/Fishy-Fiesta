package net.azurune.fishy_fiesta.block;

import com.mojang.serialization.MapCodec;
import net.azurune.fishy_fiesta.block.entity.PearlLanternBlockEntity;
import net.azurune.fishy_fiesta.registry.FFBlockEntities;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import org.jetbrains.annotations.Nullable;

import java.util.function.ToIntFunction;

public class PearlLanternBlock extends BlockWithEntity implements Waterloggable {
    public static final MapCodec<PearlLanternBlock> CODEC = createCodec(PearlLanternBlock::new);
    public static final IntProperty LUMINANCE = IntProperty.of("luminance", 0, 15);
    public static final ToIntFunction<BlockState> STATE_TO_LUMINANCE = state -> state.get(LUMINANCE);
    public static final DirectionProperty FACING = Properties.FACING;
    public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;

    public PearlLanternBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.getStateManager().getDefaultState().with(FACING, Direction.UP).with(WATERLOGGED, false));
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return CODEC;
    }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return switch (state.get(FACING)) {
            case DOWN -> VoxelShapes.combineAndSimplify(Block.createCuboidShape(5, 3, 5, 11, 9, 11), Block.createCuboidShape(7, 9, 7, 9, 16, 9), BooleanBiFunction.OR);
            case UP -> VoxelShapes.combineAndSimplify(Block.createCuboidShape(5, 7, 5, 11, 13, 11), Block.createCuboidShape(7, 0, 7, 9, 7, 9), BooleanBiFunction.OR);
            case NORTH -> VoxelShapes.combineAndSimplify(Block.createCuboidShape(5, 5, 3, 11, 11, 9), Block.createCuboidShape(7, 7, 9, 9, 9, 16), BooleanBiFunction.OR);
            case SOUTH -> VoxelShapes.combineAndSimplify(Block.createCuboidShape(5, 5, 7, 11, 11, 13), Block.createCuboidShape(7, 7, 0, 9, 9, 7), BooleanBiFunction.OR);
            case WEST -> VoxelShapes.combineAndSimplify(Block.createCuboidShape(3, 5, 5, 9, 11, 11), Block.createCuboidShape(9, 7, 7, 16, 9, 9), BooleanBiFunction.OR);
            case EAST -> VoxelShapes.combineAndSimplify(Block.createCuboidShape(7, 5, 5, 13, 11, 11), Block.createCuboidShape(0, 7, 7, 7, 9, 9), BooleanBiFunction.OR);
        };
    }

    public BlockState getPlacementState(ItemPlacementContext ctx) {
        boolean bl = ctx.getWorld().getFluidState(ctx.getBlockPos()).getFluid() == Fluids.WATER;
        return this.getDefaultState().with(FACING, ctx.getSide()).with(WATERLOGGED, bl);
    }

    protected BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        if (state.get(WATERLOGGED)) {
            world.scheduleFluidTick(pos, Fluids.WATER, Fluids.WATER.getTickRate(world));
        }
        return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
    }

    protected FluidState getFluidState(BlockState state) {
        return state.get(WATERLOGGED) ? Fluids.WATER.getStill(false) : super.getFluidState(state);
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING, WATERLOGGED, LUMINANCE);
        super.appendProperties(builder);
    }

    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
        return validateTicker(type, FFBlockEntities.PEARL_LANTERN, PearlLanternBlockEntity::tick);
    }

    @Nullable @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new PearlLanternBlockEntity(pos, state);
    }

    protected boolean hasComparatorOutput(BlockState state) {
        return true;
    }

    protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
        return world.getBlockState(pos).get(LUMINANCE);
    }

    public static void lightLevelFromMoonPhase(World world, BlockState state, BlockPos pos) {
        if (world.getDimension().hasSkyLight()) {
            switch (world.getMoonPhase()) {
                case 0 -> world.setBlockState(pos, state.with(LUMINANCE, 15)); //full moon
                case 1, 7 -> world.setBlockState(pos, state.with(LUMINANCE, 13));
                case 2, 6 -> world.setBlockState(pos, state.with(LUMINANCE, 11));
                case 3, 5 -> world.setBlockState(pos, state.with(LUMINANCE, 9));
                case 4 -> world.setBlockState(pos, state.with(LUMINANCE, 7)); //new moon
                default -> world.setBlockState(pos, state.with(LUMINANCE, 8)); //fallback
            }
        } else {
            world.setBlockState(pos, state.with(LUMINANCE, 8));
        }
    }

    @Override
    public BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }
}
