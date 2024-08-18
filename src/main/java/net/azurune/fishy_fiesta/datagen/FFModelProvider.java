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
        generator.registerSimpleCubeAll(FFBlocks.COMMON_CRATE);
        generator.registerSimpleCubeAll(FFBlocks.CRATE);
        generator.registerSimpleCubeAll(FFBlocks.RARE_CRATE);
    }

    @Override
    public void generateItemModels(ItemModelGenerator generator) {
        generator.register(FFItems.MACKEREL, Models.GENERATED);
        generator.register(FFItems.COOKED_MACKEREL, Models.GENERATED);
    }
}
