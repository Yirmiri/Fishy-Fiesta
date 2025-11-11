package net.yirmiri.fishy_fiesta.common.block;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;
import net.minecraft.world.level.block.KelpPlantBlock;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class RedKelpPlantBlock extends KelpPlantBlock {
    public RedKelpPlantBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected GrowingPlantHeadBlock getHeadBlock() {
        return (GrowingPlantHeadBlock) FFBlocks.RED_KELP.get();
    }
}
