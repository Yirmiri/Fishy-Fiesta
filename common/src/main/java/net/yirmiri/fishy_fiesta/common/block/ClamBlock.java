package net.yirmiri.fishy_fiesta.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.yirmiri.fishy_fiesta.common.advancement.InteractClamAdvancement;
import net.yirmiri.fishy_fiesta.common.advancement.OpenRustyCrateAdvancement;
import net.yirmiri.fishy_fiesta.common.block.enums.PearlState;
import net.yirmiri.fishy_fiesta.core.init.FFDamageTypes;
import net.yirmiri.fishy_fiesta.core.registry.FFAdvancements;

public class ClamBlock extends HorizontalDirectionalBlock implements SimpleWaterloggedBlock {
    public static final BooleanProperty OPEN = BooleanProperty.create("open");
    public static final EnumProperty<PearlState> PEARL_STATE = EnumProperty.create("pearl_state", PearlState.class);
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    protected static final VoxelShape SHAPE = Block.box(0, 0, 0, 16, 8, 16);

    public ClamBlock(Properties properties) {
        super(properties);
        registerDefaultState(this.defaultBlockState()
                .setValue(OPEN, false)
                .setValue(PEARL_STATE, PearlState.NONE)
                .setValue(WATERLOGGED, false)
        );
    }

    public static final MapCodec<ClamBlock> CODEC = simpleCodec(ClamBlock::new);

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext ctx) {
        return SHAPE;
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        PearlState pearlState = state.getValue(PEARL_STATE);

        if (state.getValue(OPEN) && pearlState != PearlState.NONE) {
            BlockState newState = state.setValue(PEARL_STATE, PearlState.NONE).setValue(OPEN, false);

            if (!player.isCrouching() && !player.onGround() && !player.isCreative()) {
                player.hurt(FFDamageTypes.getDamageSource(level, FFDamageTypes.CLAM_BITE), 6.0F);
                player.playSound(SoundEvents.THORNS_HIT);

                level.setBlock(pos, newState, 2);
                level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(newState));
            } else {
                level.setBlock(pos, newState, 2);
                level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(newState));

                popResource(level, pos, new ItemStack(pearlState.getStack().get().getItem()));

                if (player instanceof ServerPlayer serverPlayer) {
                    ((InteractClamAdvancement) FFAdvancements.INTERACT_CLAM.get()).trigger(serverPlayer);
                }

                player.playSound(SoundEvents.ITEM_PICKUP);
            }

            return InteractionResult.SUCCESS;
        }

        return super.useWithoutItem(state, level, pos, player, hitResult);
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource source) {
        int moonPhase = level.getMoonPhase();

        if (state.getValue(WATERLOGGED) && state.getValue(OPEN) && state.getValue(PEARL_STATE) == PearlState.NONE && source.nextFloat() < 0.47F) {
            float roll = source.nextFloat();
            PearlState newPearl;

            if (roll < 0.75F) {
                newPearl = PearlState.SILVER;
            } else if (roll < 0.95F) {
                newPearl = PearlState.MURKY;
            } else {
                newPearl = PearlState.ROSE;
            }

            BlockState newState = state.setValue(PEARL_STATE, newPearl);
            level.setBlock(pos, newState, 2);
            level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(newState));
            level.playSound(null, pos, SoundEvents.END_PORTAL_FRAME_FILL, SoundSource.BLOCKS, 0.7F, 1.5F);

            state = newState;
        }

        if (state.getValue(PEARL_STATE) == PearlState.NONE) {
            if ((moonPhase == 4 || level.isDay()) && state.getValue(WATERLOGGED) && state.getValue(OPEN)) {
                BlockState newState = state.setValue(OPEN, false);
                level.setBlock(pos, newState, 2);
                level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(newState));
                level.playSound(null, pos, SoundEvents.DRIPSTONE_BLOCK_BREAK, SoundSource.BLOCKS, 0.7F, -0.5F);
            } else if (level.isNight() && state.getValue(WATERLOGGED)) {
                float moonChance = 1.25F - (moonPhase / 4.0F);

                if (moonPhase != 4 && source.nextFloat() < moonChance) {
                    BlockState newState = state.setValue(OPEN, !state.getValue(OPEN));
                    level.setBlock(pos, newState, 2);
                    level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(newState));
                    level.playSound(null, pos, SoundEvents.DRIPSTONE_BLOCK_BREAK, SoundSource.BLOCKS, 0.7F, -0.5F);
                }
            }
        }
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (state.getValue(OPEN) && state.getValue(WATERLOGGED)) {
            double x = pos.getX() + 0.5;
            double y = pos.getY() + 0.16;
            double z = pos.getZ() + 0.61;

            for (int i = 0; i < 2 + random.nextInt(2); i++) {
                double xOffset = (random.nextDouble() - 0.5) * 0.3;
                double zOffset = (random.nextDouble() - 0.5) * 0.3;
                double yOffset = random.nextDouble() * 0.2;

                level.addParticle(ParticleTypes.BUBBLE, x + xOffset, y + 0.3 + yOffset, z + zOffset,
                        0.0D, 0.05D + random.nextDouble() * 0.05D, 0.0D);
            }
        }
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return super.getStateForPlacement(ctx)
                .setValue(WATERLOGGED, ctx.getLevel().getFluidState(ctx.getClickedPos()).getType() == Fluids.WATER)
                .setValue(FACING, ctx.getHorizontalDirection().getOpposite());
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
        builder.add(OPEN, PEARL_STATE, WATERLOGGED, FACING);
    }
}