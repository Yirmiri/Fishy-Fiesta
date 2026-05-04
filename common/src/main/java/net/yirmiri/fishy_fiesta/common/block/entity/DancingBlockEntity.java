package net.yirmiri.fishy_fiesta.common.block.entity;

import net.minecraft.core.BlockPos;

public interface DancingBlockEntity {
    void setDancing(BlockPos jukebox, boolean started);
}
