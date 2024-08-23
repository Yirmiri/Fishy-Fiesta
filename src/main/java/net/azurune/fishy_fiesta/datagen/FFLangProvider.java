package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.registry.FFBlocks;
import net.azurune.fishy_fiesta.util.FishyFiestaUtil;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

import static net.azurune.fishy_fiesta.util.FishyFiestaUtil.toSentanceCase;

public class FFLangProvider extends FabricLanguageProvider {

    Set<String> usedTranslationKeys = new HashSet<>();

    public FFLangProvider(FabricDataOutput dataGenerator, CompletableFuture<RegistryWrapper.WrapperLookup> lookup) {
        super(dataGenerator, "en_us", lookup);
    }

    private void generate(TranslationBuilder translationBuilder, String key, String translation) {
        if(usedTranslationKeys.contains(key)) {
            return;
        }
        translationBuilder.add(key, translation);
        usedTranslationKeys.add(key);
    }

    private void generate(TranslationBuilder translationBuilder, Block block, String translation) {
        generate(translationBuilder, block.getTranslationKey(), translation);
    }

    private void generate(TranslationBuilder translationBuilder, Item item, String translation) {
        generate(translationBuilder, item.getTranslationKey(), translation);
    }

    private void generateRaw(TranslationBuilder translationBuilder, String key, String translation) {
        translationBuilder.add(key, translation);
    }

    @Override
    public void generateTranslations(RegistryWrapper.WrapperLookup lookup, TranslationBuilder build) {
        //ITEM GROUPS
        build.add("itemgroup.feesh", "Fishy Fiesta");

        build.add("trim_material.fishy_fiesta.silver_pearl", "Silver Material");
        build.add("trim_material.fishy_fiesta.murky_pearl", "Murky Material");
        build.add("trim_material.fishy_fiesta.rose_pearl", "Rose Material");

        generate(build, FFBlocks.SILVER_PEARL_BLOCK, "Block of Silver Pearls");
        generate(build, FFBlocks.MURKY_PEARL_BLOCK, "Block of Murky Pearls");
        generate(build, FFBlocks.ROSE_PEARL_BLOCK, "Block of Rose Pearls");

        for(Identifier id : FishyFiestaUtil.allBlockIdsInNamespace(FishyFiesta.MOD_ID)) {
            String key = Registries.BLOCK.get(id).getTranslationKey();
            if(usedTranslationKeys.contains(key)) { continue; }
            usedTranslationKeys.add(key);
            build.add(key, toSentanceCase(id.getPath()));
        }

        for(Identifier id : FishyFiestaUtil.allItemIdsInNamespace(FishyFiesta.MOD_ID)) {
            String key = Registries.ITEM.get(id).getTranslationKey();
            if (usedTranslationKeys.contains(key)) {
                continue;
            }

            usedTranslationKeys.add(key);
            build.add(key, toSentanceCase(id.getPath()));
        }
    }
}