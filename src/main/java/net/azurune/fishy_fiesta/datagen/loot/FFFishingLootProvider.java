package net.azurune.fishy_fiesta.datagen.loot;

import net.azurune.fishy_fiesta.registry.FFBlocks;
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
import net.minecraft.loot.function.EnchantWithLevelsLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.function.SetDamageLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.predicate.entity.FishingHookPredicate;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class FFFishingLootProvider extends SimpleFabricLootTableProvider {
    private final RegistryWrapper.WrapperLookup registries;

    public FFFishingLootProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> future) {
        super(output, future, LootContextTypes.FISHING);
        registries = future.join();
    }

//TODO: REDO QUALITY AND WEIGHT OF FISH BASED OFF FOOD VALUE AND WEIGHT AFTER REBALANCE FOOD LEVELS
    @Override
    public void accept(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> builder) {
        //---CRATES---
        builder.accept(FFLootTables.FISHING_CRATES_OAK, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(FFBlocks.FISHING_CRATES.get("mossy_oak_crate")).weight(70).quality(0))
                .with(ItemEntry.builder(FFBlocks.FISHING_CRATES.get("chained_oak_crate")).weight(30).quality(0)).build()));

        builder.accept(FFLootTables.FISHING_CRATES_SPRUCE, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(FFBlocks.FISHING_CRATES.get("mossy_spruce_crate")).weight(70).quality(0))
                .with(ItemEntry.builder(FFBlocks.FISHING_CRATES.get("chained_spruce_crate")).weight(30).quality(0)).build()));

        builder.accept(FFLootTables.FISHING_CRATES_BIRCH, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(FFBlocks.FISHING_CRATES.get("mossy_birch_crate")).weight(70).quality(0))
                .with(ItemEntry.builder(FFBlocks.FISHING_CRATES.get("chained_birch_crate")).weight(30).quality(0)).build()));

        builder.accept(FFLootTables.FISHING_CRATES_JUNGLE, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(FFBlocks.FISHING_CRATES.get("mossy_jungle_crate")).weight(70).quality(0))
                .with(ItemEntry.builder(FFBlocks.FISHING_CRATES.get("chained_jungle_crate")).weight(30).quality(0)).build()));

        builder.accept(FFLootTables.FISHING_CRATES_ACACIA, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(FFBlocks.FISHING_CRATES.get("mossy_acacia_crate")).weight(70).quality(0))
                .with(ItemEntry.builder(FFBlocks.FISHING_CRATES.get("chained_acacia_crate")).weight(30).quality(0)).build()));

        builder.accept(FFLootTables.FISHING_CRATES_DARK_OAK, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(FFBlocks.FISHING_CRATES.get("mossy_dark_oak_crate")).weight(70).quality(0))
                .with(ItemEntry.builder(FFBlocks.FISHING_CRATES.get("chained_dark_oak_crate")).weight(30).quality(0)).build()));

        builder.accept(FFLootTables.FISHING_CRATES_MANGROVE, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(FFBlocks.FISHING_CRATES.get("mossy_mangrove_crate")).weight(70).quality(0))
                .with(ItemEntry.builder(FFBlocks.FISHING_CRATES.get("chained_mangrove_crate")).weight(30).quality(0)).build()));

        builder.accept(FFLootTables.FISHING_CRATES_CHERRY, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(FFBlocks.FISHING_CRATES.get("mossy_cherry_crate")).weight(70).quality(0))
                .with(ItemEntry.builder(FFBlocks.FISHING_CRATES.get("chained_cherry_crate")).weight(30).quality(0)).build()));

        //---CRATE LOOT (itself)---
        builder.accept(FFLootTables.COMMON_CRATE, LootTable.builder().pool(LootPool.builder().rolls(ConstantLootNumberProvider.create(2.0F))
                .with(ItemEntry.builder(Items.BOOK).weight(7).quality(2).apply(EnchantWithLevelsLootFunction.builder(registries, ConstantLootNumberProvider.create(30.0F))))
                .with(ItemEntry.builder(Items.DIAMOND).weight(5).quality(1).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0F, 3.0F))))
                .with(ItemEntry.builder(Items.FISHING_ROD).weight(7).quality(0).apply(EnchantWithLevelsLootFunction.builder(registries, ConstantLootNumberProvider.create(30.0F)))).apply(SetDamageLootFunction.builder(UniformLootNumberProvider.create(0.0F, 0.25F)))
                .with(ItemEntry.builder(FFItems.SILVER_PEARL).weight(5).quality(1)).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(3.0F, 16.0F)))
                .with(ItemEntry.builder(FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE).weight(6).quality(2))
                .with(ItemEntry.builder(FFItems.MESSAGE_IN_A_BOTTLE).weight(5).quality(-1))
                .with(ItemEntry.builder(FFItems.MURKY_PEARL).weight(5).quality(3)).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2.0F, 8.0F)))
                .with(ItemEntry.builder(FFItems.ROSE_PEARL).weight(3).quality(5)).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0F, 1.0F)))
        ));

        builder.accept(FFLootTables.RARE_CRATE, LootTable.builder().pool(LootPool.builder().rolls(ConstantLootNumberProvider.create(3.0F))
                .with(ItemEntry.builder(Items.BOOK).weight(6).quality(2).apply(EnchantWithLevelsLootFunction.builder(registries, ConstantLootNumberProvider.create(30.0F))))
                .with(ItemEntry.builder(Items.DIAMOND).weight(5).quality(1).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0F, 3.0F))))
                .with(ItemEntry.builder(Items.FISHING_ROD).weight(6).quality(0).apply(EnchantWithLevelsLootFunction.builder(registries, ConstantLootNumberProvider.create(30.0F)))).apply(SetDamageLootFunction.builder(UniformLootNumberProvider.create(0.0F, 0.25F)))
                .with(ItemEntry.builder(FFItems.SILVER_PEARL).weight(4).quality(1)).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(3.0F, 16.0F)))
                .with(ItemEntry.builder(FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE).weight(7).quality(2))
                .with(ItemEntry.builder(FFItems.MURKY_PEARL).weight(5).quality(3)).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2.0F, 8.0F)))
                .with(ItemEntry.builder(FFItems.ROSE_PEARL).weight(4).quality(5)).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0F, 1.0F)))
        ));

        //---FOREST FISHING---
        builder.accept(FFLootTables.FISHING_FOREST, LootTable.builder().pool(LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F))
                .with(LootTableEntry.builder(FFLootTables.FISHING_FOREST_FISH).weight(84).quality(-1))
                .with(LootTableEntry.builder(FFLootTables.FISHING_FOREST_JUNK).weight(10).quality(-2))
                .with(LootTableEntry.builder(FFLootTables.FISHING_FOREST_TREASURE).weight(4).quality(2).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true)))))
                .with(LootTableEntry.builder(FFLootTables.FISHING_CRATES_OAK).weight(2).quality(2).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true)))))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_FOREST_FISH, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(FFItems.MACKEREL).weight(55).quality(0))
                .with(ItemEntry.builder(FFItems.CARP).weight(50).quality(0))
                .with(ItemEntry.builder(FFItems.BASS).weight(45).quality(0))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_FOREST_JUNK, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(Items.BOWL).weight(20).quality(-1))
                .with(ItemEntry.builder(Items.KELP).weight(20).quality(-1))
                .with(ItemEntry.builder(Items.NAUTILUS_SHELL).weight(16).quality(1))
                .with(ItemEntry.builder(Items.NAME_TAG).weight(18).quality(1))
                .with(ItemEntry.builder(Items.SADDLE).weight(18).quality(0))
                .with(ItemEntry.builder(Items.BONE).weight(20).quality(0))
                .with(ItemEntry.builder(Items.INK_SAC).weight(1).quality(0).apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(10.0F))))
                .with(ItemEntry.builder(FFItems.IRON_CAN).weight(16).quality(1))
                .with(ItemEntry.builder(FFItems.COPPER_CAN).weight(16).quality(1))
                .with(ItemEntry.builder(FFItems.BIZARRE_CD).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.FRAGMENTED_STAFF).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.ANCIENT_GADGET).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.FRAGMENTED_UTENSIL).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.STAINED_LENS).weight(13).quality(2))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_FOREST_TREASURE, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(Items.BOOK).weight(9).quality(2).apply(EnchantWithLevelsLootFunction.builder(registries, ConstantLootNumberProvider.create(30.0F))))
                .with(ItemEntry.builder(Items.DIAMOND).weight(7).quality(1).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0F, 3.0F))))
                .with(ItemEntry.builder(Items.FISHING_ROD).weight(8).quality(0).apply(EnchantWithLevelsLootFunction.builder(registries, ConstantLootNumberProvider.create(30.0F)))).apply(SetDamageLootFunction.builder(UniformLootNumberProvider.create(0.0F, 0.25F)))
                .with(ItemEntry.builder(FFItems.WAVETIDE_POTTERY_SHERD).weight(7).quality(1).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2.0F, 3.0F))))
                .with(ItemEntry.builder(FFItems.SILVER_PEARL).weight(7).quality(1))
                .with(ItemEntry.builder(FFItems.MESSAGE_IN_A_BOTTLE).weight(8).quality(-1))
                .build()
        ));

        //---RIVER FISHING---
        builder.accept(FFLootTables.FISHING_RIVER, LootTable.builder().pool(LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F))
                .with(LootTableEntry.builder(FFLootTables.FISHING_RIVER_FISH).weight(84).quality(-1))
                .with(LootTableEntry.builder(FFLootTables.FISHING_RIVER_JUNK).weight(10).quality(-2))
                .with(LootTableEntry.builder(FFLootTables.FISHING_RIVER_TREASURE).weight(4).quality(2).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true)))))
                .with(LootTableEntry.builder(FFLootTables.FISHING_CRATES_OAK).weight(2).quality(2).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true)))))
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
                .with(ItemEntry.builder(Items.BOWL).weight(20).quality(-1))
                .with(ItemEntry.builder(Items.KELP).weight(20).quality(-1))
                .with(ItemEntry.builder(Items.NAUTILUS_SHELL).weight(16).quality(1))
                .with(ItemEntry.builder(Items.NAME_TAG).weight(18).quality(1))
                .with(ItemEntry.builder(Items.SADDLE).weight(18).quality(0))
                .with(ItemEntry.builder(Items.BONE).weight(20).quality(0))
                .with(ItemEntry.builder(Items.INK_SAC).weight(1).quality(0).apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(10.0F))))
                .with(ItemEntry.builder(FFItems.IRON_CAN).weight(16).quality(1))
                .with(ItemEntry.builder(FFItems.BIZARRE_CD).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.EMERALD_AMULET).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.ANCIENT_GADGET).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.FRAGMENTED_UTENSIL).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.STAINED_LENS).weight(13).quality(2))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_RIVER_TREASURE, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(Items.BOOK).weight(9).quality(2).apply(EnchantWithLevelsLootFunction.builder(registries, ConstantLootNumberProvider.create(30.0F))))
                .with(ItemEntry.builder(Items.DIAMOND).weight(7).quality(1).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0F, 3.0F))))
                .with(ItemEntry.builder(Items.FISHING_ROD).weight(8).quality(0).apply(EnchantWithLevelsLootFunction.builder(registries, ConstantLootNumberProvider.create(30.0F)))).apply(SetDamageLootFunction.builder(UniformLootNumberProvider.create(0.0F, 0.25F)))
                .with(ItemEntry.builder(FFItems.WAVETIDE_POTTERY_SHERD).weight(7).quality(1).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2.0F, 3.0F))))
                .with(ItemEntry.builder(FFItems.SILVER_PEARL).weight(7).quality(1))
                .with(ItemEntry.builder(FFItems.MESSAGE_IN_A_BOTTLE).weight(8).quality(-1))
                .build()
        ));

        //---SWAMP FISHING---
        builder.accept(FFLootTables.FISHING_SWAMP, LootTable.builder().pool(LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F))
                .with(LootTableEntry.builder(FFLootTables.FISHING_SWAMP_FISH).weight(84).quality(-1))
                .with(LootTableEntry.builder(FFLootTables.FISHING_SWAMP_JUNK).weight(10).quality(-2))
                .with(LootTableEntry.builder(FFLootTables.FISHING_SWAMP_TREASURE).weight(4).quality(2).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true)))))
                .with(LootTableEntry.builder(FFLootTables.FISHING_CRATES_OAK).weight(2).quality(2).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true)))))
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
                .with(ItemEntry.builder(Items.BOWL).weight(20).quality(-1))
                .with(ItemEntry.builder(Items.KELP).weight(20).quality(-1))
                .with(ItemEntry.builder(Items.NAUTILUS_SHELL).weight(16).quality(1))
                .with(ItemEntry.builder(Items.NAME_TAG).weight(18).quality(1))
                .with(ItemEntry.builder(Items.SADDLE).weight(18).quality(0))
                .with(ItemEntry.builder(Items.BONE).weight(20).quality(0))
                .with(ItemEntry.builder(Items.VINE).weight(16).quality(0))
                .with(ItemEntry.builder(Items.INK_SAC).weight(1).quality(0).apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(10.0F))))
                .with(ItemEntry.builder(FFItems.CLUMP_OF_MOSS).weight(20).quality(0))
                .with(ItemEntry.builder(FFItems.COPPER_CAN).weight(16).quality(1))
                .with(ItemEntry.builder(FFItems.BIZARRE_CD).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.ANOMALOUS_DEVICE).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.EMERALD_AMULET).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.FRAGMENTED_UTENSIL).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.STAINED_LENS).weight(13).quality(2))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_SWAMP_TREASURE, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(Items.BOOK).weight(9).quality(2).apply(EnchantWithLevelsLootFunction.builder(registries, ConstantLootNumberProvider.create(30.0F))))
                .with(ItemEntry.builder(Items.DIAMOND).weight(7).quality(1).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0F, 3.0F))))
                .with(ItemEntry.builder(Items.FISHING_ROD).weight(8).quality(0).apply(EnchantWithLevelsLootFunction.builder(registries, ConstantLootNumberProvider.create(30.0F)))).apply(SetDamageLootFunction.builder(UniformLootNumberProvider.create(0.0F, 0.25F)))
                .with(ItemEntry.builder(FFItems.WAVETIDE_POTTERY_SHERD).weight(7).quality(1).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2.0F, 3.0F))))
                .with(ItemEntry.builder(FFItems.SILVER_PEARL).weight(8).quality(1))
                .with(ItemEntry.builder(FFItems.MESSAGE_IN_A_BOTTLE).weight(7).quality(-1))
                .build()
        ));

        //---DESERT FISHING---
        builder.accept(FFLootTables.FISHING_DESERT, LootTable.builder().pool(LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F))
                .with(LootTableEntry.builder(FFLootTables.FISHING_DESERT_FISH).weight(84).quality(-1))
                .with(LootTableEntry.builder(FFLootTables.FISHING_DESERT_JUNK).weight(10).quality(-2))
                .with(LootTableEntry.builder(FFLootTables.FISHING_DESERT_TREASURE).weight(4).quality(2).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true)))))
                .with(LootTableEntry.builder(FFLootTables.FISHING_CRATES_DARK_OAK).weight(2).quality(2).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true)))))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_DESERT_FISH, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(FFItems.RAZORBACK).weight(50).quality(0))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_DESERT_JUNK, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(Items.BOWL).weight(20).quality(-1))
                .with(ItemEntry.builder(Items.KELP).weight(18).quality(-1))
                .with(ItemEntry.builder(Items.NAUTILUS_SHELL).weight(18).quality(1))
                .with(ItemEntry.builder(Items.NAME_TAG).weight(16).quality(1))
                .with(ItemEntry.builder(Items.SADDLE).weight(18).quality(0))
                .with(ItemEntry.builder(Items.BONE).weight(20).quality(0))
                .with(ItemEntry.builder(Items.INK_SAC).weight(2).quality(0).apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(10.0F))))
                .with(ItemEntry.builder(FFItems.EMERALD_AMULET).weight(16).quality(1))
                .with(ItemEntry.builder(FFItems.COPPER_CAN).weight(16).quality(1))
                .with(ItemEntry.builder(FFItems.BIZARRE_CD).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.FRAGMENTED_STAFF).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.FRAGMENTED_UTENSIL).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.STAINED_LENS).weight(13).quality(2))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_DESERT_TREASURE, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(Items.BOOK).weight(10).quality(2).apply(EnchantWithLevelsLootFunction.builder(registries, ConstantLootNumberProvider.create(30.0F))))
                .with(ItemEntry.builder(Items.DIAMOND).weight(8).quality(1).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0F, 3.0F))))
                .with(ItemEntry.builder(Items.FISHING_ROD).weight(8).quality(0).apply(EnchantWithLevelsLootFunction.builder(registries, ConstantLootNumberProvider.create(30.0F)))).apply(SetDamageLootFunction.builder(UniformLootNumberProvider.create(0.0F, 0.25F)))
                .with(ItemEntry.builder(FFItems.WAVETIDE_POTTERY_SHERD).weight(7).quality(1).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2.0F, 3.0F))))
                .with(ItemEntry.builder(FFItems.MESSAGE_IN_A_BOTTLE).weight(10).quality(-1))
                .build()
        ));

        //---JUNGLE FISHING---
        builder.accept(FFLootTables.FISHING_JUNGLE, LootTable.builder().pool(LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F))
                .with(LootTableEntry.builder(FFLootTables.FISHING_JUNGLE_FISH).weight(84).quality(-1))
                .with(LootTableEntry.builder(FFLootTables.FISHING_JUNGLE_JUNK).weight(10).quality(-2))
                .with(LootTableEntry.builder(FFLootTables.FISHING_JUNGLE_TREASURE).weight(4).quality(2).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true)))))
                .with(LootTableEntry.builder(FFLootTables.FISHING_CRATES_JUNGLE).weight(2).quality(2).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true)))))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_JUNGLE_FISH, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(FFItems.TETRA).weight(50).quality(-1))
                .with(ItemEntry.builder(FFItems.RED_SNAPPER).weight(45).quality(0))
                .with(ItemEntry.builder(Items.TROPICAL_FISH).weight(42).quality(0))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_JUNGLE_JUNK, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(Items.BOWL).weight(20).quality(-1))
                .with(ItemEntry.builder(Items.BAMBOO).weight(20).quality(-1))
                .with(ItemEntry.builder(Items.NAUTILUS_SHELL).weight(16).quality(1))
                .with(ItemEntry.builder(Items.NAME_TAG).weight(18).quality(1))
                .with(ItemEntry.builder(Items.SADDLE).weight(18).quality(0))
                .with(ItemEntry.builder(Items.BONE).weight(20).quality(0))
                .with(ItemEntry.builder(Items.INK_SAC).weight(1).quality(0).apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(10.0F))))
                .with(ItemEntry.builder(FFItems.IRON_CAN).weight(16).quality(1))
                .with(ItemEntry.builder(FFItems.COPPER_CAN).weight(16).quality(1))
                .with(ItemEntry.builder(FFItems.BIZARRE_CD).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.EMERALD_AMULET).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.ANCIENT_GADGET).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.FRACTURED_BLADE).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.STAINED_LENS).weight(13).quality(2))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_JUNGLE_TREASURE, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(Items.BOOK).weight(9).quality(2).apply(EnchantWithLevelsLootFunction.builder(registries, ConstantLootNumberProvider.create(30.0F))))
                .with(ItemEntry.builder(Items.DIAMOND).weight(7).quality(1).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0F, 3.0F))))
                .with(ItemEntry.builder(Items.FISHING_ROD).weight(8).quality(0).apply(EnchantWithLevelsLootFunction.builder(registries, ConstantLootNumberProvider.create(30.0F)))).apply(SetDamageLootFunction.builder(UniformLootNumberProvider.create(0.0F, 0.25F)))
                .with(ItemEntry.builder(FFItems.WAVETIDE_POTTERY_SHERD).weight(7).quality(1).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2.0F, 3.0F))))
                .with(ItemEntry.builder(FFItems.SILVER_PEARL).weight(7).quality(1))
                .with(ItemEntry.builder(Items.EMERALD).weight(6).quality(-1).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(8.0F, 14.0F))))
                .with(ItemEntry.builder(FFItems.MESSAGE_IN_A_BOTTLE).weight(8).quality(-1))
                .build()
        ));

        //---OCEAN FISHING---
        builder.accept(FFLootTables.FISHING_OCEAN, LootTable.builder().pool(LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F))
                .with(LootTableEntry.builder(FFLootTables.FISHING_OCEAN_FISH).weight(84).quality(-1))
                .with(LootTableEntry.builder(FFLootTables.FISHING_OCEAN_JUNK).weight(10).quality(-2))
                .with(LootTableEntry.builder(FFLootTables.FISHING_OCEAN_TREASURE).weight(4).quality(2).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true)))))
                .with(LootTableEntry.builder(FFLootTables.FISHING_CRATES_DARK_OAK).weight(2).quality(2).conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific(FishingHookPredicate.of(true)))))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_OCEAN_FISH, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(FFItems.SHRIMP).weight(60).quality(-1))
                .with(ItemEntry.builder(FFItems.PARROTFISH).weight(45).quality(0))
                .with(ItemEntry.builder(Items.TROPICAL_FISH).weight(42).quality(0))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_OCEAN_JUNK, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(Items.BOWL).weight(20).quality(-1))
                .with(ItemEntry.builder(Items.BAMBOO).weight(20).quality(-1))
                .with(ItemEntry.builder(Items.NAUTILUS_SHELL).weight(16).quality(1))
                .with(ItemEntry.builder(Items.NAME_TAG).weight(18).quality(1))
                .with(ItemEntry.builder(Items.SADDLE).weight(18).quality(0))
                .with(ItemEntry.builder(Items.BONE).weight(20).quality(0))
                .with(ItemEntry.builder(Items.INK_SAC).weight(1).quality(0).apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(10.0F))))
                .with(ItemEntry.builder(FFItems.IRON_CAN).weight(16).quality(1))
                .with(ItemEntry.builder(FFItems.COPPER_CAN).weight(16).quality(1))
                .with(ItemEntry.builder(FFItems.BIZARRE_CD).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.EMERALD_AMULET).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.ANCIENT_GADGET).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.FRACTURED_BLADE).weight(13).quality(2))
                .with(ItemEntry.builder(FFItems.STAINED_LENS).weight(13).quality(2))
                .build()
        ));
        builder.accept(FFLootTables.FISHING_OCEAN_TREASURE, LootTable.builder().pool(LootPool.builder()
                .with(ItemEntry.builder(Items.BOOK).weight(9).quality(2).apply(EnchantWithLevelsLootFunction.builder(registries, ConstantLootNumberProvider.create(30.0F))))
                .with(ItemEntry.builder(Items.DIAMOND).weight(7).quality(1).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0F, 3.0F))))
                .with(ItemEntry.builder(Items.FISHING_ROD).weight(8).quality(0).apply(EnchantWithLevelsLootFunction.builder(registries, ConstantLootNumberProvider.create(30.0F)))).apply(SetDamageLootFunction.builder(UniformLootNumberProvider.create(0.0F, 0.25F)))
                .with(ItemEntry.builder(FFItems.WAVETIDE_POTTERY_SHERD).weight(7).quality(1).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2.0F, 3.0F))))
                .with(ItemEntry.builder(FFItems.SILVER_PEARL).weight(7).quality(1))
                .with(ItemEntry.builder(Items.EMERALD).weight(6).quality(-1).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(8.0F, 14.0F))))
                .with(ItemEntry.builder(FFItems.MESSAGE_IN_A_BOTTLE).weight(8).quality(-1))
                .with(ItemEntry.builder(FFItems.MURKY_PEARL).weight(3).quality(3))
                .build()
        ));
    }
}
