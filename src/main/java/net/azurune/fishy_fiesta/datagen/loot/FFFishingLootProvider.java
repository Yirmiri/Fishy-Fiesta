package net.azurune.fishy_fiesta.datagen.loot;

import net.azurune.fishy_fiesta.registry.FFItems;
import net.azurune.fishy_fiesta.registry.FFLootTables;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableProvider;
import net.minecraft.item.Items;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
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
//TODO: ADD QUALITY TO FISHES AFTER FOOD VALUES HAVE BEEN BALANCED
    @Override
    public void accept(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> builder) {
        //---CRATES---
        builder.accept(FFLootTables.FISHING_CRATES_OAK, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(Items.OAK_PLANKS).weight(60).quality(0)) //TODO: FIX CRATE TABLE
                .build()
        ));

        //---FOREST FISHING---
        builder.accept(FFLootTables.FISHING_FOREST, LootTable.builder().pool(LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F))
                .with(LootTableEntry.builder(FFLootTables.FISHING_FOREST_FISH).weight(84).quality(-1))
                .with(LootTableEntry.builder(FFLootTables.FISHING_FOREST_JUNK).weight(10).quality(-2))
                .with(LootTableEntry.builder(FFLootTables.FISHING_FOREST_TREASURE).weight(4).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .with(LootTableEntry.builder(FFLootTables.FISHING_CRATES_OAK).weight(2).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_FOREST_FISH, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(FFItems.MACKEREL).weight(55).quality(0))
                .with(ItemEntry.builder(FFItems.CARP).weight(50).quality(0))
                .with(ItemEntry.builder(FFItems.BASS).weight(45).quality(0))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_FOREST_JUNK, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(Items.BOWL).weight(10).quality(-1))
                .with(ItemEntry.builder(Items.KELP).weight(10).quality(-1))
                .with(ItemEntry.builder(Items.NAUTILUS_SHELL).weight(6).quality(1))
                .with(ItemEntry.builder(Items.NAME_TAG).weight(8).quality(1))
                .with(ItemEntry.builder(Items.SADDLE).weight(8).quality(0))
                .with(ItemEntry.builder(Items.BONE).weight(10).quality(0))
                .with(ItemEntry.builder(FFItems.IRON_CAN).weight(6).quality(1))
                .with(ItemEntry.builder(FFItems.COPPER_CAN).weight(6).quality(1))
                .with(ItemEntry.builder(FFItems.BIZARRE_CD).weight(3).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .with(ItemEntry.builder(FFItems.ANOMALOUS_DEVICE).weight(3).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .with(ItemEntry.builder(FFItems.ANCIENT_GADGET).weight(3).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .with(ItemEntry.builder(FFItems.FRAGMENTED_UTENSIL).weight(3).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .with(ItemEntry.builder(FFItems.STAINED_LENS).weight(3).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_FOREST_TREASURE, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(FFItems.GOLDFISH).weight(1).quality(0))
                .build()
        ));

        //---RIVER FISHING---
        builder.accept(FFLootTables.FISHING_RIVER, LootTable.builder().pool(LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F))
                .with(LootTableEntry.builder(FFLootTables.FISHING_RIVER_FISH).weight(84).quality(-1))
                .with(LootTableEntry.builder(FFLootTables.FISHING_RIVER_JUNK).weight(10).quality(-2))
                .with(LootTableEntry.builder(FFLootTables.FISHING_RIVER_TREASURE).weight(4).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .with(LootTableEntry.builder(FFLootTables.FISHING_CRATES_OAK).weight(2).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_RIVER_FISH, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(FFItems.RAINBOW_TROUT).weight(55).quality(0))
                .with(ItemEntry.builder(FFItems.JUNE_SUCKER).weight(50).quality(0))
                .with(ItemEntry.builder(FFItems.CARP).weight(45).quality(0))
                .with(ItemEntry.builder(FFItems.BASS).weight(45).quality(0))
                .with(ItemEntry.builder(FFItems.GOLDFISH).weight(38).quality(1))
                .with(ItemEntry.builder(Items.SALMON).weight(55).quality(0))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_RIVER_JUNK, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(Items.BOWL).weight(10).quality(-1))
                .with(ItemEntry.builder(Items.KELP).weight(10).quality(-1))
                .with(ItemEntry.builder(Items.NAUTILUS_SHELL).weight(6).quality(1))
                .with(ItemEntry.builder(Items.NAME_TAG).weight(8).quality(1))
                .with(ItemEntry.builder(Items.SADDLE).weight(8).quality(0))
                .with(ItemEntry.builder(Items.BONE).weight(10).quality(0))
                .with(ItemEntry.builder(FFItems.IRON_CAN).weight(6).quality(1))
                .with(ItemEntry.builder(FFItems.BIZARRE_CD).weight(3).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .with(ItemEntry.builder(FFItems.ANOMALOUS_DEVICE).weight(3).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .with(ItemEntry.builder(FFItems.ANCIENT_GADGET).weight(3).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .with(ItemEntry.builder(FFItems.FRAGMENTED_UTENSIL).weight(3).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .with(ItemEntry.builder(FFItems.STAINED_LENS).weight(3).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_RIVER_TREASURE, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(FFItems.GOLDFISH).weight(1).quality(0))
                .build()
        ));

        //---SWAMP FISHING---
        builder.accept(FFLootTables.FISHING_SWAMP, LootTable.builder().pool(LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F))
                .with(LootTableEntry.builder(FFLootTables.FISHING_SWAMP_FISH).weight(84).quality(-1))
                .with(LootTableEntry.builder(FFLootTables.FISHING_SWAMP_JUNK).weight(10).quality(-2))
                .with(LootTableEntry.builder(FFLootTables.FISHING_SWAMP_TREASURE).weight(4).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .with(LootTableEntry.builder(FFLootTables.FISHING_CRATES_OAK).weight(2).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_SWAMP_FISH, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(Items.SALMON).weight(55).quality(0))
                .with(ItemEntry.builder(FFItems.CARP).weight(55).quality(0))
                .with(ItemEntry.builder(FFItems.BASS).weight(50).quality(0))
                .with(ItemEntry.builder(FFItems.TETRA).weight(50).quality(0))
                .with(ItemEntry.builder(FFItems.RED_SNAPPER).weight(45).quality(0))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_SWAMP_JUNK, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(Items.BOWL).weight(10).quality(-1))
                .with(ItemEntry.builder(Items.KELP).weight(10).quality(-1))
                .with(ItemEntry.builder(Items.NAUTILUS_SHELL).weight(6).quality(1))
                .with(ItemEntry.builder(Items.NAME_TAG).weight(8).quality(1))
                .with(ItemEntry.builder(Items.SADDLE).weight(8).quality(0))
                .with(ItemEntry.builder(Items.BONE).weight(10).quality(0))
                .with(ItemEntry.builder(Items.VINE).weight(6).quality(0))
                .with(ItemEntry.builder(FFItems.CLUMP_OF_MOSS).weight(10).quality(0))
                .with(ItemEntry.builder(FFItems.COPPER_CAN).weight(6).quality(1))
                .with(ItemEntry.builder(FFItems.FRAGMENTED_STAFF).weight(3).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .with(ItemEntry.builder(FFItems.EMERALD_AMULET).weight(3).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .with(ItemEntry.builder(FFItems.ANCIENT_GADGET).weight(3).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .with(ItemEntry.builder(FFItems.FRAGMENTED_UTENSIL).weight(3).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .with(ItemEntry.builder(FFItems.STAINED_LENS).weight(3).quality(2)).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true))))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_SWAMP_TREASURE, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(FFItems.GOLDFISH).weight(1).quality(0))
                .build()
        ));
    }
}
