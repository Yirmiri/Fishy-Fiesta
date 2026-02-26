package net.yirmiri.fishy_fiesta.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.EnchantWithLevelsFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemDamageFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.yirmiri.fishy_fiesta.core.init.FFLootTables;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class FFCrateLootProvider extends SimpleFabricLootTableProvider {
    private final CompletableFuture<HolderLookup.Provider> registryLookup;

    public FFCrateLootProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup, LootContextParamSets.CHEST);
        this.registryLookup = registryLookup;
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> builder) {
        HolderLookup.Provider rl = registryLookup.join();

        builder.accept(FFLootTables.MOSSY_CRATE, LootTable.lootTable()
                .withPool(LootPool.lootPool() //TREASURE POOL
                        .add(item(FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE.get(), 12, 0))
                        .add(item(FFItems.MEANDER_BANNER_PATTERN.get(), 10, 0))
                        .add(item(FFItems.WAVETIDE_POTTERY_SHERD.get(), 15, -1)
                            .apply(SetItemCountFunction.setCount(UniformGenerator.between(6F, 12F))))
                        .add(item(FFItems.SILVER_PEARL.get(), 18, 1)
                            .apply(SetItemCountFunction.setCount(UniformGenerator.between(2F, 4F))))
                        .add(item(Items.BOOK, 18, 2)
                            .apply(EnchantWithLevelsFunction.enchantWithLevels(rl, UniformGenerator.between(25F, 30F))))
                        .add(item(FFItems.SILVER_KEY.get(), 9, 1))

                ).withPool(LootPool.lootPool() //EXTRA POOL
                        .add(item(Items.RAW_IRON, 20, 0)
                            .apply(SetItemCountFunction.setCount(UniformGenerator.between(9F, 13F))))
                        .add(item(FFItems.RAW_ILMENITE.get(), 18, 0)
                            .apply(SetItemCountFunction.setCount(UniformGenerator.between(17F, 21F))))
                        .add(item(Items.IRON_PICKAXE, 7, 0)
                            .apply(EnchantWithLevelsFunction.enchantWithLevels(rl, UniformGenerator.between(27F, 32F))))
                            .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.66F, 0.77F)))
                        .add(item(Items.FISHING_ROD, 7, 0)
                            .apply(EnchantWithLevelsFunction.enchantWithLevels(rl, UniformGenerator.between(27F, 32F)))
                            .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.66F, 0.77F))))
                        .add(item(Items.COAL, 15, 0)
                            .apply(SetItemCountFunction.setCount(UniformGenerator.between(16F, 26F))))
                )
        );
    }

    private static LootItem.Builder item(ItemLike item, int weight, int quality) {
        return LootItem.lootTableItem(item).setWeight(weight).setQuality(quality);
    }
}
