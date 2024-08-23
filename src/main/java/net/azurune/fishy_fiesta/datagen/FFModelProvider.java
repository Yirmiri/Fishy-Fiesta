package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.registry.FFBlocks;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;

public class FFModelProvider extends FabricModelProvider {
    public FFModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator generator) {
        generator.registerSimpleCubeAll(FFBlocks.SILVER_PEARL_BLOCK);
        generator.registerSimpleCubeAll(FFBlocks.MURKY_PEARL_BLOCK);
        generator.registerSimpleCubeAll(FFBlocks.ROSE_PEARL_BLOCK);
    }

    @Override
    public void generateItemModels(ItemModelGenerator generator) {
        generator.register(FFItems.MACKEREL, Models.GENERATED);
        generator.register(FFItems.COOKED_MACKEREL, Models.GENERATED);
        generator.register(FFItems.MACKEREL_BUCKET, Models.GENERATED);
        generator.register(FFItems.SILVER_PEARL, Models.GENERATED);
        generator.register(FFItems.MURKY_PEARL, Models.GENERATED);
        generator.register(FFItems.ROSE_PEARL, Models.GENERATED);
        generator.register(FFBlocks.SILVER_PEARL_LANTERN.asItem(), Models.GENERATED);
        generator.register(FFBlocks.MURKY_PEARL_LANTERN.asItem(), Models.GENERATED);
        generator.register(FFBlocks.ROSE_PEARL_LANTERN.asItem(), Models.GENERATED);
    }
}
