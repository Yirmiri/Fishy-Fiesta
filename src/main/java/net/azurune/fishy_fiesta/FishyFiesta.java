package net.azurune.fishy_fiesta;

import fuzs.forgeconfigapiport.fabric.api.forge.v4.ForgeConfigRegistry;
import net.azurune.fishy_fiesta.registry.*;
import net.azurune.fishy_fiesta.registry.FFDecoratedPotPatterns;
import net.azurune.fishy_fiesta.worldgen.FFEntitySpawns;
import net.azurune.fishy_fiesta.worldgen.FFFeatureTypes;
import net.fabricmc.api.ModInitializer;

import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FishyFiesta implements ModInitializer {
	public static final String MOD_ID = "fishy_fiesta";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ForgeConfigRegistry.INSTANCE.register(MOD_ID, ModConfig.Type.COMMON, FFConfig.COMMON, "fishy_fiesta-config.toml");

		FFItems.loadItems();
		FFBlocks.loadBlocks();
		FFItemGroups.loadItemGroups();
		FFEntities.loadEntities();
		FFSounds.loadSounds();
		FFRegistries.loadMiscRegistries();
		FFBlockEntities.loadBlockEntities();
		FFEntitySpawns.loadSpawns();
		FFEffects.loadEffects();
		FFPotions.loadPotions();
		FFDecoratedPotPatterns.loadPotteryPatterns();
		FFBannerPatterns.loadBannerPatterns();
		FFFeatureTypes.loadFeatures();

		LOGGER.atInfo().log("We are gonna need a bigger rod...");
	}
}