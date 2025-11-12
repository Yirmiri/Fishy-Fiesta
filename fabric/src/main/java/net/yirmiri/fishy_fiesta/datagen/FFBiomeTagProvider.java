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
import net.yirmiri.fishy_fiesta.core.registry.FFBiomes;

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
    }

    private void appendIsOcean() {
        getOrCreateRawBuilder(BiomeTags.IS_OCEAN)
                .add(TagEntry.element(FFBiomes.DUNES.location()))
                .add(TagEntry.element(FFBiomes.SCARLET_SHALLOWS.location()))
        ;
    }

    private void appendDisablesOceanMonuments() {
        getOrCreateRawBuilder(FFTags.BiomeT.DISABLES_OCEAN_MONUMENTS)
                .add(TagEntry.element(FFBiomes.DUNES.location()))
                .add(TagEntry.element(FFBiomes.SCARLET_SHALLOWS.location()))
        ;
    }

    private void appendIsDeepOcean() {
        getOrCreateRawBuilder(BiomeTags.IS_DEEP_OCEAN)
                .add(TagEntry.element(FFBiomes.DUNES.location()))
        ;
    }

    private void appendHasShipwreck() {
        getOrCreateRawBuilder(BiomeTags.HAS_SHIPWRECK)
                .add(TagEntry.element(FFBiomes.DUNES.location()))
                .add(TagEntry.element(FFBiomes.SCARLET_SHALLOWS.location()))
        ;
    }

    private void appendHasRuinedPortalNether() {
        getOrCreateRawBuilder(BiomeTags.HAS_RUINED_PORTAL_NETHER)
                .add(TagEntry.element(FFBiomes.DUNES.location()))
                .add(TagEntry.element(FFBiomes.SCARLET_SHALLOWS.location()))
        ;
    }

    private void appendProducesCoralsFromBonemeal() {
        getOrCreateRawBuilder(BiomeTags.PRODUCES_CORALS_FROM_BONEMEAL)
                .add(TagEntry.element(FFBiomes.SCARLET_SHALLOWS.location()))
        ;
    }

    private void appendHasOceanRuinWarm() {
        getOrCreateRawBuilder(BiomeTags.HAS_OCEAN_RUIN_WARM)
                .add(TagEntry.element(FFBiomes.SCARLET_SHALLOWS.location()))
        ;
    }

    private void appendPlaysUnderwaterMusic() {
        getOrCreateRawBuilder(BiomeTags.PLAYS_UNDERWATER_MUSIC)
                .add(TagEntry.element(FFBiomes.DUNES.location()))
                .add(TagEntry.element(FFBiomes.SCARLET_SHALLOWS.location()))
        ;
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
                //Forest isn't here as it's hard defined due to them spawning like mad !!!
                .add(TagEntry.element(Biomes.RIVER.location()))
        ;
    }

    private void appendSacabambaspisSpawnsIn() {
        getOrCreateRawBuilder(FFTags.BiomeT.SACABAMBASPIS_SPAWNS_IN)
                .add(TagEntry.element(FFBiomes.DUNES.location()))
        ;
    }

    private void appendColdThermalVentGeneratesIn() {
        getOrCreateRawBuilder(FFTags.BiomeT.COLD_THERMAL_VENT_GENERATES_IN)
                .add(TagEntry.element(FFBiomes.DUNES.location()))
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
                .add(TagEntry.element(FFBiomes.DUNES.location()))
        ;
    }
}
