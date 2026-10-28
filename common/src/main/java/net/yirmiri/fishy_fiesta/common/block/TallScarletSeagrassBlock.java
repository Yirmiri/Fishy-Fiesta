package net.yirmiri.fishy_fiesta.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.TallSeagrassBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class TallScarletSeagrassBlock extends TallSeagrassBlock {
    public TallScarletSeagrassBlock(Properties properties) {
        super(properties);
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader reader, BlockPos pos, BlockState state) {
        return new ItemStack(FFBlocks.SCARLET_SEAGRASS.get());
    }
}
