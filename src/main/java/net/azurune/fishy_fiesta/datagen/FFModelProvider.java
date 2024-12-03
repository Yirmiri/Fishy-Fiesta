package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.registry.FFBlocks;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.block.Block;
import net.minecraft.data.client.*;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.Properties;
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
        generator.registerCoral(FFBlocks.CORALS.get("leaf_coral"), FFBlocks.CORALS.get("dead_leaf_coral"), FFBlocks.CORALS.get("leaf_coral_block"), FFBlocks.CORALS.get("dead_leaf_coral_block"), FFBlocks.CORALS.get("leaf_coral_fan"), FFBlocks.CORALS.get("dead_leaf_coral_fan"), FFBlocks.CORALS.get("leaf_coral_wall_fan"), FFBlocks.CORALS.get("dead_leaf_coral_wall_fan"));
        generator.registerCoral(FFBlocks.CORALS.get("flower_coral"), FFBlocks.CORALS.get("dead_flower_coral"), FFBlocks.CORALS.get("flower_coral_block"), FFBlocks.CORALS.get("dead_flower_coral_block"), FFBlocks.CORALS.get("flower_coral_fan"), FFBlocks.CORALS.get("dead_flower_coral_fan"), FFBlocks.CORALS.get("flower_coral_wall_fan"), FFBlocks.CORALS.get("dead_flower_coral_wall_fan"));
        generator.registerCoral(FFBlocks.CORALS.get("pillar_coral"), FFBlocks.CORALS.get("dead_pillar_coral"), FFBlocks.CORALS.get("pillar_coral_block"), FFBlocks.CORALS.get("dead_pillar_coral_block"), FFBlocks.CORALS.get("pillar_coral_fan"), FFBlocks.CORALS.get("dead_pillar_coral_fan"), FFBlocks.CORALS.get("pillar_coral_wall_fan"), FFBlocks.CORALS.get("dead_pillar_coral_wall_fan"));

        for (String string : FFBlocks.CRATE_TYPES) {
            registerCrates(generator, FFBlocks.FISHING_CRATES.get("mossy_" + string + "_crate"), FFBlocks.FISHING_CRATES.get("chained_" + string + "_crate"), FFBlocks.CRATES.get(string + "_crate"), string + "_crate");
        }

        //generator.registerAxisRotated(FFBlocks.BLUEPETRA, TexturedModel.END_FOR_TOP_CUBE_COLUMN, TexturedModel.END_FOR_TOP_CUBE_COLUMN_HORIZONTAL);
        BlockStateModelGenerator.BlockTexturePool bluePetra = generator.registerCubeAllModelTexturePool(FFBlocks.BLUEPETRA);
        bluePetra.stairs(FFBlocks.BLUEPETRA_STAIRS);
        bluePetra.slab(FFBlocks.BLUEPETRA_SLAB);
        bluePetra.wall(FFBlocks.BLUEPETRA_WALL);

        BlockStateModelGenerator.BlockTexturePool polishedBluePetra = generator.registerCubeAllModelTexturePool(FFBlocks.POLISHED_BLUEPETRA);
        polishedBluePetra.stairs(FFBlocks.POLISHED_BLUEPETRA_STAIRS);
        polishedBluePetra.slab(FFBlocks.POLISHED_BLUEPETRA_SLAB);

        BlockStateModelGenerator.BlockTexturePool bluePetraBricks = generator.registerCubeAllModelTexturePool(FFBlocks.BLUEPETRA_BRICKS);
        bluePetraBricks.stairs(FFBlocks.BLUEPETRA_BRICK_STAIRS);
        bluePetraBricks.slab(FFBlocks.BLUEPETRA_BRICK_SLAB);
        bluePetraBricks.wall(FFBlocks.BLUEPETRA_BRICK_WALL);

        generator.registerSimpleCubeAll(FFBlocks.CRACKED_BLUEPETRA_BRICKS);

        generator.registerAxisRotated(FFBlocks.TEPID_TETRITE, TexturedModel.END_FOR_TOP_CUBE_COLUMN);
        sideTopStairs(generator, FFBlocks.TEPID_TETRITE_STAIRS, Identifier.of(FishyFiesta.MOD_ID, "block/tepid_tetrite"), Identifier.of(FishyFiesta.MOD_ID, "block/tepid_tetrite_top"), Identifier.of(FishyFiesta.MOD_ID, "block/tepid_tetrite_top"));
        sideTopSlab(generator, FFBlocks.TEPID_TETRITE_SLAB, Identifier.of(FishyFiesta.MOD_ID, "block/tepid_tetrite"), Identifier.of(FishyFiesta.MOD_ID, "block/tepid_tetrite_top"), Identifier.of(FishyFiesta.MOD_ID, "block/tepid_tetrite_top"));
        sideTopWall(generator, FFBlocks.TEPID_TETRITE_WALL, Identifier.of(FishyFiesta.MOD_ID, "block/tepid_tetrite"), Identifier.of(FishyFiesta.MOD_ID, "block/tepid_tetrite_top"), Identifier.of(FishyFiesta.MOD_ID, "block/tepid_tetrite_top"));

        BlockStateModelGenerator.BlockTexturePool smoothTepidTetrite = generator.registerCubeAllModelTexturePool(FFBlocks.SMOOTH_TEPID_TETRITE);
        smoothTepidTetrite.stairs(FFBlocks.SMOOTH_TEPID_TETRITE_STAIRS);
        smoothTepidTetrite.slab(FFBlocks.SMOOTH_TEPID_TETRITE_SLAB);

        generator.registerAxisRotated(FFBlocks.CLEMENT_TETRITE, TexturedModel.END_FOR_TOP_CUBE_COLUMN);
        sideTopStairs(generator, FFBlocks.CLEMENT_TETRITE_STAIRS, Identifier.of(FishyFiesta.MOD_ID, "block/clement_tetrite"), Identifier.of(FishyFiesta.MOD_ID, "block/clement_tetrite_top"), Identifier.of(FishyFiesta.MOD_ID, "block/clement_tetrite_top"));
        sideTopSlab(generator, FFBlocks.CLEMENT_TETRITE_SLAB, Identifier.of(FishyFiesta.MOD_ID, "block/clement_tetrite"), Identifier.of(FishyFiesta.MOD_ID, "block/clement_tetrite_top"), Identifier.of(FishyFiesta.MOD_ID, "block/clement_tetrite_top"));
        sideTopWall(generator, FFBlocks.CLEMENT_TETRITE_WALL, Identifier.of(FishyFiesta.MOD_ID, "block/clement_tetrite"), Identifier.of(FishyFiesta.MOD_ID, "block/clement_tetrite_top"), Identifier.of(FishyFiesta.MOD_ID, "block/clement_tetrite_top"));

        BlockStateModelGenerator.BlockTexturePool smoothClementTetrite = generator.registerCubeAllModelTexturePool(FFBlocks.SMOOTH_CLEMENT_TETRITE);
        smoothClementTetrite.stairs(FFBlocks.SMOOTH_CLEMENT_TETRITE_STAIRS);
        smoothClementTetrite.slab(FFBlocks.SMOOTH_CLEMENT_TETRITE_SLAB);

        generator.registerAxisRotated(FFBlocks.ALGID_TETRITE, TexturedModel.END_FOR_TOP_CUBE_COLUMN);
        sideTopStairs(generator, FFBlocks.ALGID_TETRITE_STAIRS, Identifier.of(FishyFiesta.MOD_ID, "block/algid_tetrite"), Identifier.of(FishyFiesta.MOD_ID, "block/algid_tetrite_top"), Identifier.of(FishyFiesta.MOD_ID, "block/algid_tetrite_top"));
        sideTopSlab(generator, FFBlocks.ALGID_TETRITE_SLAB, Identifier.of(FishyFiesta.MOD_ID, "block/algid_tetrite"), Identifier.of(FishyFiesta.MOD_ID, "block/algid_tetrite_top"), Identifier.of(FishyFiesta.MOD_ID, "block/algid_tetrite_top"));
        sideTopWall(generator, FFBlocks.ALGID_TETRITE_WALL, Identifier.of(FishyFiesta.MOD_ID, "block/algid_tetrite"), Identifier.of(FishyFiesta.MOD_ID, "block/algid_tetrite_top"), Identifier.of(FishyFiesta.MOD_ID, "block/algid_tetrite_top"));

        BlockStateModelGenerator.BlockTexturePool smoothAlgidTetrite = generator.registerCubeAllModelTexturePool(FFBlocks.SMOOTH_ALGID_TETRITE);
        smoothAlgidTetrite.stairs(FFBlocks.SMOOTH_ALGID_TETRITE_STAIRS);
        smoothAlgidTetrite.slab(FFBlocks.SMOOTH_ALGID_TETRITE_SLAB);

        generator.registerAxisRotated(FFBlocks.MURKY_TETRITE, TexturedModel.END_FOR_TOP_CUBE_COLUMN);
        sideTopStairs(generator, FFBlocks.MURKY_TETRITE_STAIRS, Identifier.of(FishyFiesta.MOD_ID, "block/murky_tetrite"), Identifier.of(FishyFiesta.MOD_ID, "block/murky_tetrite_top"), Identifier.of(FishyFiesta.MOD_ID, "block/murky_tetrite_top"));
        sideTopSlab(generator, FFBlocks.MURKY_TETRITE_SLAB, Identifier.of(FishyFiesta.MOD_ID, "block/murky_tetrite"), Identifier.of(FishyFiesta.MOD_ID, "block/murky_tetrite_top"), Identifier.of(FishyFiesta.MOD_ID, "block/murky_tetrite_top"));
        sideTopWall(generator, FFBlocks.MURKY_TETRITE_WALL, Identifier.of(FishyFiesta.MOD_ID, "block/murky_tetrite"), Identifier.of(FishyFiesta.MOD_ID, "block/murky_tetrite_top"), Identifier.of(FishyFiesta.MOD_ID, "block/murky_tetrite_top"));

        BlockStateModelGenerator.BlockTexturePool smoothMurkyTetrite = generator.registerCubeAllModelTexturePool(FFBlocks.SMOOTH_MURKY_TETRITE);
        smoothMurkyTetrite.stairs(FFBlocks.SMOOTH_MURKY_TETRITE_STAIRS);
        smoothMurkyTetrite.slab(FFBlocks.SMOOTH_MURKY_TETRITE_SLAB);
    }

    @Override
    public void generateItemModels(ItemModelGenerator generator) {
        generator.register(FFItems.CROWN, Models.GENERATED);
        generator.register(FFItems.MEANDER_BANNER_PATTERN, Models.GENERATED);
        generator.register(FFItems.FORGOTTEN_CROWN, Models.GENERATED);
        generator.register(FFItems.BIZARRE_CD, Models.GENERATED);
        generator.register(FFItems.TWISTED_BEAK, Models.HANDHELD);
        generator.register(FFItems.FRAGMENTED_STAFF, Models.HANDHELD);
        generator.register(FFItems.FRACTURED_BLADE, Models.HANDHELD);
        generator.register(FFItems.SHATTERED_PIKE, Models.HANDHELD);
        generator.register(FFItems.WAVETIDE_POTTERY_SHERD, Models.GENERATED);
        generator.register(FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE, Models.GENERATED);
        generator.register(FFItems.EMERALD_AMULET, Models.GENERATED);
        generator.register(FFItems.CERAMIC_SHARDS, Models.GENERATED);
        generator.register(FFItems.IRON_CAN, Models.GENERATED);
        generator.register(FFItems.COPPER_CAN, Models.GENERATED);
        generator.register(FFItems.STAINED_LENS, Models.GENERATED);
        generator.register(FFItems.ANCIENT_GADGET, Models.GENERATED);
        generator.register(FFItems.ANOMALOUS_DEVICE, Models.GENERATED);
        generator.register(FFItems.FRAGMENTED_UTENSIL, Models.GENERATED);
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
        generator.register(FFItems.BRITTLE_BOTTLE, Models.GENERATED);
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
        generator.register(FFItems.RED_FISH, Models.GENERATED);
        generator.register(FFItems.CARP_SPAWN_EGG, SPAWN_EGG);
        generator.register(FFItems.CARP, Models.GENERATED);
        generator.register(FFItems.COOKED_CARP, Models.GENERATED);
        generator.register(FFItems.CARP_BUCKET, Models.GENERATED);
        generator.register(FFItems.PARROTFISH_SPAWN_EGG, SPAWN_EGG);
        generator.register(FFItems.PARROTFISH, Models.GENERATED);
        generator.register(FFItems.PARROTFISH_BUCKET, Models.GENERATED);
        generator.register(FFItems.SILVER_FISH_SPAWN_EGG, SPAWN_EGG);
        generator.register(FFItems.SILVER_FISH, Models.GENERATED);
        generator.register(FFItems.SILVER_FISH_BUCKET, Models.GENERATED);
        generator.register(FFItems.KOI_SPAWN_EGG, SPAWN_EGG);
        generator.register(FFItems.KOI, Models.GENERATED);
        generator.register(FFItems.KOI_BUCKET, Models.GENERATED);
        generator.register(FFItems.HECTORFISH_SPAWN_EGG, SPAWN_EGG);
        generator.register(FFItems.HECTORFISH, Models.GENERATED);
        generator.register(FFItems.HECTORFISH_BUCKET, Models.GENERATED);
        generator.register(FFItems.BASS_SPAWN_EGG, SPAWN_EGG);
        generator.register(FFItems.BASS, Models.GENERATED);
        generator.register(FFItems.COOKED_BASS, Models.GENERATED);
        generator.register(FFItems.BASS_BUCKET, Models.GENERATED);
        generator.register(FFItems.CORNETFISH_SPAWN_EGG, SPAWN_EGG);
        generator.register(FFItems.CORNETFISH, Models.GENERATED);
        generator.register(FFItems.CORNETFISH_BUCKET, Models.GENERATED);
        generator.register(FFItems.OARFISH_SPAWN_EGG, SPAWN_EGG);
        generator.register(FFItems.OARFISH, Models.GENERATED);
        generator.register(FFItems.OARFISH_BUCKET, Models.GENERATED);
        generator.register(FFItems.RAZORBACK_SPAWN_EGG, SPAWN_EGG);
        generator.register(FFItems.RAZORBACK, Models.GENERATED);
        generator.register(FFItems.COOKED_RAZORBACK, Models.GENERATED);
        generator.register(FFItems.RAZORBACK_BUCKET, Models.GENERATED);
    }

    public static final Model TEMPLATE_MOSSY_CRATE = new Model(Optional.of(Identifier.of(FishyFiesta.MOD_ID, "template_mossy_crate").withPrefixedPath("block/")), Optional.empty(), TextureKey.TEXTURE, TextureKey.PARTICLE);
    public static final Model TEMPLATE_CHAINED_CRATE = new Model(Optional.of(Identifier.of(FishyFiesta.MOD_ID, "template_chained_crate").withPrefixedPath("block/")), Optional.empty(), TextureKey.TEXTURE, TextureKey.PARTICLE);
    public static final Model TEMPLATE_CRATE = new Model(Optional.of(Identifier.of(FishyFiesta.MOD_ID, "template_crate").withPrefixedPath("block/")), Optional.empty(), TextureKey.TEXTURE, TextureKey.PARTICLE);
    public static final Model TEMPLATE_OPEN_CRATE = new Model(Optional.of(Identifier.of(FishyFiesta.MOD_ID, "template_open_crate").withPrefixedPath("block/")), Optional.empty(), TextureKey.TEXTURE, TextureKey.PARTICLE);

    public static void registerCrates(BlockStateModelGenerator blockStateModelGenerator, Block mossyBlock, Block chainedBlock, Block block, String texture){
        Identifier mossyModel = TEMPLATE_MOSSY_CRATE.upload(mossyBlock, TextureMap.texture(mossyBlock).put(TextureKey.PARTICLE, Identifier.of(FishyFiesta.MOD_ID, "block/" + texture + "_particle")).put(TextureKey.TEXTURE, Identifier.of(FishyFiesta.MOD_ID, "block/" + texture)), blockStateModelGenerator.modelCollector);

        blockStateModelGenerator.registerParentedItemModel(mossyBlock, mossyModel);
        blockStateModelGenerator.excludeFromSimpleItemModelGeneration(mossyBlock);
        blockStateModelGenerator.blockStateCollector.accept(BlockStateModelGenerator.createSingletonBlockState(mossyBlock, mossyModel));

        Identifier chainedModel = TEMPLATE_CHAINED_CRATE.upload(chainedBlock, TextureMap.texture(chainedBlock).put(TextureKey.PARTICLE, Identifier.of(FishyFiesta.MOD_ID, "block/" + texture + "_particle")).put(TextureKey.TEXTURE, Identifier.of(FishyFiesta.MOD_ID, "block/" + texture)), blockStateModelGenerator.modelCollector);

        blockStateModelGenerator.registerParentedItemModel(chainedBlock, chainedModel);
        blockStateModelGenerator.excludeFromSimpleItemModelGeneration(chainedBlock);
        blockStateModelGenerator.blockStateCollector.accept(BlockStateModelGenerator.createSingletonBlockState(chainedBlock, chainedModel));

        Identifier model = TEMPLATE_CRATE.upload(block, TextureMap.texture(block).put(TextureKey.PARTICLE, Identifier.of(FishyFiesta.MOD_ID, "block/" + texture + "_particle")).put(TextureKey.TEXTURE, Identifier.of(FishyFiesta.MOD_ID, "block/" + texture)), blockStateModelGenerator.modelCollector);
        Identifier openModel = TEMPLATE_OPEN_CRATE.upload(Identifier.of(FishyFiesta.MOD_ID, "open_" + texture), TextureMap.texture(block).put(TextureKey.PARTICLE, Identifier.of(FishyFiesta.MOD_ID, "block/" + texture + "_particle")).put(TextureKey.TEXTURE, Identifier.of(FishyFiesta.MOD_ID, "block/" + texture)), blockStateModelGenerator.modelCollector);

        blockStateModelGenerator.registerParentedItemModel(block, model);
        blockStateModelGenerator.excludeFromSimpleItemModelGeneration(block);
        blockStateModelGenerator.blockStateCollector.accept(VariantsBlockStateSupplier.create(block)
                .coordinate(BlockStateVariantMap.create(Properties.OPEN)
                        .register(false, BlockStateVariant.create().put(VariantSettings.MODEL, model))
                        .register(true, BlockStateVariant.create().put(VariantSettings.MODEL, openModel))));
    }

    public void sideTopStairs(BlockStateModelGenerator blockStateModelGenerator, Block block, Identifier sideTexture, Identifier topTexture, Identifier bottomTexture) {
        TextureMap textures = new TextureMap().put(TextureKey.SIDE, sideTexture).put(TextureKey.TOP, topTexture).put(TextureKey.BOTTOM, bottomTexture);
        Identifier identifier = Models.INNER_STAIRS.upload(block, textures, blockStateModelGenerator.modelCollector);
        Identifier identifier2 = Models.STAIRS.upload(block, textures, blockStateModelGenerator.modelCollector);
        Identifier identifier3 = Models.OUTER_STAIRS.upload(block, textures, blockStateModelGenerator.modelCollector);
        blockStateModelGenerator.blockStateCollector.accept(BlockStateModelGenerator.createStairsBlockState(block, identifier, identifier2, identifier3));
        blockStateModelGenerator.registerParentedItemModel(block, identifier2);
    }

    public void sideTopSlab(BlockStateModelGenerator blockStateModelGenerator, Block block, Identifier sideTexture, Identifier topTexture, Identifier bottomTexture) {
        TextureMap textures = new TextureMap().put(TextureKey.SIDE, sideTexture).put(TextureKey.TOP, topTexture).put(TextureKey.BOTTOM, bottomTexture);
        Identifier identifier = Models.SLAB.upload(block, textures, blockStateModelGenerator.modelCollector);
        Identifier identifier2 = Models.SLAB_TOP.upload(block, textures, blockStateModelGenerator.modelCollector);
        Identifier identifier3 = Models.CUBE_BOTTOM_TOP.upload(Identifier.of(Registries.BLOCK.getId(block).getNamespace(), "block/" + Registries.BLOCK.getId(block).getPath() + "_double"), textures, blockStateModelGenerator.modelCollector);
        blockStateModelGenerator.blockStateCollector.accept(BlockStateModelGenerator.createSlabBlockState(block, identifier, identifier2, identifier3));
        blockStateModelGenerator.registerParentedItemModel(block, identifier);
    }

    public void sideTopWall(BlockStateModelGenerator blockStateModelGenerator, Block block, Identifier sideTexture, Identifier topTexture, Identifier bottomTexture) {
        TextureMap textures = new TextureMap().put(TextureKey.SIDE, sideTexture).put(TextureKey.TOP, topTexture).put(TextureKey.BOTTOM, bottomTexture);
        Identifier identifier = new Model(Optional.of(Identifier.of(FishyFiesta.MOD_ID, "block/template_wall_post_bottom_top")), Optional.of("_post"), TextureKey.SIDE, TextureKey.BOTTOM, TextureKey.TOP).upload(block, textures, blockStateModelGenerator.modelCollector);
        Identifier identifier2 = new Model(Optional.of(Identifier.of(FishyFiesta.MOD_ID, "block/template_wall_side_bottom_top")), Optional.of("_side"), TextureKey.SIDE, TextureKey.BOTTOM, TextureKey.TOP).upload(block, textures, blockStateModelGenerator.modelCollector);
        Identifier identifier3 = new Model(Optional.of(Identifier.of(FishyFiesta.MOD_ID, "block/template_wall_side_tall_bottom_top")), Optional.of("_side_tall"), TextureKey.SIDE, TextureKey.BOTTOM, TextureKey.TOP).upload(block, textures, blockStateModelGenerator.modelCollector);
        blockStateModelGenerator.blockStateCollector.accept(BlockStateModelGenerator.createWallBlockState(block, identifier, identifier2, identifier3));
        Identifier identifier4 = new Model(Optional.of(Identifier.of(FishyFiesta.MOD_ID, "block/wall_inventory_bottom_top")), Optional.of("_inventory"), TextureKey.SIDE, TextureKey.BOTTOM, TextureKey.TOP).upload(block, textures, blockStateModelGenerator.modelCollector);
        blockStateModelGenerator.registerParentedItemModel(block, identifier4);
    }
}
