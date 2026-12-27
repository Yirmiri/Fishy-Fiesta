package net.yirmiri.fishy_fiesta.datagen.tag;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biomes;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFBiomes;

import java.util.concurrent.CompletableFuture;

public class FFBiomeTagProvider extends BiomeTagsProvider {
    public FFBiomeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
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
        appendHasRuinedPortalOcean();
        appendGoldfishSpawnsIn();
        appendColdThermalVentGeneratesIn();
        appendExtraBluepetraBoulderGeneratesIn();
        appendDisablesOceanMonuments();
        appendMessageBottleBiomes();
        appendHasOceanRuinWarm();
        appendProducesCoralsFromBonemeal();
        appendAlgidTetriteGeneratesIn();
        appendClementTetriteGeneratesIn();
        appendTepidTetriteGeneratesIn();
        appendTetraSpawnsIn();
        appendHasModdedFishingLoot();
        appendFishingInForest();
        appendBassSpawnsIn();
        appendRedSnapperSpawnsIn();
        appendCarpSpawnsIn();
        appendSandfishSpawnsIn();
        appendFishingInSwamp();
        appendFishingInRiver();
        appendHasLavaFishingLoot();
        appendTilapiaSpawnsIn();
        appendMagmafinSpawnsIn();
        appendFurBearingTroutSpawnsIn();
        appendSwordfishSpawnsIn();
        appendCopperOreNodeGeneratesIn();
        appendHasOceanRuinCold();
        appendHerringSpawnsIn();
        appendViolaBellsGeneratesIn();
        appendBromeliadGeneratesIn();
        appendScarletRotalaGeneratesIn();
        appendRainbowTroutSpawnsIn();
        appendParrotfishSpawnsIn();
        appendBluegillSpawnsIn();
        appendRazorbackSpawnsIn();
        appendOarfishSpawnsIn();
        appendFishingInColdRiver();
        appendFishingInSnowyForest();
        appendFishingInJungle();
        appendFishingInDesert();
        appendFishingInBeach();
        appendFishingInTemperateOcean();
        appendFishingInColdOcean();
        appendFishingInFrozenOcean();
        appendFishingInWarmOcean();
        appendFishingInMushroomIsland();
        appendFishingInMountains();
        appendFishingInLushCaves();
    }

    //=====================FISHING=====================
    private void appendHasModdedFishingLoot() {
        tag(FFTags.BiomeT.HAS_MODDED_FISHING_TABLES)
                .addOptionalTag(FFTags.BiomeT.FISHING_IN_FOREST.location())
                .addOptionalTag(FFTags.BiomeT.FISHING_IN_SWAMP.location())
                .addOptionalTag(FFTags.BiomeT.FISHING_IN_RIVER.location())
                .addOptionalTag(FFTags.BiomeT.FISHING_IN_COLD_RIVER.location())
                .addOptionalTag(FFTags.BiomeT.FISHING_IN_SNOWY_FOREST.location())
                .addOptionalTag(FFTags.BiomeT.FISHING_IN_JUNGLE.location())
                .addOptionalTag(FFTags.BiomeT.FISHING_IN_DESERT.location())
                .addOptionalTag(FFTags.BiomeT.FISHING_IN_BEACH.location())
                .addOptionalTag(FFTags.BiomeT.FISHING_IN_TEMPERATE_OCEAN.location())
                .addOptionalTag(FFTags.BiomeT.FISHING_IN_COLD_OCEAN.location())
                .addOptionalTag(FFTags.BiomeT.FISHING_IN_FROZEN_OCEAN.location())
                .addOptionalTag(FFTags.BiomeT.FISHING_IN_WARM_OCEAN.location())
                .addOptionalTag(FFTags.BiomeT.FISHING_IN_MUSHROOM_ISLAND.location())
                .addOptionalTag(FFTags.BiomeT.FISHING_IN_MOUNTAINS.location())
                .addOptionalTag(FFTags.BiomeT.FISHING_IN_LUSH_CAVES.location())
        ;
    }

    private void appendHasLavaFishingLoot() {
        tag(FFTags.BiomeT.HAS_LAVA_FISHING_TABLES)

        ;
    }

    private void appendFishingInLushCaves() {
        tag(FFTags.BiomeT.FISHING_IN_LUSH_CAVES)
                .add(Biomes.LUSH_CAVES)
        ;
    }

    private void appendFishingInMountains() {
        tag(FFTags.BiomeT.FISHING_IN_MOUNTAINS)
                .addOptionalTag(BiomeTags.IS_MOUNTAIN.location())
        ;
    }

    private void appendFishingInMushroomIsland() {
        tag(FFTags.BiomeT.FISHING_IN_MUSHROOM_ISLAND)
                .add(Biomes.MUSHROOM_FIELDS)
        ;
    }

    private void appendFishingInWarmOcean() {
        tag(FFTags.BiomeT.FISHING_IN_WARM_OCEAN)
                .add(Biomes.WARM_OCEAN)
        ;
    }

    private void appendFishingInFrozenOcean() {
        tag(FFTags.BiomeT.FISHING_IN_FROZEN_OCEAN)
                .add(Biomes.FROZEN_OCEAN)
                .add(Biomes.DEEP_FROZEN_OCEAN)
        ;
    }

    private void appendFishingInColdOcean() {
        tag(FFTags.BiomeT.FISHING_IN_COLD_OCEAN)
                .add(Biomes.COLD_OCEAN)
                .add(Biomes.DEEP_COLD_OCEAN)
        ;
    }

    private void appendFishingInTemperateOcean() {
        tag(FFTags.BiomeT.FISHING_IN_TEMPERATE_OCEAN)
                .add(Biomes.OCEAN)
                .add(Biomes.LUKEWARM_OCEAN)
                .add(Biomes.DEEP_LUKEWARM_OCEAN)
        ;
    }

    private void appendFishingInBeach() {
        tag(FFTags.BiomeT.FISHING_IN_BEACH)
                .addOptionalTag(BiomeTags.IS_BEACH.location())
                .add(Biomes.STONY_SHORE)
        ;
    }

    private void appendFishingInDesert() {
        tag(FFTags.BiomeT.FISHING_IN_DESERT)
                .addOptionalTag(BiomeTags.HAS_VILLAGE_DESERT.location())
                .addOptionalTag(BiomeTags.HAS_DESERT_PYRAMID.location())
                .addOptionalTag(BiomeTags.HAS_RUINED_PORTAL_DESERT.location())
                .addOptionalTag(BiomeTags.IS_BADLANDS.location())
                .addOptionalTag(BiomeTags.IS_SAVANNA.location())
        ;
    }

    private void appendFishingInJungle() {
        tag(FFTags.BiomeT.FISHING_IN_JUNGLE)
                .addOptionalTag(BiomeTags.IS_JUNGLE.location())
        ;
    }

    private void appendFishingInSnowyForest() {
        tag(FFTags.BiomeT.FISHING_IN_SNOWY_FOREST)
                .add(Biomes.SNOWY_TAIGA)
        ;
    }

    private void appendFishingInColdRiver() {
        tag(FFTags.BiomeT.FISHING_IN_COLD_RIVER)
                .add(Biomes.FROZEN_RIVER)
        ;
    }

    private void appendFishingInForest() {
        tag(FFTags.BiomeT.FISHING_IN_FOREST)
                .addOptionalTag(BiomeTags.IS_FOREST.location())
        ;
    }

    private void appendFishingInSwamp() {
        tag(FFTags.BiomeT.FISHING_IN_SWAMP)
                .addOptionalTag(BiomeTags.HAS_RUINED_PORTAL_SWAMP.location())
        ;
    }

    private void appendFishingInRiver() {
        tag(FFTags.BiomeT.FISHING_IN_RIVER)
                .addOptionalTag(BiomeTags.IS_RIVER.location())
                .add(Biomes.PLAINS)
        ;
    }

    //=====================SPAWNS=====================
    private void appendMagmafinSpawnsIn() {
        tag(FFTags.BiomeT.MAGMAFIN_SPAWNS_IN)
                //.add(Biomes.NETHER_WASTES)
                //.add(Biomes.BASALT_DELTAS)
        ;
    }

    private void appendSandfishSpawnsIn() {
        tag(FFTags.BiomeT.SANDFISH_SPAWNS_IN)
                .addOptionalTag(BiomeTags.HAS_RUINED_PORTAL_DESERT.location())
                .addOptionalTag(BiomeTags.HAS_DESERT_PYRAMID.location())
                .addOptionalTag(BiomeTags.HAS_VILLAGE_DESERT.location())
                .addOptionalTag(BiomeTags.IS_BADLANDS.location())
        ;
    }

    private void appendRazorbackSpawnsIn() {
        tag(FFTags.BiomeT.RAZORBACK_SPAWNS_IN)
                .addOptionalTag(BiomeTags.HAS_RUINED_PORTAL_DESERT.location())
                .addOptionalTag(BiomeTags.HAS_DESERT_PYRAMID.location())
                .addOptionalTag(BiomeTags.HAS_VILLAGE_DESERT.location())
                .addOptionalTag(BiomeTags.IS_SAVANNA.location())
                .addOptionalTag(BiomeTags.IS_BADLANDS.location())
                .addOptionalTag(BiomeTags.IS_JUNGLE.location())
        ;
    }

    private void appendOarfishSpawnsIn() {
        tag(FFTags.BiomeT.OARFISH_SPAWNS_IN)
                .addOptionalTag(BiomeTags.IS_OCEAN.location())
        ;
    }

    private void appendCarpSpawnsIn() {
        tag(FFTags.BiomeT.CARP_SPAWNS_IN)
                .add(Biomes.PLAINS)
                .addOptionalTag(BiomeTags.IS_FOREST.location())
                .addOptionalTag(BiomeTags.IS_RIVER.location())
                .addOptionalTag(BiomeTags.HAS_RUINED_PORTAL_SWAMP.location())
        ;
    }

    private void appendBluegillSpawnsIn() {
        tag(FFTags.BiomeT.BLUEGILL_SPAWNS_IN)
                .add(Biomes.PLAINS)
                .addOptionalTag(BiomeTags.IS_FOREST.location())
                .addOptionalTag(BiomeTags.IS_RIVER.location())
        ;
    }

    private void appendRedSnapperSpawnsIn() {
        tag(FFTags.BiomeT.RED_SNAPPER_SPAWNS_IN)
                .addOptionalTag(BiomeTags.HAS_RUINED_PORTAL_SWAMP.location())
                .addOptionalTag(BiomeTags.IS_JUNGLE.location())
                .addOptionalTag(BiomeTags.HAS_OCEAN_RUIN_WARM.location())
                .add(Biomes.LUKEWARM_OCEAN)
                .add(Biomes.DEEP_LUKEWARM_OCEAN)
        ;
    }

    private void appendParrotfishSpawnsIn() {
        tag(FFTags.BiomeT.PARROTFISH_SPAWNS_IN)
                .addOptionalTag(BiomeTags.HAS_OCEAN_RUIN_WARM.location())
                .add(Biomes.LUKEWARM_OCEAN)
                .add(Biomes.DEEP_LUKEWARM_OCEAN)
        ;
    }

    private void appendTilapiaSpawnsIn() {
        tag(FFTags.BiomeT.TILAPIA_SPAWNS_IN)
                .addOptionalTag(BiomeTags.HAS_RUINED_PORTAL_DESERT.location())
                .addOptionalTag(BiomeTags.HAS_DESERT_PYRAMID.location())
                .addOptionalTag(BiomeTags.HAS_VILLAGE_DESERT.location())
                .addOptionalTag(BiomeTags.IS_SAVANNA.location())
                .addOptionalTag(BiomeTags.IS_BADLANDS.location())
        ;
    }

    private void appendBassSpawnsIn() {
        tag(FFTags.BiomeT.BASS_SPAWNS_IN)
                .addOptionalTag(BiomeTags.IS_FOREST.location())
                .addOptionalTag(BiomeTags.IS_RIVER.location())
                .add(Biomes.LUKEWARM_OCEAN)
        ;
    }

    private void appendGoldfishSpawnsIn() {
        tag(FFTags.BiomeT.GOLDFISH_SPAWNS_IN)
                .add(Biomes.PLAINS)
                .addOptionalTag(BiomeTags.IS_RIVER.location())
                .addOptionalTag(BiomeTags.HAS_RUINED_PORTAL_SWAMP.location())
        ;
    }

    private void appendMackerelSpawnsIn() {
        tag(FFTags.BiomeT.MACKEREL_SPAWNS_IN)
                .addOptionalTag(BiomeTags.IS_FOREST.location())
                .addOptionalTag(BiomeTags.IS_RIVER.location())
                .add(Biomes.MUSHROOM_FIELDS)
        ;
    }

    private void appendRainbowTroutSpawnsIn() {
        tag(FFTags.BiomeT.RAINBOW_TROUT_SPAWNS_IN)
                .addOptionalTag(BiomeTags.IS_RIVER.location())
                .addOptionalTag(BiomeTags.IS_MOUNTAIN.location())
        ;
    }

    private void appendHerringSpawnsIn() {
        tag(FFTags.BiomeT.HERRING_SPAWNS_IN)
                .addOptionalTag(BiomeTags.IS_RIVER.location())
                .add(Biomes.PLAINS)
                .addOptionalTag(BiomeTags.IS_FOREST.location())
        ;
    }

    private void appendTetraSpawnsIn() {
        tag(FFTags.BiomeT.TETRA_SPAWNS_IN)
                .addOptionalTag(BiomeTags.HAS_RUINED_PORTAL_SWAMP.location())
                .addOptionalTag(BiomeTags.IS_JUNGLE.location())
                .addOptionalTag(BiomeTags.HAS_OCEAN_RUIN_WARM.location())
        ;
    }

    private void appendFurBearingTroutSpawnsIn() {
        tag(FFTags.BiomeT.FUR_BEARING_TROUT_SPAWNS_IN)
                .add(Biomes.FROZEN_RIVER)
                .addOptionalTag(BiomeTags.SPAWNS_SNOW_FOXES.location())
                .addOptionalTag(BiomeTags.IS_MOUNTAIN.location())
        ;
    }

    private void appendSacabambaspisSpawnsIn() {
        tag(FFTags.BiomeT.SACABAMBASPIS_SPAWNS_IN)
        ;
    }

    private void appendSwordfishSpawnsIn() {
        tag(FFTags.BiomeT.SWORDFISH_SPAWNS_IN)

        ;
    }

    //=====================EVERYTHING ELSE=====================
    private void appendIsOcean() {
        tag(BiomeTags.IS_OCEAN)
        ;
    }

    private void appendDisablesOceanMonuments() {
        tag(FFTags.BiomeT.DISABLES_OCEAN_MONUMENTS)
        ;
    }

    private void appendMessageBottleBiomes() {
        tag(FFTags.BiomeT.BOTTLED_MESSAGE_COMPATIBLE)
                .addOptionalTag(BiomeTags.IS_OCEAN.location())
                .addOptionalTag(BiomeTags.IS_BEACH.location())
                .addOptionalTag(BiomeTags.IS_RIVER.location())
                .add(Biomes.STONY_SHORE)
        ;
    }

    private void appendIsDeepOcean() {
        tag(BiomeTags.IS_DEEP_OCEAN)
                //.add(FFBiomes.BRINELANDS)
        ;
    }

    private void appendHasShipwreck() {
        tag(BiomeTags.HAS_SHIPWRECK)
                //.add(FFBiomes.BRINELANDS)
        ;
    }

    private void appendHasRuinedPortalOcean() {
        tag(BiomeTags.HAS_RUINED_PORTAL_OCEAN)
                //.add(FFBiomes.BRINELANDS)
        ;
    }

    private void appendProducesCoralsFromBonemeal() {
        tag(BiomeTags.PRODUCES_CORALS_FROM_BONEMEAL)
                //.add(FFBiomes.BRINELANDS)
        ;
    }

    private void appendHasOceanRuinWarm() {
        tag(BiomeTags.HAS_OCEAN_RUIN_WARM)
        ;
    }

    private void appendHasOceanRuinCold() {
        tag(BiomeTags.HAS_OCEAN_RUIN_COLD)
        ;
    }

    private void appendPlaysUnderwaterMusic() {
        tag(BiomeTags.PLAYS_UNDERWATER_MUSIC)
                //.add(FFBiomes.BRINELANDS)
        ;
    }

    private void appendViolaBellsGeneratesIn() {
        tag(FFTags.BiomeT.VIOLA_BELLS_GENERATES_IN)
                .add(Biomes.WARM_OCEAN)
                .add(Biomes.LUKEWARM_OCEAN)
                .add(Biomes.DEEP_LUKEWARM_OCEAN)
        ;
    }

    private void appendScarletRotalaGeneratesIn() {
        tag(FFTags.BiomeT.SCARLET_ROTALA_GENERATES_IN)
                .add(Biomes.OCEAN)
                .add(Biomes.WARM_OCEAN)
                .add(Biomes.LUKEWARM_OCEAN)
                .add(Biomes.DEEP_LUKEWARM_OCEAN)
        ;
    }

    private void appendBromeliadGeneratesIn() {
        tag(FFTags.BiomeT.BROMELIAD_GENERATES_IN)
                .add(Biomes.OCEAN)
                .add(Biomes.DEEP_OCEAN)
                .add(Biomes.COLD_OCEAN)
                .add(Biomes.DEEP_COLD_OCEAN)
                .add(Biomes.WARM_OCEAN)
                .add(Biomes.DEEP_LUKEWARM_OCEAN)
        ;
    }

    private void appendColdThermalVentGeneratesIn() {
        tag(FFTags.BiomeT.COLD_THERMAL_VENT_GENERATES_IN)
                .add(Biomes.DEEP_COLD_OCEAN)
        ;
    }

    private void appendBluepetraBoulderGeneratesIn() {
        tag(FFTags.BiomeT.BLUEPETRA_BOULDER_GENERATES_IN)
                .addOptionalTag(BiomeTags.IS_OCEAN.location())
                .addOptionalTag(BiomeTags.IS_DEEP_OCEAN.location())
        ;
    }

    private void appendLargeBluepetraBoulderGeneratesIn() {
        tag(FFTags.BiomeT.LARGE_BLUEPETRA_BOULDER_GENERATES_IN)
                .addOptionalTag(BiomeTags.IS_DEEP_OCEAN.location())
        ;
    }

    private void appendExtraBluepetraBoulderGeneratesIn() {
        tag(FFTags.BiomeT.EXTRA_BLUEPETRA_BOULDER_GENERATES_IN)
        ;
    }

    private void appendAlgidTetriteGeneratesIn() {
        tag(FFTags.BiomeT.ALGID_TETRITE_GENERATES_IN)
                .add(Biomes.COLD_OCEAN)
                .add(Biomes.DEEP_COLD_OCEAN)
                .add(Biomes.FROZEN_OCEAN)
                .add(Biomes.DEEP_FROZEN_OCEAN)
                //.add(FFBiomes.BRINELANDS)
        ;
    }

    private void appendClementTetriteGeneratesIn() {
        tag(FFTags.BiomeT.CLEMENT_TETRITE_GENERATES_IN)
                .add(Biomes.OCEAN)
                .add(Biomes.DEEP_OCEAN)
        ;
    }

    private void appendTepidTetriteGeneratesIn() {
        tag(FFTags.BiomeT.TEPID_TETRITE_GENERATES_IN)
                .add(Biomes.WARM_OCEAN)
                .add(Biomes.DEEP_LUKEWARM_OCEAN)
                .add(Biomes.LUKEWARM_OCEAN)
        ;
    }

    private void appendCopperOreNodeGeneratesIn() {
        tag(FFTags.BiomeT.COPPER_ORE_NODE_GENERATES_IN)
                .add(Biomes.COLD_OCEAN)
                .add(Biomes.FROZEN_OCEAN)
                .addTag(BiomeTags.IS_DEEP_OCEAN)
        ;
    }
}
