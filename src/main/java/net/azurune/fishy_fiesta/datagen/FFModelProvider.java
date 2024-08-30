package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.registry.FFBlocks;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Model;
import net.minecraft.data.client.Models;
import net.minecraft.util.Identifier;

import java.util.Optional;

public class FFModelProvider extends FabricModelProvider {
    public static final Model SPAWN_EGG = new Model(Optional.of(Identifier.of("item/template_spawn_egg")), Optional.empty());
    public FFModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator generator) {
        generator.registerSimpleCubeAll(FFBlocks.SILVER_PEARL_BLOCK);
        generator.registerSimpleCubeAll(FFBlocks.MURKY_PEARL_BLOCK);
        generator.registerSimpleCubeAll(FFBlocks.ROSE_PEARL_BLOCK);

        generator.registerCoral(FFBlocks.CORALS.get("sun_coral"), FFBlocks.CORALS.get("dead_sun_coral"), FFBlocks.CORALS.get("sun_coral_block"), FFBlocks.CORALS.get("dead_sun_coral_block"), FFBlocks.CORALS.get("sun_coral_fan"), FFBlocks.CORALS.get("dead_sun_coral_fan"), FFBlocks.CORALS.get("sun_coral_wall_fan"), FFBlocks.CORALS.get("dead_sun_coral_wall_fan"));
        generator.registerCoral(FFBlocks.CORALS.get("hammer_coral"), FFBlocks.CORALS.get("dead_hammer_coral"), FFBlocks.CORALS.get("hammer_coral_block"), FFBlocks.CORALS.get("dead_hammer_coral_block"), FFBlocks.CORALS.get("hammer_coral_fan"), FFBlocks.CORALS.get("dead_hammer_coral_fan"), FFBlocks.CORALS.get("hammer_coral_wall_fan"), FFBlocks.CORALS.get("dead_hammer_coral_wall_fan"));
    }

    @Override
    public void generateItemModels(ItemModelGenerator generator) {
        generator.register(FFItems.MACKEREL_SPAWN_EGG, SPAWN_EGG);
        generator.register(FFItems.MACKEREL, Models.GENERATED);
        generator.register(FFItems.COOKED_MACKEREL, Models.GENERATED);
        generator.register(FFItems.MACKEREL_BUCKET, Models.GENERATED);
        generator.register(FFItems.GOLDFISH_SPAWN_EGG, SPAWN_EGG);
        generator.register(FFItems.GOLDFISH, Models.GENERATED);
        generator.register(FFItems.GOLDFISH_BUCKET, Models.GENERATED);
        generator.register(FFItems.JUNE_SUCKER_SPAWN_EGG, SPAWN_EGG);
        generator.register(FFItems.JUNE_SUCKER, Models.GENERATED);
        generator.register(FFItems.COOKED_JUNE_SUCKER, Models.GENERATED);
        generator.register(FFItems.JUNE_SUCKER_BUCKET, Models.GENERATED);
        generator.register(FFItems.SHRIMP_SPAWN_EGG, SPAWN_EGG);
        generator.register(FFItems.SHRIMP, Models.GENERATED);
        generator.register(FFItems.FRIED_SHRIMP, Models.GENERATED);
        generator.register(FFItems.SHRIMP_BUCKET, Models.GENERATED);
        generator.register(FFItems.TETRA_SPAWN_EGG, SPAWN_EGG);
        generator.register(FFItems.TETRA, Models.GENERATED);
        generator.register(FFItems.TETRA_BUCKET, Models.GENERATED);
        generator.register(FFItems.RED_SNAPPER_SPAWN_EGG, SPAWN_EGG);
        generator.register(FFItems.RED_SNAPPER, Models.GENERATED);
        generator.register(FFItems.COOKED_RED_SNAPPER, Models.GENERATED);
        generator.register(FFItems.RED_SNAPPER_BUCKET, Models.GENERATED);
        generator.register(FFItems.SILVER_PEARL, Models.GENERATED);
        generator.register(FFItems.MURKY_PEARL, Models.GENERATED);
        generator.register(FFItems.ROSE_PEARL, Models.GENERATED);
        generator.register(FFBlocks.SILVER_PEARL_LANTERN.asItem(), Models.GENERATED);
        generator.register(FFBlocks.MURKY_PEARL_LANTERN.asItem(), Models.GENERATED);
        generator.register(FFBlocks.ROSE_PEARL_LANTERN.asItem(), Models.GENERATED);
        generator.register(FFItems.MESSAGE_IN_A_BOTTLE, Models.GENERATED);
        generator.register(FFItems.EMPTY_BOTTLE, Models.GENERATED);
        generator.register(FFItems.SWORDFISH, Models.GENERATED);
        generator.register(FFItems.CROWNFISH_SPAWN_EGG, SPAWN_EGG);
        generator.register(FFItems.CROWNFISH, Models.GENERATED);
        generator.register(FFItems.CROWNFISH_BUCKET, Models.GENERATED);
        generator.register(FFItems.CLUMP_OF_MOSS, Models.GENERATED);
        generator.register(FFItems.MOSSFIN_SPAWN_EGG, SPAWN_EGG);
        generator.register(FFItems.MOSSFIN, Models.GENERATED);
        generator.register(FFItems.MOSSFIN_BUCKET, Models.GENERATED);
        generator.register(FFItems.RAINBOW_TROUT_SPAWN_EGG, SPAWN_EGG);
        generator.register(FFItems.RAINBOW_TROUT, Models.GENERATED);
        generator.register(FFItems.COOKED_RAINBOW_TROUT, Models.GENERATED);
        generator.register(FFItems.RAINBOW_TROUT_BUCKET, Models.GENERATED);
        generator.register(FFItems.NOVAJELLY_SPAWN_EGG, SPAWN_EGG);
        generator.register(FFItems.JELLYPUNCH_JUICE, Models.GENERATED);
        generator.register(FFItems.NOVAJELLY, Models.GENERATED);
        generator.register(FFItems.NOVAJELLY_BUCKET, Models.GENERATED);
    }
}
