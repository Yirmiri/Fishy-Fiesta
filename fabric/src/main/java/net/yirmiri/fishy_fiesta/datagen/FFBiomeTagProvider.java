package net.yirmiri.fishy_fiesta.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagEntry;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.yirmiri.fishy_fiesta.core.init.FFTags;

import java.util.concurrent.CompletableFuture;

public class FFBiomeTagProvider extends TagsProvider<Biome> {
    public FFBiomeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, Registries.BIOME, lookupProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        appendMackerelSpawnsIn();
        appendSacabambaspisSpawnsIn();
        appendIsOcean();
        appendHasShipwreck();
        appendPlaysUnderwaterMusic();
        appendIsDeepOcean();
        appendBluepetraBoulderGeneratesIn();
        appendLargeBluepetraBoulderGeneratesIn();
        appendHasRuinedPortalNether();
        appendGoldfishSpawnsIn();
        appendColdThermalVentGeneratesIn();
        appendExtraBluepetraBoulderGeneratesIn();
        appendDisablesOceanMonuments();
        appendHasOceanRuinWarm();
        appendProducesCoralsFromBonemeal();
        appendAlgidTetriteGeneratesIn();
        appendClementTetriteGeneratesIn();
        appendTepidTetriteGeneratesIn();
        appendTetraSpawnsIn();
    }

    private void appendGoldfishSpawnsIn() {
        getOrCreateRawBuilder(FFTags.BiomeT.GOLDFISH_SPAWNS_IN)
                .add(TagEntry.element(Biomes.RIVER.location()))
                .add(TagEntry.element(Biomes.SWAMP.location()))
                .add(TagEntry.element(Biomes.MANGROVE_SWAMP.location()))
        ;
    }

    private void appendMackerelSpawnsIn() {
        getOrCreateRawBuilder(FFTags.BiomeT.MACKEREL_SPAWNS_IN)
                .add(TagEntry.element(Biomes.RIVER.location()))
        ;
    }

    private void appendTetraSpawnsIn() {
        getOrCreateRawBuilder(FFTags.BiomeT.TETRA_SPAWNS_IN)
                .add(TagEntry.element(Biomes.SWAMP.location()))
                .add(TagEntry.element(Biomes.MANGROVE_SWAMP.location()))
                .add(TagEntry.element(Biomes.JUNGLE.location()))
                .add(TagEntry.element(Biomes.BAMBOO_JUNGLE.location()))
                .add(TagEntry.element(Biomes.SPARSE_JUNGLE.location()))
        ;
    }

    private void appendSacabambaspisSpawnsIn() {
        getOrCreateRawBuilder(FFTags.BiomeT.SACABAMBASPIS_SPAWNS_IN)
        ;
    }

    private void appendIsOcean() {
        getOrCreateRawBuilder(BiomeTags.IS_OCEAN)
        ;
    }

    private void appendDisablesOceanMonuments() {
        getOrCreateRawBuilder(FFTags.BiomeT.DISABLES_OCEAN_MONUMENTS)
        ;
    }

    private void appendIsDeepOcean() {
        getOrCreateRawBuilder(BiomeTags.IS_DEEP_OCEAN)
        ;
    }

    private void appendHasShipwreck() {
        getOrCreateRawBuilder(BiomeTags.HAS_SHIPWRECK)
        ;
    }

    private void appendHasRuinedPortalNether() {
        getOrCreateRawBuilder(BiomeTags.HAS_RUINED_PORTAL_NETHER)
        ;
    }

    private void appendProducesCoralsFromBonemeal() {
        getOrCreateRawBuilder(BiomeTags.PRODUCES_CORALS_FROM_BONEMEAL)
        ;
    }

    private void appendHasOceanRuinWarm() {
        getOrCreateRawBuilder(BiomeTags.HAS_OCEAN_RUIN_WARM)
        ;
    }

    private void appendPlaysUnderwaterMusic() {
        getOrCreateRawBuilder(BiomeTags.PLAYS_UNDERWATER_MUSIC)
        ;
    }

    private void appendColdThermalVentGeneratesIn() {
        getOrCreateRawBuilder(FFTags.BiomeT.COLD_THERMAL_VENT_GENERATES_IN)
                .add(TagEntry.element(Biomes.DEEP_COLD_OCEAN.location())) //todo remove when dunes is added
        ;
    }

    private void appendBluepetraBoulderGeneratesIn() {
        getOrCreateRawBuilder(FFTags.BiomeT.BLUEPETRA_BOULDER_GENERATES_IN)
                .addTag(BiomeTags.IS_OCEAN.location())
                .addTag(BiomeTags.IS_DEEP_OCEAN.location())
        ;
    }

    private void appendLargeBluepetraBoulderGeneratesIn() {
        getOrCreateRawBuilder(FFTags.BiomeT.LARGE_BLUEPETRA_BOULDER_GENERATES_IN)
                .addTag(BiomeTags.IS_DEEP_OCEAN.location())
        ;
    }

    private void appendExtraBluepetraBoulderGeneratesIn() {
        getOrCreateRawBuilder(FFTags.BiomeT.EXTRA_BLUEPETRA_BOULDER_GENERATES_IN)
        ;
    }

    private void appendAlgidTetriteGeneratesIn() {
        getOrCreateRawBuilder(FFTags.BiomeT.ALGID_TETRITE_GENERATES_IN)
                .add(TagEntry.element(Biomes.COLD_OCEAN.location()))
                .add(TagEntry.element(Biomes.DEEP_COLD_OCEAN.location()))
                .add(TagEntry.element(Biomes.FROZEN_OCEAN.location()))
                .add(TagEntry.element(Biomes.DEEP_FROZEN_OCEAN.location()))
        ;
    }

    private void appendClementTetriteGeneratesIn() {
        getOrCreateRawBuilder(FFTags.BiomeT.CLEMENT_TETRITE_GENERATES_IN)
                .add(TagEntry.element(Biomes.OCEAN.location()))
                .add(TagEntry.element(Biomes.DEEP_OCEAN.location()))
        ;
    }

    private void appendTepidTetriteGeneratesIn() {
        getOrCreateRawBuilder(FFTags.BiomeT.TEPID_TETRITE_GENERATES_IN)
                .add(TagEntry.element(Biomes.WARM_OCEAN.location()))
                .add(TagEntry.element(Biomes.DEEP_LUKEWARM_OCEAN.location()))
                .add(TagEntry.element(Biomes.LUKEWARM_OCEAN.location()))
        ;
    }
}
