package net.yirmiri.fishy_fiesta.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.yirmiri.fishy_fiesta.common.advancement.FishPlaqueAdvancement;
import net.yirmiri.fishy_fiesta.common.block.entity.FishPlaqueBlockEntity;
import net.yirmiri.fishy_fiesta.common.block.renderer.FishPlaqueRenderer;
import net.yirmiri.fishy_fiesta.core.registry.FFAdvancements;

import java.util.List;

public class FishPlaqueBlock extends HorizontalDirectionalBlock implements SimpleWaterloggedBlock, EntityBlock {
    public static final MapCodec<FishPlaqueBlock> CODEC = simpleCodec(FishPlaqueBlock::new);
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    private static final VoxelShape SHAPE_NORTH = Block.box(0, 3, 14, 16, 13, 16);
    private static final VoxelShape SHAPE_WEST = Block.box(14, 3, 0, 16, 13, 16);
    private static final VoxelShape SHAPE_EAST = Block.box(0, 3, 0, 2, 13, 16);
    private static final VoxelShape SHAPE_SOUTH = Block.box(0, 3, 0, 16, 13, 2);
    private static final List<Item> ITEM_LIST = List.of(
            Items.COD,
            Items.SALMON,
            //Items.TROPICAL_FISH,
            Items.PUFFERFISH
    );

    public FishPlaqueBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(WATERLOGGED, false)
                .setValue(FACING, Direction.NORTH)
        );
    }

    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }

    @Override
    public VoxelShape getShape(BlockState state, net.minecraft.world.level.BlockGetter world, BlockPos pos, CollisionContext ctx) {
        return switch (state.getValue(FACING)) {
            case NORTH -> SHAPE_NORTH;
            case EAST -> SHAPE_EAST;
            case WEST -> SHAPE_WEST;
            default -> SHAPE_SOUTH;
        };
    }


    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (level.getBlockEntity(pos) instanceof FishPlaqueBlockEntity blockEntity) {
            boolean change = false;
            if (!blockEntity.isEmpty()) {
                ItemStack stackResend = blockEntity.getTheItem();
                blockEntity.setTheItem(ItemStack.EMPTY);
                if (!player.isCreative()) {
                    popResource(level, pos, stackResend);
                }
                change = true;
                level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.ITEM_FRAME_REMOVE_ITEM, SoundSource.BLOCKS, 1.0F, 1.0F);
            } else if (!stack.isEmpty() && ITEM_LIST.contains(stack.getItem())) {
                blockEntity.setTheItem(stack.copyWithCount(1));
                if (!player.isCreative()) stack.shrink(1);
                if (player instanceof ServerPlayer server) ((FishPlaqueAdvancement) FFAdvancements.FISH_PLAQUE.get()).trigger(server);
                change = true;
                level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.SALMON_FLOP, SoundSource.BLOCKS, 1.0F, 1.0F);
            }

            if (change) {
                blockEntity.setChanged();
                level.sendBlockUpdated(pos, state, state, Block.UPDATE_ALL_IMMEDIATE);
                return ItemInteractionResult.sidedSuccess(level.isClientSide);
            }
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return super.getStateForPlacement(ctx)
                .setValue(WATERLOGGED, ctx.getLevel().getFluidState(ctx.getClickedPos()).getType() == Fluids.WATER)
                .setValue(FACING, ctx.getHorizontalDirection().getOpposite());
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);
        if (!level.isClientSide && level.getBlockEntity(pos) instanceof FishPlaqueBlockEntity plaque) {
            plaque.randomizeColor(level.random);
            plaque.setChanged();
        }
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState state1, LevelAccessor accessor, BlockPos pos, BlockPos pos1) {
        if (state.getValue(WATERLOGGED)) {
            accessor.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(accessor));
        }
        return super.updateShape(state, direction, state1, accessor, pos, pos1);
    }

    @Override
    public FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    public void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(WATERLOGGED, FACING);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new FishPlaqueBlockEntity(blockPos, blockState);
    }
}
