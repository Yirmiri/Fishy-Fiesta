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
        FFEffects.loadEffects();
        FFBlockEntities.loadBlockEntities();
        FFMusics.loadMusics();
    }
}
//todo make fabric spawns line up with neoforge
//todo add fabric fishing loot tables
//todo improve neo loot modifiers
//todo biome fishing
//todo add loot to crates
//todo add coral blocks
//todo some sort of common fish breed item, maybe algae or worms, should have double use
//todo fish breeding mechanics
//todo titanium + valve + possible big bucket + air pipes