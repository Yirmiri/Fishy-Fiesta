package net.azurune.fishy_fiesta.datagen.loot;

import net.azurune.fishy_fiesta.registry.FFEntities;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableProvider;
import net.minecraft.item.Items;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.condition.EntityPropertiesLootCondition;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.FurnaceSmeltLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.predicate.entity.EntityFlagsPredicate;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class FFEntityLootTableProvider extends SimpleFabricLootTableProvider {
    public FFEntityLootTableProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> future) {
        super(output, future, LootContextTypes.ENTITY);
    }

    @Override
    public void accept(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> builder) {
        //MACKEREL
        builder.accept(FFEntities.MACKEREL.getLootTableId(), LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.MACKEREL).apply(FurnaceSmeltLootFunction.builder().conditionally(
                                EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate
                                        .Builder.create().flags(EntityFlagsPredicate.Builder.create().onFire(true)))))))
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.BONE_MEAL))
                        .conditionally(RandomChanceLootCondition.builder(0.05F))
                ));
        //JUNE SUCKER
        builder.accept(FFEntities.JUNE_SUCKER.getLootTableId(), LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.JUNE_SUCKER).apply(FurnaceSmeltLootFunction.builder().conditionally(
                                EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate
                                        .Builder.create().flags(EntityFlagsPredicate.Builder.create().onFire(true)))))))
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.BONE_MEAL))
                        .conditionally(RandomChanceLootCondition.builder(0.05F))
                ));
        //GOLDFISH
        builder.accept(FFEntities.GOLDFISH.getLootTableId(), LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.GOLDFISH)))
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.GOLD_NUGGET))
                        .conditionally(RandomChanceLootCondition.builder(0.01F)))
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.BONE))
                        .conditionally(RandomChanceLootCondition.builder(0.1F))
                ));
        //SHRIMP
        builder.accept(FFEntities.SHRIMP.getLootTableId(), LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.SHRIMP).apply(FurnaceSmeltLootFunction.builder().conditionally(
                                EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate
                                        .Builder.create().flags(EntityFlagsPredicate.Builder.create().onFire(true))))))
                ));
        //SACABAMBASPIS
        builder.accept(FFEntities.SACABAMBASPIS.getLootTableId(), LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.SACABAMBASPIS)))
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.BONE_MEAL))
                        .conditionally(RandomChanceLootCondition.builder(0.05F))
                ));
        //RED SNAPPER
        builder.accept(FFEntities.RED_SNAPPER.getLootTableId(), LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.RED_SNAPPER).apply(FurnaceSmeltLootFunction.builder().conditionally(
                                EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate
                                        .Builder.create().flags(EntityFlagsPredicate.Builder.create().onFire(true)))))))
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.BONE_MEAL))
                        .conditionally(RandomChanceLootCondition.builder(0.05F))
                ));
        //TETRA
        builder.accept(FFEntities.TETRA.getLootTableId(), LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.TETRA))
                ));
        //CROWNFISH
        builder.accept(FFEntities.CROWNFISH.getLootTableId(), LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.CROWNFISH)))
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.CROWN))
                        .conditionally(RandomChanceLootCondition.builder(0.5F))
                ));
        //MOSSFIN
        builder.accept(FFEntities.MOSSFIN.getLootTableId(), LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.MOSSFIN)))
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.CLUMP_OF_MOSS))
                        .conditionally(RandomChanceLootCondition.builder(0.75F))
                ));
        //RAINBOW TROUT
        builder.accept(FFEntities.RAINBOW_TROUT.getLootTableId(), LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.RAINBOW_TROUT).apply(FurnaceSmeltLootFunction.builder().conditionally(
                                EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate
                                        .Builder.create().flags(EntityFlagsPredicate.Builder.create().onFire(true)))))))
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.BONE_MEAL))
                        .conditionally(RandomChanceLootCondition.builder(0.05F))
                ));
        //NOVAJELLY
        builder.accept(FFEntities.NOVAJELLY.getLootTableId(), LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.NOVAJELLY))
                        .conditionally(RandomChanceLootCondition.builder(0.25F))
                ));
        //CARP
        builder.accept(FFEntities.CARP.getLootTableId(), LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.CARP).apply(FurnaceSmeltLootFunction.builder().conditionally(
                                EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate
                                        .Builder.create().flags(EntityFlagsPredicate.Builder.create().onFire(true)))))))
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.BONE_MEAL))
                        .conditionally(RandomChanceLootCondition.builder(0.05F))
                ));
        //PARROTFISH
        builder.accept(FFEntities.PARROTFISH.getLootTableId(), LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.PARROTFISH).apply(FurnaceSmeltLootFunction.builder().conditionally(
                                EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate
                                        .Builder.create().flags(EntityFlagsPredicate.Builder.create().onFire(true)))))))
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.BONE_MEAL))
                        .conditionally(RandomChanceLootCondition.builder(0.05F))
                ));
        //SILVER FISH
        builder.accept(FFEntities.SILVER_FISH.getLootTableId(), LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.SILVER_FISH)))
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.IRON_NUGGET))
                        .conditionally(RandomChanceLootCondition.builder(0.01F)))
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.BONE_MEAL))
                        .conditionally(RandomChanceLootCondition.builder(0.05F))
                ));
        //KOI
        builder.accept(FFEntities.KOI.getLootTableId(), LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.KOI).apply(FurnaceSmeltLootFunction.builder().conditionally(
                                EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate
                                        .Builder.create().flags(EntityFlagsPredicate.Builder.create().onFire(true)))))))
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.BONE_MEAL))
                        .conditionally(RandomChanceLootCondition.builder(0.05F))
                ));
        //HECTORFISH
        builder.accept(FFEntities.HECTORFISH.getLootTableId(), LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.HECTORFISH).apply(FurnaceSmeltLootFunction.builder().conditionally(
                                EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate
                                        .Builder.create().flags(EntityFlagsPredicate.Builder.create().onFire(true)))))))
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.BONE_MEAL))
                        .conditionally(RandomChanceLootCondition.builder(0.05F))
                ));
        //BASS
        builder.accept(FFEntities.BASS.getLootTableId(), LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.BASS).apply(FurnaceSmeltLootFunction.builder().conditionally(
                                EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate
                                        .Builder.create().flags(EntityFlagsPredicate.Builder.create().onFire(true)))))))
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.BONE_MEAL))
                        .conditionally(RandomChanceLootCondition.builder(0.05F))
                ));
        //CORNETFISH
        builder.accept(FFEntities.CORNETFISH.getLootTableId(), LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.CORNETFISH).apply(FurnaceSmeltLootFunction.builder().conditionally(
                                EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate
                                        .Builder.create().flags(EntityFlagsPredicate.Builder.create().onFire(true)))))))
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.BONE_MEAL))
                        .conditionally(RandomChanceLootCondition.builder(0.05F))
                ));
        //OARFISH
        builder.accept(FFEntities.OARFISH.getLootTableId(), LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.OARFISH))
                ));
        //RAZORBACK
        builder.accept(FFEntities.RAZORBACK.getLootTableId(), LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.RAZORBACK).apply(FurnaceSmeltLootFunction.builder().conditionally(
                                EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate
                                        .Builder.create().flags(EntityFlagsPredicate.Builder.create().onFire(true)))))))
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.BONE_MEAL))
                        .conditionally(RandomChanceLootCondition.builder(0.05F))
                ));
    }
}
