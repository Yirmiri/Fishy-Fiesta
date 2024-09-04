package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.registry.FFItems;
import net.azurune.fishy_fiesta.util.FFTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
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
        appendFishingEnchantable();
        appendMossfinFoods();
        appendAxolotlFood();
        appendBeaconPaymentItems();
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
                .add(FFItems.PARROTFISH)
        ;
    }

    public void appendMossfinFoods() {
        getOrCreateTagBuilder(FFTags.ItemT.MOSSFIN_FOODS)
                .add(FFItems.CLUMP_OF_MOSS)
        ;
    }

    public void appendAxolotlFood() {
        getOrCreateTagBuilder(ItemTags.AXOLOTL_FOOD)
                .add(FFItems.MOSSFIN_BUCKET)
        ;
    }

    public void appendFishingEnchantable() {
        getOrCreateTagBuilder(ItemTags.FISHING_ENCHANTABLE)
                .add(FFItems.NETHERITE_FISHING_ROD)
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
