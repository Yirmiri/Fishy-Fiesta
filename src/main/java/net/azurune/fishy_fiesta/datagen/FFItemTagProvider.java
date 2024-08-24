package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.registry.FFItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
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
    }

    public void appendFishes() {
        getOrCreateTagBuilder(ItemTags.FISHES)
                .add(FFItems.MACKEREL)
                .add(FFItems.GOLDFISH)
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
