package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.library.misc.RLToolActions;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.yirmiri.fishy_fiesta.core.init.FFDispenserActions;

public class FFRegistries {
    public static void loadRegistries() {
        loadPathables();
        FFDispenserActions.register();
    }
    private static void loadPathables() {
        RLToolActions.addPathable(Blocks.SAND, FFBlocks.DUNE_SAND.get());
    }

    public static class NoteBlockInst {
        static { NoteBlockInstrument.values(); }

        public static NoteBlockInstrument FF_GUITAR;
    }
}
