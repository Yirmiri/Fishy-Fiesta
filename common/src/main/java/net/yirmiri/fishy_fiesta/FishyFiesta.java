package net.yirmiri.fishy_fiesta;

import com.terraformersmc.biolith.api.biome.BiomePlacement;
import com.terraformersmc.biolith.api.surface.SurfaceGeneration;
import net.azurune.runiclib.RunicLib;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import net.yirmiri.fishy_fiesta.core.init.FFSurfaceRules;
import net.yirmiri.fishy_fiesta.core.registry.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FishyFiesta {
    public static final String MOD_ID = "fishy_fiesta";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void init() {
        FFItems.loadItems();
        FFBlocks.loadBlocks();
        FFCreativeTabs.loadItemGroups();
        FFSounds.loadSounds();
        FFFeatures.loadFeatures();
        FFEntities.loadEntities();
        FFEffects.loadEffects();
        FFBlockEntities.loadBlockEntities();
        FFMusics.loadMusics();
    }

    public static void loadBiomePlacements() {
        BiomePlacement.replaceOverworld(Biomes.DEEP_COLD_OCEAN, FFBiomes.DUNES, 0.24);
        BiomePlacement.replaceOverworld(Biomes.DEEP_OCEAN, FFBiomes.SCARLET_SHALLOWS, 0.11);
    }

    public static void loadSurfaceRules() {
        SurfaceGeneration.addOverworldSurfaceRules(RunicLib.customid(FishyFiesta.MOD_ID, "ff_surface_rules"), FFSurfaceRules.loadSurfaceRules());
    }

    //PRIORITY TODO
    //fix allurement neo
    //Fix entity spawns NeoForge?

    //MAIN TODO
    //cool features in scarlet shallows
    //drowned skeleton (sunken)
    //Natural clams
    //Fix LightTexture changes in ui
    //Fix sounds not returning underwater when leaving dunes
    //Fix dune sand layer disappearing when stacking above a full block

    //MISC/LATER TODO
    //betafish
    //boulders in icebergs
    //infested mossy bricks dont drop correct item(?)
    //mossy sandstone more common
    //glowing moss side at specific y level
    //red moss bonemealed
    //fix broken recipes for cook items
    //fix broken loot tables for red seagrass and red kelp
    //Pearl maybe regenerates inside of Clam?
    //Clam block sounds
    //Bluepetra sounds
    //Bluepetra brick sounds
    //Tetrite sounds
    //Thermalslate sounds
    //Thermalslate brick sounds
    //Indiana Jones the pearl on clam (place silver/murky pearl? to get rose pearl?, rose pearl is gated behind clams) or it just drags and hurts
    //Goldfish named bubbles can be fed to grow size
    //Goldfish will follow biggest fish and leave if new big fish is near
    //Sacabambaspis will prefer darker water
    //Pearl block rarity
    //Reorganize Creative
    //Add pearls to armor trim texture in smithing table
    //Carved Pumpkin immunity to allurement
    //Switch to multinoise biomegen (possibly later though i hate worldgen holyyyyy)
}