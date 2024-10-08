package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.registry.FFBlocks;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.azurune.fishy_fiesta.registry.FFLootTables;
import net.azurune.fishy_fiesta.util.FishingRarities;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableProvider;
import net.minecraft.item.Items;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.LootTables;
import net.minecraft.loot.condition.EntityPropertiesLootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.entry.LootTableEntry;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.predicate.entity.FishingHookPredicate;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class FFFishingLootProvider extends SimpleFabricLootTableProvider {
    public FFFishingLootProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> future) {
        super(output, future, LootContextTypes.FISHING);
    }

    @Override
    public void accept(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> builder) {
        builder.accept(FFLootTables.FISHING_FOREST, LootTable.builder().pool(LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F))
                .with(LootTableEntry.builder(FFLootTables.FISHING_FOREST_FISH).weight(84).quality(-1))
                .with(LootTableEntry.builder(FFLootTables.FISHING_FOREST_JUNK).weight(10).quality(-2))
                .with(LootTableEntry.builder(FFLootTables.FISHING_FOREST_TREASURE).weight(4).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .with(LootTableEntry.builder(FFLootTables.FISHING_FOREST_CRATE).weight(2).quality(3)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .build()
        ));

        builder.accept(FFLootTables.FISHING_FOREST_FISH, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(FFItems.MACKEREL).weight(FishingRarities.VERY_COMMON).quality(FishingRarities.NO_QUALITY))
                .build()
        ));

        builder.accept(FFLootTables.FISHING_FOREST_JUNK, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(FFItems.SILVER_FISH).weight(FishingRarities.VERY_COMMON).quality(FishingRarities.NO_QUALITY))
                .build()
        ));

        builder.accept(FFLootTables.FISHING_FOREST_TREASURE, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(FFItems.GOLDFISH).weight(FishingRarities.VERY_COMMON).quality(FishingRarities.NO_QUALITY))
                .build()
        ));

        builder.accept(FFLootTables.FISHING_FOREST_CRATE, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(Items.OAK_PLANKS).weight(FishingRarities.VERY_COMMON).quality(FishingRarities.NO_QUALITY)) //TODO: FIX CRATE TABLE
                .build()
        ));
    }
}
