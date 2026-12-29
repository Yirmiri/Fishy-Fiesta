package net.yirmiri.fishy_fiesta.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.yirmiri.fishy_fiesta.core.init.FFDamageTypes;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFEffects;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;
import org.apache.commons.lang3.StringUtils;

import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class FFLangProvider extends FabricLanguageProvider {
    public FFLangProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider provider, TranslationBuilder build) {
        for (DyeColor colors : DyeColor.values()) {
            String dyeString = StringUtils.capitalize(StringUtils.replace(StringUtils.replace(StringUtils.replace(colors.getName(),
                    "_", " "), "gray", "Gray"), "blue", "Blue"));

            build.add(FFBlocks.getDyedRiverRocks(colors.getId()).get(), dyeString + " River Rocks");
            build.add(FFBlocks.getDyedMucktuff(colors.getId()).get(), dyeString + " Mucktuff");
        }

        //MISC
        build.add("itemgroup.fishy_fiesta", "Fishy Fiesta");
        build.add("trim_pattern.fishy_fiesta.wave", "Wave Armor Trim");
        build.add("trim_pattern.fishy_fiesta.selene", "Selene Armor Trim");
        build.add("trim_pattern.fishy_fiesta.reef", "Reef Armor Trim");
        build.add("trim_material.fishy_fiesta.silver_pearl", "Silver Material");
        build.add("trim_material.fishy_fiesta.murky_pearl", "Murky Material");
        build.add("trim_material.fishy_fiesta.rose_pearl", "Rose Material");
        build.add("trim_material.fishy_fiesta.ilmenite", "Ilmenite Material");
        build.add("component.fishy_fiesta.uses_left", "Contents Left: %s / %s");
        build.add("component.fishy_fiesta.rod.upgrade", "Upgrade:");
        build.add("container.fishy_fiesta.angling_table", "Angling Table");
        build.add("container.fishy_fiesta.bottled_message.title", "Write Message");
        build.add("container.fishy_fiesta.bottled_message.write", "Finish");
        build.add("fishy_fiesta.april_fools.catch", "You caught %s (SIZE: 1)");
        build.add("fishy_fiesta.april_fools.bearer_of_bad_news", "i hate to be the bearer of bad news but this is a useless april fools item");

        //HOOKS
        build.add("component.fishy_fiesta.hook_type.iron", "Iron Hook");
        build.add("component.fishy_fiesta.hook_type.golden", "Golden Hook");
        build.add("component.fishy_fiesta.hook_type.copper", "Copper Hook");
        build.add("component.fishy_fiesta.hook_type.ilmenite", "Ilmenite Hook");
        build.add("component.fishy_fiesta.hook_type.antique", "Antique Hook");
        build.add("component.fishy_fiesta.hook_type.prismatic", "Steeltide Hook");
        build.add("component.fishy_fiesta.hook_type.obsidian", "Obsidian Hook");
        build.add("component.fishy_fiesta.hook_type.pearl", "Pearl Hook");
        build.add("component.fishy_fiesta.hook_type.debug", "Debug Hook");
        build.add("component.fishy_fiesta.hook_type.emerald", "Emerald Hook");

        //HOOK ATTRIBUTES
        String hook_effect = "component.fishy_fiesta.hook_effect.";
        build.add("item.modifiers.fishy_fiesta.fishing_hook", "Hook Properties:");
        build.add(hook_effect + "wip", "[under construction]");
        build.add(hook_effect + "no_effect", "no effect");
        build.add(hook_effect + "plus_catch_rate", "+%s%% Catch Rate");
        build.add(hook_effect + "minus_catch_rate", "-%s%% Catch Rate");
        build.add(hook_effect + "plus_luck", "+%s Fishing Luck");
        build.add(hook_effect + "minus_luck", "-%s Fishing Luck");
        build.add(hook_effect + "plus_lure", "+%s Fishing Lure");
        build.add(hook_effect + "minus_lure", "-%s Fishing Lure");
        build.add(hook_effect + "lavaproof", "Lavaproof");
        build.add(hook_effect + "vanilla_loot", "Default Fishing Loot");
        build.add(hook_effect + "bonus_item", "Bonus Item Chance");
        build.add(hook_effect + "bonus_night_crates", "Bonus Crates at Night");
        build.add(hook_effect + "bonus_exp", "Bonus Experience");
        build.add(hook_effect + "regeneration", "Health Regeneration");
        build.add(hook_effect + "low_spawns", "Wards Monsters");
        build.add(hook_effect + "skill_bonus", "Random Skill Hits");
        build.add(hook_effect + "skill_bonus2", "Successes Boosts Current Catch");

        //MOLDS
        build.add("component.fishy_fiesta.mold_type.sharp", "Shimmer");
        build.add("component.fishy_fiesta.mold_type.stage.sharp", "Shimmer Molding");
        build.add("component.fishy_fiesta.mold_type.clockwork", "Clockwork");
        build.add("component.fishy_fiesta.mold_type.stage.clockwork", "Clockwork Molding");
        build.add("component.fishy_fiesta.mold_type.radiant", "Radiant");
        build.add("component.fishy_fiesta.mold_type.stage.radiant", "Radiant Molding");
        build.add("component.fishy_fiesta.mold_type.anchor", "Anchor");
        build.add("component.fishy_fiesta.mold_type.stage.anchor", "Anchor Molding");
        build.add("component.fishy_fiesta.mold_type.vento", "Vento");
        build.add("component.fishy_fiesta.mold_type.stage.vento", "Vento Molding");

        //BLOCKS
        build.add(FFBlocks.RIVER_ROCKS.get(), "River Rocks");
        build.add(FFBlocks.BLUEPETRA.get(), "Bluepetra");
        build.add(FFBlocks.BLUEPETRA_STAIRS.get(), "Bluepetra Stairs");
        build.add(FFBlocks.BLUEPETRA_SLAB.get(), "Bluepetra Slab");
        build.add(FFBlocks.BLUEPETRA_WALL.get(), "Bluepetra Wall");
        build.add(FFBlocks.POLISHED_BLUEPETRA.get(), "Polished Bluepetra");
        build.add(FFBlocks.POLISHED_BLUEPETRA_STAIRS.get(), "Polished Bluepetra Stairs");
        build.add(FFBlocks.POLISHED_BLUEPETRA_SLAB.get(), "Polished Bluepetra Slab");
        build.add(FFBlocks.POLISHED_BLUEPETRA_WALL.get(), "Polished Bluepetra Wall");
        build.add(FFBlocks.BLUEPETRA_BRICKS.get(), "Bluepetra Bricks");
        build.add(FFBlocks.BLUEPETRA_BRICK_STAIRS.get(), "Bluepetra Brick Stairs");
        build.add(FFBlocks.BLUEPETRA_BRICK_SLAB.get(), "Bluepetra Brick Slab");
        build.add(FFBlocks.BLUEPETRA_BRICK_WALL.get(), "Bluepetra Brick Wall");
        build.add(FFBlocks.CLAM.get(), "Clam");
        build.add(FFBlocks.COLD_THERMOSLATE_VENT.get(), "Cold Thermoslate Vent");
        build.add(FFBlocks.COLD_THERMOSLATE.get(), "Cold Thermoslate");
        build.add(FFBlocks.COLD_THERMOSLATE_STAIRS.get(), "Cold Thermoslate Stairs");
        build.add(FFBlocks.COLD_THERMOSLATE_SLAB.get(), "Cold Thermoslate Slab");
        build.add(FFBlocks.COLD_THERMOSLATE_WALL.get(), "Cold Thermoslate Wall");
        build.add(FFBlocks.WARM_THERMOSLATE_VENT.get(), "Warm Thermoslate Vent");
        build.add(FFBlocks.WARM_THERMOSLATE.get(), "Warm Thermoslate");
        build.add(FFBlocks.WARM_THERMOSLATE_STAIRS.get(), "Warm Thermoslate Stairs");
        build.add(FFBlocks.WARM_THERMOSLATE_SLAB.get(), "Warm Thermoslate Slab");
        build.add(FFBlocks.WARM_THERMOSLATE_WALL.get(), "Warm Thermoslate Wall");
        build.add(FFBlocks.DUNE_SAND.get(), "Dune Sand");
        build.add(FFBlocks.DUNE_SAND_LAYER.get(), "Dune Sand Layer");
        build.add(FFBlocks.MOSSY_SANDSTONE.get(), "Mossy Sandstone");
        build.add(FFBlocks.MOSSY_CHISELED_SANDSTONE.get(), "Mossy Chiseled Sandstone");
        build.add(FFBlocks.CRACKED_BLUEPETRA_BRICKS.get(), "Cracked Bluepetra Bricks");
        build.add(FFBlocks.COLD_THERMOSLATE_BRICKS.get(), "Cold Thermoslate Bricks");
        build.add(FFBlocks.COLD_THERMOSLATE_BRICK_STAIRS.get(), "Cold Thermoslate Brick Stairs");
        build.add(FFBlocks.COLD_THERMOSLATE_BRICK_SLAB.get(), "Cold Thermoslate Brick Slab");
        build.add(FFBlocks.COLD_THERMOSLATE_BRICK_WALL.get(), "Cold Thermoslate Brick Wall");
        build.add(FFBlocks.WARM_THERMOSLATE_BRICKS.get(), "Warm Thermoslate Bricks");
        build.add(FFBlocks.WARM_THERMOSLATE_BRICK_STAIRS.get(), "Warm Thermoslate Brick Stairs");
        build.add(FFBlocks.WARM_THERMOSLATE_BRICK_SLAB.get(), "Warm Thermoslate Brick Slab");
        build.add(FFBlocks.WARM_THERMOSLATE_BRICK_WALL.get(), "Warm Thermoslate Brick Wall");
        build.add(FFBlocks.SILVER_PEARL_LANTERN.get(), "Silver Pearl Lantern");
        build.add(FFBlocks.MURKY_PEARL_LANTERN.get(), "Murky Pearl Lantern");
        build.add(FFBlocks.ROSE_PEARL_LANTERN.get(), "Rose Pearl Lantern");
        build.add(FFBlocks.SILVER_PEARL_BLOCK.get(), "Block of Silver Pearls");
        build.add(FFBlocks.MURKY_PEARL_BLOCK.get(), "Block of Murky Pearls");
        build.add(FFBlocks.ROSE_PEARL_BLOCK.get(), "Block of Rose Pearls");
        build.add(FFBlocks.PUFFER_BLOCK.get(), "Puffer Block");
        build.add(FFBlocks.CRATE.get(), "Crate");
        build.add(FFBlocks.MOSSY_CRATE.get(), "Mossy Crate");
        build.add(FFBlocks.CHAINED_CRATE.get(), "Chained Crate");
        build.add(FFBlocks.METAL_CRATE.get(), "Metal Crate");
        build.add(FFBlocks.MOSSY_METAL_CRATE.get(), "Mossy Metal Crate");
        build.add(FFBlocks.CHAINED_METAL_CRATE.get(), "Chained Metal Crate");
        build.add(FFBlocks.RUSTY_CRATE.get(), "Rusty Crate");
        build.add(FFBlocks.MOSSY_RUSTY_CRATE.get(), "Mossy Rusty Crate");
        build.add(FFBlocks.CHAINED_RUSTY_CRATE.get(), "Chained Rusty Crate");
        build.add(FFBlocks.COD_ROE.get(), "Cod Roe");
        build.add(FFBlocks.SALMON_ROE.get(), "Salmon Roe");
        build.add(FFBlocks.TROPICAL_FISH_ROE.get(), "Tropical Fish Roe");
        build.add(FFBlocks.PUFFERFISH_ROE.get(), "Pufferfish Roe");
        build.add(FFBlocks.MACKEREL_ROE.get(), "Mackerel Roe");
        build.add(FFBlocks.HERRING_ROE.get(), "Herring Roe");
        build.add(FFBlocks.RED_HERRING_ROE.get(), "Red Herring Roe");
        build.add(FFBlocks.GOLDFISH_ROE.get(), "Goldfish Roe");
        build.add(FFBlocks.SACABAMBASPIS_ROE.get(), "Sacabambaspis Roe");
        build.add(FFBlocks.ILMENITE_BLOCK.get(), "Block of Ilmenite");
        build.add(FFBlocks.ILMENITE_CHAIN.get(), "Ilmenite Chain");
        build.add(FFBlocks.RAW_ILMENITE_BLOCK.get(), "Block of Raw Ilmenite");
        build.add(FFBlocks.ILMENITE_ORE.get(), "Ilmenite Ore");
        build.add(FFBlocks.TEPID_TETRITE.get(), "Tepid Tetrite");
        build.add(FFBlocks.TEPID_TETRITE_STAIRS.get(), "Tepid Tetrite Stairs");
        build.add(FFBlocks.TEPID_TETRITE_SLAB.get(), "Tepid Tetrite Slab");
        build.add(FFBlocks.TEPID_TETRITE_WALL.get(), "Tepid Tetrite Wall");
        build.add(FFBlocks.SMOOTH_TEPID_TETRITE.get(), "Smooth Tepid Tetrite");
        build.add(FFBlocks.SMOOTH_TEPID_TETRITE_STAIRS.get(), "Smooth Tepid Tetrite Stairs");
        build.add(FFBlocks.SMOOTH_TEPID_TETRITE_SLAB.get(), "Smooth Tepid Tetrite Slab");
        build.add(FFBlocks.CLEMENT_TETRITE.get(), "Clement Tetrite");
        build.add(FFBlocks.CLEMENT_TETRITE_STAIRS.get(), "Clement Tetrite Stairs");
        build.add(FFBlocks.CLEMENT_TETRITE_SLAB.get(), "Clement Tetrite Slab");
        build.add(FFBlocks.CLEMENT_TETRITE_WALL.get(), "Clement Tetrite Wall");
        build.add(FFBlocks.SMOOTH_CLEMENT_TETRITE.get(), "Smooth Clement Tetrite");
        build.add(FFBlocks.SMOOTH_CLEMENT_TETRITE_STAIRS.get(), "Smooth Clement Tetrite Stairs");
        build.add(FFBlocks.SMOOTH_CLEMENT_TETRITE_SLAB.get(), "Smooth Clement Tetrite Slab");
        build.add(FFBlocks.ALGID_TETRITE.get(), "Algid Tetrite");
        build.add(FFBlocks.ALGID_TETRITE_STAIRS.get(), "Algid Tetrite Stairs");
        build.add(FFBlocks.ALGID_TETRITE_SLAB.get(), "Algid Tetrite Slab");
        build.add(FFBlocks.ALGID_TETRITE_WALL.get(), "Algid Tetrite Wall");
        build.add(FFBlocks.SMOOTH_ALGID_TETRITE.get(), "Smooth Algid Tetrite");
        build.add(FFBlocks.SMOOTH_ALGID_TETRITE_STAIRS.get(), "Smooth Algid Tetrite Stairs");
        build.add(FFBlocks.SMOOTH_ALGID_TETRITE_SLAB.get(), "Smooth Algid Tetrite Slab");
        build.add(FFBlocks.MURKY_TETRITE.get(), "Murky Tetrite");
        build.add(FFBlocks.MURKY_TETRITE_STAIRS.get(), "Murky Tetrite Stairs");
        build.add(FFBlocks.MURKY_TETRITE_SLAB.get(), "Murky Tetrite Slab");
        build.add(FFBlocks.MURKY_TETRITE_WALL.get(), "Murky Tetrite Wall");
        build.add(FFBlocks.SMOOTH_MURKY_TETRITE.get(), "Smooth Murky Tetrite");
        build.add(FFBlocks.SMOOTH_MURKY_TETRITE_STAIRS.get(), "Smooth Murky Tetrite Stairs");
        build.add(FFBlocks.SMOOTH_MURKY_TETRITE_SLAB.get(), "Smooth Murky Tetrite Slab");
        build.add(FFBlocks.FLOWER_CORAL_BLOCK.get(), "Flower Coral Block");
        build.add(FFBlocks.FLOWER_CORAL.get(), "Flower Coral");
        build.add(FFItems.FLOWER_CORAL_FAN.get(), "Flower Coral Fan");
        build.add(FFBlocks.DEAD_FLOWER_CORAL_BLOCK.get(), "Dead Flower Coral Block");
        build.add(FFBlocks.DEAD_FLOWER_CORAL.get(), "Dead Flower Coral");
        build.add(FFItems.DEAD_FLOWER_CORAL_FAN.get(), "Dead Flower Coral Fan");
        build.add(FFBlocks.PILLAR_CORAL_BLOCK.get(), "Pillar Coral Block");
        build.add(FFBlocks.PILLAR_CORAL.get(), "Pillar Coral");
        build.add(FFItems.PILLAR_CORAL_FAN.get(), "Pillar Coral Fan");
        build.add(FFBlocks.DEAD_PILLAR_CORAL_BLOCK.get(), "Dead Pillar Coral Block");
        build.add(FFBlocks.DEAD_PILLAR_CORAL.get(), "Dead Pillar Coral");
        build.add(FFItems.DEAD_PILLAR_CORAL_FAN.get(), "Dead Pillar Coral Fan");
        build.add(FFBlocks.HAMMER_CORAL_BLOCK.get(), "Hammer Coral Block");
        build.add(FFBlocks.HAMMER_CORAL.get(), "Hammer Coral");
        build.add(FFItems.HAMMER_CORAL_FAN.get(), "Hammer Coral Fan");
        build.add(FFBlocks.DEAD_HAMMER_CORAL_BLOCK.get(), "Dead Hammer Coral Block");
        build.add(FFBlocks.DEAD_HAMMER_CORAL.get(), "Dead Hammer Coral");
        build.add(FFItems.DEAD_HAMMER_CORAL_FAN.get(), "Dead Hammer Coral Fan");
        build.add(FFBlocks.LEAF_CORAL_BLOCK.get(), "Leaf Coral Block");
        build.add(FFBlocks.LEAF_CORAL.get(), "Leaf Coral");
        build.add(FFItems.LEAF_CORAL_FAN.get(), "Leaf Coral Fan");
        build.add(FFBlocks.DEAD_LEAF_CORAL_BLOCK.get(), "Dead Leaf Coral Block");
        build.add(FFBlocks.DEAD_LEAF_CORAL.get(), "Dead Leaf Coral");
        build.add(FFItems.DEAD_LEAF_CORAL_FAN.get(), "Dead Leaf Coral Fan");
        build.add(FFBlocks.SUN_CORAL_BLOCK.get(), "Sun Coral Block");
        build.add(FFBlocks.SUN_CORAL.get(), "Sun Coral");
        build.add(FFItems.SUN_CORAL_FAN.get(), "Sun Coral Fan");
        build.add(FFBlocks.DEAD_SUN_CORAL_BLOCK.get(), "Dead Sun Coral Block");
        build.add(FFBlocks.DEAD_SUN_CORAL.get(), "Dead Sun Coral");
        build.add(FFItems.DEAD_SUN_CORAL_FAN.get(), "Dead Sun Coral Fan");
        build.add(FFBlocks.VALVE.get(), "Valve");
        build.add(FFBlocks.ILMENITE_GRATE.get(), "Ilmenite Grate");
        build.add(FFBlocks.TETRA_ROE.get(), "Tetra Roe");
        build.add(FFBlocks.BARNACLES.get(), "Barnacles");
        build.add(FFBlocks.BASS_ROE.get(), "Bass Roe");
        build.add(FFBlocks.RED_SNAPPER_ROE.get(), "Red Snapper Roe");
        build.add(FFBlocks.AMEFISH_ROE.get(), "Amefish Roe");
        build.add(FFBlocks.CARP_ROE.get(), "Carp Roe");
        build.add(FFBlocks.SILVER_FISH_ROE.get(), "Silver Fish Roe");
        build.add(FFBlocks.SANDFISH_ROE.get(), "Sandfish Roe");
        build.add(FFBlocks.CARBONFIN_ROE.get(), "Carbonfin Roe");
        build.add(FFBlocks.SILVER_SEA_GLASS.get(), "Silver Sea Glass");
        build.add(FFBlocks.MURKY_SEA_GLASS.get(), "Murky Sea Glass");
        build.add(FFBlocks.ROSE_SEA_GLASS.get(), "Rose Sea Glass");
        build.add(FFBlocks.CLOUD_BLOCK.get(), "Cloud Block");
        build.add(FFBlocks.RAINY_CLOUD_BLOCK.get(), "Rainy Cloud Block");
        build.add(FFBlocks.STORMY_CLOUD_BLOCK.get(), "Stormy Cloud Block");
        build.add(FFBlocks.PINEAPPLE.get(), "Pineapple");
        build.add(FFBlocks.PINEAPPLE_CROWN.get(), "Pineapple Crown");
        build.add(FFBlocks.ILMENITE_BARS.get(), "Ilmenite Bars");
        //build.add(FFBlocks.ANGLING_TABLE.get(), "Angling Table");
        build.add(FFBlocks.CUT_ILMENITE.get(), "Cut Ilmenite");
        build.add(FFBlocks.CUT_ILMENITE_STAIRS.get(), "Cut Ilmenite Stairs");
        build.add(FFBlocks.CUT_ILMENITE_SLAB.get(), "Cut Ilmenite Slab");
        build.add(FFBlocks.PERCEPTIVE_PRESSURE_PLATE.get(), "Perceptive Pressure Plate");
        build.add(FFBlocks.ILMENITE_DOOR.get(), "Ilmenite Door");
        build.add(FFBlocks.ILMENITE_TRAPDOOR.get(), "Ilmenite Trapdoor");
        build.add(FFBlocks.ILMENITE_LADDER.get(), "Ilmenite Ladder");
        build.add(FFBlocks.ILMENITE_TILES.get(), "Ilmenite Tiles");
        build.add(FFBlocks.ILMENITE_TILE_STAIRS.get(), "Ilmenite Tile Stairs");
        build.add(FFBlocks.ILMENITE_TILE_SLAB.get(), "Ilmenite Tile Slab");
        build.add(FFBlocks.ILMENITE_PILLAR.get(), "Ilmenite Pillar");
        build.add(FFBlocks.ILMENITE_LAMP.get(), "Ilmenite Lamp");
        build.add(FFBlocks.ILMENITE_BRICKS.get(), "Ilmenite Bricks");
        build.add(FFBlocks.ILMENITE_BRICK_STAIRS.get(), "Ilmenite Brick Stairs");
        build.add(FFBlocks.ILMENITE_BRICK_SLAB.get(), "Ilmenite Brick Slab");
        build.add(FFBlocks.CHISELED_ILMENITE.get(), "Chiseled Ilmenite");
        //build.add(FFBlocks.SHOCKER.get(), "Shocker");
        build.add(FFBlocks.PRISTINE_PRISMARINE.get(), "Pristine Prismarine");
        build.add(FFBlocks.PRISTINE_PRISMARINE_STAIRS.get(), "Pristine Prismarine Stairs");
        build.add(FFBlocks.PRISTINE_PRISMARINE_SLAB.get(), "Pristine Prismarine Slab");
        build.add(FFBlocks.PRISMARINE_TILES.get(), "Prismarine Tiles");
        build.add(FFBlocks.PRISMARINE_TILE_STAIRS.get(), "Prismarine Tile Stairs");
        build.add(FFBlocks.PRISMARINE_TILE_SLAB.get(), "Prismarine Tile Slab");
        build.add(FFBlocks.PRISMARINE_TILE_WALL.get(), "Prismarine Tile Wall");
        build.add(FFBlocks.PRISTINE_DARK_PRISMARINE.get(), "Pristine Dark Prismarine");
        build.add(FFBlocks.PRISTINE_DARK_PRISMARINE_STAIRS.get(), "Pristine Dark Prismarine Stairs");
        build.add(FFBlocks.PRISTINE_DARK_PRISMARINE_SLAB.get(), "Pristine Dark Prismarine Slab");
        build.add(FFBlocks.DARK_PRISMARINE_TILES.get(), "Dark Prismarine Tiles");
        build.add(FFBlocks.DARK_PRISMARINE_TILE_STAIRS.get(), "Dark Prismarine Tile Stairs");
        build.add(FFBlocks.DARK_PRISMARINE_TILE_SLAB.get(), "Dark Prismarine Tile Slab");
        build.add(FFBlocks.DARK_PRISMARINE_TILE_WALL.get(), "Dark Prismarine Tile Wall");
        build.add(FFBlocks.DARK_PRISMARINE_BRICKS.get(), "Dark Prismarine Bricks");
        build.add(FFBlocks.DARK_PRISMARINE_BRICK_STAIRS.get(), "Dark Prismarine Brick Stairs");
        build.add(FFBlocks.DARK_PRISMARINE_BRICK_SLAB.get(), "Dark Prismarine Brick Slab");
        build.add(FFBlocks.CHISELED_PRISMARINE.get(), "Chiseled Prismarine");
        build.add(FFBlocks.CHISELED_DARK_PRISMARINE.get(), "Chiseled Dark Prismarine");
        build.add(FFBlocks.FISH_PLAQUE.get(), "Fish Plaque");
        build.add(FFBlocks.TILAPIA_ROE.get(), "Tilapia Roe");
        build.add(FFBlocks.DISTURBANCE_RAIL.get(), "Disturbance Rail");
        build.add(FFBlocks.MAGMAFIN_ROE.get(), "Magmafin Roe");
        build.add(FFBlocks.SLIMEFISH_ROE.get(), "Slimefish Roe");
        build.add(FFBlocks.CUMULONIMBASS_ROE.get(), "Cumulonimbass Roe");
        build.add(FFBlocks.STRATUSPAWN_ROE.get(), "Stratuspawn Roe");
        build.add(FFBlocks.FUR_BEARING_TROUT_ROE.get(), "Fur-Bearing Trout Roe");
        build.add(FFBlocks.SOLESTITE.get(), "Solestite");
        build.add(FFBlocks.SOLESTITE_STAIRS.get(), "Solestite Stairs");
        build.add(FFBlocks.SOLESTITE_SLAB.get(), "Solestite Slab");
        build.add(FFBlocks.SOLESTITE_WALL.get(), "Solestite Wall");
        build.add(FFBlocks.SOLESTITE_BRICKS.get(), "Solestite Bricks");
        build.add(FFBlocks.SOLESTITE_BRICK_STAIRS.get(), "Solestite Brick Stairs");
        build.add(FFBlocks.SOLESTITE_BRICK_SLAB.get(), "Solestite Brick Slab");
        build.add(FFBlocks.DARK_SOLESTITE.get(), "Dark Solestite");
        build.add(FFBlocks.DARK_SOLESTITE_STAIRS.get(), "Dark Solestite Stairs");
        build.add(FFBlocks.DARK_SOLESTITE_SLAB.get(), "Dark Solestite Slab");
        build.add(FFBlocks.PRISTINE_SOLESTITE.get(), "Pristine Solestite");
        build.add(FFBlocks.PRISTINE_SOLESTITE_STAIRS.get(), "Pristine Solestite Stairs");
        build.add(FFBlocks.PRISTINE_SOLESTITE_SLAB.get(), "Pristine Solestite Slab");
        build.add(FFBlocks.SOLESTITE_TILES.get(), "Solestite Tiles");
        build.add(FFBlocks.SOLESTITE_TILE_STAIRS.get(), "Solestite Tile Stairs");
        build.add(FFBlocks.SOLESTITE_TILE_SLAB.get(), "Solestite Tile Slab");
        build.add(FFBlocks.SOLESTITE_TILE_WALL.get(), "Solestite Tile Wall");
        build.add(FFBlocks.PRISTINE_DARK_SOLESTITE.get(), "Pristine Dark Solestite");
        build.add(FFBlocks.PRISTINE_DARK_SOLESTITE_STAIRS.get(), "Pristine Dark Solestite Stairs");
        build.add(FFBlocks.PRISTINE_DARK_SOLESTITE_SLAB.get(), "Pristine Dark Solestite Slab");
        build.add(FFBlocks.DARK_SOLESTITE_TILES.get(), "Dark Solestite Tiles");
        build.add(FFBlocks.DARK_SOLESTITE_TILE_STAIRS.get(), "Dark Solestite Tile Stairs");
        build.add(FFBlocks.DARK_SOLESTITE_TILE_SLAB.get(), "Dark Solestite Tile Slab");
        build.add(FFBlocks.DARK_SOLESTITE_TILE_WALL.get(), "Dark Solestite Tile Wall");
        build.add(FFBlocks.DARK_SOLESTITE_BRICKS.get(), "Dark Solestite Bricks");
        build.add(FFBlocks.DARK_SOLESTITE_BRICK_STAIRS.get(), "Dark Solestite Brick Stairs");
        build.add(FFBlocks.DARK_SOLESTITE_BRICK_SLAB.get(), "Dark Solestite Brick Slab");
        build.add(FFBlocks.CHISELED_SOLESTITE.get(), "Chiseled Solestite");
        build.add(FFBlocks.CHISELED_DARK_SOLESTITE.get(), "Chiseled Dark Solestite");
        build.add(FFBlocks.MUCKTUFF.get(), "Mucktuff");
        build.add(FFBlocks.BOLSTERED_SCAFFOLDING.get(), "Bolstered Scaffolding");
        build.add(FFBlocks.PITCH_BLOCK.get(), "Pitch Block");
        build.add(FFBlocks.PITCH_BRICKS.get(), "Pitch Bricks");
        build.add(FFBlocks.PITCH_BRICK_STAIRS.get(), "Pitch Brick Stairs");
        build.add(FFBlocks.PITCH_BRICK_SLAB.get(), "Pitch Brick Slab");
        build.add(FFBlocks.VIOLA_BELLS.get(), "Viola Bells");
        build.add(FFBlocks.BROMELIAD.get(), "Bromeliad");
        build.add(FFBlocks.SCARLET_ROTALA.get(), "Scarlet Rotala");
//        build.add(FFBlocks.SCARLET_SEAGRASS.get(), "Scarlet Seagrass");
//        build.add(FFBlocks.TALL_SCARLET_SEAGRASS.get(), "Tall Scarlet Seagrass");
//        build.add(FFBlocks.SCARLET_MOSS_BLOCK.get(), "Scarlet Moss Block");
//        build.add(FFBlocks.SCARLET_MOSS_CARPET.get(), "Scarlet Moss Carpet");
//        build.add(FFBlocks.SCARLET_KELP.get(), "Scarlet Kelp");
//        build.add(FFBlocks.SCARLET_KELP_PLANT.get(), "Scarlet Kelp Plant");
        //build.add(FFBlocks.MYCELIUM_INCLINATA.get(), "Mycelium Inclinata");
        build.add(FFBlocks.SOL_LANTERN.get(), "Sol Lantern");

        //ITEMS
        build.add(FFItems.RAW_ILMENITE.get(), "Raw Ilmenite");
        build.add(FFItems.ILMENITE_INGOT.get(), "Ilmenite Ingot");
        build.add(FFItems.ILMENITE_NUGGET.get(), "Ilmenite Nugget");
        build.add(FFItems.COOKED_ROE.get(), "Cooked Roe");
        build.add(FFItems.MEANDER_BANNER_PATTERN.get(), "Banner Pattern");
        build.add(FFItems.LUNARY_BANNER_PATTERN.get(), "Banner Pattern");
        build.add(FFItems.UNIVERSE_BANNER_PATTERN.get(), "Banner Pattern");
        build.add(FFItems.CROWN.get(), "Crown");
        build.add(FFItems.MACKEREL.get(), "Raw Mackerel");
        build.add(FFItems.COOKED_MACKEREL.get(), "Cooked Mackerel");
        build.add(FFItems.MACKEREL_BUCKET.get(), "Bucket of Mackerel");
        build.add(FFItems.MACKEREL_SPAWN_EGG.get(), "Mackerel Spawn Egg");
        build.add(FFItems.SILVER_PEARL.get(), "Silver Pearl");
        build.add(FFItems.MURKY_PEARL.get(), "Murky Pearl");
        build.add(FFItems.ROSE_PEARL.get(), "Rose Pearl");
        build.add(FFItems.COOKED_SILVER_FISH.get(), "Cooked Silver Fish");
        build.add(FFItems.COOKED_SACABAMBASPIS.get(), "Cooked Sacabambaspis");
        build.add(FFItems.SACABAMBASPIS.get(), "Raw Sacabambaspis");
        build.add(FFItems.SACABAMBASPIS_BUCKET.get(), "Bucket of Sacabambaspis");
        build.add(FFItems.SACABAMBASPIS_SPAWN_EGG.get(), "Sacabambaspis Spawn Egg");
        build.add(FFItems.GOLDFISH.get(), "Raw Goldfish");
        build.add(FFItems.COOKED_GOLDFISH.get(), "Cooked Goldfish");
        build.add(FFItems.GOLDFISH_BUCKET.get(), "Bucket of Goldfish");
        build.add(FFItems.GOLDFISH_SPAWN_EGG.get(), "Goldfish Spawn Egg");
        build.add(FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE.get(), "Smithing Template");
        build.add(FFItems.SELENE_ARMOR_TRIM_SMITHING_TEMPLATE.get(), "Smithing Template");
        build.add(FFItems.REEF_ARMOR_TRIM_SMITHING_TEMPLATE.get(), "Smithing Template");
        build.add(FFItems.ILMENITE_BUCKET.get(), "Ilmenite Bucket");
        build.add(FFItems.ILMENITE_WATER_BUCKET.get(), "Ilmenite Water Bucket");
        build.add(FFItems.ILMENITE_LAVA_BUCKET.get(), "Ilmenite Lava Bucket");
        build.add(FFItems.ILMENITE_POWDER_SNOW_BUCKET.get(), "Ilmenite Powder Snow Bucket");
        build.add(FFItems.ILMENITE_MILK_BUCKET.get(), "Ilmenite Milk Bucket");
        build.add(FFItems.STEELTIDE_MATTOCK.get(), "Steeltide Mattock");
        build.add(FFItems.TETRA.get(), "Raw Tetra");
        build.add(FFItems.COOKED_TETRA.get(), "Cooked Tetra");
        build.add(FFItems.TETRA_BUCKET.get(), "Bucket of Tetra");
        build.add(FFItems.TETRA_SPAWN_EGG.get(), "Tetra Spawn Egg");
        build.add(FFItems.IRON_HOOK.get(), "Iron Hook");
        build.add(FFItems.GOLDEN_HOOK.get(), "Golden Hook");
        build.add(FFItems.ILMENITE_HOOK.get(), "Ilmenite Hook");
        build.add(FFItems.OBSIDIAN_HOOK.get(), "Obsidian Hook");
        build.add(FFItems.STEELTIDE_HOOK.get(), "Steeltide Hook");
        build.add(FFItems.ANTIQUE_HOOK.get(), "Antique Hook");
        build.add(FFItems.SHARP_MOLDING_TEMPLATE.get(), "Molding Template");
        build.add(FFItems.CLOCKWORK_MOLDING_TEMPLATE.get(), "Molding Template");
        build.add(FFItems.RADIANT_MOLDING_TEMPLATE.get(), "Molding Template");
        build.add(FFItems.ANCHOR_MOLDING_TEMPLATE.get(), "Molding Template");
        build.add(FFItems.VENTO_MOLDING_TEMPLATE.get(), "Molding Template");
        build.add(FFItems.COPPER_HOOK.get(), "Copper Hook");
        build.add(FFItems.PEARL_HOOK.get(), "Pearl Hook");
        build.add(FFItems.BASS.get(), "Raw Bass");
        build.add(FFItems.COOKED_BASS.get(), "Cooked Bass");
        build.add(FFItems.BASS_BUCKET.get(), "Bucket of Bass");
        build.add(FFItems.BASS_SPAWN_EGG.get(), "Bass Spawn Egg");
        build.add(FFItems.RED_SNAPPER.get(), "Raw Red Snapper");
        build.add(FFItems.COOKED_RED_SNAPPER.get(), "Cooked Red Snapper");
        build.add(FFItems.RED_SNAPPER_BUCKET.get(), "Bucket of Red Snapper");
        build.add(FFItems.RED_SNAPPER_SPAWN_EGG.get(), "Red Snapper Spawn Egg");
        build.add(FFItems.CARBONFIN.get(), "Carbonfin");
        build.add(FFItems.CARBONFIN_BUCKET.get(), "Bucket of Carbonfin");
        build.add(FFItems.CARBONFIN_SPAWN_EGG.get(), "Carbonfin Spawn Egg");
        build.add(FFItems.SILVER_FISH.get(), "Raw Silver Fish");
        build.add(FFItems.SILVER_FISH_BUCKET.get(), "Bucket of Silver Fish");
        build.add(FFItems.SILVER_FISH_SPAWN_EGG.get(), "Silver Fish Spawn Egg");
        build.add(FFItems.AMEFISH.get(), "Amefish");
        build.add(FFItems.AMEFISH_BUCKET.get(), "Bucket of Amefish");
        build.add(FFItems.AMEFISH_SPAWN_EGG.get(), "Amefish Spawn Egg");
        build.add(FFItems.CARP.get(), "Raw Carp");
        build.add(FFItems.COOKED_CARP.get(), "Cooked Carp");
        build.add(FFItems.CARP_BUCKET.get(), "Bucket of Carp");
        build.add(FFItems.CARP_SPAWN_EGG.get(), "Carp Spawn Egg");
        build.add(FFItems.SANDFISH.get(), "Sandfish");
        build.add(FFItems.COOKED_SANDFISH.get(), "Cooked Sandfish");
        build.add(FFItems.SANDFISH_BUCKET.get(), "Bucket of Sandfish");
        build.add(FFItems.SANDFISH_SPAWN_EGG.get(), "Sandfish Spawn Egg");
//        build.add(FFItems.DRZEUS.get(), "Dr. Zeus");
//        build.add(FFItems.DRZEUS_BUCKET.get(), "Bucket of Dr. Zeus");
//        build.add(FFItems.DRZEUS_SPAWN_EGG.get(), "Dr. Zeus Spawn Egg");
        build.add(FFItems.DEBUG_HOOK.get(), "Debug Hook");
        build.add(FFItems.KINDLEFIN.get(), "Kindlefin");
        build.add(FFItems.PINEAPPLE_SLICE.get(), "Pineapple Slice");
        build.add(FFItems.WAVETIDE_POTTERY_SHERD.get(), "Wavetide Pottery Sherd");
        build.add(FFItems.CELESTIAL_POTTERY_SHERD.get(), "Celestial Pottery Sherd");
        build.add(FFItems.SEA_OTTER_SPAWN_EGG.get(), "Sea Otter Spawn Egg");
        build.add(FFItems.SEA_URCHIN_SPAWN_EGG.get(), "Sea Urchin Spawn Egg");
        build.add(FFItems.SEA_URCHIN_BUCKET.get(), "Bucket of Sea Urchin");
        build.add(FFItems.SILVER_KEY.get(), "Silver Key");
        build.add(FFItems.MURKY_KEY.get(), "Murky Key");
        build.add(FFItems.ROSE_KEY.get(), "Rose Key");
        build.add(FFItems.MOON_DIAL.get(), "Moon Dial");
        build.add(FFItems.ICON_ITEM.get(), "Icon Item");
        build.add(FFItems.MESSAGE_IN_A_BOTTLE.get(), "Message in a Bottle");
        build.add(FFItems.BOTTLED_MESSAGE.get(), "Bottled Message");
        build.add(FFItems.EMERALD_HOOK.get(), "Emerald Hook");
        build.add(FFItems.MAGMAFIN.get(), "Magmafin");
        build.add(FFItems.ANIMA_SOLA.get(), "Anima Sola");
        build.add(FFItems.QUARTZFIN.get(), "Quartzfin");
        build.add(FFItems.BONE_FISH.get(), "Bone Fish");
        build.add(FFItems.NOVAJELLY.get(), "Novajelly");
        build.add(FFItems.NOVAJELLY_TORCH.get(), "Novajelly Torch");
        build.add(FFBlocks.NOVAJELLY_CANDLE.get(), "Novajelly Candle");
        build.add(FFItems.NOVAJELLY_SPAWN_EGG.get(), "Novajelly Spawn Egg");
        build.add(FFItems.NOVAJELLY_BUCKET.get(), "Bucket of Novajelly");
        build.add(FFItems.NOVAJELLY_ARROW.get(), "Novajelly Arrow");
        build.add(FFItems.ILMENITE_ARROW.get(), "Ilmenite Arrow");
        build.add(FFItems.TILAPIA.get(), "Raw Tilapia");
        build.add(FFItems.COOKED_TILAPIA.get(), "Cooked Tilapia");
        build.add(FFItems.TILAPIA_BUCKET.get(), "Bucket of Tilapia");
        build.add(FFItems.TILAPIA_SPAWN_EGG.get(), "Tilapia Spawn Egg");
        build.add(FFItems.MAGMAFIN_BUCKET.get(), "Bucket of Magmafin");
        build.add(FFItems.MAGMAFIN_SPAWN_EGG.get(), "Magmafin Spawn Egg");
        build.add(FFItems.SLIMEFISH.get(), "Slimefish");
        build.add(FFItems.SLIMEFISH_BUCKET.get(), "Bucket of Slimefish");
        build.add(FFItems.SLIMEFISH_SPAWN_EGG.get(), "Slimefish Spawn Egg");
        build.add(FFItems.STRATUSPAWN.get(), "Stratuspawn");
        build.add(FFItems.STRATUSPAWN_BUCKET.get(), "Bucket of Stratuspawn");
        build.add(FFItems.STRATUSPAWN_SPAWN_EGG.get(), "Stratuspawn Spawn Egg");
        build.add(FFItems.CUMULONIMBASS.get(), "Cumulonimbass");
        build.add(FFItems.CUMULONIMBASS_BUCKET.get(), "Bucket of Cumulonimbass");
        build.add(FFItems.CUMULONIMBASS_SPAWN_EGG.get(), "Cumulonimbass Spawn Egg");
        build.add(FFItems.GET_BAITED.get(), "Bait(ed You)");
        build.add(FFItems.SOLESTITE_SHARD.get(), "Solestite Shard");
        build.add(FFItems.ILMENITE_SWORD.get(), "Ilmenite Sword");
        build.add(FFItems.ILMENITE_PICKAXE.get(), "Ilmenite Pickaxe");
        build.add(FFItems.ILMENITE_AXE.get(), "Ilmenite Axe");
        build.add(FFItems.ILMENITE_SHOVEL.get(), "Ilmenite Shovel");
        build.add(FFItems.ILMENITE_HOE.get(), "Ilmenite Hoe");
        build.add(FFItems.ILMENITE_BOOTS.get(), "Ilmenite Treads");
//        build.add(FFItems.ILMENITE_LEGGINGS.get(), "Ilmenite Leggings");
//        build.add(FFItems.ILMENITE_CHESTPLATE.get(), "Ilmenite Chestplate");
//        build.add(FFItems.ILMENITE_HELMET.get(), "Ilmenite Helmet");
        build.add(FFItems.FUR_BEARING_TROUT.get(), "Raw Fur-Bearing Trout");
        build.add(FFItems.COOKED_FUR_BEARING_TROUT.get(), "Cooked Fur-Bearing Trout");
        build.add(FFItems.FUR_BEARING_TROUT_BUCKET.get(), "Bucket of Fur-Bearing Trout");
        build.add(FFItems.FUR_BEARING_TROUT_SPAWN_EGG.get(), "Fur-Bearing Trout Spawn Egg");
//        build.add(FFItems.SWORDFISH.get(), "Swordfish");
//        build.add(FFItems.SWORDFISH_BUCKET.get(), "Bucket of Swordfish");
//        build.add(FFItems.SWORDFISH_SPAWN_EGG.get(), "Swordfish Spawn Egg");
        build.add(FFItems.HERRING.get(), "Raw Herring");
        build.add(FFItems.COOKED_HERRING.get(), "Cooked Herring");
        build.add(FFItems.HERRING_BUCKET.get(), "Bucket of Herring");
        build.add(FFItems.HERRING_SPAWN_EGG.get(), "Herring Spawn Egg");
        build.add(FFItems.RED_HERRING.get(), "Red Herring");
        build.add(FFItems.RED_HERRING_BUCKET.get(), "Bucket of Red Herring");
        build.add(FFItems.RED_HERRING_SPAWN_EGG.get(), "Red Herring Spawn Egg");
        build.add(FFItems.MUSIC_DISC_CHA.get(), "Music Disc");
        build.add("item.fishy_fiesta.music_disc_cha.desc", "Artyrian - Cha");
        //build.add(FFItems.MUSIC_DISC_PROPEL.get(), "Music Disc");
        build.add("item.fishy_fiesta.music_disc_propel.desc", "Artyrian - Propel");
        build.add(FFItems.MUSIC_DISC_PUFFER.get(), "Music Disc");
        build.add("item.fishy_fiesta.music_disc_puffer.desc", "MistyRockandRoll - Puffer");
        build.add(FFItems.AMBIENCE_DISC_SIREN.get(), "Ambience Disc");
        build.add("item.fishy_fiesta.ambience_disc_siren.desc", "Artyrian - Siren");
        build.add(FFItems.AMBIENCE_DISC_ARRHYTHMIA.get(), "Ambience Disc");
        build.add("item.fishy_fiesta.ambience_disc_arrhythmia.desc", "Artyrian - Arrhythmia");
        build.add(FFItems.RAINBOW_TROUT.get(), "Rainbow Trout");
        build.add(FFItems.RAINBOW_TROUT_BUCKET.get(), "Bucket of Rainbow Trout");
        build.add(FFItems.RAINBOW_TROUT_SPAWN_EGG.get(), "Rainbow Trout Spawn Egg");
        build.add(FFItems.PARROTFISH.get(), "Parrotfish");
        build.add(FFItems.PARROTFISH_BUCKET.get(), "Bucket of Parrotfish");
        build.add(FFItems.PARROTFISH_SPAWN_EGG.get(), "Parrotfish Spawn Egg");
        build.add(FFItems.BLUEGILL.get(), "Raw Bluegill");
        build.add(FFItems.COOKED_BLUEGILL.get(), "Cooked Bluegill");
        build.add(FFItems.BLUEGILL_BUCKET.get(), "Bucket of Bluegill");
        build.add(FFItems.BLUEGILL_SPAWN_EGG.get(), "Bluegill Spawn Egg");
        build.add(FFItems.CROWNFISH.get(), "Crownfish");
        build.add(FFItems.CROWNFISH_BUCKET.get(), "Bucket of Crownfish");
        build.add(FFItems.CROWNFISH_SPAWN_EGG.get(), "Crownfish Spawn Egg");
        build.add(FFItems.RAZORBACK.get(), "Raw Razorback");
        build.add(FFItems.COOKED_RAZORBACK.get(), "Cooked Razorback");
        build.add(FFItems.RAZORBACK_BUCKET.get(), "Bucket of Razorback");
        build.add(FFItems.RAZORBACK_SPAWN_EGG.get(), "Razorback Spawn Egg");
        build.add(FFItems.OARFISH_SPAWN_EGG.get(), "Oarfish Spawn Egg");

        //ENTITIES
        build.add("entity.fishy_fiesta.mackerel", "Mackerel");
        build.add("entity.fishy_fiesta.sacabambaspis", "Sacabambaspis");
        build.add("entity.fishy_fiesta.goldfish", "Goldfish");
        build.add("entity.fishy_fiesta.tetra", "Tetra");
        build.add("entity.fishy_fiesta.bass", "Bass");
        build.add("entity.fishy_fiesta.red_snapper", "Red Snapper");
        build.add("entity.fishy_fiesta.carbonfin", "Carbonfin");
        build.add("entity.fishy_fiesta.amefish", "Amefish");
        build.add("entity.fishy_fiesta.carp", "Carp");
        build.add("entity.fishy_fiesta.sandfish", "Sandfish");
        build.add("entity.fishy_fiesta.sea_otter", "Sea Otter");
        build.add("entity.fishy_fiesta.sea_urchin", "Sea Urchin");
        build.add("entity.fishy_fiesta.novajelly", "Novajelly");
        build.add("entity.fishy_fiesta.silver_fish", "Silver Fish");
        build.add("entity.fishy_fiesta.pineapple", "Heat-Seeking Pineapple");
        build.add("entity.fishy_fiesta.novajelly_arrow", "Zapping Arrow");
        build.add("entity.fishy_fiesta.ilmenite_arrow", "Ilmenite Arrow");
        build.add("entity.fishy_fiesta.tilapia", "Tilapia");
        build.add("entity.fishy_fiesta.magmafin", "Magmafin");
        build.add("entity.fishy_fiesta.slimefish", "Slimefish");
        build.add("entity.fishy_fiesta.stratuspawn", "Stratuspawn");
        build.add("entity.fishy_fiesta.cumulonimbass", "Cumulonimbass");
        build.add("entity.fishy_fiesta.fur_bearing_trout", "Fur-Bearing Trout");
        build.add("entity.fishy_fiesta.swordfish", "Swordfish");
        build.add("entity.fishy_fiesta.herring", "Herring");
        build.add("entity.fishy_fiesta.red_herring", "Red Herring");
        build.add("entity.fishy_fiesta.rainbow_trout", "Rainbow Trout");
        build.add("entity.fishy_fiesta.parrotfish", "Parrotfish");
        build.add("entity.fishy_fiesta.bluegill", "Bluegill");
        build.add("entity.fishy_fiesta.crownfish", "Crownfish");
        build.add("entity.fishy_fiesta.razorback", "Razorback");
        build.add("entity.fishy_fiesta.oarfish", "Oarfish");

        //BIOMES
        build.add("biome.fishy_fiesta.brinelands", "Brinelands");
        build.add("biome.fishy_fiesta.dunes", "Dunes");
        build.add("biome.fishy_fiesta.scarlet_shallows", "Scarlet Shallows");
        build.add("biome.fishy_fiesta.deep_end", "Deep End");
        build.add("biome.fishy_fiesta.prismatic_cove", "Prismatic Cove");

        //EFFECTS
        build.add(FFEffects.WARDING.value(), "Warding");
        build.add("effect.fishy_fiesta.warding.description", "Disables enemies from spawning in a radius around the player.");
        build.add(FFEffects.IRON_LUNG.value(), "Iron Lung");
        build.add("effect.fishy_fiesta.iron_lung.description", "Improves breathing and movement while underwater.");
        build.add(FFEffects.CATCH_BOOST.value(), "Catch Boost");
        build.add("effect.fishy_fiesta.catch_boost.description", "Increases luck and lure of the user.");
//        build.add(FFEffects.SHUDDERING.value(), "Shuddering");
//        build.add("effect.fishy_fiesta.shuddering.description", "Immobilizes and disables usage of items from the user.");

        //DAMAGE
        addDamage(build, FFDamageTypes.CLAM_BITE, "%1$s had their hand bitten off by Clam",
                "%2$s watched %1$s get their hand bitten off by Clam");
        addDamage(build, FFDamageTypes.PINEAPPLE, "%1$s was made into a fruit salad",
                "%1$s was made into a fruit salad just for %2$s");
        addDamage(build, FFDamageTypes.SHOCK, "%1$s was zapped into a smouldering pile of ash",
                "%2$s watched as %1$s was zapped into a smouldering pile of ash");

        //WEIGHTS
        build.add("item.minecraft.cod.ff_weight", "16lbs");
        build.add("item.minecraft.salmon.ff_weight", "12lbs");
        build.add("item.minecraft.tropical_fish.ff_weight", "0.2lbs");
        build.add("item.minecraft.pufferfish.ff_weight", "8lbs");
        build.add("item.fishy_fiesta.mackerel.ff_weight", "3lbs");
        build.add("item.fishy_fiesta.goldfish.ff_weight", "the weight of the world lbs");
        build.add("item.fishy_fiesta.bass.ff_weight", "5lbs");
        build.add("item.fishy_fiesta.carp.ff_weight", "15lbs");
        build.add("item.fishy_fiesta.tetra.ff_weight", "0.1lbs");
        build.add("item.fishy_fiesta.tilapia.ff_weight", "3lbs");
        build.add("item.fishy_fiesta.sandfish.ff_weight", "0.1lbs");
        build.add("item.fishy_fiesta.sacabambaspis.ff_weight", "1lbs");
        build.add("item.fishy_fiesta.silver_fish.ff_weight", "0.6lbs");
        build.add("item.fishy_fiesta.carbonfin.ff_weight", "20lbs");
        build.add("item.fishy_fiesta.amefish.ff_weight", "9lbs");
        build.add("item.fishy_fiesta.slimefish.ff_weight", "2lbs");
        build.add("item.fishy_fiesta.stratuspawn.ff_weight", "0.1lbs");
        build.add("item.fishy_fiesta.cumulonimbass.ff_weight", "0.5lbs");
        build.add("item.fishy_fiesta.bone_fish.ff_weight", "6lbs");
        build.add("item.fishy_fiesta.kindlefin.ff_weight", "12lbs");
        build.add("item.fishy_fiesta.quartzfin.ff_weight", "9lbs");
        build.add("item.fishy_fiesta.magmafin.ff_weight", "7lbs");
        build.add("item.fishy_fiesta.anima_sola.ff_weight", "9lbs");
        build.add("item.fishy_fiesta.fur_bearing_trout.ff_weight", "17lbs");
        build.add("item.fishy_fiesta.swordfish.ff_weight", "97lbs");
        build.add("item.fishy_fiesta.herring.ff_weight", "1lbs");
        build.add("item.fishy_fiesta.red_herring.ff_weight", "1lbs");
        build.add("item.fishy_fiesta.rainbow_trout.ff_weight", "4lbs");
        build.add("item.fishy_fiesta.parrotfish.ff_weight", "6lbs");
        build.add("item.fishy_fiesta.bluegill.ff_weight", "0.5lbs");
        build.add("item.fishy_fiesta.crownfish.ff_weight", "27lbs");
        build.add("item.fishy_fiesta.razorback.ff_weight", "6lbs");

        //SUBTITLES
        build.add("subtitles.block.puffer_block.burp", "Puffer Block burps");
        build.add("sounds.frontiers.bottled_message.splash", "Bottled Message deposits");

        //ADVANCEMENTS
        build.add("advancement.fishy_fiesta.root", "Fishy Fiesta");
        build.add("advancement.fishy_fiesta.root.desc", "Teach a fisher to fish and you feed them for a lifetime");

        build.add("advancement.fishy_fiesta.obtain_ilmenite", "The Metal of the Sea");
        build.add("advancement.fishy_fiesta.obtain_ilmenite.desc", "Acquire an Ilmenite Ingot, a lightweight and resistant metal used for sea applications");

        build.add("advancement.fishy_fiesta.obtain_ilmenite_boots", "Walk Like an Egyptian");
        build.add("advancement.fishy_fiesta.obtain_ilmenite_boots.desc", "Craft ilmenite treads, a lightweight set of boots that increases movement and swimming speed");

        build.add("advancement.fishy_fiesta.use_anchor", "20,000 Leagues Under the Sea");
        build.add("advancement.fishy_fiesta.use_anchor.desc", "Use an anchor, a heavy tool that is used to walk amongst the sea floor");

        build.add("advancement.fishy_fiesta.obtain_all_pearls", "A Glimmer in the Dark");
        build.add("advancement.fishy_fiesta.obtain_all_pearls.desc", "Attain each of the pearls, precious gemstones with a deep connection to the moon");

        build.add("advancement.fishy_fiesta.open_crate", "Handle with Care");
        build.add("advancement.fishy_fiesta.open_crate.desc", "Tear open a crate with an axe, a rare treasure fished from the ocean");

        build.add("advancement.fishy_fiesta.obtain_steeltide_mattock", "Refracting Radiance");
        build.add("advancement.fishy_fiesta.obtain_steeltide_mattock.desc", "Reclaim a steeltide mattock from a crate, a multitool with a blade so sharp it slices through water");

        build.add("advancement.fishy_fiesta.fill_ilmenite_bucket", "It's More Efficient That Way");
        build.add("advancement.fishy_fiesta.fill_ilmenite_bucket.desc", "Fill an Ilmenite Bucket all the way to the point it peeks just over the brim");

        build.add("advancement.fishy_fiesta.hatch_roe", "How Roe-mantic");
        build.add("advancement.fishy_fiesta.hatch_roe.desc", "Hatch fish from roe");

        build.add("advancement.fishy_fiesta.obtain_all_fish", "We're Gonna Need a Bigger Rod");
        build.add("advancement.fishy_fiesta.obtain_all_fish.desc", "Fish up every fish that a fisherman could fish up");

        build.add("advancement.fishy_fiesta.apply_hook", "Hooked on a Feeling");
        build.add("advancement.fishy_fiesta.apply_hook.desc", "Upgrade a Fishing Rod by applying any hook to it");

        build.add("advancement.fishy_fiesta.double_fish", "One Fish Two Fish");
        build.add("advancement.fishy_fiesta.double_fish.desc", "Reel in an additional item using a Steeltide Hook");

        build.add("advancement.fishy_fiesta.apply_mold", "Plastic Hammer");
        build.add("advancement.fishy_fiesta.apply_mold.desc", "Personalize a stick held tool by applying any mold to it");

        build.add("advancement.fishy_fiesta.obtain_all_molds", "I Will Trust the Artist Molding Me");
        build.add("advancement.fishy_fiesta.obtain_all_molds.desc", "Obtain all molding templates");

        build.add("advancement.fishy_fiesta.open_rusty_crate", "...Another Fisher's Treasure");
        build.add("advancement.fishy_fiesta.open_rusty_crate.desc", "Tear open a Rusty Crate with a pickaxe, a rare treasure fished from the Nether's lava sea");

        build.add("advancement.fishy_fiesta.interact_clam", "Don't Be Shellfish");
        build.add("advancement.fishy_fiesta.interact_clam.desc", "Sneak up to a Clam and take it's pearl which it forms while in water at night");

        build.add("advancement.fishy_fiesta.obtain_any_cloud", "Living on Cloud Nine");
        build.add("advancement.fishy_fiesta.obtain_any_cloud.desc", "Reel in any Cloud Block from sky fishing");

        build.add("advancement.fishy_fiesta.lava_fishing", "Hot Reels");
        build.add("advancement.fishy_fiesta.lava_fishing.desc", "Attain an Obsidian Hook to catch fish in molten lava");

        build.add("advancement.fishy_fiesta.ilmenite_golem", "Do Golems Dream of Eternal Sleep?");
        build.add("advancement.fishy_fiesta.ilmenite_golem.desc", "Construct an Ilmenite Golem from ilmenite and a pumpkin");

        build.add("advancement.fishy_fiesta.novajelly", "Bioshock");
        build.add("advancement.fishy_fiesta.novajelly.desc", "Kill a Novajelly and obtain its shocking, glowing essence");

        build.add("advancement.fishy_fiesta.fish_plaque", "Today is a Good Morning");
        build.add("advancement.fishy_fiesta.fish_plaque.desc", "Display a catch on a Fish Plaque");

        build.add("advancement.fishy_fiesta.disturbance_rail", "Locked In");
        build.add("advancement.fishy_fiesta.disturbance_rail.desc", "Ride over a powered Disturbance Rail to shock a Minecart in place");

        build.add("advancement.fishy_fiesta.red_herring", "It's a Red Herring!");
        build.add("advancement.fishy_fiesta.red_herring.desc", "Open the language file and looked at this language key");

        build.add("advancement.fishy_fiesta.catch_bottled_message", "I'll Send an SOS to the World");
        build.add("advancement.fishy_fiesta.catch_bottled_message.desc", "Catch a Message in a Bottle, yeah");

        //YAPPING TOOLTIPS COMPAT
        for (DyeColor colors : DyeColor.values()) {
            String dyeString = StringUtils.capitalize(StringUtils.replace(StringUtils.replace(StringUtils.replace(colors.getName(),
                    "_", " "), "gray", "Gray"), "blue", "Blue"));

            addYT(build, FFBlocks.getDyedRiverRocks(colors.getId()), "Not safe for consumption");
        }

        addYT(build, FFBlocks.RIVER_ROCKS.get(), "Not safe for consumption");
        addYT(build, FFItems.CROWN.get(), "Fit for a queen!");
        addYT(build, FFBlocks.BLUEPETRA.get(), "A tough pale rock found within boulders underwater");
        addYT(build, FFBlocks.BLUEPETRA_STAIRS.get(), "Tough stairs constructed from bluepetra");
        addYT(build, FFBlocks.BLUEPETRA_SLAB.get(), "Tough slabs constructed from bluepetra");
        addYT(build, FFBlocks.BLUEPETRA_WALL.get(), "A tough wall that can connect to other walls, too high to jump over");
        addYT(build, FFBlocks.POLISHED_BLUEPETRA.get(), "A block of bluepetra that has been polished");
        addYT(build, FFBlocks.POLISHED_BLUEPETRA_STAIRS.get(), "Tough stairs constructed from polished bluepetra");
        addYT(build, FFBlocks.POLISHED_BLUEPETRA_SLAB.get(), "Tough slabs constructed from polished bluepetra");
        addYT(build, FFBlocks.POLISHED_BLUEPETRA_WALL.get(), "A tough wall that can connect to other walls, too high to jump over");
        addYT(build, FFBlocks.BLUEPETRA_BRICKS.get(), "Bluepetra compacted into bricks");
        addYT(build, FFBlocks.BLUEPETRA_BRICK_STAIRS.get(), "Tough stairs constructed from bluepetra bricks");
        addYT(build, FFBlocks.BLUEPETRA_BRICK_SLAB.get(), "Tough slabs constructed from bluepetra bricks");
        addYT(build, FFBlocks.BLUEPETRA_BRICK_WALL.get(), "A tough wall that can connect to other walls, too high to jump over");
        addYT(build, FFItems.MACKEREL.get(), "A common size 1 fish found in forest lakes");
        addYT(build, FFItems.COOKED_MACKEREL.get(), "A small searing piece of delicious meat");
        addYT(build, FFItems.MACKEREL_SPAWN_EGG.get(), "A size 1 fish that lives in forest lakes");
        addYT(build, FFBlocks.CLAM.get(), "Watch your fingers!");
        addYT(build, FFItems.SILVER_PEARL.get(), "A cold orb that shimmers faintly in the moonlight");
        addYT(build, FFItems.MURKY_PEARL.get(), "A cold orb that shimmers adequately in the moonlight");
        addYT(build, FFItems.ROSE_PEARL.get(), "A cold orb that shimmers immensely in the moonlight");
        addYT(build, FFItems.SACABAMBASPIS.get(), "A thought to be lost size 1 fish found in deep ancient oceans");
        addYT(build, FFItems.SACABAMBASPIS_SPAWN_EGG.get(), "A size 1 fish that lives in deep ancient oceans");
        addYT(build, FFBlocks.COLD_THERMOSLATE.get(), "A tough rock found forming thermal vents");
        addYT(build, FFBlocks.COLD_THERMOSLATE_STAIRS.get(), "Tough stairs constructed from cold thermoslate");
        addYT(build, FFBlocks.COLD_THERMOSLATE_SLAB.get(), "Tough slabs constructed from cold thermoslate");
        addYT(build, FFBlocks.COLD_THERMOSLATE_WALL.get(), "A tough wall that can connect to other walls, too high to jump over");
        addYT(build, FFBlocks.COLD_THERMOSLATE_VENT.get(), "Burns to the touch!");
        addYT(build, FFBlocks.WARM_THERMOSLATE.get(), "A tough rock found forming thermal vents");
        addYT(build, FFBlocks.WARM_THERMOSLATE_STAIRS.get(), "Tough stairs constructed from warm thermoslate");
        addYT(build, FFBlocks.WARM_THERMOSLATE_SLAB.get(), "Tough slabs constructed from warm thermoslate");
        addYT(build, FFBlocks.WARM_THERMOSLATE_WALL.get(), "A tough wall that can connect to other walls, too high to jump over");
        addYT(build, FFBlocks.WARM_THERMOSLATE_VENT.get(), "Burns even more to the touch!!!");
        addYT(build, FFBlocks.DUNE_SAND.get(), "Sand that has been pushed into wavy patterns");
        addYT(build, FFBlocks.DUNE_SAND_LAYER.get(), "Wavy sand that has built up in a layer");
        addYT(build, FFBlocks.MOSSY_SANDSTONE.get(), "Yet another mossy block");
        addYT(build, FFBlocks.MOSSY_CHISELED_SANDSTONE.get(), "Yet another yet another mossy block");
        addYT(build, FFBlocks.CRACKED_BLUEPETRA_BRICKS.get(), "Bluepetra bricks that took a beating");
        addYT(build, FFBlocks.COLD_THERMOSLATE_BRICKS.get(), "Cold thermoslate compacted into bricks");
        addYT(build, FFBlocks.COLD_THERMOSLATE_BRICK_STAIRS.get(), "Tough stairs constructed from cold thermoslate bricks");
        addYT(build, FFBlocks.COLD_THERMOSLATE_BRICK_SLAB.get(), "Tough slabs constructed from cold thermoslate bricks");
        addYT(build, FFBlocks.COLD_THERMOSLATE_BRICK_WALL.get(), "A tough wall that can connect to other walls, too high to jump over");
        addYT(build, FFBlocks.WARM_THERMOSLATE_BRICKS.get(), "Warm thermoslate compacted into bricks");
        addYT(build, FFBlocks.WARM_THERMOSLATE_BRICK_STAIRS.get(), "Tough stairs constructed from warm thermoslate bricks");
        addYT(build, FFBlocks.WARM_THERMOSLATE_BRICK_SLAB.get(), "Tough slabs constructed from warm thermoslate bricks");
        addYT(build, FFBlocks.WARM_THERMOSLATE_BRICK_WALL.get(), "A tough wall that can connect to other walls, too high to jump over");
        addYT(build, FFItems.GOLDFISH.get(), "A large size 1 fish found in rivers");
        addYT(build, FFItems.GOLDFISH_SPAWN_EGG.get(), "A large size 1 fish that lives in rivers");
        addYT(build, FFBlocks.SILVER_PEARL_LANTERN.get(), "A cold light that shimmers based on the moon phase, toggle lunamancy with redstone");
        addYT(build, FFBlocks.MURKY_PEARL_LANTERN.get(), "A cold light that shimmers based on the moon phase, toggle lunamancy with redstone");
        addYT(build, FFBlocks.ROSE_PEARL_LANTERN.get(), "A cold light that shimmers based on the moon phase, toggle lunamancy with redstone");
        addYT(build, FFBlocks.SILVER_PEARL_BLOCK.get(), "A heap of cold orbs that faintly shimmer in the moonlight");
        addYT(build, FFBlocks.MURKY_PEARL_BLOCK.get(), "A heap of cold orbs that adequately shimmer in the moonlight");
        addYT(build, FFBlocks.ROSE_PEARL_BLOCK.get(), "A heap of cold orbs that immensely shimmer in the moonlight");
        addYT(build, FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE.get(), "A bluepetra tablet that can be used to trim armor");
        addYT(build, FFItems.SELENE_ARMOR_TRIM_SMITHING_TEMPLATE.get(), "A silver pearl tablet that can be used to trim armor");
        addYT(build, FFItems.REEF_ARMOR_TRIM_SMITHING_TEMPLATE.get(), "A tetrite tablet that can be used to trim armor");
        addYT(build, FFItems.MEANDER_BANNER_PATTERN.get(), "A wave that can be dyed onto banners");
        addYT(build, FFItems.UNIVERSE_BANNER_PATTERN.get(), "Sorry stardust!!! I don't have a useful description for this one!");
        addYT(build, FFItems.LUNARY_BANNER_PATTERN.get(), "A crescent moon that can be dyed onto banners");
        addYT(build, FFBlocks.PUFFER_BLOCK.get(), "They are yellow because they are hungry for carrots");
        addYT(build, FFBlocks.CRATE.get(), "An empty box that can be used for decoration");
        addYT(build, FFBlocks.MOSSY_CRATE.get(), "An uncommon crate that contains special treasures inside");
        addYT(build, FFBlocks.CHAINED_CRATE.get(), "A rare crate that contains special treasures inside");
        addYT(build, FFBlocks.COD_ROE.get(), "Small soft eggs that will grow into cod");
        addYT(build, FFBlocks.SALMON_ROE.get(), "Small soft eggs that will grow into salmon");
        addYT(build, FFBlocks.TROPICAL_FISH_ROE.get(), "Small soft eggs that will grow into tropical fish");
        addYT(build, FFBlocks.PUFFERFISH_ROE.get(), "Small soft eggs that will grow into pufferfish");
        addYT(build, FFBlocks.MACKEREL_ROE.get(), "Small soft eggs that will grow into mackerel");
        addYT(build, FFBlocks.GOLDFISH_ROE.get(), "Small soft eggs that will grow into goldfish");
        addYT(build, FFBlocks.SACABAMBASPIS_ROE.get(), "Small soft eggs that will grow into sacabambaspis");
        addYT(build, FFItems.COOKED_ROE.get(), "Small soft eggs that will not grow into anything, can be eaten");
        //todo literally all tetrite
        addYT(build, FFBlocks.ILMENITE_ORE.get(), "NA"); //todo
        addYT(build, FFBlocks.ILMENITE_BLOCK.get(), "NA"); //todo
        addYT(build, FFBlocks.CUT_ILMENITE.get(), "NA"); //todo
        addYT(build, FFBlocks.CUT_ILMENITE_STAIRS.get(), "NA"); //todo
        addYT(build, FFBlocks.CUT_ILMENITE_SLAB.get(), "NA"); //todo
        addYT(build, FFBlocks.ILMENITE_CHAIN.get(), "NA"); //todo
        addYT(build, FFBlocks.RAW_ILMENITE_BLOCK.get(), "NA"); //todo
        addYT(build, FFItems.ILMENITE_INGOT.get(), "NA"); //todo
        addYT(build, FFItems.ILMENITE_NUGGET.get(), "NA"); //todo
        addYT(build, FFItems.ILMENITE_BUCKET.get(), "NA"); //todo
        addYT(build, FFItems.ILMENITE_WATER_BUCKET.get(), "NA"); //todo
        addYT(build, FFItems.ILMENITE_LAVA_BUCKET.get(), "NA"); //todo
        addYT(build, FFItems.ILMENITE_POWDER_SNOW_BUCKET.get(), "NA"); //todo
        addYT(build, FFItems.ILMENITE_MILK_BUCKET.get(), "NA"); //todo
        //todo literally all coral
        //todo make hammer coral plastic hammer reference
        addYT(build, FFBlocks.VALVE.get(), "NA"); //todo
        addYT(build, FFBlocks.ILMENITE_GRATE.get(), "NA"); //todo
        addYT(build, FFItems.STEELTIDE_MATTOCK.get(), "NA"); //todo
        addYT(build, FFItems.TETRA.get(), "A small size 1 fish that swims in large groups through tropical waters");
        addYT(build, FFItems.TETRA_SPAWN_EGG.get(), "A size 1 fish that swims through tropical waters");
        addYT(build, FFBlocks.TETRA_ROE.get(), "Small soft eggs that will grow into tetra");
        //todo all hooks (maybe cuz they have a tooltip, maybe specifics)
        //todo all molding templates
        addYT(build, FFBlocks.METAL_CRATE.get(), "An empty container that can be used for decoration");
        addYT(build, FFBlocks.MOSSY_METAL_CRATE.get(), "An uncommon crate that contains special treasures inside");
        addYT(build, FFBlocks.CHAINED_METAL_CRATE.get(), "A rare crate that contains special treasures inside");
        addYT(build, FFBlocks.RUSTY_CRATE.get(), "An empty container that can be used for decoration");
        addYT(build, FFBlocks.MOSSY_RUSTY_CRATE.get(), "An uncommon crate that contains special treasures inside");
        addYT(build, FFBlocks.CHAINED_RUSTY_CRATE.get(), "A rare crate that contains special treasures inside");
        //todo barnacles
        //todo bass stuff
        addYT(build, FFBlocks.BASS_ROE.get(), "Small soft eggs that will grow into bass");
        //todo red snapper stuff
        addYT(build, FFBlocks.RED_SNAPPER_ROE.get(), "Small soft eggs that will grow into red snappers");
        //todo carbonfin stuff
        addYT(build, FFBlocks.CARBONFIN_ROE.get(), "Small soft eggs that will grow into carbonfin");
        //todo amefish stuff
        addYT(build, FFBlocks.AMEFISH_ROE.get(), "Small soft eggs that will grow into amefish");
        //todo carp stuff
        addYT(build, FFBlocks.CARP_ROE.get(), "Small soft eggs that will grow into carp");
        //todo sandfish stuff
        addYT(build, FFBlocks.SANDFISH_ROE.get(), "Small soft eggs that will grow into sandfish");
        //todo sea glass
        //todo cloud blocks
        //todo kindlefin
        addYT(build, FFBlocks.PINEAPPLE.get(), "He can't call me that and get away with it...");
        addYT(build, FFBlocks.PINEAPPLE_CROWN.get(), "Unfortunately does not make you the ruler of pineapples");
        addYT(build, FFItems.PINEAPPLE_SLICE.get(), "A delicious slice of juicy, tropical fruit");
        //todo sherd
        //todo sea otter/urchin
        addYT(build, FFItems.SILVER_KEY.get(), "A faintly shimmering key that can open chained crates");
        addYT(build, FFItems.MURKY_KEY.get(), "An adequately shimmering key that can open chained metal crates");
        addYT(build, FFItems.ROSE_KEY.get(), "An immensely shimmering key that can open chained rusty crates");
        addYT(build, FFItems.MOON_DIAL.get(), "Displays the moon phase, weather, and current altitude");
        addYT(build, FFItems.ICON_ITEM.get(), "You probably shouldn't have this...");
        addYT(build, FFItems.BOTTLED_MESSAGE.get(), "An anonymous note in a bottle...I wonder what it says?");
        addYT(build, FFItems.MESSAGE_IN_A_BOTTLE.get(), "Write some text on it, then throw it into an ocean or river");
        //todo angling table
        //todo nether fish
        //todo ilmenite decorations
        //todo novajelly sutff + entity etc
        addYT(build, FFItems.ILMENITE_BOOTS.get(), "Lightweight boots which provide improvement in movement and swimming speed");
        //todo shocker
        //todo silverfish stuff
        addYT(build, FFBlocks.SILVER_FISH_ROE.get(), "Small soft eggs that will grow into silver fish");
        //todo prismarine additions
        addYT(build, FFBlocks.FISH_PLAQUE.get(), "Can be used to display various different fishes, however not all");
        //todo new arrows
        //todo tilapia stuff
        addYT(build, FFBlocks.TILAPIA_ROE.get(), "Small soft eggs that will grow into tilapia");
        //todo new rail
        //todo ghost weave and flora
        //todo magmafin
        addYT(build, FFBlocks.MAGMAFIN_ROE.get(), "Small soft eggs that will grow into magmafin");
        //todo slimefish
        addYT(build, FFBlocks.SLIMEFISH_ROE.get(), "Small soft eggs that will grow into slimefish");
        //todo cumulonimbass
        addYT(build, FFBlocks.CUMULONIMBASS_ROE.get(), "Small soft eggs that will grow into cumulonimbass");
        //todo stratuspawn
        addYT(build, FFBlocks.STRATUSPAWN_ROE.get(), "Small soft eggs that will grow into stratuspawn");
        //todo both solestites
        //todo muck tuff + dyed
        //todo ilmenite tools
        //todo ilmenite scaffolding
        //todo fur bearing trout
        addYT(build, FFBlocks.FUR_BEARING_TROUT_ROE.get(), "Small soft eggs that will grow into fur-bearing trout");
        //todo herring
        addYT(build, FFBlocks.HERRING_ROE.get(), "Small soft eggs that will grow into herrings");
        //todo red herring
        addYT(build, FFBlocks.RED_HERRING_ROE.get(), "Small soft eggs that will grow into red herrings");

        //POTION
        build.add("item.minecraft.potion.effect.fishy_fiesta.brimstone_vision", "Potion of Brimstone Vision");
        build.add("item.minecraft.splash_potion.effect.fishy_fiesta.brimstone_vision", "Splash Potion of Brimstone Vision");
        build.add("item.minecraft.lingering_potion.effect.fishy_fiesta.brimstone_vision", "Lingering Potion of Brimstone Vision");
        build.add("item.minecraft.tipped_arrow.effect.fishy_fiesta.brimstone_vision", "Arrow of Brimstone Vision");

        build.add("item.minecraft.potion.effect.fishy_fiesta.long_brimstone_vision", "Potion of Brimstone Vision");
        build.add("item.minecraft.splash_potion.effect.fishy_fiesta.long_brimstone_vision", "Splash Potion of Brimstone Vision");
        build.add("item.minecraft.lingering_potion.effect.fishy_fiesta.long_brimstone_vision", "Lingering Potion of Brimstone Vision");
        build.add("item.minecraft.tipped_arrow.effect.fishy_fiesta.long_brimstone_vision", "Arrow of Brimstone Vision");

        build.add("item.minecraft.potion.effect.fishy_fiesta.warding", "Potion of Warding");
        build.add("item.minecraft.splash_potion.effect.fishy_fiesta.warding", "Splash Potion of Warding");
        build.add("item.minecraft.lingering_potion.effect.fishy_fiesta.warding", "Lingering Potion of Warding");
        build.add("item.minecraft.tipped_arrow.effect.fishy_fiesta.warding", "Arrow of Warding");

        //MEANDER BANNER
        build.add("item.fishy_fiesta.meander_banner_pattern.desc", "Meander");
        build.add("block.fishy_fiesta.banner.meander.white", "White Meander");
        build.add("block.fishy_fiesta.banner.meander.light_gray", "Light Gray Meander");
        build.add("block.fishy_fiesta.banner.meander.gray", "Gray Meander");
        build.add("block.fishy_fiesta.banner.meander.black", "Black Meander");
        build.add("block.fishy_fiesta.banner.meander.brown", "Brown Meander");
        build.add("block.fishy_fiesta.banner.meander.red", "Red Meander");
        build.add("block.fishy_fiesta.banner.meander.orange", "Orange Meander");
        build.add("block.fishy_fiesta.banner.meander.yellow", "Yellow Meander");
        build.add("block.fishy_fiesta.banner.meander.lime", "Lime Meander");
        build.add("block.fishy_fiesta.banner.meander.green", "Green Meander");
        build.add("block.fishy_fiesta.banner.meander.cyan", "Cyan Meander");
        build.add("block.fishy_fiesta.banner.meander.light_blue", "Light Blue Meander");
        build.add("block.fishy_fiesta.banner.meander.blue", "Blue Meander");
        build.add("block.fishy_fiesta.banner.meander.purple", "Purple Meander");
        build.add("block.fishy_fiesta.banner.meander.magenta", "Magenta Meander");
        build.add("block.fishy_fiesta.banner.meander.pink", "Pink Meander");
        //DELICATE
        build.add("block.fishy_fiesta.banner.meander.coral", "Coral Meander");
        build.add("block.fishy_fiesta.banner.meander.umber", "Umber Meander");
        build.add("block.fishy_fiesta.banner.meander.canary", "Canary Meander");
        build.add("block.fishy_fiesta.banner.meander.wasabi", "Wasabi Meander");
        build.add("block.fishy_fiesta.banner.meander.sky", "Sky Meander");
        build.add("block.fishy_fiesta.banner.meander.sacramento", "Sacramento Meander");
        build.add("block.fishy_fiesta.banner.meander.blurple", "Blurple Meander");
        build.add("block.fishy_fiesta.banner.meander.lavender", "Lavender Meander");
        build.add("block.fishy_fiesta.banner.meander.sangria", "Sangria Meander");
        build.add("block.fishy_fiesta.banner.meander.rose", "Rose Meander");

        //LUNARY BANNER
        build.add("item.fishy_fiesta.lunary_banner_pattern.desc", "Lunary");
        build.add("block.fishy_fiesta.banner.lunary.white", "White Lunary");
        build.add("block.fishy_fiesta.banner.lunary.light_gray", "Light Gray Lunary");
        build.add("block.fishy_fiesta.banner.lunary.gray", "Gray Lunary");
        build.add("block.fishy_fiesta.banner.lunary.black", "Black Lunary");
        build.add("block.fishy_fiesta.banner.lunary.brown", "Brown Lunary");
        build.add("block.fishy_fiesta.banner.lunary.red", "Red Lunary");
        build.add("block.fishy_fiesta.banner.lunary.orange", "Orange Lunary");
        build.add("block.fishy_fiesta.banner.lunary.yellow", "Yellow Lunary");
        build.add("block.fishy_fiesta.banner.lunary.lime", "Lime Lunary");
        build.add("block.fishy_fiesta.banner.lunary.green", "Green Lunary");
        build.add("block.fishy_fiesta.banner.lunary.cyan", "Cyan Lunary");
        build.add("block.fishy_fiesta.banner.lunary.light_blue", "Light Blue Lunary");
        build.add("block.fishy_fiesta.banner.lunary.blue", "Blue Lunary");
        build.add("block.fishy_fiesta.banner.lunary.purple", "Purple Lunary");
        build.add("block.fishy_fiesta.banner.lunary.magenta", "Magenta Lunary");
        build.add("block.fishy_fiesta.banner.lunary.pink", "Pink Lunary");
        //DELICATE
        build.add("block.fishy_fiesta.banner.lunary.coral", "Coral Lunary");
        build.add("block.fishy_fiesta.banner.lunary.umber", "Umber Lunary");
        build.add("block.fishy_fiesta.banner.lunary.canary", "Canary Lunary");
        build.add("block.fishy_fiesta.banner.lunary.wasabi", "Wasabi Lunary");
        build.add("block.fishy_fiesta.banner.lunary.sky", "Sky Lunary");
        build.add("block.fishy_fiesta.banner.lunary.sacramento", "Sacramento Lunary");
        build.add("block.fishy_fiesta.banner.lunary.blurple", "Blurple Lunary");
        build.add("block.fishy_fiesta.banner.lunary.lavender", "Lavender Lunary");
        build.add("block.fishy_fiesta.banner.lunary.sangria", "Sangria Lunary");
        build.add("block.fishy_fiesta.banner.lunary.rose", "Rose Lunary");

        //UNIVERSE BANNER
        build.add("item.fishy_fiesta.universe_banner_pattern.desc", "Universe");
        build.add("block.fishy_fiesta.banner.universe.white", "White Universe");
        build.add("block.fishy_fiesta.banner.universe.light_gray", "Light Gray Universe");
        build.add("block.fishy_fiesta.banner.universe.gray", "Gray Universe");
        build.add("block.fishy_fiesta.banner.universe.black", "Black Universe");
        build.add("block.fishy_fiesta.banner.universe.brown", "Brown Universe");
        build.add("block.fishy_fiesta.banner.universe.red", "Red Universe");
        build.add("block.fishy_fiesta.banner.universe.orange", "Orange Universe");
        build.add("block.fishy_fiesta.banner.universe.yellow", "Yellow Universe");
        build.add("block.fishy_fiesta.banner.universe.lime", "Lime Universe");
        build.add("block.fishy_fiesta.banner.universe.green", "Green Universe");
        build.add("block.fishy_fiesta.banner.universe.cyan", "Cyan Universe");
        build.add("block.fishy_fiesta.banner.universe.light_blue", "Light Blue Universe");
        build.add("block.fishy_fiesta.banner.universe.blue", "Blue Universe");
        build.add("block.fishy_fiesta.banner.universe.purple", "Purple Universe");
        build.add("block.fishy_fiesta.banner.universe.magenta", "Magenta Universe");
        build.add("block.fishy_fiesta.banner.universe.pink", "Pink Universe");
        //DELICATE
        build.add("block.fishy_fiesta.banner.universe.coral", "Coral Universe");
        build.add("block.fishy_fiesta.banner.universe.umber", "Umber Universe");
        build.add("block.fishy_fiesta.banner.universe.canary", "Canary Universe");
        build.add("block.fishy_fiesta.banner.universe.wasabi", "Wasabi Universe");
        build.add("block.fishy_fiesta.banner.universe.sky", "Sky Universe");
        build.add("block.fishy_fiesta.banner.universe.sacramento", "Sacramento Universe");
        build.add("block.fishy_fiesta.banner.universe.blurple", "Blurple Universe");
        build.add("block.fishy_fiesta.banner.universe.lavender", "Lavender Universe");
        build.add("block.fishy_fiesta.banner.universe.sangria", "Sangria Universe");
        build.add("block.fishy_fiesta.banner.universe.rose", "Rose Universe");
    }

    private void addDamage(TranslationBuilder build, ResourceKey<DamageType> type, String deathMsg, String killMsg) {
        build.add(type.location().toLanguageKey(), deathMsg);
        build.add("death.attack." + type.location().toLanguageKey(), deathMsg);
        build.add("death.attack." + type.location().toLanguageKey() + ".player", killMsg);
    }

    public static void addYT(FabricLanguageProvider.TranslationBuilder build, Block block, String tooltip) {
        build.add("yapping_tooltips." + block.getDescriptionId() + ".desc", tooltip);
    }

    public static void addYT(FabricLanguageProvider.TranslationBuilder build, Supplier<Block> block, String tooltip) {
        build.add("yapping_tooltips." + block.get().getDescriptionId() + ".desc", tooltip);
    }

    public static void addYT(FabricLanguageProvider.TranslationBuilder builder, Item item, String tooltip) {
        builder.add("yapping_tooltips." + item.getDescriptionId() + ".desc", tooltip);
    }
}
