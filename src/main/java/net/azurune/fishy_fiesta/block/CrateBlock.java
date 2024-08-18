package net.azurune.fishy_fiesta.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;

import java.util.stream.Stream;

public class CrateBlock extends Block {
    public static final BooleanProperty OPEN = Properties.OPEN;
    public CrateBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.getStateManager().getDefaultState().with(OPEN, false));
    }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return state.get(OPEN) ? Stream.of(
                Block.createCuboidShape(2, 0, 2, 14, 2, 14),
                Block.createCuboidShape(14, 0, 2, 16, 14, 14),
                Block.createCuboidShape(0, 0, 0, 16, 14, 2),
                Block.createCuboidShape(0, 0, 14, 16, 14, 16),
                Block.createCuboidShape(0, 0, 2, 2, 14, 14)
        ).reduce((v1, v2) -> VoxelShapes.combineAndSimplify(v1, v2, BooleanBiFunction.OR)).get() : VoxelShapes.fullCube();
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(OPEN);
        super.appendProperties(builder);
    }
}
