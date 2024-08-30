package net.azurune.fishy_fiesta;

import net.azurune.fishy_fiesta.registry.*;
import net.azurune.fishy_fiesta.util.FFLootModifiers;
import net.azurune.fishy_fiesta.worldgen.FFEntitySpawns;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FishyFiesta implements ModInitializer {
	public static final String MOD_ID = "fishy_fiesta";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		FFItems.loadItems();
		FFBlocks.loadBlocks();
		FFItemGroups.registerItemGroups();
		FFLootModifiers.replaceLoot();
		FFEntities.loadEntities();
		FFSounds.loadSounds();
		FFRegistries.loadMiscRegistries();
		FFBlockEntities.loadBlockEntities();
		FFEntitySpawns.loadSpawns();
		FFEffects.loadEffects();
	}
}