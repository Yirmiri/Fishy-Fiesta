package net.yirmiri.fishy_fiesta;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.yirmiri.fishy_fiesta.core.registry.FFBiomes;
import net.yirmiri.fishy_fiesta.datagen.*;
import net.yirmiri.fishy_fiesta.datagen.loot.FFCrateLootProvider;
import net.yirmiri.fishy_fiesta.datagen.loot.FFEntityLootTableProvider;
import net.yirmiri.fishy_fiesta.datagen.loot.FFFishingLootProvider;
import net.yirmiri.fishy_fiesta.datagen.loot.FFLootTableProvider;
import net.yirmiri.fishy_fiesta.datagen.tag.FFBiomeTagProvider;
import net.yirmiri.fishy_fiesta.datagen.tag.FFBlockTagProvider;
import net.yirmiri.fishy_fiesta.datagen.tag.FFEntityTypeTagProvider;
import net.yirmiri.fishy_fiesta.datagen.tag.FFItemTagProvider;

public class FabricFishyFiestaDatagen implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();
        pack.addProvider(FFLangProvider::new);
        pack.addProvider(FFBlockTagProvider::new);
        pack.addProvider(FFItemTagProvider::new);
        pack.addProvider(FFLootTableProvider::new);
        pack.addProvider(FFModelProvider::new);
        pack.addProvider(FFRecipeProvider::new);
        pack.addProvider(FFBiomeTagProvider::new);
        pack.addProvider(FFEntityLootTableProvider::new);
        pack.addProvider(FFEntityTypeTagProvider::new);
        pack.addProvider(FFDynamicRegistryProvider::new);
        pack.addProvider(FFAdvancementProvider::new);
        pack.addProvider(FFFishingLootProvider::new);
        pack.addProvider(FFCrateLootProvider::new);
    }

    @Override
    public void buildRegistry(RegistrySetBuilder registryBuilder) {
        registryBuilder.add(Registries.BIOME, FFBiomes::bootstrap);
    }
}
