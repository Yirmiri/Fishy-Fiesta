package net.yirmiri.fishy_fiesta.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseRailBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;
import net.yirmiri.fishy_fiesta.core.init.FFDamageTypes;

public class DisturbanceRailBlock extends BaseRailBlock {
    public static final MapCodec<DisturbanceRailBlock> CODEC = simpleCodec(DisturbanceRailBlock::new);
    public static final EnumProperty<RailShape> SHAPE = BlockStateProperties.RAIL_SHAPE_STRAIGHT;
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;

    public DisturbanceRailBlock(Properties properties) {
        super(true, properties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(POWERED, false)
                .setValue(SHAPE, RailShape.NORTH_SOUTH)
                .setValue(WATERLOGGED, false)
        );
    }

    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (!entity.isSteppingCarefully() && state.getValue(POWERED) && entity instanceof LivingEntity living && living.onGround() && !living.isInvulnerable()) {
            living.hurt(FFDamageTypes.getDamageSource(level, FFDamageTypes.SHOCK), 2.0F);
        }
        super.stepOn(level, pos, state, entity);
    }

    @Override
    protected void updateState(BlockState state, Level level, BlockPos pos, Block block) {
        boolean isPowered = state.getValue(POWERED);
        boolean hasSignal = level.hasNeighborSignal(pos);
        if (hasSignal != isPowered) {
            level.setBlock(pos, state.setValue(POWERED, hasSignal), 3);
            level.updateNeighborsAt(pos.below(), this);
            if (state.getValue(SHAPE).isAscending()) {
                level.updateNeighborsAt(pos.above(), this);
            }
        }
    }

    @Override
    public MapCodec<DisturbanceRailBlock> codec() {
        return CODEC;
    }

    @Override
    public Property<RailShape> getShapeProperty() {
        return SHAPE;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(SHAPE, POWERED, WATERLOGGED);
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rot) {
        switch (rot) {
            case CLOCKWISE_180:
                switch (state.getValue(SHAPE)) {
                    case ASCENDING_EAST -> {
                        return state.setValue(SHAPE, RailShape.ASCENDING_WEST);
                    }
                    case ASCENDING_WEST -> {
                        return state.setValue(SHAPE, RailShape.ASCENDING_EAST);
                    }
                    case ASCENDING_NORTH -> {
                        return state.setValue(SHAPE, RailShape.ASCENDING_SOUTH);
                    }
                    case ASCENDING_SOUTH -> {
                        return state.setValue(SHAPE, RailShape.ASCENDING_NORTH);
                    }
                    case SOUTH_EAST -> {
                        return state.setValue(SHAPE, RailShape.NORTH_WEST);
                    }
                    case SOUTH_WEST -> {
                        return state.setValue(SHAPE, RailShape.NORTH_EAST);
                    }
                    case NORTH_WEST -> {
                        return state.setValue(SHAPE, RailShape.SOUTH_EAST);
                    }
                    case NORTH_EAST -> {
                        return state.setValue(SHAPE, RailShape.SOUTH_WEST);
                    }
                }
            case COUNTERCLOCKWISE_90:
                switch (state.getValue(SHAPE)) {
                    case NORTH_SOUTH -> {
                        return state.setValue(SHAPE, RailShape.EAST_WEST);
                    }
                    case EAST_WEST -> {
                        return state.setValue(SHAPE, RailShape.NORTH_SOUTH);
                    }
                    case ASCENDING_EAST -> {
                        return state.setValue(SHAPE, RailShape.ASCENDING_NORTH);
                    }
                    case ASCENDING_WEST -> {
                        return state.setValue(SHAPE, RailShape.ASCENDING_SOUTH);
                    }
                    case ASCENDING_NORTH -> {
                        return state.setValue(SHAPE, RailShape.ASCENDING_WEST);
                    }
                    case ASCENDING_SOUTH -> {
                        return state.setValue(SHAPE, RailShape.ASCENDING_EAST);
                    }
                    case SOUTH_EAST -> {
                        return state.setValue(SHAPE, RailShape.NORTH_EAST);
                    }
                    case SOUTH_WEST -> {
                        return state.setValue(SHAPE, RailShape.SOUTH_EAST);
                    }
                    case NORTH_WEST -> {
                        return state.setValue(SHAPE, RailShape.SOUTH_WEST);
                    }
                    case NORTH_EAST -> {
                        return state.setValue(SHAPE, RailShape.NORTH_WEST);
                    }
                }
            case CLOCKWISE_90:
                switch (state.getValue(SHAPE)) {
                    case NORTH_SOUTH -> {
                        return state.setValue(SHAPE, RailShape.EAST_WEST);
                    }
                    case EAST_WEST -> {
                        return state.setValue(SHAPE, RailShape.NORTH_SOUTH);
                    }
                    case ASCENDING_EAST -> {
                        return state.setValue(SHAPE, RailShape.ASCENDING_SOUTH);
                    }
                    case ASCENDING_WEST -> {
                        return state.setValue(SHAPE, RailShape.ASCENDING_NORTH);
                    }
                    case ASCENDING_NORTH -> {
                        return state.setValue(SHAPE, RailShape.ASCENDING_EAST);
                    }
                    case ASCENDING_SOUTH -> {
                        return state.setValue(SHAPE, RailShape.ASCENDING_WEST);
                    }
                    case SOUTH_EAST -> {
                        return state.setValue(SHAPE, RailShape.SOUTH_WEST);
                    }
                    case SOUTH_WEST -> {
                        return state.setValue(SHAPE, RailShape.NORTH_WEST);
                    }
                    case NORTH_WEST -> {
                        return state.setValue(SHAPE, RailShape.NORTH_EAST);
                    }
                    case NORTH_EAST -> {
                        return state.setValue(SHAPE, RailShape.SOUTH_EAST);
                    }
                }
            default:
                return state;
        }
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        RailShape railshape = state.getValue(SHAPE);
        switch (mirror) {
            case LEFT_RIGHT:
                switch (railshape) {
                    case ASCENDING_NORTH -> {
                        return state.setValue(SHAPE, RailShape.ASCENDING_SOUTH);
                    }
                    case ASCENDING_SOUTH -> {
                        return state.setValue(SHAPE, RailShape.ASCENDING_NORTH);
                    }
                    case SOUTH_EAST -> {
                        return state.setValue(SHAPE, RailShape.NORTH_EAST);
                    }
                    case SOUTH_WEST -> {
                        return state.setValue(SHAPE, RailShape.NORTH_WEST);
                    }
                    case NORTH_WEST -> {
                        return state.setValue(SHAPE, RailShape.SOUTH_WEST);
                    }
                    case NORTH_EAST -> {
                        return state.setValue(SHAPE, RailShape.SOUTH_EAST);
                    }
                    default -> {
                        return super.mirror(state, mirror);
                    }
                }
            case FRONT_BACK:
                switch (railshape) {
                    case ASCENDING_EAST:
                        return state.setValue(SHAPE, RailShape.ASCENDING_WEST);
                    case ASCENDING_WEST:
                        return state.setValue(SHAPE, RailShape.ASCENDING_EAST);
                    case ASCENDING_NORTH:
                    case ASCENDING_SOUTH:
                    default:
                        break;
                    case SOUTH_EAST:
                        return state.setValue(SHAPE, RailShape.SOUTH_WEST);
                    case SOUTH_WEST:
                        return state.setValue(SHAPE, RailShape.SOUTH_EAST);
                    case NORTH_WEST:
                        return state.setValue(SHAPE, RailShape.NORTH_EAST);
                    case NORTH_EAST:
                        return state.setValue(SHAPE, RailShape.NORTH_WEST);
                }
            default:
                return super.mirror(state, mirror);
        }
    }
}
