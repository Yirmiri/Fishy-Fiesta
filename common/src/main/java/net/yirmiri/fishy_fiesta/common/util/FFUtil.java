package net.yirmiri.fishy_fiesta.common.util;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootTable;
import net.yirmiri.fishy_fiesta.core.init.FFLootTables;
import net.yirmiri.fishy_fiesta.core.init.FFTags;

public class FFUtil {
    public static int SKY_START = 256; //move to config?
    public static int CAVERN_START = 48;
    public static int DEEPSLATE_START = -8;

    public static boolean canGetModdedFishingLoot(Level level, BlockPos pos) {
        return level.getBiome(pos).is(FFTags.BiomeT.HAS_MODDED_FISHING_TABLES);
    }

    public static ResourceKey<LootTable> getModdedFishingLoot(Level level, BlockPos pos) {
        boolean skyLayer = pos.getY() >= SKY_START;
        boolean surfaceLayer = pos.getY() >= CAVERN_START && pos.getY() <= SKY_START;
        boolean cavernLayer = pos.getY() <= CAVERN_START && pos.getY() >= DEEPSLATE_START;
        boolean deepslateLayer = pos.getY() <= DEEPSLATE_START;

        if (level.dimension() == Level.OVERWORLD) {
            if (surfaceLayer) {
                if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_FOREST)) {
                    return FFLootTables.FISHING_FOREST;
                }
            }
        }
        return BuiltInLootTables.FISHING; //Return fallback loot table
    }
}
