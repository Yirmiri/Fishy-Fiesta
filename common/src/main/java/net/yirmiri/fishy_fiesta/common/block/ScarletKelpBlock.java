package net.yirmiri.fishy_fiesta.common.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.KelpBlock;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class ScarletKelpBlock extends KelpBlock {
    public ScarletKelpBlock(Properties properties) {
        super(properties);
    }

    @Override
    public Block getBodyBlock() {
        return FFBlocks.SCARLET_KELP_PLANT.get();
    }
}
