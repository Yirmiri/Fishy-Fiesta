package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.Services;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.util.FFProperties;

import java.util.HashMap;
import java.util.function.Supplier;

public class FFBlocks {

    public static final HashMap<DyeColor, Supplier<Block>> DYED_RIVER_ROCKS = new HashMap<>();

    public static final Supplier<Block> RIVER_ROCKS = register("river_rocks", () -> new Block(FFProperties.BlockP.RIVER_ROCKS), true);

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
