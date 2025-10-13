package net.yirmiri.fishy_fiesta.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.MagmaBlock;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ThermalVentBlock extends Block implements SimpleWaterloggedBlock {
    public static final MapCodec<ThermalVentBlock> CODEC = simpleCodec(ThermalVentBlock::new);

    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    protected static final VoxelShape SHAPE = Block.box(3, 0, 3, 13, 16, 13);

    public ThermalVentBlock(Properties properties) {
        super(properties);
    }

    public MapCodec<ThermalVentBlock> codec() {
        return CODEC;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext ctx) {
        return SHAPE;
    }

    @Override
    public void stepOn(Level level, BlockPos pos, BlockState state, Entity entity) {
        if (entity instanceof LivingEntity living) {
            if (!living.isSteppingCarefully()) {
                if (state.getValue(WATERLOGGED)) {
                    living.hurt(level.damageSources().hotFloor(), 2.0F);
                }
            }

            if (living.getAirSupply() != living.getMaxAirSupply() || !living.hasEffect(MobEffects.WATER_BREATHING) || !living.canBreatheUnderwater()) {
                living.setAirSupply(living.getAirSupply() + 2);
            }
        }
        super.stepOn(level, pos, state, entity);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (level.getBlockState(pos.above()).isAir() || level.getBlockState(pos.above()).is(Blocks.WATER) || level.getBlockState(pos.above()).is(Blocks.LAVA)) {
            if (state.getValue(WATERLOGGED)) {
                double x = (double) pos.getX() + 0.5;
                double y = (double) pos.getY() + 1.0;
                double z = (double) pos.getZ() + 0.5;

                if (random.nextInt(10) == 0) {
                    level.playLocalSound(x, y, z, SoundEvents.BUBBLE_COLUMN_WHIRLPOOL_AMBIENT, SoundSource.BLOCKS, 0.5F + random.nextFloat(), random.nextFloat() * 0.7F + 0.6F, false);
                }

                for (int i = 0; i < 6; i++) {
                    double tiltStrength = 0.03;
                    double dx = tiltStrength + random.nextGaussian() * 0.005;
                    double dy = 0.05 + random.nextDouble() * 0.02;
                    double dz = tiltStrength + random.nextGaussian() * 0.005;
                    level.addParticle(ParticleTypes.CAMPFIRE_SIGNAL_SMOKE, x, y, z, dx, dy, dz);
                }

                for (int i = 0; i < 6; i++) {
                    double bx = x + (random.nextDouble() - 0.5) * 0.3;
                    double bz = z + (random.nextDouble() - 0.5) * 0.3;
                    double bvx = 0.0;
                    double bvy = 0.1 + random.nextDouble() * 0.1;
                    double bvz = 0.0;
                    level.addParticle(ParticleTypes.BUBBLE, bx, y, bz, bvx, bvy, bvz);
                }
            }
        }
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
}
