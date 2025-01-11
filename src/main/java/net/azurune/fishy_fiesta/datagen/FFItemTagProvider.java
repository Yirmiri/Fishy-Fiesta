package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.registry.FFBlocks;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.azurune.fishy_fiesta.util.FFTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Blocks;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class FFItemTagProvider extends FabricTagProvider.ItemTagProvider {

    public FFItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> future) {
        super(output, future);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup arg) {
        appendFishes();
        appendTrimMaterials();
        appendWeightedFish();
        appendAxolotlFood();
        appendBeaconPaymentItems();
        appendParrotfishLargeFoods();
        appendParrotfishSmallFoods();
        appendJunkItems();
        appendTrimTemplates();
        appendDecoratedPotIngredients();
        appendDecoratedPotSherds();
        appendFishAbove100Lbs();
        appendCrowns();
    }

    public void appendCrowns() {
        getOrCreateTagBuilder(FFTags.ItemT.CROWNS)
                .add(FFItems.CROWN)
                .add(FFItems.FORGOTTEN_CROWN)
        ;
    }

    public void appendFishAbove100Lbs() {
        getOrCreateTagBuilder(FFTags.ItemT.FISH_ABOVE_100LBS)
                .add(FFItems.OARFISH)
        ;
    }

    public void appendDecoratedPotIngredients() {
        getOrCreateTagBuilder(ItemTags.DECORATED_POT_INGREDIENTS)
                .add(FFItems.WAVETIDE_POTTERY_SHERD)
        ;
    }

    public void appendDecoratedPotSherds() {
        getOrCreateTagBuilder(ItemTags.DECORATED_POT_SHERDS)
                .add(FFItems.WAVETIDE_POTTERY_SHERD)
        ;
    }

    public void appendTrimTemplates() {
        getOrCreateTagBuilder(ItemTags.TRIM_TEMPLATES)
                .add(FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE)
        ;
    }

    public void appendJunkItems() {
        getOrCreateTagBuilder(FFTags.ItemT.JUNK_ITEMS)
                .add(FFItems.CLUMP_OF_MOSS)
                .add(FFItems.COPPER_CAN)
                .add(FFItems.IRON_CAN)
                .add(FFItems.CERAMIC_SHARDS)
                .add(FFItems.ANCIENT_GADGET)
                .add(FFItems.ANOMALOUS_DEVICE)
                .add(FFItems.FRAGMENTED_UTENSIL)
                .add(FFItems.STAINED_LENS)
                .add(FFItems.EMERALD_AMULET)
                .add(FFItems.SHATTERED_PIKE)
                .add(FFItems.FRAGMENTED_STAFF)
                .add(FFItems.FRACTURED_BLADE)
                .add(FFItems.BIZARRE_CD)
                .add(FFItems.TWISTED_BEAK)
                .add(FFItems.FORGOTTEN_CROWN)
                .add(FFItems.SACRILEGIOUS_HALO)
        ;
    }

    public void appendParrotfishLargeFoods() {
        getOrCreateTagBuilder(FFTags.ItemT.PARROTFISH_LARGE_FOODS)
                .add(Blocks.BRAIN_CORAL_BLOCK.asItem())
                .add(Blocks.TUBE_CORAL_BLOCK.asItem())
                .add(Blocks.FIRE_CORAL_BLOCK.asItem())
                .add(Blocks.BUBBLE_CORAL_BLOCK.asItem())
                .add(Blocks.HORN_CORAL_BLOCK.asItem())
                .add(FFBlocks.CORALS.get("sun_coral_block").asItem())
                .add(FFBlocks.CORALS.get("hammer_coral_block").asItem())
                .add(FFBlocks.CORALS.get("leaf_coral_block").asItem())
                .add(FFBlocks.CORALS.get("flower_coral_block").asItem())
        ;
    }

    public void appendParrotfishSmallFoods() {
        getOrCreateTagBuilder(FFTags.ItemT.PARROTFISH_SMALL_FOODS)
                .add(Blocks.BRAIN_CORAL.asItem())
                .add(Blocks.TUBE_CORAL.asItem())
                .add(Blocks.FIRE_CORAL.asItem())
                .add(Blocks.BUBBLE_CORAL.asItem())
                .add(Blocks.HORN_CORAL.asItem())
                .add(FFBlocks.CORALS.get("sun_coral").asItem())
                .add(FFBlocks.CORALS.get("hammer_coral").asItem())
                .add(FFBlocks.CORALS.get("leaf_coral").asItem())
                .add(FFBlocks.CORALS.get("flower_coral").asItem())
                .add(FFBlocks.CORALS.get("sun_coral_fan").asItem())
                .add(FFBlocks.CORALS.get("hammer_coral_fan").asItem())
                .add(FFBlocks.CORALS.get("leaf_coral_fan").asItem())
                .add(FFBlocks.CORALS.get("flower_coral_fan").asItem())
        ;
    }

    public void appendBeaconPaymentItems() {
        getOrCreateTagBuilder(ItemTags.BEACON_PAYMENT_ITEMS)
                .add(FFItems.SILVER_PEARL)
                .add(FFItems.MURKY_PEARL)
                .add(FFItems.ROSE_PEARL)
        ;
    }

    public void appendFishes() {
        getOrCreateTagBuilder(ItemTags.FISHES)
                .add(FFItems.MACKEREL)
                .add(FFItems.GOLDFISH)
                .add(FFItems.JUNE_SUCKER)
                .add(FFItems.SACABAMBASPIS)
                .add(FFItems.SHRIMP)
                .add(FFItems.TETRA)
                .add(FFItems.RED_SNAPPER)
                .add(FFItems.CROWNFISH)
                .add(FFItems.MOSSFIN)
                .add(FFItems.RAINBOW_TROUT)
                .add(FFItems.CARP)
                .add(FFItems.PARROTFISH)
                .add(FFItems.SILVER_FISH)
                .add(FFItems.KOI)
                .add(FFItems.BASS)
                .add(FFItems.CORNETFISH)
                .add(FFItems.OARFISH)
                .add(FFItems.RAZORBACK)
        ;
    }

    public void appendWeightedFish() {
        getOrCreateTagBuilder(FFTags.ItemT.WEIGHTED_FISH)
                .add(Items.COD)
                .add(Items.SALMON)
                .add(Items.PUFFERFISH)
                .add(Items.TROPICAL_FISH)
                .add(FFItems.MACKEREL)
                .add(FFItems.JUNE_SUCKER)
                .add(FFItems.SACABAMBASPIS)
                .add(FFItems.GOLDFISH)
                .add(FFItems.TETRA)
                .add(FFItems.RED_SNAPPER)
                .add(FFItems.CROWNFISH)
                .add(FFItems.MOSSFIN)
                .add(FFItems.RAINBOW_TROUT)
                .add(FFItems.CARP)
                .add(FFItems.RED_FISH)
                .add(FFItems.PARROTFISH)
                .add(FFItems.SILVER_FISH)
                .add(FFItems.KOI)
                .add(FFItems.BASS)
                .add(FFItems.CORNETFISH)
                .add(FFItems.OARFISH)
                .add(FFItems.RAZORBACK)
        ;
    }

    public void appendAxolotlFood() {
        getOrCreateTagBuilder(ItemTags.AXOLOTL_FOOD)
                .add(FFItems.MOSSFIN_BUCKET)
        ;
    }

    public void appendTrimMaterials() {
        getOrCreateTagBuilder(ItemTags.TRIM_MATERIALS)
                .add(FFItems.SILVER_PEARL)
                .add(FFItems.MURKY_PEARL)
                .add(FFItems.ROSE_PEARL)
        ;
    }
}
