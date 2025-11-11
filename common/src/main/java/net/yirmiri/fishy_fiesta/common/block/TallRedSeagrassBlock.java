package net.yirmiri.fishy_fiesta.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.TallSeagrassBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class TallRedSeagrassBlock extends TallSeagrassBlock {
    public TallRedSeagrassBlock(Properties properties) {
        super(properties);
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader reader, BlockPos pos, BlockState state) {
        return new ItemStack(FFBlocks.RED_SEAGRASS.get());
    }
}
