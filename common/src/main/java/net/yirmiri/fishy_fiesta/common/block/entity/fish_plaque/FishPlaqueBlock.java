package net.yirmiri.fishy_fiesta.common.block.entity.fish_plaque;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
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
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;
import net.yirmiri.fishy_fiesta.core.registry.FFAdvancements;
import net.yirmiri.fishy_fiesta.core.registry.FFBlockEntities;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;

public class FishPlaqueBlock extends HorizontalDirectionalBlock implements SimpleWaterloggedBlock, EntityBlock
{
    public static final MapCodec<FishPlaqueBlock> CODEC = simpleCodec(FishPlaqueBlock::new);
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    private static final VoxelShape SHAPE_NORTH = Block.box(0, 3, 14, 16, 13, 16);
    private static final VoxelShape SHAPE_WEST = Block.box(14, 3, 0, 16, 13, 16);
    private static final VoxelShape SHAPE_EAST = Block.box(0, 3, 0, 2, 13, 16);
    private static final VoxelShape SHAPE_SOUTH = Block.box(0, 3, 0, 16, 13, 2);
    private static volatile Map<Item, String> ITEM_MAP;

    public FishPlaqueBlock(Properties properties)
    {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(WATERLOGGED, false)
                .setValue(FACING, Direction.NORTH)
        );
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec()
    {
        return CODEC;
    }

    @Override
    public VoxelShape getShape(BlockState state, net.minecraft.world.level.BlockGetter world, BlockPos pos, CollisionContext ctx)
    {
        return switch (state.getValue(FACING))
        {
            case NORTH -> SHAPE_NORTH;
            case EAST -> SHAPE_EAST;
            case WEST -> SHAPE_WEST;
            default -> SHAPE_SOUTH;
        };
    }


    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult)
    {
        if (level.getBlockEntity(pos) instanceof FishPlaqueBlockEntity blockEntity)
        {
            boolean change = false;
            if (!blockEntity.isEmpty())
            {
                ItemStack stackResend = blockEntity.getTheItem();
                blockEntity.setTheItem(ItemStack.EMPTY);
                if (!player.isCreative())
                {
                    popResource(level, pos, stackResend);
                }
                change = true;
                level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.ITEM_FRAME_REMOVE_ITEM, SoundSource.BLOCKS, 1.0F, 1.0F);
            } else if (!stack.isEmpty() && getOrInitMap().containsKey(stack.getItem()))
            {
                blockEntity.setTheItem(stack.copyWithCount(1));
                if (!player.isCreative()) stack.shrink(1);
                if (player instanceof ServerPlayer server)
                    ((FishPlaqueAdvancement) FFAdvancements.FISH_PLAQUE.get()).trigger(server);
                change = true;
                level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.SALMON_FLOP, SoundSource.BLOCKS, 1.0F, 1.0F);
            }

            if (change)
            {
                blockEntity.setChanged();
                level.sendBlockUpdated(pos, state, state, Block.UPDATE_ALL_IMMEDIATE);
                return ItemInteractionResult.sidedSuccess(level.isClientSide);
            }
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level world, BlockState state, BlockEntityType<T> type) {
        return (type == FFBlockEntities.FISH_PLAQUE.get()) ? ((world.isClientSide) ? FishPlaqueBlockEntity::clientTick : null) : null;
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
        if (!level.isClientSide && level.getBlockEntity(pos) instanceof FishPlaqueBlockEntity plaque)
        {
            plaque.randomizeColor(level.random);
            plaque.setChanged();
        }
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState state1, LevelAccessor accessor, BlockPos pos, BlockPos pos1) {
        if (state.getValue(WATERLOGGED))
        {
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

    @Override @NotNull
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        if (level.getBlockEntity(pos) instanceof FishPlaqueBlockEntity plaque) {
            if (Screen.hasControlDown() || plaque.getTheItem().isEmpty()) return new ItemStack(this);
            else return plaque.getTheItem();
        }
        return ItemStack.EMPTY;
    }

    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        Containers.dropContentsOnDestroy(state, newState, level, pos);
        super.onRemove(state, level, pos, newState, isMoving);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new FishPlaqueBlockEntity(blockPos, blockState);
    }

    public static Map<Item, String> getOrInitMap()
    {
        if (ITEM_MAP == null) {
            Map<Item, String> modifiable = new HashMap<>(Map.ofEntries(
                    Map.entry(Items.COD, FishPlaqueRenderable.basicNames[0]),
                    Map.entry(Items.SALMON, FishPlaqueRenderable.basicNames[1]),
                    /*Map.entry(Items.TROPICAL_FISH, FishPlaqueRenderable.basicNames[2]), */// no,
                    Map.entry(Items.PUFFERFISH, FishPlaqueRenderable.basicNames[3]),

                    Map.entry(FFItems.BASS.get(), FishPlaqueRenderable.basicNames[4]),
                    Map.entry(FFItems.MAGMAFIN.get(), FishPlaqueRenderable.basicNames[5]),
                    Map.entry(FFItems.MACKEREL.get(), FishPlaqueRenderable.basicNames[6]),
                    Map.entry(FFItems.SACABAMBASPIS.get(), FishPlaqueRenderable.basicNames[7]),
                    Map.entry(FFItems.GOLDFISH.get(), FishPlaqueRenderable.basicNames[8]),
                    Map.entry(FFItems.TETRA.get(), FishPlaqueRenderable.basicNames[9]),
                    Map.entry(FFItems.RED_SNAPPER.get(), FishPlaqueRenderable.basicNames[10]),
                    Map.entry(FFItems.SILVER_FISH.get(), FishPlaqueRenderable.basicNames[11]),
                    Map.entry(FFItems.CARBONFIN.get(), FishPlaqueRenderable.basicNames[12]),
                    Map.entry(FFItems.AMEFISH.get(), FishPlaqueRenderable.basicNames[13]),
                    Map.entry(FFItems.CARP.get(), FishPlaqueRenderable.basicNames[14]),
                    Map.entry(FFItems.SANDFISH.get(), FishPlaqueRenderable.basicNames[15]),
                    Map.entry(FFItems.TILAPIA.get(), FishPlaqueRenderable.basicNames[16]),
                    Map.entry(FFItems.FUR_BEARING_TROUT.get(), FishPlaqueRenderable.basicNames[17]),
                    Map.entry(FFItems.SLIMEFISH.get(), FishPlaqueRenderable.basicNames[18]),
                    Map.entry(FFItems.CUMULONIMBASS.get(), FishPlaqueRenderable.basicNames[19]),
                    Map.entry(FFItems.STRATUSPAWN.get(), FishPlaqueRenderable.basicNames[20]),
                    Map.entry(FFItems.HERRING.get(), FishPlaqueRenderable.basicNames[21]),
                    Map.entry(FFItems.RED_HERRING.get(), FishPlaqueRenderable.basicNames[22]),
                    Map.entry(FFItems.RAINBOW_TROUT.get(), FishPlaqueRenderable.basicNames[23]),
                    Map.entry(FFItems.PARROTFISH.get(), FishPlaqueRenderable.basicNames[24]),
                    Map.entry(FFItems.BLUEGILL.get(), FishPlaqueRenderable.basicNames[25]),
                    Map.entry(FFItems.CROWNFISH.get(), FishPlaqueRenderable.basicNames[26]),
                    Map.entry(FFItems.RAZORBACK.get(), FishPlaqueRenderable.basicNames[27])
            ));
            integrationEntryPoint(modifiable);
            ITEM_MAP = Map.copyOf(modifiable);
        }
        return ITEM_MAP;
    }

    /**
     * Modders using mixin - this is where you can implement your own fish for the plaque; MAKE SURE IT USES A UNIQUE IDENTIFIER, AND DO NOT USE ANY NAMES IN {@link FishPlaqueRenderable#basicNames}!
     * <p>
     * For future reference - since this is an extremely volatile method of doing rendering, we will not be making this data-driven. Hope you understand; this probably causes memory leaks we're not even aware of.
     */
    private static void integrationEntryPoint(Map<Item, String> map) {

    }
}
