package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.common.publicized.PublicStairBlock;
import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.*;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.block.*;
import net.yirmiri.fishy_fiesta.common.util.FFProperties;

import java.util.HashMap;
import java.util.function.Supplier;

public class FFBlocks {
    //MISC
    public static final Supplier<Block> CLAM = register("clam", () -> new ClamBlock(FFProperties.BlockP.CLAM), true);
    public static final Supplier<Block> DUNE_SAND = register("dune_sand", () -> new ColoredFallingBlock(new ColorRGBA(14406560), FFProperties.BlockP.DUNE_SAND), true);
    public static final Supplier<Block> DUNE_SAND_LAYER = register("dune_sand_layer", () -> new WaterloggedLayerBlock(FFProperties.BlockP.DUNE_SAND_LAYER), true);
    public static final Supplier<Block> MOSSY_SANDSTONE = register("mossy_sandstone", () -> new Block(FFProperties.BlockP.SANDSTONE), true);
    public static final Supplier<Block> MOSSY_CHISELED_SANDSTONE = register("mossy_chiseled_sandstone", () -> new Block(FFProperties.BlockP.SANDSTONE), true);
    public static final Supplier<Block> BLUEPETRA_STATUE = register("bluepetra_statue", () -> new StatueBlock(FFProperties.BlockP.POLISHED_BLUEPETRA), true);
    public static final Supplier<Block> RED_MOSSY_COBBLESTONE = register("red_mossy_cobblestone", () -> new Block(FFProperties.BlockP.MOSSY_COBBLESTONE), true);
    public static final Supplier<Block> RED_MOSSY_COBBLESTONE_STAIRS = register("red_mossy_cobblestone_stairs", () -> new PublicStairBlock(RED_MOSSY_COBBLESTONE.get().defaultBlockState(), FFProperties.BlockP.MOSSY_COBBLESTONE), true);
    public static final Supplier<Block> RED_MOSSY_COBBLESTONE_SLAB = register("red_mossy_cobblestone_slab", () -> new SlabBlock(FFProperties.BlockP.MOSSY_COBBLESTONE), true);
    public static final Supplier<Block> RED_MOSSY_COBBLESTONE_WALL = register("red_mossy_cobblestone_wall", () -> new WallBlock(FFProperties.BlockP.MOSSY_COBBLESTONE), true);
    public static final Supplier<Block> RED_MOSSY_STONE_BRICKS = register("red_mossy_stone_bricks", () -> new Block(FFProperties.BlockP.MOSSY_STONE_BRICKS), true);
    public static final Supplier<Block> RED_MOSSY_STONE_BRICK_STAIRS = register("red_mossy_stone_brick_stairs", () -> new PublicStairBlock(RED_MOSSY_STONE_BRICKS.get().defaultBlockState(), FFProperties.BlockP.MOSSY_STONE_BRICKS), true);
    public static final Supplier<Block> RED_MOSSY_STONE_BRICK_SLAB = register("red_mossy_stone_brick_slab", () -> new SlabBlock(FFProperties.BlockP.MOSSY_STONE_BRICKS), true);
    public static final Supplier<Block> INFESTED_RED_MOSSY_STONE_BRICKS = register("infested_red_mossy_stone_bricks", () -> new InfestedBlock(RED_MOSSY_STONE_BRICKS.get(), FFProperties.BlockP.INFESTED_MOSSY_STONE_BRICKS), true);

    //NATURAL
    public static final Supplier<Block> DEAD_SEAGRASS = register("dead_seagrass", () -> new DeadSeagrassBlock(FFProperties.BlockP.DEAD_SEAGRASS), true);
    public static final Supplier<Block> RED_SEAGRASS = register("red_seagrass", () -> new RedSeagrassBlock(FFProperties.BlockP.SEAGRASS), true);
    public static final Supplier<Block> TALL_RED_SEAGRASS = register("tall_red_seagrass", () -> new TallRedSeagrassBlock(FFProperties.BlockP.TALL_SEAGRASS), false);
    public static final Supplier<Block> RED_KELP = register("red_kelp", () -> new RedKelpBlock(FFProperties.BlockP.KELP), true);
    public static final Supplier<Block> RED_KELP_PLANT = register("red_kelp_plant", () -> new RedKelpPlantBlock(FFProperties.BlockP.KELP_PLANT), false);
    public static final Supplier<Block> RED_MOSS_BLOCK = register("red_moss_block", () -> new RedMossBlock(FFProperties.BlockP.MOSS_BLOCK), true);
    public static final Supplier<Block> RED_MOSS_CARPET = register("red_moss_carpet", () -> new WaterCarpetBlock(FFProperties.BlockP.MOSS_CARPET), true);

    //PEARL
    public static final Supplier<Block> SILVER_PEARL_LANTERN = register("silver_pearl_lantern", () -> new PearlLanternBlock(FFProperties.BlockP.PEARL_LANTERN), true);
    public static final Supplier<Block> MURKY_PEARL_LANTERN = register("murky_pearl_lantern", () -> new PearlLanternBlock(FFProperties.BlockP.PEARL_LANTERN), true);
    public static final Supplier<Block> ROSE_PEARL_LANTERN = register("rose_pearl_lantern", () -> new PearlLanternBlock(FFProperties.BlockP.PEARL_LANTERN), true);
    public static final Supplier<Block> SILVER_PEARL_BLOCK = register("silver_pearl_block", () -> new Block(FFProperties.BlockP.PEARL_BLOCK), true);
    public static final Supplier<Block> MURKY_PEARL_BLOCK = register("murky_pearl_block", () -> new Block(FFProperties.BlockP.PEARL_BLOCK), true);
    public static final Supplier<Block> ROSE_PEARL_BLOCK = register("rose_pearl_block", () -> new Block(FFProperties.BlockP.PEARL_BLOCK), true);
    public static final Supplier<Block> SILVER_ENAMELED_GLASS = register("silver_enameled_glass", () -> new EnameledGlassBlock(FFProperties.BlockP.ENAMELED_GLASS), true);
    public static final Supplier<Block> MURKY_ENAMELED_GLASS = register("murky_enameled_glass", () -> new EnameledGlassBlock(FFProperties.BlockP.ENAMELED_GLASS), true);
    public static final Supplier<Block> ROSE_ENAMELED_GLASS = register("rose_enameled_glass", () -> new EnameledGlassBlock(FFProperties.BlockP.ENAMELED_GLASS), true);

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

    public static Supplier<Block> register(String id, Supplier<Block> supplier, boolean hasItem) {
        return RLServices.REGISTRY.registerBlock(FishyFiesta.MOD_ID, id, supplier, hasItem);
    }

    public static void loadBlocks() {
    }
}
