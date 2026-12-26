package net.yirmiri.fishy_fiesta.datagen.loot;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableProvider;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.FishingHookPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import net.minecraft.world.level.storage.loot.functions.EnchantRandomlyFunction;
import net.minecraft.world.level.storage.loot.functions.EnchantWithLevelsFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemDamageFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.yirmiri.fishy_fiesta.common.component.HookTypeComponent;
import net.yirmiri.fishy_fiesta.common.loot_condition.HookMaterialLootCondition;
import net.yirmiri.fishy_fiesta.common.loot_condition.IsAprilFoolsLootCondition;
import net.yirmiri.fishy_fiesta.common.loot_condition.IsNightLootCondition;
import net.yirmiri.fishy_fiesta.core.init.FFLootTables;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class FFFishingLootProvider extends SimpleFabricLootTableProvider {
    private final CompletableFuture<HolderLookup.Provider> registryLookup;

    public FFFishingLootProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup, LootContextParamSets.FISHING);
        this.registryLookup = registryLookup;
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> builder) {
        HolderLookup.Provider rl = registryLookup.join();

        //=====================CRATE TYPES=====================
        builder.accept(FFLootTables.OVERWORLD_CRATES, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(LootItem.lootTableItem(FFBlocks.MOSSY_CRATE.get()).setWeight(75).setQuality(0))
                .add(LootItem.lootTableItem(FFBlocks.CHAINED_CRATE.get()).setWeight(25).setQuality(0))
        ));

        builder.accept(FFLootTables.UNDERGROUND_CRATES, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(LootItem.lootTableItem(FFBlocks.MOSSY_METAL_CRATE.get()).setWeight(82).setQuality(0))
                .add(LootItem.lootTableItem(FFBlocks.CHAINED_METAL_CRATE.get()).setWeight(18).setQuality(0))
        ));

        builder.accept(FFLootTables.SKY_CRATES, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(LootItem.lootTableItem(FFBlocks.MOSSY_CRATE.get()).setWeight(36).setQuality(0))
                .add(LootItem.lootTableItem(FFBlocks.CHAINED_CRATE.get()).setWeight(40).setQuality(0))
                .add(LootItem.lootTableItem(FFBlocks.MOSSY_METAL_CRATE.get()).setWeight(16).setQuality(1))
                .add(LootItem.lootTableItem(FFBlocks.CHAINED_METAL_CRATE.get()).setWeight(8).setQuality(1))
        ));

        builder.accept(FFLootTables.NETHER_CRATES, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(LootItem.lootTableItem(FFBlocks.MOSSY_RUSTY_CRATE.get()).setWeight(78).setQuality(0))
                .add(LootItem.lootTableItem(FFBlocks.CHAINED_RUSTY_CRATE.get()).setWeight(22).setQuality(0))
        ));

        //=====================GENERIC=====================
        builder.accept(FFLootTables.GENERIC_JUNK, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(Items.STICK, 18, -2))
                .add(item(Items.BOWL, 20, -1))
                .add(item(Items.BONE, 20, -1))
                .add(item(Items.ROTTEN_FLESH, 14, -1))
                .add(item(FFItems.GET_BAITED.get(), 14, 1).when(IsAprilFoolsLootCondition.isAprilFools(true)))
                .add(item(Items.LILY_PAD, 25, 0).apply(SetItemCountFunction.setCount(UniformGenerator.between(4F, 12F))))
                .add(item(Items.SADDLE, 12, 1))
                .add(item(FFItems.ANTIQUE_HOOK.get(), 12, 0))
                .add(item(Items.TRIPWIRE_HOOK, 16, 0))
                .add(item(Items.STRING, 16, 0))
                .add(item(Items.LEATHER, 12, 1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 3F))))
                .add(item(Items.FISHING_ROD, 12, 1).apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.77F, 0.92F))))
                .add(item(Items.INK_SAC, 1, 1).apply(SetItemCountFunction.setCount(UniformGenerator.between(10F, 10F))))
                .add(item(Items.GLASS_BOTTLE, 14, 0).apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 2F))))
        ));

        builder.accept(FFLootTables.GENERIC_TREASURE, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(FFItems.SILVER_PEARL.get(), 12, 1))
                .add(item(Items.NAUTILUS_SHELL, 20, 0))
                .add(item(Items.NAME_TAG, 20, 0))
                .add(item(Items.BOOK, 12, 1).apply(EnchantRandomlyFunction.randomApplicableEnchantment(rl)))
                .add(item(Items.FISHING_ROD, 14, 0).apply(EnchantWithLevelsFunction.enchantWithLevels(rl, UniformGenerator.between(17F, 20F))).apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.44F, 0.72F))))
                .add(item(Items.BOW, 14, 0).apply(EnchantWithLevelsFunction.enchantWithLevels(rl, UniformGenerator.between(17F, 20F))).apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.44F, 0.72F))))
        ));

        lavaBiomeLoot(FFLootTables.GENERIC_LAVA_FISHING, FFLootTables.GENERIC_LAVA_FISH, FFLootTables.GENERIC_LAVA_JUNK,
                FFLootTables.GENERIC_LAVA_TREASURE, FFLootTables.UNDERGROUND_CRATES, builder);

        builder.accept(FFLootTables.GENERIC_LAVA_FISH, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(FFItems.KINDLEFIN.get(), 25, 0))
                .add(item(FFItems.BONE_FISH.get(), 50, 0))
        ));

        builder.accept(FFLootTables.GENERIC_LAVA_JUNK, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(FFItems.BONE_FISH.get(), 20, 0)) //todo
        ));

        builder.accept(FFLootTables.GENERIC_LAVA_TREASURE, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(FFItems.BONE_FISH.get(), 20, 0)) //todo
        ));

        lavaBiomeLoot(FFLootTables.GENERIC_NETHER_FISHING, FFLootTables.GENERIC_NETHER_FISH, FFLootTables.GENERIC_LAVA_JUNK,
                FFLootTables.GENERIC_LAVA_TREASURE, FFLootTables.NETHER_CRATES, builder);

        builder.accept(FFLootTables.GENERIC_NETHER_FISH, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(FFItems.KINDLEFIN.get(), 50, 0))
                .add(item(FFItems.BONE_FISH.get(), 40, 0))
                .add(item(FFItems.QUARTZFIN.get(), 45, 0))
                .add(item(FFItems.MAGMAFIN.get(), 38, 0))
                .add(item(FFItems.ANIMA_SOLA.get(), 16, 0)) //todo make soul sand valley
        ));

        //=====================FOREST=====================
        biomeLoot(FFLootTables.FOREST_FISHING, FFLootTables.FOREST_FISH, FFLootTables.GENERIC_JUNK,
                FFLootTables.GENERIC_TREASURE, FFLootTables.OVERWORLD_CRATES, builder);

        builder.accept(FFLootTables.FOREST_FISH, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(FFItems.MACKEREL.get(), 50, 0))
                .add(item(FFItems.CARP.get(), 50, 0))
                .add(item(FFItems.BASS.get(), 50, 0))
                .add(item(FFItems.HERRING.get(), 40, 0))
                .add(item(FFItems.BLUEGILL.get(), 40, 0))
        ));

        //=====================RIVER=====================
        biomeLoot(FFLootTables.RIVER_FISHING, FFLootTables.RIVER_FISH, FFLootTables.GENERIC_JUNK,
                FFLootTables.GENERIC_TREASURE, FFLootTables.OVERWORLD_CRATES, builder);

        builder.accept(FFLootTables.RIVER_FISH, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(Items.SALMON, 50, 0))
                .add(item(FFItems.MACKEREL.get(), 30, 0))
                .add(item(FFItems.GOLDFISH.get(), 40, 0))
                .add(item(FFItems.CARP.get(), 50, 0))
                .add(item(FFItems.RAINBOW_TROUT.get(), 50, 0))
                .add(item(FFItems.BLUEGILL.get(), 50, 0))
                .add(item(FFItems.HERRING.get(), 50, 0))
        ));

        //=====================SWAMP=====================
        biomeLoot(FFLootTables.SWAMP_FISHING, FFLootTables.SWAMP_FISH, FFLootTables.SWAMP_JUNK,
                FFLootTables.GENERIC_TREASURE, FFLootTables.OVERWORLD_CRATES, builder);

        builder.accept(FFLootTables.SWAMP_FISH, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(Items.TROPICAL_FISH, 40, 0))
                .add(item(FFItems.GOLDFISH.get(), 40, 0))
                .add(item(FFItems.CARP.get(), 50, 0))
                .add(item(FFItems.RED_SNAPPER.get(), 50, 0))
                .add(item(FFItems.TETRA.get(), 45, 0))
                .add(item(FFItems.SLIMEFISH.get(), 25, 0))
        ));

        builder.accept(FFLootTables.SWAMP_JUNK, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(Items.SLIME_BALL, 12, 1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 3F))))
                .add(item(Items.STICK, 18, -2))
                .add(item(Items.BOWL, 20, -1))
                .add(item(Items.BONE, 20, -1))
                .add(item(Items.ROTTEN_FLESH, 14, -1))
                .add(item(FFItems.GET_BAITED.get(), 14, 1).when(IsAprilFoolsLootCondition.isAprilFools(true)))
                .add(item(Items.LILY_PAD, 18, 0).apply(SetItemCountFunction.setCount(UniformGenerator.between(4F, 12F))))
                .add(item(Items.SADDLE, 12, 1))
                .add(item(FFItems.ANTIQUE_HOOK.get(), 12, 0))
                .add(item(Items.TRIPWIRE_HOOK, 16, 0))
                .add(item(Items.STRING, 16, 0))
                .add(item(Items.LEATHER, 12, 1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 3F))))
                .add(item(Items.FISHING_ROD, 12, 1).apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.77F, 0.92F))))
                .add(item(Items.INK_SAC, 1, 1).apply(SetItemCountFunction.setCount(UniformGenerator.between(10F, 10F))))
                .add(item(Items.GLASS_BOTTLE, 14, 0).apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 2F))))
        ));

        //=====================COLD RIVER=====================
        biomeLoot(FFLootTables.COLD_RIVER_FISHING, FFLootTables.COLD_RIVER_FISH, FFLootTables.GENERIC_JUNK,
                FFLootTables.GENERIC_TREASURE, FFLootTables.OVERWORLD_CRATES, builder);

        builder.accept(FFLootTables.COLD_RIVER_FISH, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(Items.SALMON, 50, 0))
                .add(item(FFItems.FUR_BEARING_TROUT.get(), 50, 0))
                .add(item(FFItems.CARP.get(), 40, 0))
                .add(item(FFItems.HERRING.get(), 30, 0))
        ));

        //=====================SNOWY FOREST=====================
        biomeLoot(FFLootTables.SNOWY_FOREST_FISHING, FFLootTables.SNOWY_FOREST_FISH, FFLootTables.GENERIC_JUNK,
                FFLootTables.GENERIC_TREASURE, FFLootTables.OVERWORLD_CRATES, builder);

        builder.accept(FFLootTables.SNOWY_FOREST_FISH, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(FFItems.FUR_BEARING_TROUT.get(), 50, 0))
                .add(item(FFItems.CARP.get(), 50, 0))
                .add(item(FFItems.BASS.get(), 50, 0))
        ));

        //=====================JUNGLE=====================
        biomeLoot(FFLootTables.JUNGLE_FISHING, FFLootTables.JUNGLE_FISH, FFLootTables.JUNGLE_JUNK,
                FFLootTables.GENERIC_TREASURE, FFLootTables.OVERWORLD_CRATES, builder);

        builder.accept(FFLootTables.JUNGLE_FISH, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(Items.TROPICAL_FISH, 40, 0))
                .add(item(FFItems.RAZORBACK.get(), 40, 0))
                .add(item(FFItems.RED_SNAPPER.get(), 50, 0))
                .add(item(FFItems.TETRA.get(), 45, 0))
        ));

        builder.accept(FFLootTables.JUNGLE_JUNK, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(Items.BAMBOO, 12, -1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 5F))))
                .add(item(Items.STICK, 18, -2))
                .add(item(Items.BOWL, 20, -1))
                .add(item(Items.BONE, 20, -1))
                .add(item(Items.ROTTEN_FLESH, 14, -1))
                .add(item(FFItems.GET_BAITED.get(), 14, 1).when(IsAprilFoolsLootCondition.isAprilFools(true)))
                .add(item(Items.LILY_PAD, 25, 0).apply(SetItemCountFunction.setCount(UniformGenerator.between(4F, 12F))))
                .add(item(Items.SADDLE, 12, 1))
                .add(item(FFItems.ANTIQUE_HOOK.get(), 12, 0))
                .add(item(Items.TRIPWIRE_HOOK, 16, 0))
                .add(item(Items.STRING, 16, 0))
                .add(item(Items.LEATHER, 12, 1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 3F))))
                .add(item(Items.FISHING_ROD, 12, 1).apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.77F, 0.92F))))
                .add(item(Items.INK_SAC, 1, 1).apply(SetItemCountFunction.setCount(UniformGenerator.between(10F, 10F))))
                .add(item(Items.GLASS_BOTTLE, 14, 0).apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 2F))))
        ));

        //=====================DESERT=====================
        biomeLoot(FFLootTables.DESERT_FISHING, FFLootTables.DESERT_FISH, FFLootTables.GENERIC_JUNK,
                FFLootTables.GENERIC_TREASURE, FFLootTables.OVERWORLD_CRATES, builder);

        builder.accept(FFLootTables.DESERT_FISH, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(FFItems.TILAPIA.get(), 50, 0))
                .add(item(FFItems.RAZORBACK.get(), 50, 0))
                .add(item(FFItems.SANDFISH.get(), 50, 0))
                .add(item(FFItems.TETRA.get(), 30, 0))
        ));

        //=====================BEACH=====================
        biomeLoot(FFLootTables.BEACH_FISHING, FFLootTables.BEACH_FISH, FFLootTables.GENERIC_JUNK,
                FFLootTables.GENERIC_TREASURE, FFLootTables.OVERWORLD_CRATES, builder);

        builder.accept(FFLootTables.BEACH_FISH, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(Items.SALMON, 50, 0))
                .add(item(FFItems.BASS.get(), 50, 0))
                .add(item(FFItems.RAINBOW_TROUT.get(), 50, 0))
                .add(item(FFItems.HERRING.get(), 30, 0))
                .add(item(Items.TROPICAL_FISH, 40, 0))
        ));

        //=====================OCEAN=====================
        builder.accept(FFLootTables.OCEAN_JUNK, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(Items.NAUTILUS_SHELL, 8, 1))
                .add(item(Items.STICK, 18, -2))
                .add(item(Items.BOWL, 20, -1))
                .add(item(Items.BONE, 20, -1))
                .add(item(Items.ROTTEN_FLESH, 14, -1))
                .add(item(FFItems.GET_BAITED.get(), 14, 1).when(IsAprilFoolsLootCondition.isAprilFools(true)))
                .add(item(Items.SADDLE, 12, 1))
                .add(item(FFItems.ANTIQUE_HOOK.get(), 12, 0))
                .add(item(Items.TRIPWIRE_HOOK, 16, 0))
                .add(item(Items.STRING, 16, 0))
                .add(item(Items.LEATHER, 12, 1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 3F))))
                .add(item(Items.FISHING_ROD, 12, 1).apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.77F, 0.92F))))
                .add(item(Items.INK_SAC, 1, 1).apply(SetItemCountFunction.setCount(UniformGenerator.between(10F, 10F))))
                .add(item(Items.GLASS_BOTTLE, 14, 0).apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 2F))))
                .add(item(FFItems.SOLESTITE_SHARD.get(), 12, 0) //maybe ocean treasure to mimic solestite?
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(45F, 64F))))
        ));

        //=====================TEMPERATE OCEAN=====================
        biomeLoot(FFLootTables.TEMPERATE_OCEAN_FISHING, FFLootTables.TEMPERATE_OCEAN_FISH, FFLootTables.OCEAN_JUNK,
                FFLootTables.GENERIC_TREASURE, FFLootTables.OVERWORLD_CRATES, builder);

        builder.accept(FFLootTables.TEMPERATE_OCEAN_FISH, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(Items.COD, 50, 0))
                .add(item(Items.SALMON, 50, 0))
                .add(item(FFItems.BASS.get(), 40, 0))
                .add(item(FFItems.RED_SNAPPER.get(), 50, 0))
                .add(item(FFItems.PARROTFISH.get(), 40, 0))
        ));

        //=====================COLD OCEAN=====================
        biomeLoot(FFLootTables.COLD_OCEAN_FISHING, FFLootTables.COLD_OCEAN_FISH, FFLootTables.OCEAN_JUNK,
                FFLootTables.GENERIC_TREASURE, FFLootTables.OVERWORLD_CRATES, builder);

        builder.accept(FFLootTables.COLD_OCEAN_FISH, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(Items.COD, 50, 0))
                .add(item(Items.SALMON, 50, 0))
                .add(item(FFItems.BASS.get(), 40, 0))
                .add(item(FFItems.FUR_BEARING_TROUT.get(), 20, 0))
        ));

        //=====================FROZEN OCEAN=====================
        biomeLoot(FFLootTables.FROZEN_OCEAN_FISHING, FFLootTables.FROZEN_OCEAN_FISH, FFLootTables.OCEAN_JUNK,
                FFLootTables.GENERIC_TREASURE, FFLootTables.OVERWORLD_CRATES, builder);

        builder.accept(FFLootTables.FROZEN_OCEAN_FISH, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(Items.COD, 40, 0))
                .add(item(Items.SALMON, 50, 0))
                .add(item(FFItems.FUR_BEARING_TROUT.get(), 50, 0))
        ));

        //=====================WARM OCEAN=====================
        biomeLoot(FFLootTables.WARM_OCEAN_FISHING, FFLootTables.WARM_OCEAN_FISH, FFLootTables.OCEAN_JUNK,
                FFLootTables.GENERIC_TREASURE, FFLootTables.OVERWORLD_CRATES, builder);

        builder.accept(FFLootTables.WARM_OCEAN_FISH, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(Items.TROPICAL_FISH, 50, 0))
                .add(item(Items.PUFFERFISH, 50, 0))
                .add(item(FFItems.RED_SNAPPER.get(), 50, 0))
                .add(item(FFItems.PARROTFISH.get(), 50, 0))
                .add(item(FFItems.TETRA.get(), 50, 0))
        ));

        //=====================MUSROOM ISLAND=====================
        biomeLoot(FFLootTables.MUSROOM_ISLAND_FISHING, FFLootTables.MUSROOM_ISLAND_FISH, FFLootTables.OCEAN_JUNK,
                FFLootTables.GENERIC_TREASURE, FFLootTables.OVERWORLD_CRATES, builder);

        builder.accept(FFLootTables.MUSROOM_ISLAND_FISH, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(Items.TROPICAL_FISH, 50, 0))
                .add(item(FFItems.MACKEREL.get(), 50, 0))
                .add(item(FFItems.SILVER_FISH.get(), 35, 0))
                .add(item(FFBlocks.SACABAMBASPIS_ROE.get(), 7, 0))
        ));

        //=====================MOUNTAIN=====================
        biomeLoot(FFLootTables.MOUNTAIN_FISHING, FFLootTables.MOUNTAIN_FISH, FFLootTables.OCEAN_JUNK,
                FFLootTables.GENERIC_TREASURE, FFLootTables.OVERWORLD_CRATES, builder);

        builder.accept(FFLootTables.MOUNTAIN_FISH, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(Items.SALMON, 40, 0))
                .add(item(FFItems.BASS.get(), 50, 0))
                .add(item(FFItems.CARP.get(), 50, 0))
                .add(item(FFItems.FUR_BEARING_TROUT.get(), 30, 0))
                .add(item(FFItems.RAINBOW_TROUT.get(), 40, 0))
        ));

        //=====================CAVERN=====================
        biomeLoot(FFLootTables.CAVERN_FISHING, FFLootTables.CAVERN_FISH, FFLootTables.CAVERN_JUNK,
                FFLootTables.CAVERN_TREASURE, FFLootTables.UNDERGROUND_CRATES, builder);

        builder.accept(FFLootTables.CAVERN_FISH, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(FFItems.SILVER_FISH.get(), 40, 0))
                .add(item(FFItems.CARBONFIN.get(), 50, 0))
                .add(item(FFItems.AMEFISH.get(), 40, 0))
                .add(item(FFItems.SLIMEFISH.get(), 30, 0))
        ));

        builder.accept(FFLootTables.CAVERN_JUNK, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(Items.REDSTONE, 12, 0))
                .add(item(Items.COAL, 18, 0))
                .add(item(Items.BOWL, 18, -1))
                .add(item(Items.BONE, 20, -1))
                .add(item(Items.GUNPOWDER, 4, 1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 2F))))
                .add(item(Items.ROTTEN_FLESH, 14, -1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 3F))))
                .add(item(FFItems.GET_BAITED.get(), 14, 1).when(IsAprilFoolsLootCondition.isAprilFools(true)))
                .add(item(Items.AMETHYST_SHARD, 12, 0).apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 2F))))
                .add(item(Items.POINTED_DRIPSTONE, 12, 0).apply(SetItemCountFunction.setCount(UniformGenerator.between(2F, 5F))))
                .add(item(Items.SADDLE, 12, 1))
                .add(item(FFItems.ANTIQUE_HOOK.get(), 12, 0))
                .add(item(Items.TRIPWIRE_HOOK, 16, 0))
                .add(item(Items.STRING, 16, 0))
                .add(item(Items.LEATHER, 12, 1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 3F))))
                .add(item(Items.FISHING_ROD, 12, 1).apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.77F, 0.92F))))
                .add(item(Items.GLOW_INK_SAC, 1, 1).apply(SetItemCountFunction.setCount(UniformGenerator.between(10F, 10F))))
                .add(item(Items.GLASS_BOTTLE, 14, 0).apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 2F))))
        ));

        builder.accept(FFLootTables.CAVERN_TREASURE, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(Items.DIAMOND, 1, 1))
                .add(item(FFItems.MURKY_PEARL.get(), 5, 1))
                .add(item(FFItems.SILVER_PEARL.get(), 15, 1))
                .add(item(Items.NAUTILUS_SHELL, 12, 0))
                .add(item(Items.NAME_TAG, 20, 0))
                .add(item(FFItems.VENTO_MOLDING_TEMPLATE.get(), 12, 0))
                .add(item(Items.BOOK, 15, 1).apply(EnchantRandomlyFunction.randomApplicableEnchantment(rl)))
                .add(item(Items.FISHING_ROD, 16, 0).apply(EnchantWithLevelsFunction.enchantWithLevels(rl, UniformGenerator.between(20F, 22F))).apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.54F, 0.82F))))
                .add(item(Items.BOW, 16, 0).apply(EnchantWithLevelsFunction.enchantWithLevels(rl, UniformGenerator.between(20F, 22F))).apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.54F, 0.82F))))
        ));

        //=====================DEEPSLATE=====================
        biomeLoot(FFLootTables.DEEPSLATE_FISHING, FFLootTables.DEEPSLATE_FISH, FFLootTables.CAVERN_JUNK,
                FFLootTables.CAVERN_TREASURE, FFLootTables.UNDERGROUND_CRATES, builder);

        builder.accept(FFLootTables.DEEPSLATE_FISH, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(FFItems.SILVER_FISH.get(), 20, 0))
                .add(item(FFItems.CARBONFIN.get(), 40, 0))
                .add(item(FFItems.AMEFISH.get(), 45, 0))
                .add(item(FFItems.SLIMEFISH.get(), 40, 0))
                .add(item(FFItems.CROWNFISH.get(), 4, 0))
        ));

        //=====================LUSH CAVES=====================
        biomeLoot(FFLootTables.LUSH_CAVES_FISHING, FFLootTables.LUSH_CAVES_FISH, FFLootTables.CAVERN_JUNK,
                FFLootTables.CAVERN_TREASURE, FFLootTables.UNDERGROUND_CRATES, builder);

        builder.accept(FFLootTables.LUSH_CAVES_FISH, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(Items.TROPICAL_FISH, 50, 0))
                .add(item(FFItems.CARBONFIN.get(), 40, 0))
                .add(item(FFItems.AMEFISH.get(), 45, 0))
                .add(item(FFItems.CROWNFISH.get(), 1, 0))
        ));

        //=====================SKY=====================
        biomeLoot(FFLootTables.SKY_FISHING, FFLootTables.SKY_FISH, FFLootTables.GENERIC_JUNK,
                FFLootTables.SKY_TREASURE, FFLootTables.SKY_CRATES, builder);

        builder.accept(FFLootTables.SKY_FISH, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(FFItems.STRATUSPAWN.get(), 55, 0))
                .add(item(FFItems.CUMULONIMBASS.get(), 45, 0))
        ));

        builder.accept(FFLootTables.SKY_TREASURE, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(item(FFItems.SOLESTITE_SHARD.get(), 12, 0)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(45F, 64F))))
                .add(item(FFBlocks.CLOUD_BLOCK.get(), 15, 1).apply(SetItemCountFunction.setCount(UniformGenerator.between(22F, 32F))))
                .add(item(FFBlocks.RAINY_CLOUD_BLOCK.get(), 12, 1).apply(SetItemCountFunction.setCount(UniformGenerator.between(16F, 26F))))
                .add(item(FFBlocks.STORMY_CLOUD_BLOCK.get(), 10, 1).apply(SetItemCountFunction.setCount(UniformGenerator.between(16F, 26F))))
                .add(item(FFItems.ROSE_PEARL.get(), 8, 1))
                .add(item(FFItems.MURKY_PEARL.get(), 8, 1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 2F))))
                .add(item(FFItems.SILVER_PEARL.get(), 16, 1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 3F))))
                .add(item(Items.NAUTILUS_SHELL, 12, 0))
                .add(item(Items.NAME_TAG, 9, 0))
                .add(item(Items.BOOK, 14, 1).apply(EnchantRandomlyFunction.randomApplicableEnchantment(rl)))
                .add(item(Items.FISHING_ROD, 14, 0).apply(EnchantWithLevelsFunction.enchantWithLevels(rl, UniformGenerator.between(20F, 22F))).apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.54F, 0.82F))))
                .add(item(Items.BOW, 14, 0).apply(EnchantWithLevelsFunction.enchantWithLevels(rl, UniformGenerator.between(20F, 22F))).apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.54F, 0.82F))))
        ));
    }

    private static LootItem.Builder item(ItemLike item, int weight, int quality) {
        return LootItem.lootTableItem(item).setWeight(weight).setQuality(quality);
    }

    private void biomeLoot(ResourceKey<LootTable> biomeLoot, ResourceKey<LootTable> fishLoot, ResourceKey<LootTable> junkLoot,
                           ResourceKey<LootTable> treasureLoot, ResourceKey<LootTable> crateLoot, BiConsumer<ResourceKey<LootTable>, LootTable.Builder> builder) {

        builder.accept(biomeLoot, LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F))
                .add(NestedLootTable.lootTableReference(fishLoot).setWeight(84).setQuality(0))
                .add(NestedLootTable.lootTableReference(junkLoot).setWeight(9).setQuality(-1))

                .add(NestedLootTable.lootTableReference(treasureLoot).setWeight(5).setQuality(1)
                        .when(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, EntityPredicate.Builder.entity()
                                .subPredicate(FishingHookPredicate.inOpenWater(true)))))

                .add(NestedLootTable.lootTableReference(crateLoot).setWeight(2).setQuality(2)
                        .when(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, EntityPredicate.Builder.entity()
                                .subPredicate(FishingHookPredicate.inOpenWater(true)))))

                //bonus crate chance with pearl hook at night
                .add(NestedLootTable.lootTableReference(crateLoot).setWeight(3).setQuality(0)
                    .when(HookMaterialLootCondition.hasMaterial(HookTypeComponent.HookMaterial.PEARL)).when(IsNightLootCondition.isNight(true))
                        .when(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, EntityPredicate.Builder.entity()
                                .subPredicate(FishingHookPredicate.inOpenWater(true)))))
        ));
    }

    private void lavaBiomeLoot(ResourceKey<LootTable> biomeLoot, ResourceKey<LootTable> fishLoot, ResourceKey<LootTable> junkLoot,
                           ResourceKey<LootTable> treasureLoot, ResourceKey<LootTable> crateLoot, BiConsumer<ResourceKey<LootTable>, LootTable.Builder> builder) {

        builder.accept(biomeLoot, LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F))
                .add(NestedLootTable.lootTableReference(fishLoot).setWeight(84).setQuality(0)
                .when(HookMaterialLootCondition.hasMaterial(HookTypeComponent.HookMaterial.OBSIDIAN)).when(IsNightLootCondition.isNight(true)))

                .add(NestedLootTable.lootTableReference(junkLoot).setWeight(9).setQuality(-1)
                .when(HookMaterialLootCondition.hasMaterial(HookTypeComponent.HookMaterial.OBSIDIAN)).when(IsNightLootCondition.isNight(true)))

                .add(NestedLootTable.lootTableReference(treasureLoot).setWeight(5).setQuality(1)
                        .when(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, EntityPredicate.Builder.entity()
                                .subPredicate(FishingHookPredicate.inOpenWater(true))))
                .when(HookMaterialLootCondition.hasMaterial(HookTypeComponent.HookMaterial.OBSIDIAN)).when(IsNightLootCondition.isNight(true)))

                .add(NestedLootTable.lootTableReference(crateLoot).setWeight(2).setQuality(2)
                        .when(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, EntityPredicate.Builder.entity()
                                .subPredicate(FishingHookPredicate.inOpenWater(true))))
                .when(HookMaterialLootCondition.hasMaterial(HookTypeComponent.HookMaterial.OBSIDIAN)).when(IsNightLootCondition.isNight(true)))
        ));
    }
}
