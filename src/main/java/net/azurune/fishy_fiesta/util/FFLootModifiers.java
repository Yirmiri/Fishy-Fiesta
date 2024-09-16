package net.azurune.fishy_fiesta.util;

import net.azurune.fishy_fiesta.registry.FFItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.item.Items;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.condition.*;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.operator.BoundedIntUnaryOperator;
import net.minecraft.predicate.NumberRange;
import net.minecraft.predicate.entity.LocationPredicate;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.Identifier;
import net.minecraft.loot.condition.LocationCheckLootCondition;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;

import java.util.List;

public class FFLootModifiers {
    //TABLE IDENTIFIERS
    public static final Identifier FISH = Identifier.ofVanilla("gameplay/fishing/fish");
    public static final Identifier JUNK = Identifier.ofVanilla("gameplay/fishing/junk");
    public static final Identifier TREASURE = Identifier.ofVanilla("gameplay/fishing/treasure");

    //WEIGHTS
    private static final int ULTRA_COMMON = 60; //default: 60% chance
    private static final int VERY_COMMON = 53; //default: 53% chance
    private static final int COMMON = 45; //default: 45% chance
    private static final int SLIGHTLY_COMMON = 35; //default: 35% chance
    private static final int UNCOMMON = 25; //default: 25% chance
    private static final int RARE = 15; //default: 15% chance
    private static final int VERY_RARE = 7; //default: 7% chance (lucky number)
    private static final int ULTRA_RARE = 2; //default: 2% chance

    //QUALITY (luck makes higher quality items appear more and unluck doing the opposite, quality has 0 influence without the luck attribute)
    private static final int EXTREME_QUALITY = 7;
    private static final int HIGH_QUALITY = 3;
    private static final int DECENT_QUALITY = 1;
    private static final int NO_QUALITY = 0; //used for most generic fish and items
    private static final int LOW_QUALITY = -1;
    private static final int TERRIBLE_QUALITY = -3;

    //LEVEL CONDITIONS
    public static final LootCondition.Builder NEEDS_NIGHT = TimeCheckLootCondition.create(BoundedIntUnaryOperator.create(12000, 24000)).period(24000);
    public static final LootCondition.Builder NEEDS_RAIN = WeatherCheckLootCondition.create().raining(true).or(WeatherCheckLootCondition.create().thundering(true));
    public static final LootCondition.Builder NEEDS_THUNDER = WeatherCheckLootCondition.create().thundering(true);

    //LOCATION CONDITIONS
    public static final LootCondition.Builder NEEDS_SKY = LocationCheckLootCondition.builder(LocationPredicate.Builder.create().canSeeSky(true));
    public static final LootCondition.Builder ABOVE_DEEPSLATE = LocationCheckLootCondition.builder(LocationPredicate.Builder.create().y(NumberRange.DoubleRange.atLeast(0)));
    public static final LootCondition.Builder DEEPSLATE_LAYER = LocationCheckLootCondition.builder(LocationPredicate.Builder.create().y(NumberRange.DoubleRange.atMost(0)));
    public static final LootCondition.Builder SACABAMBASPIS_FISH_SPAWN_CONDITIONS = LocationCheckLootCondition.builder(LocationPredicate.Builder.create().y(NumberRange.DoubleRange.exactly(0)));
    public static final LootCondition.Builder SILVER_FISH_SPAWN_CONDITIONS = LocationCheckLootCondition.builder(LocationPredicate.Builder.create().y(NumberRange.DoubleRange.atLeast(24)).y(NumberRange.DoubleRange.atMost(48)));

    public static void replaceLoot() {
        LootTableEvents.REPLACE.register((key, original, source, registries) -> {
            RegistryWrapper.Impl<Biome> impl = registries.getWrapperOrThrow(RegistryKeys.BIOME);
            if (FISH.equals(key.getValue())) {
                LootPool.Builder lootPool = LootPool.builder()
                        //MACKEREL
                        .with(ItemEntry.builder(FFItems.MACKEREL).weight(VERY_COMMON).quality(NO_QUALITY)
                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.FOREST))))).build())
                        //GOLDFISH
                        .with(ItemEntry.builder(FFItems.GOLDFISH).weight(SLIGHTLY_COMMON).quality(NO_QUALITY)
                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.RIVER))))).build())
                        //JUNE SUCKER
                        .with(ItemEntry.builder(FFItems.JUNE_SUCKER).weight(COMMON).quality(NO_QUALITY)
                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.RIVER), impl.getOrThrow(BiomeKeys.WARM_OCEAN))))).build())
                        //SHRIMP
                        .with(ItemEntry.builder(FFItems.SHRIMP).weight(COMMON).quality(NO_QUALITY)
                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.OCEAN), impl.getOrThrow(BiomeKeys.COLD_OCEAN),
                                                impl.getOrThrow(BiomeKeys.DEEP_COLD_OCEAN), impl.getOrThrow(BiomeKeys.DEEP_OCEAN),
                                                impl.getOrThrow(BiomeKeys.WARM_OCEAN), impl.getOrThrow(BiomeKeys.FROZEN_OCEAN),
                                                impl.getOrThrow(BiomeKeys.DEEP_FROZEN_OCEAN), impl.getOrThrow(BiomeKeys.DEEP_LUKEWARM_OCEAN),
                                                impl.getOrThrow(BiomeKeys.LUKEWARM_OCEAN))))).build()) //no tags :cry:
                        //CROWNFISH //todo: lock to overworld only
                        .with(ItemEntry.builder(FFItems.CROWNFISH).weight(VERY_RARE).quality(HIGH_QUALITY)
                                .conditionally(DEEPSLATE_LAYER).build())
                        //RED SNAPPER
                        .with(ItemEntry.builder(FFItems.RED_SNAPPER).weight(COMMON).quality(NO_QUALITY)
                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.WARM_OCEAN), impl.getOrThrow(BiomeKeys.SWAMP),
                                                impl.getOrThrow(BiomeKeys.MANGROVE_SWAMP), impl.getOrThrow(BiomeKeys.LUKEWARM_OCEAN),
                                                impl.getOrThrow(BiomeKeys.DEEP_LUKEWARM_OCEAN))))).build())
                        //TETRA
                        .with(ItemEntry.builder(FFItems.TETRA).weight(COMMON).quality(LOW_QUALITY)
                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.SWAMP), impl.getOrThrow(BiomeKeys.MANGROVE_SWAMP),
                                                impl.getOrThrow(BiomeKeys.JUNGLE), impl.getOrThrow(BiomeKeys.BAMBOO_JUNGLE),
                                                impl.getOrThrow(BiomeKeys.SPARSE_JUNGLE))))).build())
                        //COMMON TROPICAL FISH
                        .with(ItemEntry.builder(Items.TROPICAL_FISH).weight(COMMON).quality(NO_QUALITY)
                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.LUSH_CAVES))))).build())
                        //MOSSFIN
                        .with(ItemEntry.builder(FFItems.MOSSFIN).weight(COMMON).quality(NO_QUALITY)
                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.LUSH_CAVES))))).build())
                        //RAINBOW TROUT
                        .with(ItemEntry.builder(FFItems.RAINBOW_TROUT).weight(COMMON).quality(NO_QUALITY)
                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.RIVER), impl.getOrThrow(BiomeKeys.FROZEN_RIVER))))).build())
                        //CARP
                        .with(ItemEntry.builder(FFItems.CARP).weight(COMMON).quality(NO_QUALITY)
                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.RIVER), impl.getOrThrow(BiomeKeys.PLAINS))))).build())
                        //PARROTFISH
                        .with(ItemEntry.builder(FFItems.PARROTFISH).weight(SLIGHTLY_COMMON).quality(NO_QUALITY)
                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.WARM_OCEAN))))).build())
                        //SACABAMBASPIS
                        .with(ItemEntry.builder(FFItems.SACABAMBASPIS).weight(UNCOMMON).quality(DECENT_QUALITY)
                                .conditionally((SACABAMBASPIS_FISH_SPAWN_CONDITIONS))
                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.DEEP_OCEAN), impl.getOrThrow(BiomeKeys.DEEP_COLD_OCEAN),
                                                impl.getOrThrow(BiomeKeys.DEEP_LUKEWARM_OCEAN), impl.getOrThrow(BiomeKeys.DEEP_FROZEN_OCEAN))))).build())
                        //SILVER FISH
                        .with(ItemEntry.builder(FFItems.SILVER_FISH).weight(SLIGHTLY_COMMON).quality(NO_QUALITY)
                                .conditionally(SILVER_FISH_SPAWN_CONDITIONS).build())
                        //KOI
                        .with(ItemEntry.builder(FFItems.KOI).weight(COMMON).quality(NO_QUALITY)
                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.CHERRY_GROVE))))).build())
                        //TODO: IMPORTANTE FIX CRASH ON NON DEV ENVIO - yirmriieraojrfeido
//todo: crates/msg in bottles from treasure
                        ;
                return mergePools(original, lootPool.build());
            }

            return null;
        });
    }

    private static LootTable mergePools(LootTable lootTable, LootPool lootPool) {
        lootPool = LootPool.builder().with(lootTable.pools.getFirst().entries).with(lootPool.entries).build();
        return LootTable.builder().pools(List.of(lootPool)).build();
    }
}

//todo: old method of adding onto vanilla tables, remove later

//    public static void replaceLoot() {
//        LootTableEvents.REPLACE.register((key, original, source, registries) -> {
//            RegistryWrapper.Impl<Biome> impl = registries.getWrapperOrThrow(RegistryKeys.BIOME);
//            if (FISH.equals(key.getValue())) {
//                LootPool.Builder lootPool = LootPool.builder()
//                        //MACKEREL
//                        .with(ItemEntry.builder(FFItems.MACKEREL).weight(VERY_COMMON).quality(NO_QUALITY)
//                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
//                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.FOREST))))).build())
//                        //GOLDFISH
//                        .with(ItemEntry.builder(FFItems.GOLDFISH).weight(SLIGHTLY_COMMON).quality(NO_QUALITY)
//                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
//                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.RIVER))))).build())
//                        //JUNE SUCKER
//                        .with(ItemEntry.builder(FFItems.JUNE_SUCKER).weight(COMMON).quality(NO_QUALITY)
//                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
//                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.RIVER), impl.getOrThrow(BiomeKeys.WARM_OCEAN))))).build())
//                        //SHRIMP
//                        .with(ItemEntry.builder(FFItems.SHRIMP).weight(COMMON).quality(NO_QUALITY)
//                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
//                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.OCEAN), impl.getOrThrow(BiomeKeys.COLD_OCEAN),
//                                                impl.getOrThrow(BiomeKeys.DEEP_COLD_OCEAN), impl.getOrThrow(BiomeKeys.DEEP_OCEAN),
//                                                impl.getOrThrow(BiomeKeys.WARM_OCEAN), impl.getOrThrow(BiomeKeys.FROZEN_OCEAN),
//                                                impl.getOrThrow(BiomeKeys.DEEP_FROZEN_OCEAN), impl.getOrThrow(BiomeKeys.DEEP_LUKEWARM_OCEAN),
//                                                impl.getOrThrow(BiomeKeys.LUKEWARM_OCEAN))))).build()) //no tags :cry:
//                        //CROWNFISH //todo: lock to overworld only
//                        .with(ItemEntry.builder(FFItems.CROWNFISH).weight(VERY_RARE).quality(HIGH_QUALITY)
//                                .conditionally(DEEPSLATE_LAYER).build())
//                        //RED SNAPPER
//                        .with(ItemEntry.builder(FFItems.RED_SNAPPER).weight(COMMON).quality(NO_QUALITY)
//                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
//                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.WARM_OCEAN), impl.getOrThrow(BiomeKeys.SWAMP),
//                                                impl.getOrThrow(BiomeKeys.MANGROVE_SWAMP), impl.getOrThrow(BiomeKeys.LUKEWARM_OCEAN),
//                                                impl.getOrThrow(BiomeKeys.DEEP_LUKEWARM_OCEAN))))).build())
//                        //TETRA
//                        .with(ItemEntry.builder(FFItems.TETRA).weight(COMMON).quality(LOW_QUALITY)
//                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
//                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.SWAMP), impl.getOrThrow(BiomeKeys.MANGROVE_SWAMP),
//                                                impl.getOrThrow(BiomeKeys.JUNGLE), impl.getOrThrow(BiomeKeys.BAMBOO_JUNGLE),
//                                                impl.getOrThrow(BiomeKeys.SPARSE_JUNGLE))))).build())
//                        //COMMON TROPICAL FISH
//                        .with(ItemEntry.builder(Items.TROPICAL_FISH).weight(COMMON).quality(NO_QUALITY)
//                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
//                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.LUSH_CAVES))))).build())
//                        //MOSSFIN
//                        .with(ItemEntry.builder(FFItems.MOSSFIN).weight(COMMON).quality(NO_QUALITY)
//                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
//                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.LUSH_CAVES))))).build())
//                        //RAINBOW TROUT
//                        .with(ItemEntry.builder(FFItems.RAINBOW_TROUT).weight(COMMON).quality(NO_QUALITY)
//                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
//                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.RIVER), impl.getOrThrow(BiomeKeys.FROZEN_RIVER))))).build())
//                        //CARP
//                        .with(ItemEntry.builder(FFItems.CARP).weight(COMMON).quality(NO_QUALITY)
//                                .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
//                                        .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.RIVER), impl.getOrThrow(BiomeKeys.PLAINS))))).build())
//
//                        ;
//                return mergePools(original, lootPool.build());
//            }
//
//            if (TREASURE.equals(key.getValue())) {
//                LootPool.Builder lootPool = LootPool.builder()
//                        //MESSAGE IN A BOTTLE
//                        .with(ItemEntry.builder(FFItems.MESSAGE_IN_A_BOTTLE).quality(NO_QUALITY).build())
//                        //MOSSY OAK CRATE //todo: when biome crates are added, add a blacklist of biomes this shouldnt spawn in || ALSO add crate catcher functionality
//                        .with(ItemEntry.builder(FFBlocks.FISHING_CRATES.get("mossy_oak_crate")).quality(DECENT_QUALITY).build())
//
//                        ;
//                return mergePools(original, lootPool.build());
//            }
//
//            return null;
//        });
//    }
//
//    private static LootTable mergePools(LootTable lootTable, LootPool lootPool) {
//        lootPool = LootPool.builder().with(lootTable.pools.getFirst().entries).with(lootPool.entries).build();
//        return LootTable.builder().pools(List.of(lootPool)).build();
//    }
//}
