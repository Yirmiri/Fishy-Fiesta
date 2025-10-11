package net.yirmiri.fishy_fiesta.datagen;

import net.azurune.runiclib.RunicLib;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.model.ModelTemplate;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.world.item.DyeColor;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

import java.util.Optional;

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

        BlockModelGenerators.BlockFamilyProvider bluepetra = generator.family(FFBlocks.BLUEPETRA.get());
        bluepetra.stairs(FFBlocks.BLUEPETRA_STAIRS.get());
        bluepetra.slab(FFBlocks.BLUEPETRA_SLAB.get());
        bluepetra.wall(FFBlocks.BLUEPETRA_WALL.get());

        BlockModelGenerators.BlockFamilyProvider polishedBluepetra = generator.family(FFBlocks.POLISHED_BLUEPETRA.get());
        polishedBluepetra.stairs(FFBlocks.POLISHED_BLUEPETRA_STAIRS.get());
        polishedBluepetra.slab(FFBlocks.POLISHED_BLUEPETRA_SLAB.get());
        polishedBluepetra.wall(FFBlocks.POLISHED_BLUEPETRA_WALL.get());

        BlockModelGenerators.BlockFamilyProvider bluepetraBricks = generator.family(FFBlocks.BLUEPETRA_BRICKS.get());
        bluepetraBricks.stairs(FFBlocks.BLUEPETRA_BRICK_STAIRS.get());
        bluepetraBricks.slab(FFBlocks.BLUEPETRA_BRICK_SLAB.get());
        bluepetraBricks.wall(FFBlocks.BLUEPETRA_BRICK_WALL.get());

        BlockModelGenerators.BlockFamilyProvider coldThermalslate = generator.family(FFBlocks.COLD_THERMOSLATE.get());
        coldThermalslate.stairs(FFBlocks.COLD_THERMOSLATE_STAIRS.get());
        coldThermalslate.slab(FFBlocks.COLD_THERMOSLATE_SLAB.get());
        coldThermalslate.wall(FFBlocks.COLD_THERMOSLATE_WALL.get());

        BlockModelGenerators.BlockFamilyProvider warmThermalslate = generator.family(FFBlocks.WARM_THERMOSLATE.get());
        warmThermalslate.stairs(FFBlocks.WARM_THERMOSLATE_STAIRS.get());
        warmThermalslate.slab(FFBlocks.WARM_THERMOSLATE_SLAB.get());
        warmThermalslate.wall(FFBlocks.WARM_THERMOSLATE_WALL.get());

        generator.createCrossBlockWithDefaultItem(FFBlocks.DEAD_SEAGRASS.get(), BlockModelGenerators.TintState.NOT_TINTED);
        generator.family(FFBlocks.DUNE_SAND.get());

        //createDuneSandBlocks(generator);
    }

    @Override
    public void generateItemModels(ItemModelGenerators generator) {
        generator.generateFlatItem(FFItems.CROWN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.GOLDEN_HOOK.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.IRON_HOOK.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.MACKEREL.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.COOKED_MACKEREL.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.MACKEREL_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.MACKEREL_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFBlocks.CLAM.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SILVER_PEARL.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.MURKY_PEARL.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.ROSE_PEARL.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SACABAMBASPIS.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SACABAMBASPIS_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SACABAMBASPIS_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
    }

//    private void createDuneSandBlocks(BlockModelGenerators generator) {
//        TextureMapping textureMapping = TextureMapping.cube(FFBlocks.DUNE_SAND_LAYER.get());
//        ResourceLocation resourceLocation = ModelTemplates.CUBE_ALL.create(FFBlocks.DUNE_SAND.get(), textureMapping, generator.modelOutput);
//        generator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(FFBlocks.DUNE_SAND_LAYER.get()).with(PropertyDispatch.property(BlockStateProperties.LAYERS).generate((integer) -> {
//            Variant var10000 = Variant.variant();
//            VariantProperty var10001 = VariantProperties.MODEL;
//            ResourceLocation var2;
//            if (integer < 8) {
//                Block var10002 = FFBlocks.DUNE_SAND_LAYER.get();
//                int var10003 = integer;
//                var2 = ModelLocationUtils.getModelLocation(var10002, "_height" + var10003 * 2);
//            } else {
//                var2 = resourceLocation;
//            }
//
//            return var10000.with(var10001, var2);
//        })));
//        generator.delegateItemModel(FFBlocks.DUNE_SAND_LAYER.get(), ModelLocationUtils.getModelLocation(FFBlocks.DUNE_SAND_LAYER.get(), "_height2"));
//        generator.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(FFBlocks.DUNE_SAND.get(), resourceLocation));
//    }
}
