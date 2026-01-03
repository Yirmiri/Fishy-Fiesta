package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.library.misc.RLToolActions;
import net.minecraft.world.level.block.Blocks;

public class FFRegistries {
    public static void loadRegistries() {
        loadPathables();
    }

    private static void loadPathables() {
        RLToolActions.addPathable(Blocks.SAND, FFBlocks.DUNE_SAND.get());
    }
}
