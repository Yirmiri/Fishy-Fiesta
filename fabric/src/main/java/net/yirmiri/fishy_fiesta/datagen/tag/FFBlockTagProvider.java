package net.yirmiri.fishy_fiesta.datagen.tag;

import net.azurune.runiclib.RunicLib;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Blocks;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

import java.util.concurrent.CompletableFuture;

public class FFBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public FFBlockTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> future) {
        super(output, future);
    }

    @Override
    protected void addTags(HolderLookup.Provider arg) {
        appendMineableWithPickaxe();
        appendWalls();
        appendMineableWithAxe();
        appendReplaceable();
        appendMineableWithShovel();
        appendSand();
        appendMineableWithHoe();
        appendRoe();
        appendNeedsStoneTool();
        appendIlmeniteOreReplaceable();
        appendCoralBlocks();
        appendCorals();
        appendCoralPlants();
        appendWallCorals();
        appendPressurePlates();
        appendDoors();
        appendClimbable();
        appendTrapdoors();
        appendInsideStepSoundBlocks();
        appendCandles();
        appendRails();
        appendOceanOreReplaceable();
        appendMineableWithMattock();
        appendWaterOverlayBlacklisted();
        appendUnderwaterSoil();
        appendSmallDripleafPlaceable();
        appendSnifferEggHatchBoost();
        appendDirt();
        appendCombinationStepSoundBlocks();
        appendSwordEfficient();
        appendMangroveLogsCanGrowThrough();
        appendMangroveRootsCanGrowThrough();
    }

    private void appendMineableWithPickaxe() {
        getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(FFBlocks.ILMENITE_CHAIN.get())
                .add(FFBlocks.GHOSTWEAVE.get())

                .add(FFBlocks.BARNACLES.get())

                .add(FFBlocks.METAL_CRATE.get())
                .add(FFBlocks.MOSSY_METAL_CRATE.get())
                .add(FFBlocks.CHAINED_METAL_CRATE.get())

                .add(FFBlocks.RUSTY_CRATE.get())
                .add(FFBlocks.MOSSY_RUSTY_CRATE.get())
                .add(FFBlocks.CHAINED_RUSTY_CRATE.get())

                .add(FFBlocks.FLOWER_CORAL_BLOCK.get())
                .add(FFBlocks.SUN_CORAL_BLOCK.get())
                .add(FFBlocks.LEAF_CORAL_BLOCK.get())
                .add(FFBlocks.PILLAR_CORAL_BLOCK.get())
                .add(FFBlocks.HAMMER_CORAL_BLOCK.get())

                .add(FFBlocks.DEAD_FLOWER_CORAL_BLOCK.get())
                .add(FFBlocks.DEAD_SUN_CORAL_BLOCK.get())
                .add(FFBlocks.DEAD_LEAF_CORAL_BLOCK.get())
                .add(FFBlocks.DEAD_PILLAR_CORAL_BLOCK.get())
                .add(FFBlocks.DEAD_HAMMER_CORAL_BLOCK.get())

                .add(FFBlocks.MURKY_TETRITE_WALL.get())
                .add(FFBlocks.CLEMENT_TETRITE_WALL.get())
                .add(FFBlocks.ALGID_TETRITE_WALL.get())
                .add(FFBlocks.TEPID_TETRITE_WALL.get())

                .add(FFBlocks.MURKY_TETRITE.get())
                .add(FFBlocks.MURKY_TETRITE_STAIRS.get())
                .add(FFBlocks.MURKY_TETRITE_SLAB.get())
                .add(FFBlocks.SMOOTH_MURKY_TETRITE.get())
                .add(FFBlocks.SMOOTH_MURKY_TETRITE_STAIRS.get())
                .add(FFBlocks.SMOOTH_MURKY_TETRITE_SLAB.get())

                .add(FFBlocks.ALGID_TETRITE.get())
                .add(FFBlocks.ALGID_TETRITE_STAIRS.get())
                .add(FFBlocks.ALGID_TETRITE_SLAB.get())
                .add(FFBlocks.SMOOTH_ALGID_TETRITE.get())
                .add(FFBlocks.SMOOTH_ALGID_TETRITE_STAIRS.get())
                .add(FFBlocks.SMOOTH_ALGID_TETRITE_SLAB.get())

                .add(FFBlocks.CLEMENT_TETRITE.get())
                .add(FFBlocks.CLEMENT_TETRITE_STAIRS.get())
                .add(FFBlocks.CLEMENT_TETRITE_SLAB.get())
                .add(FFBlocks.SMOOTH_CLEMENT_TETRITE.get())
                .add(FFBlocks.SMOOTH_CLEMENT_TETRITE_STAIRS.get())
                .add(FFBlocks.SMOOTH_CLEMENT_TETRITE_SLAB.get())
                
                .add(FFBlocks.TEPID_TETRITE.get())
                .add(FFBlocks.TEPID_TETRITE_STAIRS.get())
                .add(FFBlocks.TEPID_TETRITE_SLAB.get())
                .add(FFBlocks.SMOOTH_TEPID_TETRITE.get())
                .add(FFBlocks.SMOOTH_TEPID_TETRITE_STAIRS.get())
                .add(FFBlocks.SMOOTH_TEPID_TETRITE_SLAB.get())

                .add(FFBlocks.ILMENITE_SCAFFOLDING.get())
                .add(FFBlocks.ILMENITE_BLOCK.get())
                .add(FFBlocks.CUT_ILMENITE.get())
                .add(FFBlocks.CUT_ILMENITE_STAIRS.get())
                .add(FFBlocks.CUT_ILMENITE_SLAB.get())
                .add(FFBlocks.RAW_ILMENITE_BLOCK.get())
                .add(FFBlocks.ILMENITE_TILES.get())
                .add(FFBlocks.ILMENITE_TILE_STAIRS.get())
                .add(FFBlocks.ILMENITE_TILE_SLAB.get())
                .add(FFBlocks.ILMENITE_BRICKS.get())
                .add(FFBlocks.ILMENITE_BRICK_STAIRS.get())
                .add(FFBlocks.ILMENITE_BRICK_SLAB.get())
                .add(FFBlocks.CHISELED_ILMENITE.get())

                .add(FFBlocks.ILMENITE_BARS.get())

                .add(FFBlocks.CLAM.get())
                .add(FFBlocks.RIVER_ROCKS.get())

                .add(FFBlocks.SILVER_PEARL_LANTERN.get())
                .add(FFBlocks.MURKY_PEARL_LANTERN.get())
                .add(FFBlocks.ROSE_PEARL_LANTERN.get())
                .add(FFBlocks.SILVER_PEARL_BLOCK.get())
                .add(FFBlocks.MURKY_PEARL_BLOCK.get())
                .add(FFBlocks.ROSE_PEARL_BLOCK.get())

                .add(FFBlocks.COLD_THERMOSLATE_VENT.get())
                .add(FFBlocks.COLD_THERMOSLATE.get())
                .add(FFBlocks.COLD_THERMOSLATE_STAIRS.get())
                .add(FFBlocks.COLD_THERMOSLATE_SLAB.get())
                .add(FFBlocks.COLD_THERMOSLATE_WALL.get())
                
                .add(FFBlocks.COLD_THERMOSLATE_BRICKS.get())
                .add(FFBlocks.COLD_THERMOSLATE_BRICK_STAIRS.get())
                .add(FFBlocks.COLD_THERMOSLATE_BRICK_SLAB.get())
                .add(FFBlocks.COLD_THERMOSLATE_BRICK_WALL.get())

                .add(FFBlocks.WARM_THERMOSLATE_VENT.get())
                .add(FFBlocks.WARM_THERMOSLATE.get())
                .add(FFBlocks.WARM_THERMOSLATE_STAIRS.get())
                .add(FFBlocks.WARM_THERMOSLATE_SLAB.get())
                .add(FFBlocks.WARM_THERMOSLATE_WALL.get())

                .add(FFBlocks.WARM_THERMOSLATE_BRICKS.get())
                .add(FFBlocks.WARM_THERMOSLATE_BRICK_STAIRS.get())
                .add(FFBlocks.WARM_THERMOSLATE_BRICK_SLAB.get())
                .add(FFBlocks.WARM_THERMOSLATE_BRICK_WALL.get())

                .add(FFBlocks.BLUEPETRA.get())
                .add(FFBlocks.BLUEPETRA_STAIRS.get())
                .add(FFBlocks.BLUEPETRA_SLAB.get())
                .add(FFBlocks.BLUEPETRA_WALL.get())

                .add(FFBlocks.PITCH_BLOCK.get())
                .add(FFBlocks.PITCH_BRICKS.get())
                .add(FFBlocks.PITCH_BRICK_STAIRS.get())
                .add(FFBlocks.PITCH_BRICK_SLAB.get())

                .add(FFBlocks.POLISHED_BLUEPETRA.get())
                .add(FFBlocks.POLISHED_BLUEPETRA_STAIRS.get())
                .add(FFBlocks.POLISHED_BLUEPETRA_SLAB.get())
                .add(FFBlocks.POLISHED_BLUEPETRA_WALL.get())

                .add(FFBlocks.BLUEPETRA_BRICKS.get())
                .add(FFBlocks.BLUEPETRA_BRICK_STAIRS.get())
                .add(FFBlocks.BLUEPETRA_BRICK_SLAB.get())
                .add(FFBlocks.BLUEPETRA_BRICK_WALL.get())
                .add(FFBlocks.CRACKED_BLUEPETRA_BRICKS.get())

                .add(FFBlocks.MOSSY_SANDSTONE.get())
                .add(FFBlocks.MOSSY_CHISELED_SANDSTONE.get())

                .add(FFBlocks.VALVE.get())
                .add(FFBlocks.ILMENITE_GRATE.get())
                .add(FFBlocks.PERCEPTIVE_PRESSURE_PLATE.get())
                .add(FFBlocks.ILMENITE_DOOR.get())
                .add(FFBlocks.ILMENITE_TRAPDOOR.get())
                .add(FFBlocks.ILMENITE_LADDER.get())
                .add(FFBlocks.ILMENITE_LAMP.get())
                .add(FFBlocks.ILMENITE_PILLAR.get())

                .add(FFBlocks.SHOCKER.get())
                .add(FFBlocks.NOVAJELLY_CANDLE.get())

                .add(FFBlocks.PRISTINE_PRISMARINE.get())
                .add(FFBlocks.PRISTINE_PRISMARINE_STAIRS.get())
                .add(FFBlocks.PRISTINE_PRISMARINE_SLAB.get())

                .add(FFBlocks.PRISMARINE_TILES.get())
                .add(FFBlocks.PRISMARINE_TILE_STAIRS.get())
                .add(FFBlocks.PRISMARINE_TILE_SLAB.get())

                .add(FFBlocks.PRISTINE_DARK_PRISMARINE.get())
                .add(FFBlocks.PRISTINE_DARK_PRISMARINE_STAIRS.get())
                .add(FFBlocks.PRISTINE_DARK_PRISMARINE_SLAB.get())

                .add(FFBlocks.DARK_PRISMARINE_BRICKS.get())
                .add(FFBlocks.DARK_PRISMARINE_BRICK_STAIRS.get())
                .add(FFBlocks.DARK_PRISMARINE_BRICK_SLAB.get())

                .add(FFBlocks.DARK_PRISMARINE_TILES.get())
                .add(FFBlocks.DARK_PRISMARINE_TILE_STAIRS.get())
                .add(FFBlocks.DARK_PRISMARINE_TILE_SLAB.get())

                .add(FFBlocks.PRISMARINE_TILE_WALL.get())
                .add(FFBlocks.DARK_PRISMARINE_TILE_WALL.get())

                .add(FFBlocks.SOLESTITE.get())
                .add(FFBlocks.SOLESTITE_STAIRS.get())
                .add(FFBlocks.SOLESTITE_SLAB.get())
                .add(FFBlocks.SOLESTITE_WALL.get())

                .add(FFBlocks.SOLESTITE_BRICKS.get())
                .add(FFBlocks.SOLESTITE_BRICK_STAIRS.get())
                .add(FFBlocks.SOLESTITE_BRICK_SLAB.get())

                .add(FFBlocks.DARK_SOLESTITE.get())
                .add(FFBlocks.DARK_SOLESTITE_STAIRS.get())
                .add(FFBlocks.DARK_SOLESTITE_SLAB.get())

                .add(FFBlocks.CHISELED_SOLESTITE.get())
                .add(FFBlocks.SOLESTITE_PILLAR.get())

                .add(FFBlocks.CHISELED_DARK_SOLESTITE.get())
                .add(FFBlocks.DARK_SOLESTITE_PILLAR.get())

                .add(FFBlocks.CHISELED_PRISMARINE.get())
                .add(FFBlocks.PRISMARINE_PILLAR.get())

                .add(FFBlocks.CHISELED_DARK_PRISMARINE.get())
                .add(FFBlocks.DARK_PRISMARINE_PILLAR.get())

                .add(FFBlocks.PRISTINE_SOLESTITE.get())
                .add(FFBlocks.PRISTINE_SOLESTITE_STAIRS.get())
                .add(FFBlocks.PRISTINE_SOLESTITE_SLAB.get())

                .add(FFBlocks.SOLESTITE_TILES.get())
                .add(FFBlocks.SOLESTITE_TILE_STAIRS.get())
                .add(FFBlocks.SOLESTITE_TILE_SLAB.get())

                .add(FFBlocks.PRISTINE_DARK_SOLESTITE.get())
                .add(FFBlocks.PRISTINE_DARK_SOLESTITE_STAIRS.get())
                .add(FFBlocks.PRISTINE_DARK_SOLESTITE_SLAB.get())

                .add(FFBlocks.DARK_SOLESTITE_BRICKS.get())
                .add(FFBlocks.DARK_SOLESTITE_BRICK_STAIRS.get())
                .add(FFBlocks.DARK_SOLESTITE_BRICK_SLAB.get())

                .add(FFBlocks.DARK_SOLESTITE_TILES.get())
                .add(FFBlocks.DARK_SOLESTITE_TILE_STAIRS.get())
                .add(FFBlocks.DARK_SOLESTITE_TILE_SLAB.get())

                .add(FFBlocks.SOLESTITE_TILE_WALL.get())
                .add(FFBlocks.DARK_SOLESTITE_TILE_WALL.get())

                .add(FFBlocks.MUCKTUFF.get())
        ;

        for (DyeColor colors : DyeColor.values()) {
            getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(FFBlocks.getDyedRiverRocks(colors.getId()).get());
            getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(FFBlocks.getDyedMucktuff(colors.getId()).get());
        }
    }

    private void appendRoe() {
        getOrCreateTagBuilder(FFTags.BlockT.ROE)
                .add(FFBlocks.COD_ROE.get())
                .add(FFBlocks.SALMON_ROE.get())
                .add(FFBlocks.TROPICAL_FISH_ROE.get())
                .add(FFBlocks.PUFFERFISH_ROE.get())
                .add(FFBlocks.MACKEREL_ROE.get())
                .add(FFBlocks.GOLDFISH_ROE.get())
                .add(FFBlocks.SACABAMBASPIS_ROE.get())
                .add(FFBlocks.TETRA_ROE.get())
                .add(FFBlocks.BASS_ROE.get())
                .add(FFBlocks.RED_SNAPPER_ROE.get())
                .add(FFBlocks.CARBONFIN_ROE.get())
                .add(FFBlocks.AMEFISH_ROE.get())
                .add(FFBlocks.CARP_ROE.get())
                .add(FFBlocks.SANDFISH_ROE.get())
                .add(FFBlocks.SILVER_FISH_ROE.get())
                .add(FFBlocks.TILAPIA_ROE.get())
                .add(FFBlocks.MAGMAFIN_ROE.get())
                .add(FFBlocks.SLIMEFISH_ROE.get())
                .add(FFBlocks.STRATUSPAWN_ROE.get())
                .add(FFBlocks.CUMULONIMBASS_ROE.get())
                .add(FFBlocks.FUR_BEARING_TROUT_ROE.get())
        ;
    }

    private void appendWalls() {
        getOrCreateTagBuilder(BlockTags.WALLS)
                .add(FFBlocks.BLUEPETRA_WALL.get())
                .add(FFBlocks.POLISHED_BLUEPETRA_WALL.get())
                .add(FFBlocks.BLUEPETRA_BRICK_WALL.get())
                .add(FFBlocks.COLD_THERMOSLATE_WALL.get())
                .add(FFBlocks.WARM_THERMOSLATE_WALL.get())
                .add(FFBlocks.COLD_THERMOSLATE_BRICK_WALL.get())
                .add(FFBlocks.WARM_THERMOSLATE_BRICK_WALL.get())
                .add(FFBlocks.MURKY_TETRITE_WALL.get())
                .add(FFBlocks.CLEMENT_TETRITE_WALL.get())
                .add(FFBlocks.ALGID_TETRITE_WALL.get())
                .add(FFBlocks.TEPID_TETRITE_WALL.get())
                .add(FFBlocks.PRISMARINE_TILE_WALL.get())
                .add(FFBlocks.DARK_PRISMARINE_TILE_WALL.get())
                .add(FFBlocks.SOLESTITE_WALL.get())
                .add(FFBlocks.SOLESTITE_TILE_WALL.get())
                .add(FFBlocks.DARK_SOLESTITE_TILE_WALL.get())
        ;
    }

    private void appendWaterOverlayBlacklisted() {
        getOrCreateTagBuilder(FFTags.BlockT.WATER_OVERLAY_BLACKLISTED)
                .add(Blocks.GLASS)
                .add(Blocks.TINTED_GLASS)
                .add(Blocks.RED_STAINED_GLASS)
                .add(Blocks.ORANGE_STAINED_GLASS)
                .add(Blocks.YELLOW_STAINED_GLASS)
                .add(Blocks.LIME_STAINED_GLASS)
                .add(Blocks.GREEN_STAINED_GLASS)
                .add(Blocks.CYAN_STAINED_GLASS)
                .add(Blocks.LIGHT_BLUE_STAINED_GLASS)
                .add(Blocks.BLUE_STAINED_GLASS)
                .add(Blocks.PURPLE_STAINED_GLASS)
                .add(Blocks.MAGENTA_STAINED_GLASS)
                .add(Blocks.PINK_STAINED_GLASS)
                .add(Blocks.WHITE_STAINED_GLASS)
                .add(Blocks.LIGHT_GRAY_STAINED_GLASS)
                .add(Blocks.GRAY_STAINED_GLASS)
                .add(Blocks.BLACK_STAINED_GLASS)
                .add(Blocks.BROWN_STAINED_GLASS)

                .addOptional(RunicLib.customid("delicate_dyes", "coral_stained_glass"))
                .addOptional(RunicLib.customid("delicate_dyes", "umber_stained_glass"))
                .addOptional(RunicLib.customid("delicate_dyes", "canary_stained_glass"))
                .addOptional(RunicLib.customid("delicate_dyes", "wasabi_stained_glass"))
                .addOptional(RunicLib.customid("delicate_dyes", "sacramento_stained_glass"))
                .addOptional(RunicLib.customid("delicate_dyes", "sky_stained_glass"))
                .addOptional(RunicLib.customid("delicate_dyes", "blurple_stained_glass"))
                .addOptional(RunicLib.customid("delicate_dyes", "lavender_stained_glass"))
                .addOptional(RunicLib.customid("delicate_dyes", "sangria_stained_glass"))
                .addOptional(RunicLib.customid("delicate_dyes", "rose_stained_glass"))

                .addOptional(RunicLib.customid("excessive_building", "amethyst_framed_glass"))
                .addOptional(RunicLib.customid("excessive_building", "lapis_framed_glass"))
                .addOptional(RunicLib.customid("excessive_building", "emerald_framed_glass"))
                .addOptional(RunicLib.customid("excessive_building", "diamond_framed_glass"))

                .addOptional(RunicLib.customid("bountiful_fares", "tinged_glass"))

                .addOptional(RunicLib.customid("subterrous", "lucent_glass"))
        ;
    }

    private void appendNeedsStoneTool() {
        getOrCreateTagBuilder(BlockTags.NEEDS_STONE_TOOL)
                .add(FFBlocks.ILMENITE_LAMP.get())
                .add(FFBlocks.ILMENITE_DOOR.get())
                .add(FFBlocks.ILMENITE_TRAPDOOR.get())
                .add(FFBlocks.CUT_ILMENITE.get())
                .add(FFBlocks.CUT_ILMENITE_STAIRS.get())
                .add(FFBlocks.CUT_ILMENITE_SLAB.get())
                .add(FFBlocks.ILMENITE_BLOCK.get())
                .add(FFBlocks.RAW_ILMENITE_BLOCK.get())
                .add(FFBlocks.ILMENITE_ORE.get())
                .add(FFBlocks.VALVE.get())
                .add(FFBlocks.ILMENITE_GRATE.get())
                .add(FFBlocks.ILMENITE_BARS.get())
                .add(FFBlocks.ILMENITE_LADDER.get())
                .add(FFBlocks.ILMENITE_TILES.get())
                .add(FFBlocks.ILMENITE_TILE_STAIRS.get())
                .add(FFBlocks.ILMENITE_TILE_SLAB.get())
                .add(FFBlocks.ILMENITE_BRICKS.get())
                .add(FFBlocks.ILMENITE_BRICK_STAIRS.get())
                .add(FFBlocks.ILMENITE_BRICK_SLAB.get())
                .add(FFBlocks.CHISELED_ILMENITE.get())
        ;
    }

    private void appendMineableWithShovel() {
        getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(FFBlocks.DUNE_SAND.get())
                .add(FFBlocks.DUNE_SAND_LAYER.get())
                .add(FFBlocks.ILMENITE_ORE.get())
        ;
    }

    private void appendMineableWithHoe() {
        getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_HOE)
                .add(FFBlocks.PUFFER_BLOCK.get())
                .add(FFBlocks.SCARLET_MOSS_BLOCK.get())
                .add(FFBlocks.SCARLET_MOSS_CARPET.get())
        ;
    }

    private void appendUnderwaterSoil() {
        getOrCreateTagBuilder(FFTags.BlockT.UNDERWATER_SOIL)
                .addOptionalTag(BlockTags.LUSH_GROUND_REPLACEABLE)
                .addOptionalTag(BlockTags.SAND)
                .add(FFBlocks.GHOSTWEAVE.get())
                .add(FFBlocks.MUCKTUFF.get())
                .add(FFBlocks.RIVER_ROCKS.get())
        ;

        for (DyeColor colors : DyeColor.values()) {
            getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(FFBlocks.getDyedRiverRocks(colors.getId()).get());
            getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(FFBlocks.getDyedMucktuff(colors.getId()).get());
        }
    }

    private void appendMineableWithAxe() {
        getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_AXE)
                .add(FFBlocks.CRATE.get())
                .add(FFBlocks.MOSSY_CRATE.get())
                .add(FFBlocks.CHAINED_CRATE.get())
                .add(FFBlocks.PINEAPPLE.get())
                .add(FFBlocks.ANGLING_TABLE.get())
                .add(FFBlocks.FISH_PLAQUE.get())
        ;
    }

    private void appendMineableWithMattock() {
        getOrCreateTagBuilder(FFTags.BlockT.MATTOCK_MINEABLE)
                .addTag(BlockTags.MINEABLE_WITH_PICKAXE)
                .addTag(BlockTags.MINEABLE_WITH_AXE)
                .addTag(BlockTags.MINEABLE_WITH_SHOVEL)
                .addTag(BlockTags.MINEABLE_WITH_HOE)
        ;
    }

    private void appendSmallDripleafPlaceable() {
        getOrCreateTagBuilder(BlockTags.SMALL_DRIPLEAF_PLACEABLE)
                .add(FFBlocks.SCARLET_MOSS_BLOCK.get())
        ;
    }

    private void appendSnifferEggHatchBoost() {
        getOrCreateTagBuilder(BlockTags.SNIFFER_EGG_HATCH_BOOST)
                .add(FFBlocks.SCARLET_MOSS_BLOCK.get())
        ;
    }

    private void appendDirt() {
        getOrCreateTagBuilder(BlockTags.DIRT)
                .add(FFBlocks.SCARLET_MOSS_BLOCK.get())
        ;
    }

    private void appendCombinationStepSoundBlocks() {
        getOrCreateTagBuilder(BlockTags.COMBINATION_STEP_SOUND_BLOCKS)
                .add(FFBlocks.SCARLET_MOSS_CARPET.get())
        ;
    }

    private void appendSwordEfficient() {
        getOrCreateTagBuilder(BlockTags.SWORD_EFFICIENT)
                .add(FFBlocks.SCARLET_MOSS_CARPET.get())
        ;
    }

    private void appendMangroveLogsCanGrowThrough() {
        getOrCreateTagBuilder(BlockTags.MANGROVE_LOGS_CAN_GROW_THROUGH)
                .add(FFBlocks.SCARLET_MOSS_CARPET.get())
        ;
    }

    private void appendMangroveRootsCanGrowThrough() {
        getOrCreateTagBuilder(BlockTags.MANGROVE_ROOTS_CAN_GROW_THROUGH)
                .add(FFBlocks.SCARLET_MOSS_CARPET.get())
        ;
    }

    private void appendClimbable() {
        getOrCreateTagBuilder(BlockTags.CLIMBABLE)
                .add(FFBlocks.ILMENITE_LADDER.get())
                .add(FFBlocks.ILMENITE_SCAFFOLDING.get())
        ;
    }

    private void appendInsideStepSoundBlocks() {
        getOrCreateTagBuilder(BlockTags.INSIDE_STEP_SOUND_BLOCKS)
                .add(FFBlocks.BARNACLES.get())
        ;
    }

    private void appendPressurePlates() {
        getOrCreateTagBuilder(BlockTags.PRESSURE_PLATES)
                .add(FFBlocks.PERCEPTIVE_PRESSURE_PLATE.get())
        ;
    }

    private void appendDoors() {
        getOrCreateTagBuilder(BlockTags.DOORS)
                .add(FFBlocks.ILMENITE_DOOR.get())
        ;
    }

    private void appendTrapdoors() {
        getOrCreateTagBuilder(BlockTags.TRAPDOORS)
                .add(FFBlocks.ILMENITE_TRAPDOOR.get())
        ;
    }

    private void appendCoralBlocks() {
        getOrCreateTagBuilder(BlockTags.CORAL_BLOCKS)
                .add(FFBlocks.FLOWER_CORAL_BLOCK.get())
                .add(FFBlocks.SUN_CORAL_BLOCK.get())
                .add(FFBlocks.LEAF_CORAL_BLOCK.get())
                .add(FFBlocks.PILLAR_CORAL_BLOCK.get())
                .add(FFBlocks.HAMMER_CORAL_BLOCK.get())
        ;
    }

    private void appendCorals() {
        getOrCreateTagBuilder(BlockTags.CORALS)
                .add(FFBlocks.FLOWER_CORAL_FAN.get())
                .add(FFBlocks.SUN_CORAL_FAN.get())
                .add(FFBlocks.LEAF_CORAL_FAN.get())
                .add(FFBlocks.PILLAR_CORAL_FAN.get())
                .add(FFBlocks.HAMMER_CORAL_FAN.get())
        ;
    }

    private void appendCoralPlants() {
        getOrCreateTagBuilder(BlockTags.CORAL_PLANTS)
                .add(FFBlocks.FLOWER_CORAL.get())
                .add(FFBlocks.SUN_CORAL.get())
                .add(FFBlocks.LEAF_CORAL.get())
                .add(FFBlocks.PILLAR_CORAL.get())
                .add(FFBlocks.HAMMER_CORAL.get())
        ;
    }

    private void appendWallCorals() {
        getOrCreateTagBuilder(BlockTags.WALL_CORALS)
                .add(FFBlocks.FLOWER_CORAL_WALL_FAN.get())
                .add(FFBlocks.SUN_CORAL_WALL_FAN.get())
                .add(FFBlocks.LEAF_CORAL_WALL_FAN.get())
                .add(FFBlocks.PILLAR_CORAL_WALL_FAN.get())
                .add(FFBlocks.HAMMER_CORAL_WALL_FAN.get())
        ;
    }

    private void appendIlmeniteOreReplaceable() {
        getOrCreateTagBuilder(FFTags.BlockT.ILMENITE_ORE_REPLACEABLE)
                .add(Blocks.SAND)
                .add(Blocks.SANDSTONE)
        ;
    }

    private void appendOceanOreReplaceable() {
        getOrCreateTagBuilder(FFTags.BlockT.OCEAN_ORE_REPLACEABLE)
                .add(Blocks.GRAVEL)
                .add(Blocks.STONE)
                .add(Blocks.DEEPSLATE)
        ;
    }

    private void appendSand() {
        getOrCreateTagBuilder(BlockTags.SAND)
                .add(FFBlocks.DUNE_SAND.get())
        ;
    }

    private void appendRails() {
        getOrCreateTagBuilder(BlockTags.RAILS)
                .add(FFBlocks.DISTURBANCE_RAIL.get())
        ;
    }

    private void appendCandles() {
        getOrCreateTagBuilder(BlockTags.CANDLES)
                .add(FFBlocks.NOVAJELLY_CANDLE.get())
        ;
    }

    private void appendReplaceable() {
        getOrCreateTagBuilder(BlockTags.REPLACEABLE)

        ;
    }
}
