//package net.yirmiri.fishy_fiesta.common.block.nature;
//
//import com.mojang.serialization.MapCodec;
//import net.minecraft.core.BlockPos;
//import net.minecraft.core.Direction;
//import net.minecraft.world.item.context.BlockPlaceContext;
//import net.minecraft.world.level.BlockGetter;
//import net.minecraft.world.level.LevelAccessor;
//import net.minecraft.world.level.LevelReader;
//import net.minecraft.world.level.block.Block;
//import net.minecraft.world.level.block.BushBlock;
//import net.minecraft.world.level.block.SimpleWaterloggedBlock;
//import net.minecraft.world.level.block.state.BlockState;
//import net.minecraft.world.level.block.state.StateDefinition;
//import net.minecraft.world.level.block.state.properties.BlockStateProperties;
//import net.minecraft.world.level.block.state.properties.BooleanProperty;
//import net.minecraft.world.level.block.state.properties.DirectionProperty;
//import net.minecraft.world.level.material.FluidState;
//import net.minecraft.world.level.material.Fluids;
//import net.minecraft.world.phys.shapes.CollisionContext;
//import net.minecraft.world.phys.shapes.VoxelShape;
//import net.yirmiri.fishy_fiesta.core.init.FFTags;
//
//public class GhostweedsBlock extends BushBlock implements SimpleWaterloggedBlock {
//    public static final DirectionProperty FACING = BlockStateProperties.FACING;
//    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
//    public static final MapCodec<GhostweedsBlock> CODEC = simpleCodec(GhostweedsBlock::new);
//
//    public GhostweedsBlock(Properties properties) {
//        super(properties);
//        registerDefaultState(getStateDefinition().any()
//                .setValue(FACING, Direction.UP)
//                .setValue(WATERLOGGED, false)
//        );
//    }
//
//    public MapCodec<GhostweedsBlock> codec() {
//        return CODEC;
//    }
//
//    @Override
//    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
//        Direction direction = ctx.getClickedFace();
//        BlockPos supportPos = ctx.getClickedPos().relative(direction.getOpposite());
//        FluidState fluidState = ctx.getLevel().getFluidState(ctx.getClickedPos());
//
//        if (direction == Direction.UP || direction == Direction.DOWN) {
//            return super.getStateForPlacement(ctx).setValue(FACING, direction).setValue(WATERLOGGED, fluidState.getType() == Fluids.WATER);
//        }
//        if (ctx.getLevel().getBlockState(supportPos).isFaceSturdy(ctx.getLevel(), supportPos, direction)) {
//            return super.getStateForPlacement(ctx).setValue(FACING, direction).setValue(WATERLOGGED, fluidState.getType() == Fluids.WATER);
//        }
//        return super.getStateForPlacement(ctx).setValue(FACING, ctx.getNearestLookingDirection().getOpposite()).setValue(WATERLOGGED, fluidState.getType() == Fluids.WATER);
//    }
//
//    @Override
//    protected BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor level, BlockPos currentPos, BlockPos facingPos) {
//        if (state.getValue(WATERLOGGED)) {
//            level.scheduleTick(currentPos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
//        }
//        if (facing == state.getValue(FACING).getOpposite() && !state.canSurvive(level, currentPos)) {
//            return net.minecraft.world.level.block.Blocks.AIR.defaultBlockState();
//        }
//        return super.updateShape(state, facing, facingState, level, currentPos, facingPos);
//    }
//
//    @Override
//    protected FluidState getFluidState(BlockState state) {
//        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
//    }
//
//    @Override
//    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
//        Direction direction = state.getValue(FACING);
//        BlockPos supportPos = pos.relative(direction.getOpposite());
//        BlockState supportState = level.getBlockState(supportPos);
//
//        if (direction == Direction.UP) {
//            return supportState.is(FFTags.BlockT.UNDERWATER_SOIL) || super.mayPlaceOn(supportState, level, supportPos);
//        }
//        return supportState.isFaceSturdy(level, supportPos, direction);
//    }
//
//    @Override
//    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
//        builder.add(FACING, WATERLOGGED);
//        super.createBlockStateDefinition(builder);
//    }
//
//    @Override
//    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
//        return Block.box(2.0F, 0.0F, 2.0F, 14.0F, 13.0F, 14.0F);
//    }
//
//    @Override
//    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
//        return state.is(FFTags.BlockT.UNDERWATER_SOIL) || super.mayPlaceOn(state, level, pos);
//    }
//}