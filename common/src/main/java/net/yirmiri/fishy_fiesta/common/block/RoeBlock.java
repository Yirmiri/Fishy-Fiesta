package net.yirmiri.fishy_fiesta.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.yirmiri.fishy_fiesta.common.advancement.RoeHatchAdvancement;
import net.yirmiri.fishy_fiesta.core.registry.FFAdvancements;

import java.util.function.Supplier;

public class RoeBlock extends Block {
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    public final Supplier<EntityType<?>> entityType;
    public static int hatchTime;
    public static int minSpawned;
    public static int maxSpawned;

    public RoeBlock(Supplier<EntityType<?>> entityType, int minSpawned, int maxSpawned, int hatchTime, BlockBehaviour.Properties properties) {
        super(properties);
        this.entityType = entityType;
        RoeBlock.minSpawned = minSpawned;
        RoeBlock.maxSpawned = maxSpawned;
        RoeBlock.hatchTime = hatchTime;
        registerDefaultState(defaultBlockState()
                .setValue(WATERLOGGED, false));
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Block.box(0.0F, 0.0F, 0.0F, 16.0F, 1.5F, 16.0F);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return super.getStateForPlacement(ctx)
                .setValue(WATERLOGGED, Boolean.valueOf(ctx.getLevel().getFluidState(ctx.getClickedPos()).getType() == Fluids.WATER));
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
        builder.add(WATERLOGGED);
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return canSupportCenter(level, pos.below(), Direction.UP) && state.getValue(WATERLOGGED);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        level.scheduleTick(pos, this, hatchTime);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!this.canSurvive(state, level, pos)) {
            destroyBlock(level, pos);
        } else {
            if (!level.isClientSide()) {
                for (Player player : level.getEntitiesOfClass(Player.class, new AABB(BlockPos.containing(pos.getX(), pos.getY(), pos.getZ())).inflate(8))) {
                    ((RoeHatchAdvancement) FFAdvancements.ROE_HATCH.get()).trigger((ServerPlayer) player);
                }
            }

            destroyBlock(level, pos);
            level.playSound(null, pos, SoundEvents.FROGSPAWN_HATCH, SoundSource.BLOCKS, 1.0F, 1.0F);

            for (int j = 1; j <= random.nextInt(minSpawned, maxSpawned + 1); ++j) {
                Mob fish = (Mob) entityType.get().create(level);
                if (fish != null) {
                    double dx = (double) pos.getX() + getRandomSpawnOffset(random);
                    double dz = (double) pos.getZ() + getRandomSpawnOffset(random);
                    fish.moveTo(dx, (double) pos.getY() - (double) 0.5F, dz, (float) random.nextInt(1, 361), 0.0F);
                    fish.setPersistenceRequired();
                    level.addFreshEntity(fish);
                }
            }
        }
    }

    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (entity.getType().equals(EntityType.FALLING_BLOCK)) {
            destroyBlock(level, pos);
        }
    }

    public void destroyBlock(Level level, BlockPos pos) {
        level.destroyBlock(pos, false);
    }

    public double getRandomSpawnOffset(RandomSource random) {
        return Mth.clamp(random.nextDouble(), 0.2F, 0.8);
    }
}

