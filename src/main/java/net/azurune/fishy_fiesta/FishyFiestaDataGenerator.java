package net.azurune.fishy_fiesta;

import net.azurune.fishy_fiesta.datagen.*;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class FishyFiestaDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator generator) {
		generator.createPack().addProvider(FFBlockTagProvider::new);
		generator.createPack().addProvider(FFItemTagProvider::new);
		generator.createPack().addProvider(FFLangProvider::new);
		generator.createPack().addProvider(FFLootTableProvider::new);
		generator.createPack().addProvider(FFModelProvider::new);
		generator.createPack().addProvider(FFRecipeProvider::new);
		generator.createPack().addProvider(FFEnchantmentTagProvider::new);
		generator.createPack().addProvider(FFBiomeTagProvider::new);
		generator.createPack().addProvider(FFEnchantmentTagProvider::new);
		//generator.createPack().addProvider(FFEntityLootTableGenerator::new); torturueure
	}
}
