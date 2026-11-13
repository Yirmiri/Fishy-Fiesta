package net.yirmiri.fishy_fiesta;

import net.azurune.runiclib.RunicLib;
import net.minecraft.resources.ResourceLocation;
import net.yirmiri.fishy_fiesta.core.init.FFTrades;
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
        FFArmorMaterials.load();
        FFParticles.load();
        FFPotions.load();
        FFTrades.load();
    }

    public static ResourceLocation id(String id) {
        return RunicLib.customid(MOD_ID, id);
    }
}
//TODO IMPORTANT
//fix lithostitched on fabric
//figure out how to load surface rules without biolith and remove biolith fully from the project
//make brinelands depth not just the region otherwise sometimes itll be fucky and happen outside brinelands

//todo
//fix boulders on icebergs in frozen ocean
//fix lots of clams spawning
//rework clams
//balance spawn rates to match vanilla more
//flower pots for lots of plants (only if allowed out of water)
//animation on rotala and scarlet sea grass
//fix bluepetra top
//fix ghostweeds being weird when rotated (not alligned with block)