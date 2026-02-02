package net.yirmiri.fishy_fiesta.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFSounds;

import java.util.stream.Stream;

public class CrateBlock extends Block {
    public static final BooleanProperty OPEN = BlockStateProperties.OPEN;

    public CrateBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(OPEN, false));
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext ctx) {
        if (state.getValue(OPEN)) {
            return Stream.of(
                    Block.box(2, 0, 2, 14, 2, 14),
                    Block.box(14, 0, 2, 16, 16, 14),
                    Block.box(0, 0, 0, 16, 16, 2),
                    Block.box(0, 0, 14, 16, 16, 16),
                    Block.box(0, 0, 2, 2, 16, 14)
            ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get();
        }
        else return super.getShape(state, world, pos, ctx);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(OPEN);
        super.createBlockStateDefinition(builder);
    }

    @Override
    public ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult result) {
        if (player.getItemInHand(hand).getItem() instanceof AxeItem && !state.getValue(OPEN)) {
            CrateBlock.openCrate(level, pos);

            if (!player.isCreative()) {
                stack.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
            }
        }

        return super.useItemOn(stack, state, level, pos, player, hand, result);
    }

    public static void openCrate(Level level, BlockPos pos) {
        RandomSource random = level.getRandom();

        level.setBlock(pos, FFBlocks.CRATE.get().defaultBlockState().setValue(OPEN, true), 3);
        level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), FFSounds.CRATE_OPEN, SoundSource.BLOCKS, 0.8F, 0.8F + random.nextFloat() * 0.2F);

        for (int i = 0; i < 50 + random.nextInt(0, 16); i++) {
            level.addParticle(
                    new BlockParticleOption(ParticleTypes.BLOCK, FFBlocks.CRATE.get().defaultBlockState()),
                    (pos.getX() - 0.1) + (random.nextFloat() * 1.2),
                    pos.getY() + (random.nextFloat() * 0.2) + 1,
                    (pos.getZ() - 0.1) + (random.nextFloat() * 1.2),
                    (random.nextFloat() - 0.5) / 8,
                    (random.nextFloat() - 0.3) / 4,
                    (random.nextFloat() - 0.5) / 8
            );
        }
    }
}
