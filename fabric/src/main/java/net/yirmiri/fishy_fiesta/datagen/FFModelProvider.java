package net.yirmiri.fishy_fiesta.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.world.item.DyeColor;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class FFModelProvider extends FabricModelProvider {
    public FFModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generator) {
        generator.family(FFBlocks.RIVER_ROCKS.get());

        for (DyeColor colors : DyeColor.values()) {
            generator.family(FFBlocks.getDyedRiverRocks(colors.getId()).get());
        }
    }

    @Override
    public void generateItemModels(ItemModelGenerators generator) {
        //generator.generateFlatItem(UDItems.POLYPROPYLENE.get(), ModelTemplates.FLAT_ITEM);
    }
}
