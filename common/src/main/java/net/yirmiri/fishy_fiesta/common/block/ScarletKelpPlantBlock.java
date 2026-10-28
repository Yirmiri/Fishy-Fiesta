package net.yirmiri.fishy_fiesta.common.block;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;
import net.minecraft.world.level.block.KelpPlantBlock;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class ScarletKelpPlantBlock extends KelpPlantBlock {
    public ScarletKelpPlantBlock(Properties properties) {
        super(properties);
    }

    @Override
    public GrowingPlantHeadBlock getHeadBlock() {
        return (GrowingPlantHeadBlock) FFBlocks.SCARLET_KELP.get();
    }
}
