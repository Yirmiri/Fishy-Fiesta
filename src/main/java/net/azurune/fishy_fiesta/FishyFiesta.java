package net.azurune.fishy_fiesta;

import net.azurune.fishy_fiesta.registry.FFBlocks;
import net.azurune.fishy_fiesta.registry.FFEntities;
import net.azurune.fishy_fiesta.registry.FFItemGroups;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.azurune.fishy_fiesta.util.FFLootModifiers;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FishyFiesta implements ModInitializer {
	public static final String MOD_ID = "fishy_fiesta";
    public static final Logger LOGGER = LoggerFactory.getLogger("fishy_fiesta");

	@Override
	public void onInitialize() {
		FFItems.loadItems();
		FFBlocks.loadBlocks();
		FFItemGroups.registerItemGroups();
		FFLootModifiers.replaceLoot();
		FFEntities.loadEntities();
	}
}