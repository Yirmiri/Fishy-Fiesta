package net.azurune.fishy_fiesta.block;

import net.azurune.fishy_fiesta.registry.FFBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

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
                Block.createCuboidShape(14, 0, 2, 16, 16, 14),
                Block.createCuboidShape(0, 0, 0, 16, 16, 2),
                Block.createCuboidShape(0, 0, 14, 16, 16, 16),
                Block.createCuboidShape(0, 0, 2, 2, 16, 14)
        ).reduce((v1, v2) -> VoxelShapes.combineAndSimplify(v1, v2, BooleanBiFunction.OR)).get() : VoxelShapes.fullCube();
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (!state.get(OPEN) && player.getStackInHand(player.getActiveHand()).getItem() instanceof AxeItem) {
            openCrate(world, pos, this);
            return ActionResult.SUCCESS;
        }
        return super.onUse(state, world, pos, player, hit);
    }

    public static void openCrate(World world, BlockPos pos, Block block) {
        world.setBlockState(pos, FFBlocks.CRATE.getDefaultState().with(OPEN, true));
        for (int i = 0; i < 50 + world.random.nextBetween(0, 16); i++) {
            world.addParticle(new BlockStateParticleEffect(ParticleTypes.BLOCK, block.getDefaultState()), (pos.getX() - 0.1) + (world.random.nextFloat() * 1.2), pos.getY() + (world.random.nextFloat() * 0.2)+ 1, (pos.getZ() - 0.1) + (world.random.nextFloat() * 1.2), (world.random.nextFloat() - 0.5) / 8, (world.random.nextFloat() - 0.3) / 4, (world.random.nextFloat() - 0.5) / 8);
        }
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(OPEN);
        super.appendProperties(builder);
    }
}
