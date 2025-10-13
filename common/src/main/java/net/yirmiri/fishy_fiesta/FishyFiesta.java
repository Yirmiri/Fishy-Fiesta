package net.yirmiri.fishy_fiesta;

import net.yirmiri.fishy_fiesta.core.init.FFBiomePlacements;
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
        FFBiomePlacements.loadBiomePlacements();
        FFRegistries.loadRegistries();
    }

    //TODO
    //Fix entity spawns NeoForge?
    //Clam block sounds
    //Bluepetra sounds
    //Bluepetra brick sounds
    //Tetrite sounds
    //Thermalslate sounds
    //Thermalslate brick sounds
    //Natural clams
    //Indiana Jones the pearl on clam (place silver/murky pearl? to get rose pearl?, rose pearl is gated behind clams)
    //Fix LightTexture changes in ui
    //Fix sounds not returning underwater when leaving dunes
    //Goldfish named bubbles can be fed to grow size
    //Goldfish will follow biggest fish and leave if new big fish is near
    //Sacabambaspis will prefer darker water
    //Sandstone under dune sand in dunes biome
}