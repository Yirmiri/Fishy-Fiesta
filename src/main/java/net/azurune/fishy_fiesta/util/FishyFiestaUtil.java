package net.azurune.fishy_fiesta.util;

import net.azurune.fishy_fiesta.registry.FFLootTables;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.LootTables;
import net.minecraft.registry.*;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class FishyFiestaUtil {
    public static final List<String> VANILLA_COLORS = List.of("red", "orange", "yellow", "lime", "green", "cyan", "light_blue", "blue", "purple", "magenta", "pink", "brown", "white", "light_gray", "gray", "black");

    public static boolean canGetModdedFishingLoot(World world, BlockPos pos) {
        return world.getBiome(pos).isIn(FFTags.BiomeT.HAS_MODDED_FISHING_TABLES);
    }

    public static RegistryKey<LootTable> getModdedFishingLoot(World world, BlockPos pos) {
//        boolean skyLayer = pos.getY() > 256;
//        boolean surfaceLayer = pos.getY() > 256;
//        boolean cavernLayer = pos.getY() < 52;
//        boolean deepslateLayer = pos.getY() < 0;

        if (world.getRegistryKey() == World.OVERWORLD) {
            //if (surfaceLayer) {
                if (world.getBiome(pos).isIn(FFTags.BiomeT.FISHING_IN_FOREST)) {
                    return FFLootTables.FISHING_FOREST;
                }
                if (world.getBiome(pos).isIn(FFTags.BiomeT.FISHING_IN_RIVER)) {
                    return FFLootTables.FISHING_RIVER;
                }
                if (world.getBiome(pos).isIn(FFTags.BiomeT.FISHING_IN_SWAMP)) {
                    return FFLootTables.FISHING_SWAMP;
                }
                if (world.getBiome(pos).isIn(FFTags.BiomeT.FISHING_IN_DESERT)) {
                    return FFLootTables.FISHING_DESERT;
                }
                if (world.getBiome(pos).isIn(FFTags.BiomeT.FISHING_IN_JUNGLE)) {
                    return FFLootTables.FISHING_JUNGLE;
                }
                if (world.getBiome(pos).isIn(FFTags.BiomeT.FISHING_IN_OCEAN)) {
                    return FFLootTables.FISHING_FOREST;
                }
            //}
        }
        return LootTables.FISHING_GAMEPLAY; //Return fallback loot table
    }

    public static Set<Identifier> allBlockIdsInNamespace(String namespace) {
        Set<Identifier> set = Registries.BLOCK.getIds();
        Set<Identifier> a = new HashSet<>();
        for (Identifier id : set) {
            if(Objects.equals(id.getNamespace(), namespace)) {
                a.add(id);
            }
        }
        return a;
    }
    public static Set<Identifier> allItemIdsInNamespace(String namespace) {
        Set<Identifier> set = Registries.ITEM.getIds();
        Set<Identifier> a = new HashSet<>();
        for (Identifier id : set) {
            if(Objects.equals(id.getNamespace(), namespace)) {
                a.add(id);
            }
        }
        return a;
    }

    public static String toSentanceCase(String s) {
        String words[] = s.split("[\\s|_]");
        StringBuilder capitalizeWord = new StringBuilder();
        for (String w : words){
            String first = w.substring(0,1);
            String afterfirst = w.substring(1);
            capitalizeWord
                    .append(first.toUpperCase())
                    .append(afterfirst)
                    .append(" ");
        }
        return capitalizeWord.toString().trim();
    }
}
