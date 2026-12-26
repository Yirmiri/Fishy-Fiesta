package net.yirmiri.fishy_fiesta.common.util;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootTable;
import net.yirmiri.fishy_fiesta.core.init.FFLootTables;
import net.yirmiri.fishy_fiesta.core.init.FFTags;

public class BiomeFishing {
    public static int SKY_START = 256; //move to config?
    public static int CAVERN_START = 40;
    public static int DEEPSLATE_START = -8;

    public static boolean isCavern(Level level, BlockPos pos) {
        return pos.getY() > DEEPSLATE_START && pos.getY() <= CAVERN_START && !level.canSeeSky(pos);
    }

    public static boolean isDeepslate(Level level, BlockPos pos) {
        return pos.getY() <= DEEPSLATE_START && !level.canSeeSky(pos);
    }

    public static boolean canSurfaceFishSpawn(Level level, BlockPos pos) {
        return pos.getY() > 50 && pos.getY() <= 64;
    }

    public static ResourceKey<LootTable> getModdedFishingLoot(Level level, BlockPos pos) {
        boolean skyLayer = pos.getY() >= SKY_START;
        boolean surfaceLayer = pos.getY() > CAVERN_START && pos.getY() < SKY_START;
        boolean cavernLayer = isCavern(level, pos);
        boolean deepslateLayer = isDeepslate(level, pos);

        if (surfaceLayer) {
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_FOREST)) return FFLootTables.FOREST_FISHING;
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_RIVER)) return FFLootTables.RIVER_FISHING;
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_SWAMP)) return FFLootTables.SWAMP_FISHING;
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_COLD_RIVER)) return FFLootTables.COLD_RIVER_FISHING;
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_SNOWY_FOREST)) return FFLootTables.SNOWY_FOREST_FISHING;
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_JUNGLE)) return FFLootTables.JUNGLE_FISHING;
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_DESERT)) return FFLootTables.DESERT_FISHING;
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_BEACH)) return FFLootTables.BEACH_FISHING;
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_TEMPERATE_OCEAN)) return FFLootTables.TEMPERATE_OCEAN_FISHING;
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_COLD_OCEAN)) return FFLootTables.COLD_OCEAN_FISHING;
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_FROZEN_OCEAN)) return FFLootTables.FROZEN_OCEAN_FISHING;
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_WARM_OCEAN)) return FFLootTables.WARM_OCEAN_FISHING;
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_MUSHROOM_ISLAND)) return FFLootTables.MUSROOM_ISLAND_FISHING;
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_MOUNTAINS)) return FFLootTables.MOUNTAIN_FISHING;
            if (level.getBiome(pos).is(FFTags.BiomeT.FISHING_IN_LUSH_CAVES)) return FFLootTables.LUSH_CAVES_FISHING;
        } else {
            if (level.dimension() == Level.OVERWORLD) { //make tag maybe?
                if (skyLayer) return FFLootTables.SKY_FISHING;
                if (cavernLayer) return FFLootTables.CAVERN_FISHING;
                if (deepslateLayer) return FFLootTables.DEEPSLATE_FISHING;
            }
        }
        return BuiltInLootTables.FISHING; //Return fallback loot table
    }
}
