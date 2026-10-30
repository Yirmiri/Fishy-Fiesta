package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.common.publicized.*;
import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.ColorRGBA;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.block.*;
import net.yirmiri.fishy_fiesta.common.block.publics.*;
import net.yirmiri.fishy_fiesta.common.block.entity.angling_table.AnglingTableBlock;
import net.yirmiri.fishy_fiesta.common.block.entity.fish_plaque.FishPlaqueBlock;
import net.yirmiri.fishy_fiesta.common.block.nature.*;
import net.yirmiri.fishy_fiesta.common.block.publics.PublicSeagrassBlock;
import net.yirmiri.fishy_fiesta.common.util.FFProperties;
import net.yirmiri.fishy_fiesta.core.init.FFBlockSets;
import net.yirmiri.fishy_fiesta.core.init.FFLootTables;
import net.yirmiri.fishy_fiesta.core.init.FFTags;

import java.util.HashMap;
import java.util.function.Supplier;

public class FFBlocks {
    //MISC
    public static final Supplier<Block> CLAM = register("clam", () -> new ClamBlock(FFProperties.BlockP.CLAM), true);
    public static final Supplier<Block> DUNE_SAND = register("dune_sand", () -> new ColoredFallingBlock(new ColorRGBA(14406560), FFProperties.BlockP.DUNE_SAND), true);
    public static final Supplier<Block> DUNE_SAND_LAYER = register("dune_sand_layer", () -> new WaterloggedLayerBlock(FFProperties.BlockP.DUNE_SAND_LAYER), true);
    public static final Supplier<Block> MOSSY_SANDSTONE = register("mossy_sandstone", () -> new Block(FFProperties.BlockP.SANDSTONE), true);
    public static final Supplier<Block> MOSSY_CHISELED_SANDSTONE = register("mossy_chiseled_sandstone", () -> new Block(FFProperties.BlockP.SANDSTONE), true);
    public static final Supplier<Block> PUFFER_BLOCK = register("puffer_block", () -> new PufferBlock(FFProperties.BlockP.PUFFER), true);
    public static final Supplier<Block> BARNACLES = register("barnacles", () -> new BarnaclesBlock(FFProperties.BlockP.BARNACLES), true);
    public static final Supplier<Block> STORMY_CLOUD_BLOCK = register("stormy_cloud_block", () -> new WeatherCloudBlock(null, 1.1F, FFProperties.BlockP.RAIN_CLOUD), false);
    public static final Supplier<Block> RAINY_CLOUD_BLOCK = register("rainy_cloud_block", () -> new WeatherCloudBlock(STORMY_CLOUD_BLOCK.get().defaultBlockState(), 0.35F, FFProperties.BlockP.RAIN_CLOUD), false);
    public static final Supplier<Block> CLOUD_BLOCK = register("cloud_block", () -> new CloudBlock(RAINY_CLOUD_BLOCK.get().defaultBlockState(), FFProperties.BlockP.CLOUD), false);
    public static final Supplier<Block> PINEAPPLE = register("pineapple", () -> new PineappleBlock(FFProperties.BlockP.PINEAPPLE), true);
    public static final Supplier<Block> PINEAPPLE_CROWN = register("pineapple_crown", () -> new PineappleCrownBlock(FFProperties.BlockP.SHORT_GRASS), true);
    public static final Supplier<Block> ANGLING_TABLE = register("angling_table", () -> new AnglingTableBlock(FFProperties.BlockP.TABLE), true);
    public static final Supplier<Block> FISH_PLAQUE = register("fish_plaque", () -> new FishPlaqueBlock(FFProperties.BlockP.PLAQUE), true);
    public static final Supplier<Block> DISTURBANCE_RAIL = register("disturbance_rail", () -> new DisturbanceRailBlock(FFProperties.BlockP.RAIL), true);

    public static final Supplier<Block> PITCH_BLOCK = register("pitch_block", () -> new Block(FFProperties.BlockP.PITCH), true);
    public static final Supplier<Block> PITCH_BRICKS = register("pitch_bricks", () -> new Block(FFProperties.BlockP.PITCH), true);
    public static final Supplier<Block> PITCH_BRICK_STAIRS = register("pitch_brick_stairs", () -> new PublicStairBlock(PITCH_BRICKS.get().defaultBlockState(), FFProperties.BlockP.PITCH), true);
    public static final Supplier<Block> PITCH_BRICK_SLAB = register("pitch_brick_slab", () -> new SlabBlock(FFProperties.BlockP.PITCH), true);

    //CRATES
    public static final Supplier<Block> CRATE = register("crate", () -> new CrateBlock(ItemTags.AXES, FFProperties.BlockP.CRATE), true);
    public static final Supplier<Block> MOSSY_CRATE = register("mossy_crate", () -> new OpenableCrateBlock(ItemTags.AXES, CRATE.get().defaultBlockState(), FFLootTables.MOSSY_CRATE, FFProperties.BlockP.CRATE), true);
    public static final Supplier<Block> CHAINED_CRATE = register("chained_crate", () -> new OpenableCrateBlock(FFTags.ItemT.WOODEN_CRATE_KEYS, CRATE.get().defaultBlockState(), FFLootTables.CHAINED_CRATE, FFProperties.BlockP.CRATE), true);

    public static final Supplier<Block> METAL_CRATE = register("metal_crate", () -> new CrateBlock(ItemTags.PICKAXES, FFProperties.BlockP.METAL_CRATE), true);
    public static final Supplier<Block> MOSSY_METAL_CRATE = register("mossy_metal_crate", () -> new OpenableCrateBlock(ItemTags.PICKAXES, METAL_CRATE.get().defaultBlockState(), FFLootTables.MOSSY_METAL_CRATE, FFProperties.BlockP.METAL_CRATE), true);
    public static final Supplier<Block> CHAINED_METAL_CRATE = register("chained_metal_crate", () -> new OpenableCrateBlock(FFTags.ItemT.METAL_CRATE_KEYS, METAL_CRATE.get().defaultBlockState(), FFLootTables.CHAINED_METAL_CRATE, FFProperties.BlockP.METAL_CRATE), true);

    public static final Supplier<Block> RUSTY_CRATE = register("rusty_crate", () -> new CrateBlock(ItemTags.PICKAXES, FFProperties.BlockP.RUSTY_CRATE), true);
    public static final Supplier<Block> MOSSY_RUSTY_CRATE = register("mossy_rusty_crate", () -> new RustyOpenableCrateBlock(ItemTags.PICKAXES, RUSTY_CRATE.get().defaultBlockState(), FFLootTables.MOSSY_RUSTY_CRATE, FFProperties.BlockP.RUSTY_CRATE), true);
    public static final Supplier<Block> CHAINED_RUSTY_CRATE = register("chained_rusty_crate", () -> new RustyOpenableCrateBlock(FFTags.ItemT.RUSTY_CRATE_KEYS, RUSTY_CRATE.get().defaultBlockState(), FFLootTables.CHAINED_RUSTY_CRATE, FFProperties.BlockP.RUSTY_CRATE), true);

    //ILMENITE
    public static final Supplier<Block> ILMENITE_BLOCK = register("ilmenite_block", () -> new Block(FFProperties.BlockP.ILMENITE), true);
    public static final Supplier<Block> RAW_ILMENITE_BLOCK = register("raw_ilmenite_block", () -> new Block(FFProperties.BlockP.RAW_ILMENITE), true);
    public static final Supplier<Block> ILMENITE_ORE = register("ilmenite_ore", () -> new DropExperienceBlock(ConstantInt.of(0), FFProperties.BlockP.ILMENITE_ORE), true);
    public static final Supplier<Block> VALVE = register("valve", () -> new ValveBlock(FFProperties.BlockP.VALVE), true);
    public static final Supplier<Block> ILMENITE_GRATE = register("ilmenite_grate", () -> new PublicWaterloggedTransparentBlock(FFProperties.BlockP.ILMENITE_GRATE), true);
    public static final Supplier<Block> ILMENITE_BARS = register("ilmenite_bars", () -> new PublicIronBarsBlock(FFProperties.BlockP.ILMENITE_BARS), true);
    public static final Supplier<Block> ILMENITE_CHAIN = register("ilmenite_chain", () -> new ChainBlock(FFProperties.BlockP.ILMENITE_CHAIN), true);
    public static final Supplier<Block> CUT_ILMENITE = register("cut_ilmenite", () -> new Block(FFProperties.BlockP.ILMENITE), true);
    public static final Supplier<Block> CUT_ILMENITE_STAIRS = register("cut_ilmenite_stairs", () -> new PublicStairBlock(CUT_ILMENITE.get().defaultBlockState(), FFProperties.BlockP.ILMENITE), true);
    public static final Supplier<Block> CUT_ILMENITE_SLAB = register("cut_ilmenite_slab", () -> new SlabBlock(FFProperties.BlockP.ILMENITE), true);
    public static final Supplier<Block> PERCEPTIVE_PRESSURE_PLATE = register("perceptive_pressure_plate", () -> new IlmenitePressurePlate(FFBlockSets.ILMENITE, FFProperties.BlockP.ILMENITE_PLATE), true);
    public static final Supplier<Block> ILMENITE_DOOR = register("ilmenite_door", () -> new PublicDoorBlock(FFBlockSets.ILMENITE, FFProperties.BlockP.ILMENITE_DOOR), true);
    public static final Supplier<Block> ILMENITE_TRAPDOOR = register("ilmenite_trapdoor", () -> new PublicTrapdoorBlock(FFBlockSets.ILMENITE, FFProperties.BlockP.ILMENITE_TRAPDOOR), true);
    public static final Supplier<Block> ILMENITE_LADDER = register("ilmenite_ladder", () -> new PublicLadderBlock(FFProperties.BlockP.ILMENITE_LADDER), true);
    public static final Supplier<Block> ILMENITE_TILES = register("ilmenite_tiles", () -> new Block(FFProperties.BlockP.ILMENITE), true);
    public static final Supplier<Block> ILMENITE_TILE_STAIRS = register("ilmenite_tile_stairs", () -> new PublicStairBlock(CUT_ILMENITE.get().defaultBlockState(), FFProperties.BlockP.ILMENITE), true);
    public static final Supplier<Block> ILMENITE_TILE_SLAB = register("ilmenite_tile_slab", () -> new SlabBlock(FFProperties.BlockP.ILMENITE), true);
    public static final Supplier<Block> ILMENITE_BRICKS = register("ilmenite_bricks", () -> new Block(FFProperties.BlockP.ILMENITE), true);
    public static final Supplier<Block> ILMENITE_BRICK_STAIRS = register("ilmenite_brick_stairs", () -> new PublicStairBlock(CUT_ILMENITE.get().defaultBlockState(), FFProperties.BlockP.ILMENITE), true);
    public static final Supplier<Block> ILMENITE_BRICK_SLAB = register("ilmenite_brick_slab", () -> new SlabBlock(FFProperties.BlockP.ILMENITE), true);
    public static final Supplier<Block> ILMENITE_LAMP = register("ilmenite_lamp", () -> new Block(FFProperties.BlockP.ILMENITE_LAMP), true);
    public static final Supplier<Block> ILMENITE_PILLAR = register("ilmenite_pillar", () -> new RotatedPillarBlock(FFProperties.BlockP.ILMENITE), true);
    public static final Supplier<Block> CHISELED_ILMENITE = register("chiseled_ilmenite", () -> new Block(FFProperties.BlockP.ILMENITE), true);
    public static final Supplier<Block> ILMENITE_SCAFFOLDING = register("ilmenite_scaffolding", () -> new IlmeniteScaffoldingBlock(FFProperties.BlockP.ILMENITE_SCAFFOLDING), false);

    //PEARL
    public static final Supplier<Block> SILVER_PEARL_LANTERN = register("silver_pearl_lantern", () -> new PearlLanternBlock(FFProperties.BlockP.PEARL_LANTERN), true);
    public static final Supplier<Block> MURKY_PEARL_LANTERN = register("murky_pearl_lantern", () -> new PearlLanternBlock(FFProperties.BlockP.PEARL_LANTERN), true);
    public static final Supplier<Block> ROSE_PEARL_LANTERN = register("rose_pearl_lantern", () -> new PearlLanternBlock(FFProperties.BlockP.PEARL_LANTERN), true);
    public static final Supplier<Block> SILVER_PEARL_BLOCK = register("silver_pearl_block", () -> new Block(FFProperties.BlockP.PEARL_BLOCK), true);
    public static final Supplier<Block> MURKY_PEARL_BLOCK = register("murky_pearl_block", () -> new Block(FFProperties.BlockP.PEARL_BLOCK), true);
    public static final Supplier<Block> ROSE_PEARL_BLOCK = register("rose_pearl_block", () -> new Block(FFProperties.BlockP.PEARL_BLOCK), true);
    public static final Supplier<Block> SILVER_SEA_GLASS = register("silver_sea_glass", () -> new SeaGlassBlock(FFProperties.BlockP.SEA_GLASS), true);
    public static final Supplier<Block> MURKY_SEA_GLASS = register("murky_sea_glass", () -> new SeaGlassBlock(FFProperties.BlockP.SEA_GLASS), true);
    public static final Supplier<Block> ROSE_SEA_GLASS = register("rose_sea_glass", () -> new SeaGlassBlock(FFProperties.BlockP.SEA_GLASS), true);

    //NOVAJELLY
    public static final Supplier<Block> NOVAJELLY_TORCH = register("novajelly_torch", () -> new NovajellyTorchBlock(FFProperties.BlockP.NOVAJELLY_TORCH), false);
    public static final Supplier<Block> WALL_NOVAJELLY_TORCH = register("wall_novajelly_torch", () -> new NovajellyWallTorchBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WALL_TORCH).dropsLike(NOVAJELLY_TORCH.get()).lightLevel(s -> 12)), false);
    public static final Supplier<Block> NOVAJELLY_CANDLE = register("novajelly_candle", () -> new NovajellyCandleBlock(FFProperties.BlockP.NOVAJELLY_CANDLE), true);
    public static final Supplier<Block> SHOCKER = register("shocker", () -> new ShockerBlock(FFProperties.BlockP.SHOCKER), true);

    //SOLESTITE
    public static final Supplier<Block> SOLESTITE = register("solestite", () -> new Block(FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> SOLESTITE_STAIRS = register("solestite_stairs", () -> new PublicStairBlock(SOLESTITE.get().defaultBlockState(), FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> SOLESTITE_SLAB = register("solestite_slab", () -> new SlabBlock(FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> SOLESTITE_WALL = register("solestite_wall", () -> new WallBlock(FFProperties.BlockP.SOLESTITE), true);

    public static final Supplier<Block> PRISTINE_SOLESTITE = register("pristine_solestite", () -> new Block(FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> PRISTINE_SOLESTITE_STAIRS = register("pristine_solestite_stairs", () -> new PublicStairBlock(PRISTINE_SOLESTITE.get().defaultBlockState(), FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> PRISTINE_SOLESTITE_SLAB = register("pristine_solestite_slab", () -> new SlabBlock(FFProperties.BlockP.SOLESTITE), true);

    public static final Supplier<Block> SOLESTITE_BRICKS = register("solestite_bricks", () -> new Block(FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> SOLESTITE_BRICK_STAIRS = register("solestite_brick_stairs", () -> new PublicStairBlock(SOLESTITE.get().defaultBlockState(), FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> SOLESTITE_BRICK_SLAB = register("solestite_brick_slab", () -> new SlabBlock(FFProperties.BlockP.SOLESTITE), true);

    public static final Supplier<Block> SOLESTITE_TILES = register("solestite_tiles", () -> new Block(FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> SOLESTITE_TILE_STAIRS = register("solestite_tile_stairs", () -> new PublicStairBlock(SOLESTITE_TILES.get().defaultBlockState(), FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> SOLESTITE_TILE_SLAB = register("solestite_tile_slab", () -> new SlabBlock(FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> SOLESTITE_TILE_WALL = register("solestite_tile_wall", () -> new WallBlock(FFProperties.BlockP.SOLESTITE), true);

    public static final Supplier<Block> CHISELED_SOLESTITE = register("chiseled_solestite", () -> new Block(FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> SOLESTITE_PILLAR = register("solestite_pillar", () -> new RotatedPillarBlock(FFProperties.BlockP.SOLESTITE), true);

    public static final Supplier<Block> SOL_LANTERN = register("sol_lantern", () -> new Block(FFProperties.BlockP.LANTERN), true);

    //DARK SOLESTITE
    public static final Supplier<Block> DARK_SOLESTITE = register("dark_solestite", () -> new Block(FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> DARK_SOLESTITE_STAIRS = register("dark_solestite_stairs", () -> new PublicStairBlock(DARK_SOLESTITE.get().defaultBlockState(), FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> DARK_SOLESTITE_SLAB = register("dark_solestite_slab", () -> new SlabBlock(FFProperties.BlockP.SOLESTITE), true);

    public static final Supplier<Block> PRISTINE_DARK_SOLESTITE = register("pristine_dark_solestite", () -> new Block(FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> PRISTINE_DARK_SOLESTITE_STAIRS = register("pristine_dark_solestite_stairs", () -> new PublicStairBlock(PRISTINE_DARK_SOLESTITE.get().defaultBlockState(), FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> PRISTINE_DARK_SOLESTITE_SLAB = register("pristine_dark_solestite_slab", () -> new SlabBlock(FFProperties.BlockP.SOLESTITE), true);

    public static final Supplier<Block> DARK_SOLESTITE_BRICKS = register("dark_solestite_bricks", () -> new Block(FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> DARK_SOLESTITE_BRICK_STAIRS = register("dark_solestite_brick_stairs", () -> new PublicStairBlock(DARK_SOLESTITE.get().defaultBlockState(), FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> DARK_SOLESTITE_BRICK_SLAB = register("dark_solestite_brick_slab", () -> new SlabBlock(FFProperties.BlockP.SOLESTITE), true);

    public static final Supplier<Block> DARK_SOLESTITE_TILES = register("dark_solestite_tiles", () -> new Block(FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> DARK_SOLESTITE_TILE_STAIRS = register("dark_solestite_tile_stairs", () -> new PublicStairBlock(DARK_SOLESTITE_TILES.get().defaultBlockState(), FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> DARK_SOLESTITE_TILE_SLAB = register("dark_solestite_tile_slab", () -> new SlabBlock(FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> DARK_SOLESTITE_TILE_WALL = register("dark_solestite_tile_wall", () -> new WallBlock(FFProperties.BlockP.SOLESTITE), true);

    public static final Supplier<Block> CHISELED_DARK_SOLESTITE = register("chiseled_dark_solestite", () -> new Block(FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> DARK_SOLESTITE_PILLAR = register("dark_solestite_pillar", () -> new RotatedPillarBlock(FFProperties.BlockP.SOLESTITE), true);

    public static final Supplier<Block> LUA_LANTERN = register("lua_lantern", () -> new Block(FFProperties.BlockP.LANTERN), true);

    //PRISMARINE
    public static final Supplier<Block> PRISTINE_PRISMARINE = register("pristine_prismarine", () -> new Block(FFProperties.BlockP.PRISMARINE), true);
    public static final Supplier<Block> PRISTINE_PRISMARINE_STAIRS = register("pristine_prismarine_stairs", () -> new PublicStairBlock(PRISTINE_PRISMARINE.get().defaultBlockState(), FFProperties.BlockP.PRISMARINE), true);
    public static final Supplier<Block> PRISTINE_PRISMARINE_SLAB = register("pristine_prismarine_slab", () -> new SlabBlock(FFProperties.BlockP.PRISMARINE), true);

    public static final Supplier<Block> PRISMARINE_TILES = register("prismarine_tiles", () -> new Block(FFProperties.BlockP.PRISMARINE), true);
    public static final Supplier<Block> PRISMARINE_TILE_STAIRS = register("prismarine_tile_stairs", () -> new PublicStairBlock(PRISMARINE_TILES.get().defaultBlockState(), FFProperties.BlockP.PRISMARINE), true);
    public static final Supplier<Block> PRISMARINE_TILE_SLAB = register("prismarine_tile_slab", () -> new SlabBlock(FFProperties.BlockP.PRISMARINE), true);
    public static final Supplier<Block> PRISMARINE_TILE_WALL = register("prismarine_tile_wall", () -> new WallBlock(FFProperties.BlockP.PRISMARINE), true);

    public static final Supplier<Block> CHISELED_PRISMARINE = register("chiseled_prismarine", () -> new Block(FFProperties.BlockP.PRISMARINE), true);
    public static final Supplier<Block> PRISMARINE_PILLAR = register("prismarine_pillar", () -> new RotatedPillarBlock(FFProperties.BlockP.PRISMARINE), true);

    //DARK PRISMARINE
    public static final Supplier<Block> DARK_PRISMARINE_BRICKS = register("dark_prismarine_bricks", () -> new Block(FFProperties.BlockP.PRISMARINE), true);
    public static final Supplier<Block> DARK_PRISMARINE_BRICK_STAIRS = register("dark_prismarine_brick_stairs", () -> new PublicStairBlock(DARK_PRISMARINE_BRICKS.get().defaultBlockState(), FFProperties.BlockP.PRISMARINE), true);
    public static final Supplier<Block> DARK_PRISMARINE_BRICK_SLAB = register("dark_prismarine_brick_slab", () -> new SlabBlock(FFProperties.BlockP.PRISMARINE), true);

    public static final Supplier<Block> PRISTINE_DARK_PRISMARINE = register("pristine_dark_prismarine", () -> new Block(FFProperties.BlockP.PRISMARINE), true);
    public static final Supplier<Block> PRISTINE_DARK_PRISMARINE_STAIRS = register("pristine_dark_prismarine_stairs", () -> new PublicStairBlock(PRISTINE_DARK_PRISMARINE.get().defaultBlockState(), FFProperties.BlockP.PRISMARINE), true);
    public static final Supplier<Block> PRISTINE_DARK_PRISMARINE_SLAB = register("pristine_dark_prismarine_slab", () -> new SlabBlock(FFProperties.BlockP.PRISMARINE), true);

    public static final Supplier<Block> DARK_PRISMARINE_TILES = register("dark_prismarine_tiles", () -> new Block(FFProperties.BlockP.PRISMARINE), true);
    public static final Supplier<Block> DARK_PRISMARINE_TILE_STAIRS = register("dark_prismarine_tile_stairs", () -> new PublicStairBlock(DARK_PRISMARINE_TILES.get().defaultBlockState(), FFProperties.BlockP.PRISMARINE), true);
    public static final Supplier<Block> DARK_PRISMARINE_TILE_SLAB = register("dark_prismarine_tile_slab", () -> new SlabBlock(FFProperties.BlockP.PRISMARINE), true);
    public static final Supplier<Block> DARK_PRISMARINE_TILE_WALL = register("dark_prismarine_tile_wall", () -> new WallBlock(FFProperties.BlockP.PRISMARINE), true);

    public static final Supplier<Block> CHISELED_DARK_PRISMARINE = register("chiseled_dark_prismarine", () -> new Block(FFProperties.BlockP.SOLESTITE), true);
    public static final Supplier<Block> DARK_PRISMARINE_PILLAR = register("dark_prismarine_pillar", () -> new RotatedPillarBlock(FFProperties.BlockP.SOLESTITE), true);

    public static final Supplier<Block> DEEP_SEA_LANTERN = register("deep_sea_lantern", () -> new Block(FFProperties.BlockP.LANTERN), true);

    //NATURAL
    public static final Supplier<Block> VIOLA_BELLS = register("viola_bells", () -> new ViolaBellsBlock(MobEffects.WATER_BREATHING, 7, true, FFProperties.BlockP.UNDERWATER_FLOWER), true);
    public static final Supplier<Block> BROMELIAD = register("bromeliad", () -> new UnderwaterFlowerBlock(MobEffects.POISON, 5, true, FFProperties.BlockP.UNDERWATER_FLOWER_ROOT), true);
    public static final Supplier<Block> SCARLET_ROTALA = register("scarlet_rotala", () -> new UnderwaterTallFlowerBlock(FFProperties.BlockP.UNDERWATER_FLOWER), true);

    //SCARLET SHALLOWS
    public static final Supplier<Block> SCARLET_MOSS_BLOCK = register("scarlet_moss_block", () -> new ScarletMossBlock(FFProperties.BlockP.MOSS), true);
    public static final Supplier<Block> SCARLET_MOSS_CARPET = register("scarlet_moss_carpet", () -> new ScarletMossCarpetBlock(FFProperties.BlockP.MOSS_CARPET), true);
    public static final Supplier<Block> TALL_SCARLET_SEAGRASS = register("tall_scarlet_seagrass", () -> new TallScarletSeagrassBlock(FFProperties.BlockP.TALL_SEAGRASS), false);
    public static final Supplier<Block> SCARLET_SEAGRASS = register("scarlet_seagrass", () -> new PublicSeagrassBlock(TALL_SCARLET_SEAGRASS.get(), FFProperties.BlockP.SEAGRASS), true);
    public static final Supplier<Block> SCARLET_KELP = register("scarlet_kelp", () -> new ScarletKelpBlock(FFProperties.BlockP.KELP), true);
    public static final Supplier<Block> SCARLET_KELP_PLANT = register("scarlet_kelp_plant", () -> new ScarletKelpPlantBlock(FFProperties.BlockP.KELP_PLANT), false);

    //DEEP END
    public static final Supplier<Block> GHOSTWEAVE = register("ghostweave", () -> new GhostweaveBlock(FFProperties.BlockP.GHOSTWEAVE), true);
    public static final Supplier<Block> GHOSTWEEDS = register("ghostweeds", () -> new GhostweedsBlock(FFProperties.BlockP.GHOSTWEEDS), true);

    //THERMOSLATE
    public static final Supplier<Block> COLD_THERMOSLATE_VENT = register("cold_thermoslate_vent", () -> new ThermalVentBlock(FFProperties.BlockP.THERMOSLATE), true);
    public static final Supplier<Block> COLD_THERMOSLATE = register("cold_thermoslate", () -> new Block(FFProperties.BlockP.THERMOSLATE), true);
    public static final Supplier<Block> COLD_THERMOSLATE_STAIRS = register("cold_thermoslate_stairs", () -> new PublicStairBlock(COLD_THERMOSLATE.get().defaultBlockState(), FFProperties.BlockP.THERMOSLATE), true);
    public static final Supplier<Block> COLD_THERMOSLATE_SLAB = register("cold_thermoslate_slab", () -> new SlabBlock(FFProperties.BlockP.THERMOSLATE), true);
    public static final Supplier<Block> COLD_THERMOSLATE_WALL = register("cold_thermoslate_wall", () -> new WallBlock(FFProperties.BlockP.THERMOSLATE), true);

    public static final Supplier<Block> COLD_THERMOSLATE_BRICKS = register("cold_thermoslate_bricks", () -> new Block(FFProperties.BlockP.THERMOSLATE_BRICKS), true);
    public static final Supplier<Block> COLD_THERMOSLATE_BRICK_STAIRS = register("cold_thermoslate_brick_stairs", () -> new PublicStairBlock(COLD_THERMOSLATE_BRICKS.get().defaultBlockState(), FFProperties.BlockP.THERMOSLATE_BRICKS), true);
    public static final Supplier<Block> COLD_THERMOSLATE_BRICK_SLAB = register("cold_thermoslate_brick_slab", () -> new SlabBlock(FFProperties.BlockP.THERMOSLATE_BRICKS), true);
    public static final Supplier<Block> COLD_THERMOSLATE_BRICK_WALL = register("cold_thermoslate_brick_wall", () -> new WallBlock(FFProperties.BlockP.THERMOSLATE_BRICKS), true);

    public static final Supplier<Block> WARM_THERMOSLATE_VENT = register("warm_thermoslate_vent", () -> new ThermalVentBlock(FFProperties.BlockP.THERMOSLATE), true);
    public static final Supplier<Block> WARM_THERMOSLATE = register("warm_thermoslate", () -> new Block(FFProperties.BlockP.THERMOSLATE), true);
    public static final Supplier<Block> WARM_THERMOSLATE_STAIRS = register("warm_thermoslate_stairs", () -> new PublicStairBlock(WARM_THERMOSLATE.get().defaultBlockState(), FFProperties.BlockP.THERMOSLATE), true);
    public static final Supplier<Block> WARM_THERMOSLATE_SLAB = register("warm_thermoslate_slab", () -> new SlabBlock(FFProperties.BlockP.THERMOSLATE), true);
    public static final Supplier<Block> WARM_THERMOSLATE_WALL = register("warm_thermoslate_wall", () -> new WallBlock(FFProperties.BlockP.THERMOSLATE), true);

    public static final Supplier<Block> WARM_THERMOSLATE_BRICKS = register("warm_thermoslate_bricks", () -> new Block(FFProperties.BlockP.THERMOSLATE_BRICKS), true);
    public static final Supplier<Block> WARM_THERMOSLATE_BRICK_STAIRS = register("warm_thermoslate_brick_stairs", () -> new PublicStairBlock(WARM_THERMOSLATE_BRICKS.get().defaultBlockState(), FFProperties.BlockP.THERMOSLATE_BRICKS), true);
    public static final Supplier<Block> WARM_THERMOSLATE_BRICK_SLAB = register("warm_thermoslate_brick_slab", () -> new SlabBlock(FFProperties.BlockP.THERMOSLATE_BRICKS), true);
    public static final Supplier<Block> WARM_THERMOSLATE_BRICK_WALL = register("warm_thermoslate_brick_wall", () -> new WallBlock(FFProperties.BlockP.THERMOSLATE_BRICKS), true);

    //BLUEPETRA
    public static final Supplier<Block> BLUEPETRA = register("bluepetra", () -> new Block(FFProperties.BlockP.BLUEPETRA), true);
    public static final Supplier<Block> BLUEPETRA_STAIRS = register("bluepetra_stairs", () -> new PublicStairBlock(BLUEPETRA.get().defaultBlockState(), FFProperties.BlockP.BLUEPETRA), true);
    public static final Supplier<Block> BLUEPETRA_SLAB = register("bluepetra_slab", () -> new SlabBlock(FFProperties.BlockP.BLUEPETRA), true);
    public static final Supplier<Block> BLUEPETRA_WALL = register("bluepetra_wall", () -> new WallBlock(FFProperties.BlockP.BLUEPETRA), true);

    public static final Supplier<Block> POLISHED_BLUEPETRA = register("polished_bluepetra", () -> new Block(FFProperties.BlockP.POLISHED_BLUEPETRA), true);
    public static final Supplier<Block> POLISHED_BLUEPETRA_STAIRS = register("polished_bluepetra_stairs", () -> new PublicStairBlock(POLISHED_BLUEPETRA.get().defaultBlockState(), FFProperties.BlockP.POLISHED_BLUEPETRA), true);
    public static final Supplier<Block> POLISHED_BLUEPETRA_SLAB = register("polished_bluepetra_slab", () -> new SlabBlock(FFProperties.BlockP.POLISHED_BLUEPETRA), true);
    public static final Supplier<Block> POLISHED_BLUEPETRA_WALL = register("polished_bluepetra_wall", () -> new WallBlock(FFProperties.BlockP.POLISHED_BLUEPETRA), true);

    public static final Supplier<Block> BLUEPETRA_BRICKS = register("bluepetra_bricks", () -> new Block(FFProperties.BlockP.BLUEPETRA_BRICKS), true);
    public static final Supplier<Block> BLUEPETRA_BRICK_STAIRS = register("bluepetra_brick_stairs", () -> new PublicStairBlock(BLUEPETRA_BRICKS.get().defaultBlockState(), FFProperties.BlockP.BLUEPETRA_BRICKS), true);
    public static final Supplier<Block> BLUEPETRA_BRICK_SLAB = register("bluepetra_brick_slab", () -> new SlabBlock(FFProperties.BlockP.BLUEPETRA_BRICKS), true);
    public static final Supplier<Block> BLUEPETRA_BRICK_WALL = register("bluepetra_brick_wall", () -> new WallBlock(FFProperties.BlockP.BLUEPETRA_BRICKS), true);
    public static final Supplier<Block> CRACKED_BLUEPETRA_BRICKS = register("cracked_bluepetra_bricks", () -> new Block(FFProperties.BlockP.BLUEPETRA_BRICKS), true);

    //ALGID TETRITE
    public static final Supplier<Block> ALGID_TETRITE = register("algid_tetrite", () -> new RotatedPillarBlock(FFProperties.BlockP.TETRITE), true);
    public static final Supplier<Block> ALGID_TETRITE_STAIRS = register("algid_tetrite_stairs", () -> new PublicStairBlock(ALGID_TETRITE.get().defaultBlockState(), FFProperties.BlockP.TETRITE), true);
    public static final Supplier<Block> ALGID_TETRITE_SLAB = register("algid_tetrite_slab", () -> new SlabBlock(FFProperties.BlockP.TETRITE), true);
    public static final Supplier<Block> ALGID_TETRITE_WALL = register("algid_tetrite_wall", () -> new WallBlock(FFProperties.BlockP.TETRITE), true);

    public static final Supplier<Block> SMOOTH_ALGID_TETRITE = register("smooth_algid_tetrite", () -> new Block(FFProperties.BlockP.TETRITE), true);
    public static final Supplier<Block> SMOOTH_ALGID_TETRITE_STAIRS = register("smooth_algid_tetrite_stairs", () -> new PublicStairBlock(SMOOTH_ALGID_TETRITE.get().defaultBlockState(), FFProperties.BlockP.TETRITE), true);
    public static final Supplier<Block> SMOOTH_ALGID_TETRITE_SLAB = register("smooth_algid_tetrite_slab", () -> new SlabBlock(FFProperties.BlockP.TETRITE), true);

    //CLEMENT TETRITE
    public static final Supplier<Block> CLEMENT_TETRITE = register("clement_tetrite", () -> new RotatedPillarBlock(FFProperties.BlockP.TETRITE), true);
    public static final Supplier<Block> CLEMENT_TETRITE_STAIRS = register("clement_tetrite_stairs", () -> new PublicStairBlock(CLEMENT_TETRITE.get().defaultBlockState(), FFProperties.BlockP.TETRITE), true);
    public static final Supplier<Block> CLEMENT_TETRITE_SLAB = register("clement_tetrite_slab", () -> new SlabBlock(FFProperties.BlockP.TETRITE), true);
    public static final Supplier<Block> CLEMENT_TETRITE_WALL = register("clement_tetrite_wall", () -> new WallBlock(FFProperties.BlockP.TETRITE), true);

    public static final Supplier<Block> SMOOTH_CLEMENT_TETRITE = register("smooth_clement_tetrite", () -> new Block(FFProperties.BlockP.TETRITE), true);
    public static final Supplier<Block> SMOOTH_CLEMENT_TETRITE_STAIRS = register("smooth_clement_tetrite_stairs", () -> new PublicStairBlock(SMOOTH_CLEMENT_TETRITE.get().defaultBlockState(), FFProperties.BlockP.TETRITE), true);
    public static final Supplier<Block> SMOOTH_CLEMENT_TETRITE_SLAB = register("smooth_clement_tetrite_slab", () -> new SlabBlock(FFProperties.BlockP.TETRITE), true);

    //TEPID TETRITE
    public static final Supplier<Block> TEPID_TETRITE = register("tepid_tetrite", () -> new RotatedPillarBlock(FFProperties.BlockP.TETRITE), true);
    public static final Supplier<Block> TEPID_TETRITE_STAIRS = register("tepid_tetrite_stairs", () -> new PublicStairBlock(TEPID_TETRITE.get().defaultBlockState(), FFProperties.BlockP.TETRITE), true);
    public static final Supplier<Block> TEPID_TETRITE_SLAB = register("tepid_tetrite_slab", () -> new SlabBlock(FFProperties.BlockP.TETRITE), true);
    public static final Supplier<Block> TEPID_TETRITE_WALL = register("tepid_tetrite_wall", () -> new WallBlock(FFProperties.BlockP.TETRITE), true);

    public static final Supplier<Block> SMOOTH_TEPID_TETRITE = register("smooth_tepid_tetrite", () -> new Block(FFProperties.BlockP.TETRITE), true);
    public static final Supplier<Block> SMOOTH_TEPID_TETRITE_STAIRS = register("smooth_tepid_tetrite_stairs", () -> new PublicStairBlock(SMOOTH_TEPID_TETRITE.get().defaultBlockState(), FFProperties.BlockP.TETRITE), true);
    public static final Supplier<Block> SMOOTH_TEPID_TETRITE_SLAB = register("smooth_tepid_tetrite_slab", () -> new SlabBlock(FFProperties.BlockP.TETRITE), true);

    //MURKY TETRITE
    public static final Supplier<Block> MURKY_TETRITE = register("murky_tetrite", () -> new RotatedPillarBlock(FFProperties.BlockP.TETRITE), true);
    public static final Supplier<Block> MURKY_TETRITE_STAIRS = register("murky_tetrite_stairs", () -> new PublicStairBlock(MURKY_TETRITE.get().defaultBlockState(), FFProperties.BlockP.TETRITE), true);
    public static final Supplier<Block> MURKY_TETRITE_SLAB = register("murky_tetrite_slab", () -> new SlabBlock(FFProperties.BlockP.TETRITE), true);
    public static final Supplier<Block> MURKY_TETRITE_WALL = register("murky_tetrite_wall", () -> new WallBlock(FFProperties.BlockP.TETRITE), true);

    public static final Supplier<Block> SMOOTH_MURKY_TETRITE = register("smooth_murky_tetrite", () -> new Block(FFProperties.BlockP.TETRITE), true);
    public static final Supplier<Block> SMOOTH_MURKY_TETRITE_STAIRS = register("smooth_murky_tetrite_stairs", () -> new PublicStairBlock(SMOOTH_MURKY_TETRITE.get().defaultBlockState(), FFProperties.BlockP.TETRITE), true);
    public static final Supplier<Block> SMOOTH_MURKY_TETRITE_SLAB = register("smooth_murky_tetrite_slab", () -> new SlabBlock(FFProperties.BlockP.TETRITE), true);

    //ROE
    public static final Supplier<Block> COD_ROE = register("cod_roe", () -> new RoeBlock(() -> EntityType.COD,
            2, 5, 6000, FFProperties.BlockP.ROE), true);

    public static final Supplier<Block> SALMON_ROE = register("salmon_roe", () -> new RoeBlock(() -> EntityType.SALMON,
            2, 4, 6000, FFProperties.BlockP.ROE), true);

    public static final Supplier<Block> TROPICAL_FISH_ROE = register("tropical_fish_roe", () -> new RoeBlock(() -> EntityType.TROPICAL_FISH,
            2, 4, 7200, FFProperties.BlockP.ROE), true);

    public static final Supplier<Block> PUFFERFISH_ROE = register("pufferfish_roe", () -> new RoeBlock(() -> EntityType.PUFFERFISH,
            2, 3, 12000, FFProperties.BlockP.ROE), true);

    public static final Supplier<Block> MACKEREL_ROE = register("mackerel_roe", () -> new RoeBlock(FFEntities.MACKEREL::get,
            2, 5, 6000, FFProperties.BlockP.ROE), true);

    public static final Supplier<Block> GOLDFISH_ROE = register("goldfish_roe", () -> new RoeBlock(FFEntities.GOLDFISH::get,
            1, 2, 7200, FFProperties.BlockP.ROE), true);

    public static final Supplier<Block> SACABAMBASPIS_ROE = register("sacabambaspis_roe", () -> new RoeBlock(FFEntities.SACABAMBASPIS::get,
            2, 3, 12000, FFProperties.BlockP.ROE), true);

    public static final Supplier<Block> TETRA_ROE = register("tetra_roe", () -> new RoeBlock(FFEntities.TETRA::get,
            4, 6, 7200, FFProperties.BlockP.ROE), true);

    public static final Supplier<Block> BASS_ROE = register("bass_roe", () -> new RoeBlock(FFEntities.BASS::get,
            2, 3, 7200, FFProperties.BlockP.ROE), true);

    public static final Supplier<Block> RED_SNAPPER_ROE = register("red_snapper_roe", () -> new RoeBlock(FFEntities.RED_SNAPPER::get,
            2, 3, 6000, FFProperties.BlockP.ROE), true);

    public static final Supplier<Block> CARBONFIN_ROE = register("carbonfin_roe", () -> new RoeBlock(FFEntities.CARBONFIN::get,
            2, 4, 9600, FFProperties.BlockP.HARD_ROE), true);

    public static final Supplier<Block> AMEFISH_ROE = register("amefish_roe", () -> new RoeBlock(FFEntities.AMEFISH::get,
            1, 3, 9600, FFProperties.BlockP.CRYSTAL_ROE), true);

    public static final Supplier<Block> CARP_ROE = register("carp_roe", () -> new RoeBlock(FFEntities.CARP::get,
            2, 4, 7200, FFProperties.BlockP.ROE), true);

    public static final Supplier<Block> SANDFISH_ROE = register("sandfish_roe", () -> new RoeBlock(FFEntities.SANDFISH::get,
            1, 2, 6000, FFProperties.BlockP.ROE), true);

    public static final Supplier<Block> SILVER_FISH_ROE = register("silver_fish_roe", () -> new RoeBlock(FFEntities.SILVER_FISH::get,
            1, 2, 7200, FFProperties.BlockP.ROE), true);

    public static final Supplier<Block> TILAPIA_ROE = register("tilapia_roe", () -> new RoeBlock(FFEntities.TILAPIA::get,
            2, 3, 6000, FFProperties.BlockP.ROE), true);

    public static final Supplier<Block> MAGMAFIN_ROE = register("magmafin_roe", () -> new LavaRoeBlock(FFEntities.MAGMAFIN::get,
            1, 2, 9600, FFProperties.BlockP.ROE), true);

    public static final Supplier<Block> SLIMEFISH_ROE = register("slimefish_roe", () -> new RoeBlock(FFEntities.SLIMEFISH::get,
            1, 2, 9600, FFProperties.BlockP.ROE), true);

    public static final Supplier<Block> CUMULONIMBASS_ROE = register("cumulonimbass_roe", () -> new RoeBlock(FFEntities.CUMULONIMBASS::get,
            2, 3, 7200, FFProperties.BlockP.ROE), true);

    public static final Supplier<Block> STRATUSPAWN_ROE = register("stratuspawn_roe", () -> new RoeBlock(FFEntities.STRATUSPAWN::get,
            3, 5, 7200, FFProperties.BlockP.ROE), true);

    public static final Supplier<Block> FUR_BEARING_TROUT_ROE = register("fur_bearing_trout_roe", () -> new RoeBlock(FFEntities.FUR_BEARING_TROUT::get,
            2, 4, 6000, FFProperties.BlockP.ROE), true);

    public static final Supplier<Block> HERRING_ROE = register("herring_roe", () -> new RoeBlock(FFEntities.HERRING::get,
            2, 4, 6000, FFProperties.BlockP.ROE), true);

    public static final Supplier<Block> RED_HERRING_ROE = register("red_herring_roe", () -> new RoeBlock(FFEntities.RED_HERRING::get,
            2, 4, 6000, FFProperties.BlockP.ROE), true);

    //SUN CORAL
    public static final Supplier<Block> DEAD_SUN_CORAL_BLOCK = register("dead_sun_coral_block", () -> new Block(FFProperties.BlockP.DEAD_CORAL_BLOCK), true);
    public static final Supplier<Block> DEAD_SUN_CORAL_FAN = register("dead_sun_coral_fan", () -> new PublicBaseCoralFanBlock(FFProperties.BlockP.DEAD_CORAL_FAN), false);
    public static final Supplier<Block> DEAD_SUN_CORAL_WALL_FAN = register("dead_sun_coral_wall_fan", () -> new PublicBaseCoralWallFanBlock(FFProperties.BlockP.DEAD_CORAL_WALL_FAN), false);
    public static final Supplier<Block> DEAD_SUN_CORAL = register("dead_sun_coral", () -> new PublicBaseCoralPlantBlock(FFProperties.BlockP.DEAD_CORAL), true);

    public static final Supplier<Block> SUN_CORAL_BLOCK = register("sun_coral_block", () -> new CoralBlock(FFBlocks.DEAD_SUN_CORAL_BLOCK.get(), FFProperties.BlockP.CORAL_BLOCK), true);
    public static final Supplier<Block> SUN_CORAL_FAN = register("sun_coral_fan", () -> new PublicCoralFanBlock(FFBlocks.DEAD_SUN_CORAL_FAN.get(), FFProperties.BlockP.CORAL_FAN), false);
    public static final Supplier<Block> SUN_CORAL_WALL_FAN = register("sun_coral_wall_fan", () -> new PublicCoralWallFanBlock(FFBlocks.DEAD_SUN_CORAL_WALL_FAN.get(), FFProperties.BlockP.CORAL_WALL_FAN), false);
    public static final Supplier<Block> SUN_CORAL = register("sun_coral", () -> new PublicCoralPlantBlock(FFBlocks.DEAD_SUN_CORAL.get(), FFProperties.BlockP.CORAL), true);

    //PILLAR CORAL
    public static final Supplier<Block> DEAD_PILLAR_CORAL_BLOCK = register("dead_pillar_coral_block", () -> new Block(FFProperties.BlockP.DEAD_CORAL_BLOCK), true);
    public static final Supplier<Block> DEAD_PILLAR_CORAL_FAN = register("dead_pillar_coral_fan", () -> new PublicBaseCoralFanBlock(FFProperties.BlockP.DEAD_CORAL_FAN), false);
    public static final Supplier<Block> DEAD_PILLAR_CORAL_WALL_FAN = register("dead_pillar_coral_wall_fan", () -> new PublicBaseCoralWallFanBlock(FFProperties.BlockP.DEAD_CORAL_WALL_FAN), false);
    public static final Supplier<Block> DEAD_PILLAR_CORAL = register("dead_pillar_coral", () -> new PublicBaseCoralPlantBlock(FFProperties.BlockP.DEAD_CORAL), true);

    public static final Supplier<Block> PILLAR_CORAL_BLOCK = register("pillar_coral_block", () -> new CoralBlock(FFBlocks.DEAD_PILLAR_CORAL_BLOCK.get(), FFProperties.BlockP.CORAL_BLOCK), true);
    public static final Supplier<Block> PILLAR_CORAL_FAN = register("pillar_coral_fan", () -> new PublicCoralFanBlock(FFBlocks.DEAD_PILLAR_CORAL_FAN.get(), FFProperties.BlockP.CORAL_FAN), false);
    public static final Supplier<Block> PILLAR_CORAL_WALL_FAN = register("pillar_coral_wall_fan", () -> new PublicCoralWallFanBlock(FFBlocks.DEAD_PILLAR_CORAL_WALL_FAN.get(), FFProperties.BlockP.CORAL_WALL_FAN), false);
    public static final Supplier<Block> PILLAR_CORAL = register("pillar_coral", () -> new PublicCoralPlantBlock(FFBlocks.DEAD_PILLAR_CORAL.get(), FFProperties.BlockP.CORAL), true);

    //LEAF CORAL
    public static final Supplier<Block> DEAD_LEAF_CORAL_BLOCK = register("dead_leaf_coral_block", () -> new Block(FFProperties.BlockP.DEAD_CORAL_BLOCK), true);
    public static final Supplier<Block> DEAD_LEAF_CORAL_FAN = register("dead_leaf_coral_fan", () -> new PublicBaseCoralFanBlock(FFProperties.BlockP.DEAD_CORAL_FAN), false);
    public static final Supplier<Block> DEAD_LEAF_CORAL_WALL_FAN = register("dead_leaf_coral_wall_fan", () -> new PublicBaseCoralWallFanBlock(FFProperties.BlockP.DEAD_CORAL_WALL_FAN), false);
    public static final Supplier<Block> DEAD_LEAF_CORAL = register("dead_leaf_coral", () -> new PublicBaseCoralPlantBlock(FFProperties.BlockP.DEAD_CORAL), true);

    public static final Supplier<Block> LEAF_CORAL_BLOCK = register("leaf_coral_block", () -> new CoralBlock(FFBlocks.DEAD_LEAF_CORAL_BLOCK.get(), FFProperties.BlockP.CORAL_BLOCK), true);
    public static final Supplier<Block> LEAF_CORAL_FAN = register("leaf_coral_fan", () -> new PublicCoralFanBlock(FFBlocks.DEAD_LEAF_CORAL_FAN.get(), FFProperties.BlockP.CORAL_FAN), false);
    public static final Supplier<Block> LEAF_CORAL_WALL_FAN = register("leaf_coral_wall_fan", () -> new PublicCoralWallFanBlock(FFBlocks.DEAD_LEAF_CORAL_WALL_FAN.get(), FFProperties.BlockP.CORAL_WALL_FAN), false);
    public static final Supplier<Block> LEAF_CORAL = register("leaf_coral", () -> new PublicCoralPlantBlock(FFBlocks.DEAD_LEAF_CORAL.get(), FFProperties.BlockP.CORAL), true);

    //HAMMER CORAL
    public static final Supplier<Block> DEAD_HAMMER_CORAL_BLOCK = register("dead_hammer_coral_block", () -> new Block(FFProperties.BlockP.DEAD_CORAL_BLOCK), true);
    public static final Supplier<Block> DEAD_HAMMER_CORAL_FAN = register("dead_hammer_coral_fan", () -> new PublicBaseCoralFanBlock(FFProperties.BlockP.CORAL_FAN), false);
    public static final Supplier<Block> DEAD_HAMMER_CORAL_WALL_FAN = register("dead_hammer_coral_wall_fan", () -> new PublicBaseCoralWallFanBlock(FFProperties.BlockP.DEAD_CORAL_WALL_FAN), false);
    public static final Supplier<Block> DEAD_HAMMER_CORAL = register("dead_hammer_coral", () -> new PublicBaseCoralPlantBlock(FFProperties.BlockP.DEAD_CORAL), true);

    public static final Supplier<Block> HAMMER_CORAL_BLOCK = register("hammer_coral_block", () -> new CoralBlock(FFBlocks.DEAD_HAMMER_CORAL_BLOCK.get(), FFProperties.BlockP.CORAL_BLOCK), true);
    public static final Supplier<Block> HAMMER_CORAL_FAN = register("hammer_coral_fan", () -> new PublicCoralFanBlock(FFBlocks.DEAD_HAMMER_CORAL_FAN.get(), FFProperties.BlockP.CORAL_FAN), false);
    public static final Supplier<Block> HAMMER_CORAL_WALL_FAN = register("hammer_coral_wall_fan", () -> new PublicCoralWallFanBlock(FFBlocks.DEAD_HAMMER_CORAL_WALL_FAN.get(), FFProperties.BlockP.CORAL_WALL_FAN), false);
    public static final Supplier<Block> HAMMER_CORAL = register("hammer_coral", () -> new PublicCoralPlantBlock(FFBlocks.DEAD_HAMMER_CORAL.get(), FFProperties.BlockP.CORAL), true);

    //FLOWER CORAL
    public static final Supplier<Block> DEAD_FLOWER_CORAL_BLOCK = register("dead_flower_coral_block", () -> new Block(FFProperties.BlockP.DEAD_CORAL_BLOCK), true);
    public static final Supplier<Block> DEAD_FLOWER_CORAL_FAN = register("dead_flower_coral_fan", () -> new PublicBaseCoralFanBlock(FFProperties.BlockP.DEAD_CORAL_FAN), false);
    public static final Supplier<Block> DEAD_FLOWER_CORAL_WALL_FAN = register("dead_flower_coral_wall_fan", () -> new PublicBaseCoralWallFanBlock(FFProperties.BlockP.DEAD_CORAL_WALL_FAN), false);
    public static final Supplier<Block> DEAD_FLOWER_CORAL = register("dead_flower_coral", () -> new PublicBaseCoralPlantBlock(FFProperties.BlockP.DEAD_CORAL), true);

    public static final Supplier<Block> FLOWER_CORAL_BLOCK = register("flower_coral_block", () -> new CoralBlock(FFBlocks.DEAD_FLOWER_CORAL_BLOCK.get(), FFProperties.BlockP.CORAL_BLOCK), true);
    public static final Supplier<Block> FLOWER_CORAL_FAN = register("flower_coral_fan", () -> new PublicCoralFanBlock(FFBlocks.DEAD_FLOWER_CORAL_FAN.get(), FFProperties.BlockP.CORAL_FAN), false);
    public static final Supplier<Block> FLOWER_CORAL_WALL_FAN = register("flower_coral_wall_fan", () -> new PublicCoralWallFanBlock(FFBlocks.DEAD_FLOWER_CORAL_WALL_FAN.get(), FFProperties.BlockP.CORAL_WALL_FAN), false);
    public static final Supplier<Block> FLOWER_CORAL = register("flower_coral", () -> new PublicCoralPlantBlock(FFBlocks.DEAD_FLOWER_CORAL.get(), FFProperties.BlockP.CORAL), true);

    //RIVER ROCKS
    public static final Supplier<Block> RIVER_ROCKS = register("river_rocks", () -> new Block(FFProperties.BlockP.RIVER_ROCKS), true);
    public static final HashMap<DyeColor, Supplier<Block>> DYED_RIVER_ROCKS = new HashMap<>();

    static {
        for (DyeColor colors : DyeColor.values()) {
            DYED_RIVER_ROCKS.put(colors, register(colors + "_river_rocks", () -> new Block(FFProperties.BlockP.RIVER_ROCKS.mapColor(colors)), true));
        }
    }

    public static Supplier<Block> getDyedRiverRocks(int colors){
        return DYED_RIVER_ROCKS.get(DyeColor.byId(colors));
    }

    //MUCK TUFF
    public static final Supplier<Block> MUCKTUFF = register("mucktuff", () -> new Block(FFProperties.BlockP.MUCKTUFF), true);
    public static final HashMap<DyeColor, Supplier<Block>> DYED_MUCKTUFF = new HashMap<>();

    static {
        for (DyeColor colors : DyeColor.values()) {
            DYED_MUCKTUFF.put(colors, register(colors + "_mucktuff", () -> new Block(FFProperties.BlockP.MUCKTUFF.mapColor(colors)), true));
        }
    }

    public static Supplier<Block> getDyedMucktuff(int colors){
        return DYED_MUCKTUFF.get(DyeColor.byId(colors));
    }

    public static Supplier<Block> register(String id, Supplier<Block> supplier, boolean hasItem) {
        return RLServices.REGISTRY.registerBlock(FishyFiesta.MOD_ID, id, supplier, hasItem);
    }

    public static void load() {
    }
}
