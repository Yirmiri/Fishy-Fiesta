package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.registry.FFItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class FFLangProvider extends FabricLanguageProvider {
    public FFLangProvider(FabricDataOutput dataGenerator, CompletableFuture<RegistryWrapper.WrapperLookup> lookup) {
        super(dataGenerator, "en_us", lookup);
    }

    @Override
    public void generateTranslations(RegistryWrapper.WrapperLookup lookup, TranslationBuilder build) {
        //ITEMS
        build.add(FFItems.MACKEREL, "Mackerel");
        build.add(FFItems.COOKED_MACKEREL, "Cooked Mackerel");

        //ITEM GROUPS
        build.add("itemgroup.fishy_fiesta", "Fishy Fiesta");
    }
}