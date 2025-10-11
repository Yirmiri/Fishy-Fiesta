package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.common.publicized.PublicStairBlock;
import net.azurune.runiclib.core.platform.Services;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.WallBlock;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.block.ClamBlock;
import net.yirmiri.fishy_fiesta.common.block.DeadSeagrassBlock;
import net.yirmiri.fishy_fiesta.common.block.ThermalVentBlock;
import net.yirmiri.fishy_fiesta.common.util.FFProperties;

import java.util.HashMap;
import java.util.function.Supplier;

public class FFBlocks {
    //MISC
    public static final Supplier<Block> CLAM = register("clam", () -> new ClamBlock(FFProperties.BlockP.CLAM), true);
    public static final Supplier<Block> DEAD_SEAGRASS = register("dead_seagrass", () -> new DeadSeagrassBlock(FFProperties.BlockP.DEAD_SEAGRASS), true);

    //THERMALSLATE
    public static final Supplier<Block> COLD_THERMALSLATE_VENT = register("cold_thermalslate_vent", () -> new ThermalVentBlock(FFProperties.BlockP.THERMALSLATE), true);
    public static final Supplier<Block> COLD_THERMALSLATE = register("cold_thermalslate", () -> new Block(FFProperties.BlockP.THERMALSLATE), true);
    public static final Supplier<Block> COLD_THERMALSLATE_STAIRS = register("cold_thermalslate_stairs", () -> new PublicStairBlock(COLD_THERMALSLATE.get().defaultBlockState(), FFProperties.BlockP.THERMALSLATE), true);
    public static final Supplier<Block> COLD_THERMALSLATE_SLAB = register("cold_thermalslate_slab", () -> new SlabBlock(FFProperties.BlockP.THERMALSLATE), true);
    public static final Supplier<Block> COLD_THERMALSLATE_WALL = register("cold_thermalslate_wall", () -> new WallBlock(FFProperties.BlockP.THERMALSLATE), true);

    public static final Supplier<Block> WARM_THERMALSLATE_VENT = register("warm_thermalslate_vent", () -> new ThermalVentBlock(FFProperties.BlockP.THERMALSLATE), true);
    public static final Supplier<Block> WARM_THERMALSLATE = register("warm_thermalslate", () -> new Block(FFProperties.BlockP.THERMALSLATE), true);
    public static final Supplier<Block> WARM_THERMALSLATE_STAIRS = register("warm_thermalslate_stairs", () -> new PublicStairBlock(WARM_THERMALSLATE.get().defaultBlockState(), FFProperties.BlockP.THERMALSLATE), true);
    public static final Supplier<Block> WARM_THERMALSLATE_SLAB = register("warm_thermalslate_slab", () -> new SlabBlock(FFProperties.BlockP.THERMALSLATE), true);
    public static final Supplier<Block> WARM_THERMALSLATE_WALL = register("warm_thermalslate_wall", () -> new WallBlock(FFProperties.BlockP.THERMALSLATE), true);
    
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
        return Services.REGISTRY.registerBlock(FishyFiesta.MOD_ID, id, supplier, hasItem);
    }

    public static void loadBlocks() {
    }
}
