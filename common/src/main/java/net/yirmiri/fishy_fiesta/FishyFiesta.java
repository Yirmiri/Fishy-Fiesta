package net.yirmiri.fishy_fiesta;

import net.yirmiri.fishy_fiesta.core.registry.*;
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
        FFFeatures.loadFeatures();
        FFEntities.loadEntities();
    }

    //TODO
    //Fix entity spawns?
    //Clam block sounds
    //Bluepetra sounds
    //Tetrite sounds
    //Natural clams + clam sneak to get pearl mechanic
}