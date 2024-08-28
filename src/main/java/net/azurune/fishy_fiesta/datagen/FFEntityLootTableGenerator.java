package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.registry.FFEntities;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.minecraft.data.server.loottable.EntityLootTableGenerator;
import net.minecraft.item.Items;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.FurnaceSmeltLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.resource.featuretoggle.FeatureFlags;

public class FFEntityLootTableGenerator extends EntityLootTableGenerator {
    public FFEntityLootTableGenerator(RegistryWrapper.WrapperLookup lookup) {
        super(FeatureFlags.FEATURE_MANAGER.getFeatureSet(), lookup);
    }

    @Override
    public void generate() {
        //MACKEREL
        register(FFEntities.MACKEREL, LootTable.builder()
            .pool(LootPool.builder()
                .rolls(ConstantLootNumberProvider.create(1.0F))
                .with(ItemEntry.builder(FFItems.MACKEREL).apply(FurnaceSmeltLootFunction.builder().conditionally(this.createSmeltLootCondition())))
            )
            .pool(LootPool.builder()
                .rolls(ConstantLootNumberProvider.create(1.0F))
                .with(ItemEntry.builder(Items.BONE_MEAL))
                .conditionally(RandomChanceLootCondition.builder(0.05F))
            ));
        //JUNE SUCKER
        register(FFEntities.JUNE_SUCKER, LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.JUNE_SUCKER).apply(FurnaceSmeltLootFunction.builder().conditionally(this.createSmeltLootCondition())))
                )
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.BONE_MEAL))
                        .conditionally(RandomChanceLootCondition.builder(0.05F))
                ));
        //GOLDFISH
        register(FFEntities.GOLDFISH, LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.GOLDFISH))
                )
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(0.01F))
                        .with(ItemEntry.builder(Items.GOLD_NUGGET))
                )
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.BONE))
                        .conditionally(RandomChanceLootCondition.builder(0.1F))
                ));
        //SHRIMP
        register(FFEntities.SHRIMP, LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.SHRIMP).apply(FurnaceSmeltLootFunction.builder().conditionally(this.createSmeltLootCondition())))
                ));
        //SACABAMBASPIS
        register(FFEntities.SACABAMBASPIS, LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.SACABAMBASPIS))
                )
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.BONE_MEAL))
                        .conditionally(RandomChanceLootCondition.builder(0.05F))
                ));
        //RED SNAPPER
        register(FFEntities.RED_SNAPPER, LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.RED_SNAPPER).apply(FurnaceSmeltLootFunction.builder().conditionally(this.createSmeltLootCondition())))
                )
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.BONE_MEAL))
                        .conditionally(RandomChanceLootCondition.builder(0.05F))
                ));
        //TETRA
        register(FFEntities.TETRA, LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.TETRA))
                ));
        //CROWNFISH
        register(FFEntities.CROWNFISH, LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(FFItems.CROWNFISH))
                )
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(Items.GOLD_INGOT))
                        .conditionally(RandomChanceLootCondition.builder(0.07F))
                ));
    }
}
