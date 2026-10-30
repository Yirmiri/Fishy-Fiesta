package net.yirmiri.fishy_fiesta.common.block.nature;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.component.SuspiciousStewEffects;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;

public class ViolaBellsBlock extends UnderwaterFlowerBlock {
    public static final BooleanProperty GRAVEL = BooleanProperty.create("gravel");

    public ViolaBellsBlock(Holder<MobEffect> effect, float seconds, boolean requiresWater, Properties properties) {
        super(effect, seconds, requiresWater, properties);
        registerDefaultState(stateDefinition.any()
                .setValue(GRAVEL, false)
        );
    }

    public ViolaBellsBlock(SuspiciousStewEffects suspiciousStewEffects, boolean requiresWater, Properties properties) {
        super(suspiciousStewEffects, requiresWater, properties);
        registerDefaultState(stateDefinition.any()
                .setValue(GRAVEL, false)
        );
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(GRAVEL);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        Level level = ctx.getLevel();
        BlockPos pos = ctx.getClickedPos();

        return super.getStateForPlacement(ctx).setValue(GRAVEL, level.getBlockState(pos.below()).is(Blocks.GRAVEL));
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (direction == Direction.DOWN) {
            state = state.setValue(GRAVEL, neighborState.is(Blocks.GRAVEL));
        }
        return super.updateShape(state, direction, neighborState, level, pos, neighborPos);
    }
}
