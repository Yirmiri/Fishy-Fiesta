package net.azurune.fishy_fiesta;

import net.azurune.fishy_fiesta.datagen.*;
import net.azurune.fishy_fiesta.datagen.loot.FFEntityLootTableProvider;
import net.azurune.fishy_fiesta.datagen.loot.FFFishingLootProvider;
import net.azurune.fishy_fiesta.datagen.loot.FFLootTableProvider;
import net.azurune.fishy_fiesta.registry.FFArmorTrimPatterns;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.registry.RegistryBuilder;
import net.minecraft.registry.RegistryKeys;

public class FishyFiestaDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator generator) {
		FabricDataGenerator.Pack pack = generator.createPack();

		pack.addProvider(FFBlockTagProvider::new);
		pack.addProvider(FFItemTagProvider::new);
		pack.addProvider(FFLangProvider::new);
		pack.addProvider(FFLootTableProvider::new);
		pack.addProvider(FFModelProvider::new);
		pack.addProvider(FFRecipeProvider::new);
		pack.addProvider(FFEntityLootTableProvider::new);
		pack.addProvider(FFEntityTagProvider::new);
		pack.addProvider(FFBiomeTagProvider::new);
		pack.addProvider(FFFishingLootProvider::new);
	}
}
