package net.yirmiri.fishy_fiesta;

import net.azurune.runiclib.RunicLib;
import net.minecraft.resources.ResourceLocation;
import net.yirmiri.fishy_fiesta.core.init.FFTrades;
import net.yirmiri.fishy_fiesta.core.registry.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FishyFiesta {
    public static final String MOD_ID = "fishy_fiesta";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void init() {
        FFBlocks.load();
        FFItems.load();
        FFCreativeTabs.load();
        FFSounds.load();
        FFFeatures.load();
        FFEntities.load();
        FFBlockEntities.load();
        FFMusics.load();
        FFComponents.load();
        FFAdvancements.load();
        FFEffects.load();
        FFLootConditions.load();
        FFArmorMaterials.load();
        FFParticles.load();
        FFPotions.load();
        FFTrades.load();
    }

    public static ResourceLocation id(String id) {
        return RunicLib.customid(MOD_ID, id);
    }
}
//changelog

//todo v1.0.1
//make fish not put eyes up the water
//conduit stuff for new prismarine blocks
//tweak ilmenite buckets (tiny buggy iirc), maybe make easier to do innate integration
//feed parrotfish coral for sand

//fish more like normal fish behaviour but smooth ===(NOT REQUIRED)===
//fix bluepetra top ===(NOT REQUIRED)===
//update spawn locations of cod, salmon, pufferfish, and tropical fish ===(NOT REQUIRED)===
//add mossfin ===(NOT REQUIRED)===
//buff tropical fish nutrition and saturation ===(NOT REQUIRED)===
//pineapple ===(NOT REQUIRED)===
//vanilla tabs ===(NOT REQUIRED)===

//INTEGRATION: citrine fish
//INTEGRATION: redstone fish
//INTEGRATION: wolfram hook

//solestite conduit well thing

//todo v1.1
//Clam Rework:
//- Can now display items inside of them
//- Now only produces pearls when there is (some sort of junk) item inside and they are closed underwater (converts after some time and it is night, moon phase influences rarity of the pearl produced)
//- Can now generate on new "Clam Hills", basically a bunch of sandstone with the clam ontop
//Lava Fishing:
//- Add Magmafin + other lava fishes (have a spawn cap that is very low to prevent unnecessary lag in the Nether)
//- Add Rusty Crates
//- Fix lavalogged blocks
//Misc:
//- Add roe, obtained by breeding two fish, one of the fish will swim down and create the roe on the ocean floor
//- register roe for new fish that were added at the end of v1 (rainbow trout, oarfish, razorback, parrotfish)
//- New molding templates (to match rest of the existing hook types)
//- Add Grayling, Cornetfish, Koi, June Sucker, Halibut and Expfish (requires code or new assets)
//- Add cooked fish for the ones that don't have it
//- Add Oarfish cake-like block
//- Consider sky islands (only if cloud blocks can prevent creating block shadows)
//- Additional polish, bug fixes, and balance changes

//probably not lol
//pearl necklace being dynamic light source