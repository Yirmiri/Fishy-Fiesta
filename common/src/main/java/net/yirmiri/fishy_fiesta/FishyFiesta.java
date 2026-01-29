package net.yirmiri.fishy_fiesta;

import net.yirmiri.fishy_fiesta.core.registry.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FishyFiesta {
    public static final String MOD_ID = "fishy_fiesta";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void init() {
        FFItems.loadItems();
        FFBlocks.loadBlocks();
        FFCreativeTabs.loadItemGroups();
        FFSounds.loadSounds();
        FFFeatures.loadFeatures();
        FFEntities.loadEntities();
        FFEffects.loadEffects();
        FFBlockEntities.loadBlockEntities();
        FFMusics.loadMusics();
    }
}
//todo make fabric spawns line up with neoforge