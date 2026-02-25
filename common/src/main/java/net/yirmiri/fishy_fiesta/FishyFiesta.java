package net.yirmiri.fishy_fiesta;

import net.yirmiri.fishy_fiesta.core.registry.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FishyFiesta {
    public static final String MOD_ID = "fishy_fiesta";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void init() {
        FFBlocks.load();
        FFItems.load();
        FFCreativeTabs.load();
        FFSounds.load();
        FFFeatures.load();
        FFEntities.load();
        FFBlockEntities.load();
        FFMusics.load();
        FFComponents.load();
        FFAdvancements.load();
        FFEffects.load();
        FFLootConditions.load();
    }
}
//make barnacles generate naturally
//villager trades fabric
//angling table
//sea urchin
//sea otter