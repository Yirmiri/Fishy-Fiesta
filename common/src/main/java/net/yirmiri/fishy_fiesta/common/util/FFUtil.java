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

    public static ResourceKey<LootTable> getModdedFishingLoot(Level level, BlockPos pos) {
        boolean skyLayer = pos.getY() >= SKY_START;
        boolean surfaceLayer = pos.getY() > CAVERN_START && pos.getY() < SKY_START;
        boolean cavernLayer = pos.getY() > DEEPSLATE_START && pos.getY() <= CAVERN_START;
        boolean deepslateLayer = pos.getY() <= DEEPSLATE_START;

        if (surfaceLayer) {
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_FOREST)) {
                return FFLootTables.FOREST_FISHING;
            }
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_SWAMP)) {
                return FFLootTables.SWAMP_FISHING;
            }
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_RIVER)) {
                return FFLootTables.RIVER_FISHING;
            }


            //TODO TEMPORARY, ADD PROPER CORRESPONDING TABLE
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_WARM_OCEAN)) {
                return FFLootTables.RIVER_FISHING;
            }
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_COLD_OCEAN)) {
                return FFLootTables.RIVER_FISHING;
            }
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_OCEAN)) {
                return FFLootTables.RIVER_FISHING;
            }
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_SNOW)) {
                return FFLootTables.RIVER_FISHING;
            }
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_DESERT)) {
                return FFLootTables.RIVER_FISHING;
            }
        } else {
            if (level.dimension() == Level.OVERWORLD) { //make tag maybe?
                if (skyLayer) {
                    return FFLootTables.CAVERN_FISHING; //TODO change when i add sky fishing
                }

                if (cavernLayer) {
                    return FFLootTables.CAVERN_FISHING;
                }

                if (deepslateLayer) {
                    return FFLootTables.CAVERN_FISHING; //TODO change when i add deepslate fishing,,, actually maybe not idk, if i do i have to update moon dial
                }
            }
        }
        return BuiltInLootTables.FISHING; //Return fallback loot table
    }
}
