package net.yirmiri.fishy_fiesta.common.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.KelpBlock;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class RedKelpBlock extends KelpBlock {
    public RedKelpBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected Block getBodyBlock() {
        return FFBlocks.RED_KELP_PLANT.get();
    }
}
