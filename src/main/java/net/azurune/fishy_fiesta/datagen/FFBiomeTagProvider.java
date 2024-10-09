package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.util.FFTags;
import net.minecraft.data.DataOutput;
import net.minecraft.data.server.tag.TagProvider;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;

import java.util.concurrent.CompletableFuture;

public class FFBiomeTagProvider extends TagProvider<Biome> {
    public FFBiomeTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> future) {
        super(output, RegistryKeys.BIOME, future);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {
        appendShrimpSpawnsIn();
        appendGoldfishSpawnsIn();
        appendJuneSuckerSpawnsIn();
        appendSacabambaspisSpawnsIn();
        appendMackerelSpawnsIn();
        appendRedSnapperSpawnsIn();
        appendTetraSpawnsIn();
        appendMossfinSpawnsIn();
        appendRainbowTroutSpawnsIn();
        appendCarpSpawnsIn();
        appendParrotfishSpawnsIn();
        appendSilverfishCantSpawnIn();
        appendHectorfishSpawnsIn();
        appendKoiSpawnsIn();
        appendBassSpawnsIn();
        appendCornetfishSpawnsIn();
        appendOarfishSpawnsIn();
        appendFishingInForest();
        appendHasModdedFishingTables();
        appendFishingInRiver();
        appendFishingInSwamp();
    }
//TODO: ADD OTHER BIOME MOD'S BIOMES TO TAGS
    public void appendHasModdedFishingTables() {
        getOrCreateTagBuilder(FFTags.BiomeT.HAS_MODDED_FISHING_TABLES)
                .addTag(FFTags.BiomeT.FISHING_IN_FOREST)
                .addTag(FFTags.BiomeT.FISHING_IN_RIVER)
                .addTag(FFTags.BiomeT.FISHING_IN_SWAMP)
        ;
    }

    public void appendFishingInSwamp() {
        getOrCreateTagBuilder(FFTags.BiomeT.FISHING_IN_SWAMP)
                .add(BiomeKeys.SWAMP)
        ;
    }

    public void appendFishingInRiver() {
        getOrCreateTagBuilder(FFTags.BiomeT.FISHING_IN_RIVER)
                .add(BiomeKeys.RIVER)
                .add(BiomeKeys.FROZEN_RIVER)
                .add(BiomeKeys.PLAINS)
        ;
    }

    public void appendFishingInForest() {
        getOrCreateTagBuilder(FFTags.BiomeT.FISHING_IN_FOREST)
                .add(BiomeKeys.FOREST)
        ;
    }

    public void appendMackerelSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.MACKEREL_SPAWNS_IN)
                .add(BiomeKeys.FOREST)
        ;
    }

    public void appendHectorfishSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.HECTORFISH_SPAWNS_IN)

        ;
    }

    public void appendKoiSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.KOI_SPAWNS_IN)
                .add(BiomeKeys.CHERRY_GROVE)
        ;
    }

    public void appendSilverfishCantSpawnIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.SILVER_FISH_CANT_SPAWN_IN)
                .add(BiomeKeys.LUSH_CAVES)
                .add(BiomeKeys.DRIPSTONE_CAVES)
                .add(BiomeKeys.DEEP_DARK)
                .add(BiomeKeys.OCEAN)
                .add(BiomeKeys.DEEP_OCEAN)
                .add(BiomeKeys.DEEP_LUKEWARM_OCEAN)
                .add(BiomeKeys.FROZEN_OCEAN)
                .add(BiomeKeys.LUKEWARM_OCEAN)
                .add(BiomeKeys.WARM_OCEAN)
                .add(BiomeKeys.COLD_OCEAN)
                .add(BiomeKeys.DEEP_COLD_OCEAN)
                .add(BiomeKeys.DEEP_FROZEN_OCEAN)
        ;
    }

    public void appendParrotfishSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.PARROTFISH_SPAWNS_IN)
                .add(BiomeKeys.WARM_OCEAN)
        ;
    }

    public void appendCarpSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.CARP_SPAWNS_IN)
                .add(BiomeKeys.RIVER)
                .add(BiomeKeys.PLAINS)
        ;
    }

    public void appendRainbowTroutSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.RAINBOW_TROUT_SPAWNS_IN)
                .add(BiomeKeys.RIVER)
                .add(BiomeKeys.FROZEN_RIVER)
        ;
    }

    public void appendBassSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.BASS_SPAWNS_IN)
                .add(BiomeKeys.RIVER)
                .add(BiomeKeys.SWAMP)
        ;
    }

    public void appendCornetfishSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.KOI_SPAWNS_IN)
                .add(BiomeKeys.WARM_OCEAN)
                .add(BiomeKeys.DEEP_COLD_OCEAN)
                .add(BiomeKeys.DEEP_OCEAN)
                .add(BiomeKeys.DEEP_FROZEN_OCEAN)
        ;
    }

    public void appendMossfinSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.MOSSFIN_SPAWNS_IN)
                .add(BiomeKeys.LUSH_CAVES)
        ;
    }

    public void appendGoldfishSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.GOLDFISH_SPAWNS_IN)
                .add(BiomeKeys.RIVER)
        ;
    }

    public void appendJuneSuckerSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.JUNE_SUCKER_SPAWNS_IN)
                .add(BiomeKeys.RIVER)
                .add(BiomeKeys.WARM_OCEAN)
        ;
    }

    public void appendTetraSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.TETRA_SPAWNS_IN)
                .add(BiomeKeys.SWAMP)
                .add(BiomeKeys.MANGROVE_SWAMP)
                .add(BiomeKeys.JUNGLE)
                .add(BiomeKeys.SPARSE_JUNGLE)
                .add(BiomeKeys.BAMBOO_JUNGLE)
        ;
    }

    public void appendRedSnapperSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.RED_SNAPPER_SPAWNS_IN)
                .add(BiomeKeys.SWAMP)
                .add(BiomeKeys.MANGROVE_SWAMP)
                .add(BiomeKeys.WARM_OCEAN)
                .add(BiomeKeys.LUKEWARM_OCEAN)
                .add(BiomeKeys.DEEP_LUKEWARM_OCEAN)
        ;
    }

    public void appendSacabambaspisSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.SACABAMBASPIS_SPAWNS_IN)
                .add(BiomeKeys.DEEP_FROZEN_OCEAN)
                .add(BiomeKeys.DEEP_OCEAN)
                .add(BiomeKeys.DEEP_LUKEWARM_OCEAN)
                .add(BiomeKeys.DEEP_COLD_OCEAN)
        ;
    }

    public void appendShrimpSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.SHRIMP_SPAWNS_IN)
                .add(BiomeKeys.OCEAN)
                .add(BiomeKeys.DEEP_OCEAN)
                .add(BiomeKeys.DEEP_LUKEWARM_OCEAN)
                .add(BiomeKeys.FROZEN_OCEAN)
                .add(BiomeKeys.LUKEWARM_OCEAN)
                .add(BiomeKeys.WARM_OCEAN)
                .add(BiomeKeys.COLD_OCEAN)
                .add(BiomeKeys.DEEP_COLD_OCEAN)
                .add(BiomeKeys.DEEP_FROZEN_OCEAN)
        ;
    }
    public void appendOarfishSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.OARFISH_SPAWNS_IN)
                .add(BiomeKeys.OCEAN)
                .add(BiomeKeys.LUKEWARM_OCEAN)
                .add(BiomeKeys.DEEP_OCEAN)
                .add(BiomeKeys.DEEP_LUKEWARM_OCEAN)
        ;
    }
}
