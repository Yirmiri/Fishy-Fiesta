package net.yirmiri.fishy_fiesta;

import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFCreativeTabs;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;
import net.yirmiri.fishy_fiesta.core.registry.FFSounds;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FishyFiesta {
    public static final String MOD_ID = "fishy_fiesta";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void init() {
        FFBlocks.loadBlocks();
        FFItems.loadItems();
        FFCreativeTabs.loadItemGroups();
        FFSounds.loadSounds();
    }
}