package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.util.FFTags;
import net.minecraft.data.DataOutput;
import net.minecraft.data.server.tag.TagProvider;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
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
        appendSilverfishCanSpawnIn();
        appendHectorfishSpawnsIn();
        appendKoiSpawnsIn();
        appendBassSpawnsIn();
        appendCornetfishSpawnsIn();
        appendOarfishSpawnsIn();
        appendFishingInForest();
        appendHasModdedFishingTables();
        appendFishingInRiver();
        appendFishingInSwamp();
        appendCornetfishSpawnsIn();
        appendFishingInDesert();
        appendAlgidTetriteGeneratesIn();
        appendClementTetriteGeneratesIn();
        appendTepidTetriteGeneratesIn();
        appendRazorbackSpawnsIn();
        appendFishingInJungle();
        appendFishingInOcean();
        appendFishingInTundra();
    }
//TODO - Add compatibility with other biome mods (via adding their biomes to tags)
    public void appendHasModdedFishingTables() {
        getOrCreateTagBuilder(FFTags.BiomeT.HAS_MODDED_FISHING_TABLES)
                .addTag(FFTags.BiomeT.FISHING_IN_FOREST)
                .addTag(FFTags.BiomeT.FISHING_IN_RIVER)
                .addTag(FFTags.BiomeT.FISHING_IN_SWAMP)
                .addTag(FFTags.BiomeT.FISHING_IN_DESERT)
                .addTag(FFTags.BiomeT.FISHING_IN_JUNGLE)
        ;
    }

    public void appendFishingInOcean() {
        getOrCreateTagBuilder(FFTags.BiomeT.FISHING_IN_OCEAN)
                .add(BiomeKeys.OCEAN)
                .add(BiomeKeys.COLD_OCEAN)
                .add(BiomeKeys.DEEP_OCEAN)
                .add(BiomeKeys.LUKEWARM_OCEAN)
                .add(BiomeKeys.WARM_OCEAN)
                .add(BiomeKeys.DEEP_LUKEWARM_OCEAN)
                .add(BiomeKeys.DEEP_COLD_OCEAN)
                .add(BiomeKeys.FROZEN_OCEAN)
                .add(BiomeKeys.DEEP_FROZEN_OCEAN)
                .add(BiomeKeys.BEACH)
        ;
    }

    public void appendFishingInTundra() { //also icey ig
        getOrCreateTagBuilder(FFTags.BiomeT.FISHING_IN_TUNDRA)
                .add(BiomeKeys.SNOWY_BEACH)
                .add(BiomeKeys.SNOWY_PLAINS)
                .add(BiomeKeys.SNOWY_SLOPES)
                .add(BiomeKeys.SNOWY_TAIGA)
                .add(BiomeKeys.ICE_SPIKES)
                .add(BiomeKeys.FROZEN_PEAKS)
                .add(BiomeKeys.JAGGED_PEAKS)
        ;
    }

    public void appendFishingInJungle() {
        getOrCreateTagBuilder(FFTags.BiomeT.FISHING_IN_JUNGLE)
                .add(BiomeKeys.JUNGLE)
                .add(BiomeKeys.SPARSE_JUNGLE)
                .add(BiomeKeys.BAMBOO_JUNGLE)
        ;
    }

    public void appendRazorbackSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.RAZORBACK_SPAWNS_IN)
                .add(BiomeKeys.DESERT)
                .add(BiomeKeys.BADLANDS)
                .add(BiomeKeys.ERODED_BADLANDS)
                .add(BiomeKeys.WOODED_BADLANDS)
        ;
    }

    public void appendFishingInDesert() {
        getOrCreateTagBuilder(FFTags.BiomeT.FISHING_IN_DESERT)
                .add(BiomeKeys.DESERT)
                .add(BiomeKeys.BADLANDS)
                .add(BiomeKeys.ERODED_BADLANDS)
                .add(BiomeKeys.WOODED_BADLANDS)
                .add(BiomeKeys.SAVANNA)
                .add(BiomeKeys.SAVANNA_PLATEAU)
                .add(BiomeKeys.WINDSWEPT_SAVANNA)
        ;
    }

    public void appendFishingInSwamp() {
        getOrCreateTagBuilder(FFTags.BiomeT.FISHING_IN_SWAMP)
                .add(BiomeKeys.SWAMP)
                .add(BiomeKeys.MANGROVE_SWAMP)
        ;
    }

    public void appendFishingInRiver() {
        getOrCreateTagBuilder(FFTags.BiomeT.FISHING_IN_RIVER)
                .add(BiomeKeys.RIVER)
                .add(BiomeKeys.FROZEN_RIVER)
                .add(BiomeKeys.PLAINS)
                .add(BiomeKeys.SUNFLOWER_PLAINS)
        ;
    }

    public void appendFishingInForest() {
        getOrCreateTagBuilder(FFTags.BiomeT.FISHING_IN_FOREST)
                .add(BiomeKeys.FOREST)
                .add(BiomeKeys.FLOWER_FOREST)
                .add(BiomeKeys.DARK_FOREST)
                .add(BiomeKeys.BIRCH_FOREST)
                .add(BiomeKeys.OLD_GROWTH_BIRCH_FOREST)
                .add(BiomeKeys.WINDSWEPT_FOREST)
                .add(BiomeKeys.TAIGA)
                .add(BiomeKeys.OLD_GROWTH_PINE_TAIGA)
                .add(BiomeKeys.OLD_GROWTH_SPRUCE_TAIGA)
        ;
    }

    public void appendTepidTetriteGeneratesIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.TEPID_TETRITE_GENERATES_IN)
                .add(BiomeKeys.OCEAN)
                .add(BiomeKeys.DEEP_OCEAN)
        ;
    }

    public void appendClementTetriteGeneratesIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.CLEMENT_TETRITE_GENERATES_IN)
                .add(BiomeKeys.WARM_OCEAN)
                .add(BiomeKeys.LUKEWARM_OCEAN)
                .add(BiomeKeys.DEEP_LUKEWARM_OCEAN)
        ;
    }

    public void appendAlgidTetriteGeneratesIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.ALGID_TETRITE_GENERATES_IN)
                .add(BiomeKeys.COLD_OCEAN)
                .add(BiomeKeys.DEEP_COLD_OCEAN)
                .add(BiomeKeys.FROZEN_OCEAN)
                .add(BiomeKeys.DEEP_FROZEN_OCEAN)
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

    public void appendSilverfishCanSpawnIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.SILVER_FISH_CAN_SPAWN_IN)
                .add(BiomeKeys.DRIPSTONE_CAVES)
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
                .add(BiomeKeys.FOREST)
                .add(BiomeKeys.RIVER)
                .add(BiomeKeys.SWAMP)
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

    public void appendCornetfishSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.CORNETFISH_SPAWNS_IN)
                .add(BiomeKeys.DEEP_OCEAN)
                .add(BiomeKeys.DEEP_LUKEWARM_OCEAN)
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
