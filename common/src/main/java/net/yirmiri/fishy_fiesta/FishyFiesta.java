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
//replace angler sherd in common crate
//replace angler sherd in rare crate
//replace current trim and banner in rare crate
//consider making the fishing rod cut the line when switching to another fishing rod to prevent stacking hooks
//make barnacles generate naturally