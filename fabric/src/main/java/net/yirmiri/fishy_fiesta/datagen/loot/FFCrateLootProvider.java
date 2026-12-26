package net.yirmiri.fishy_fiesta.datagen.loot;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.*;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.yirmiri.fishy_fiesta.core.init.FFLootTables;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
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
                        .add(item(FFItems.CLOCKWORK_MOLDING_TEMPLATE.get(), 11, 0))
                        .add(item(FFItems.WAVETIDE_POTTERY_SHERD.get(), 15, -1)
                            .apply(SetItemCountFunction.setCount(UniformGenerator.between(6F, 12F))))
                        .add(item(FFItems.SILVER_PEARL.get(), 15, 1)
                            .apply(SetItemCountFunction.setCount(UniformGenerator.between(2F, 4F))))
                        .add(item(Items.BOOK, 15, 2)
                            .apply(EnchantRandomlyFunction.randomApplicableEnchantment(rl)))
                        .add(item(FFItems.SILVER_KEY.get(), 9, 1))
                        .add(item(FFItems.MUSIC_DISC_CHA.get(), 11, 0))

                ).withPool(LootPool.lootPool().setRolls(UniformGenerator.between(1.0F, 2.0F)) //EXTRA POOL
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
                        .add(item(Items.PRISMARINE_SHARD, 12, 0)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(45F, 64F))))
                )
        );

        builder.accept(FFLootTables.CHAINED_CRATE, LootTable.lootTable()
                .withPool(LootPool.lootPool() //TREASURE POOL
                        .add(item(FFItems.REEF_ARMOR_TRIM_SMITHING_TEMPLATE.get(), 12, 0))
                        .add(item(FFItems.UNIVERSE_BANNER_PATTERN.get(), 10, -1))
                        .add(item(FFItems.ANCHOR_MOLDING_TEMPLATE.get(), 11, 0))
                        .add(item(FFBlocks.PUFFER_BLOCK.get(), 4, 0))
                        .add(item(FFBlocks.CLAM.get(), 7, 0))
                        .add(item(FFItems.MURKY_PEARL.get(), 12, 1)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2F, 4F))))
                        .add(item(Items.TRIDENT, 6, 0)
                                .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.88F, 0.99F))))
                        //.add(item(FFItems.MUSIC_DISC_PROPEL.get(), 11, 0))

                ).withPool(LootPool.lootPool().setRolls(UniformGenerator.between(2.0F, 2.0F)) //EXTRA POOL
                        .add(item(Items.RAW_IRON, 20, 0)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(12F, 21F))))
                        .add(item(FFItems.ILMENITE_INGOT.get(), 18, 0)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(27F, 31F))))
                        .add(item(Items.BOOK, 15, 2)
                                .apply(EnchantRandomlyFunction.randomApplicableEnchantment(rl)))
                        .add(item(FFItems.SILVER_PEARL.get(), 11, 0)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2F, 4F))))
                        .add(item(FFItems.PINEAPPLE_SLICE.get(), 12, 2)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3F, 7F))))
                        .add(item(Items.NAUTILUS_SHELL, 10, 0)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 2F))))
                        .add(item(FFItems.ILMENITE_SWORD.get(), 7, 0)
                                .apply(EnchantWithLevelsFunction.enchantWithLevels(rl, UniformGenerator.between(27F, 32F))))
                        .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.66F, 0.77F)))
                )
        );

        builder.accept(FFLootTables.MOSSY_METAL_CRATE, LootTable.lootTable()
                .withPool(LootPool.lootPool() //TREASURE POOL
                        .add(item(FFItems.ANCHOR_MOLDING_TEMPLATE.get(), 9, 0))
                        .add(item(FFItems.CROWN.get(), 9, 0))
                        .add(item(FFItems.MURKY_PEARL.get(), 12, 1)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2F, 4F))))
                        .add(item(FFItems.STEELTIDE_HOOK.get(), 9, 0))
                        .add(item(FFItems.MURKY_KEY.get(), 8, 0))
                        .add(item(Items.BOOK, 13, 2)
                                .apply(EnchantRandomlyFunction.randomApplicableEnchantment(rl)))
                        .add(item(Items.OMINOUS_BOTTLE, 7, 0))
                        .apply(SetOminousBottleAmplifierFunction.setAmplifier(UniformGenerator.between(0.0F, 1.0F)))
                        .add(item(Items.EXPERIENCE_BOTTLE, 11, 1)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(12F, 33F))))

                ).withPool(LootPool.lootPool().setRolls(UniformGenerator.between(1.0F, 2.0F)) //EXTRA POOL
                        .add(item(Items.RAW_IRON, 20, 0)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(12F, 21F))))
                        .add(item(Items.RAW_GOLD, 18, 0)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(8F, 11F))))
                        .add(item(Items.LAPIS_LAZULI, 15, 0)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(22F, 32F))))
                        .add(item(FFItems.SILVER_PEARL.get(), 11, 0)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2F, 4F))))
                        .add(item(Items.GOLDEN_APPLE, 8, 0)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 2F))))
                        .add(item(FFItems.WAVETIDE_POTTERY_SHERD.get(), 14, -1)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(6F, 12F))))
                        .add(item(FFItems.SOLESTITE_SHARD.get(), 12, 0)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(45F, 64F))))
                )
        );

        builder.accept(FFLootTables.CHAINED_METAL_CRATE, LootTable.lootTable()
                .withPool(LootPool.lootPool() //TREASURE POOL
                        .add(item(FFItems.SHARP_MOLDING_TEMPLATE.get(), 9, 0))
                        .add(item(Items.DIAMOND, 12, 1)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 3F))))
                        .add(item(Items.TRIDENT, 9, 0)
                                .apply(EnchantWithLevelsFunction.enchantWithLevels(rl, UniformGenerator.between(30F, 35F)))
                                .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.66F, 0.77F))))
                        .add(item(FFItems.STEELTIDE_MATTOCK.get(), 8, 1)
                                .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.66F, 0.77F))))
                        .add(item(FFItems.SELENE_ARMOR_TRIM_SMITHING_TEMPLATE.get(), 10, 0))
                        .add(item(FFItems.RADIANT_MOLDING_TEMPLATE.get(), 11, 0))
                        //.add(item(FFItems.MUSIC_DISC_PROPEL.get(), 11, 0))
                        .add(item(Items.BOOK, 13, 2)
                                .apply(EnchantRandomlyFunction.randomApplicableEnchantment(rl)))
                        .add(item(FFItems.ROSE_PEARL.get(), 12, 1)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2F, 4F))))
                        //.add(item(FFItems.OBSIDIAN_HOOK.get(), 7, 1))

                ).withPool(LootPool.lootPool().setRolls(UniformGenerator.between(2.0F, 2.0F)) //EXTRA POOL
                        .add(item(Items.IRON_INGOT, 20, 0)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(11F, 16F))))
                        .add(item(Items.GOLD_INGOT, 16, 0)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(11F, 16F))))
                        .add(item(Items.EMERALD, 14, 0)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(14F, 24F))))
                        .add(item(FFItems.MURKY_PEARL.get(), 12, 0)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2F, 4F))))
                        .add(item(FFItems.CELESTIAL_POTTERY_SHERD.get(), 10, -1)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(6F, 12F))))
                        .add(item(Items.EXPERIENCE_BOTTLE, 11, 1)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(12F, 24F))))
                )
        );
    }

    private static LootItem.Builder item(ItemLike item, int weight, int quality) {
        return LootItem.lootTableItem(item).setWeight(weight).setQuality(quality);
    }
}
