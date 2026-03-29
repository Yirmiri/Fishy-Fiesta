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
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.yirmiri.fishy_fiesta.common.advancement.RoeHatchAdvancement;
import net.yirmiri.fishy_fiesta.common.block.interfaces.SimpleLavaloggedBlock;
import net.yirmiri.fishy_fiesta.common.util.FFProperties;
import net.yirmiri.fishy_fiesta.core.registry.FFAdvancements;

import java.util.function.Supplier;

public class LavaRoeBlock extends Block implements SimpleLavaloggedBlock {
    public static final BooleanProperty LAVALOGGED = FFProperties.LAVALOGGED;
    public final Supplier<EntityType<?>> entityType;
    public static int hatchTime;
    public static int minSpawned;
    public static int maxSpawned;

    public LavaRoeBlock(Supplier<EntityType<?>> entityType, int minSpawned, int maxSpawned, int hatchTime, BlockBehaviour.Properties properties) {
        super(properties);
        this.entityType = entityType;
        LavaRoeBlock.minSpawned = minSpawned;
        LavaRoeBlock.maxSpawned = maxSpawned;
        LavaRoeBlock.hatchTime = hatchTime;
        registerDefaultState(defaultBlockState().setValue(LAVALOGGED, false));
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Block.box(0.0F, 0.0F, 0.0F, 16.0F, 1.5F, 16.0F);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        FluidState fluid = ctx.getLevel().getFluidState(ctx.getClickedPos());
        if (fluid.getType() != Fluids.LAVA) return null;
        return defaultBlockState().setValue(LAVALOGGED, true);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState state1, LevelAccessor accessor, BlockPos pos, BlockPos pos1) {
        if (accessor.getFluidState(pos).getType() == Fluids.LAVA) {
            accessor.scheduleTick(pos, Fluids.LAVA, Fluids.LAVA.getTickDelay(accessor));
        }
        return super.updateShape(state, direction, state1, accessor, pos, pos1);
    }

    @Override
    public FluidState getFluidState(BlockState state) {
        return Fluids.LAVA.getSource(false);
    }

    @Override
    public void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(LAVALOGGED);
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return canSupportCenter(level, pos.below(), Direction.UP)
                && level.getFluidState(pos).getType() == Fluids.LAVA;
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        level.scheduleTick(pos, this, hatchTime);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!this.canSurvive(state, level, pos)) {
            destroyBlock(level, pos);
            return;
        }

        if (!level.isClientSide()) {
            for (Player player : level.getEntitiesOfClass(Player.class, new AABB(pos).inflate(8))) {
                ((RoeHatchAdvancement) FFAdvancements.ROE_HATCH.get()).trigger((ServerPlayer) player);
            }
        }

        destroyBlock(level, pos);
        level.playSound(null, pos, SoundEvents.FROGSPAWN_HATCH, SoundSource.BLOCKS, 1.0F, 1.0F);

        int count = random.nextInt(minSpawned, maxSpawned + 1);
        for (int j = 0; j < count; ++j) {
            Mob fish = (Mob) entityType.get().create(level);
            if (fish != null) {
                double dx = pos.getX() + getRandomSpawnOffset(random);
                double dz = pos.getZ() + getRandomSpawnOffset(random);
                fish.moveTo(dx, pos.getY() - 0.5D, dz, random.nextInt(360), 0.0F);
                fish.setPersistenceRequired();
                level.addFreshEntity(fish);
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
        return Mth.clamp(random.nextDouble(), 0.2D, 0.8D);
    }
}