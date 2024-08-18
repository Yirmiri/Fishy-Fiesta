package net.azurune.fishy_fiesta.util;

import net.azurune.fishy_fiesta.registry.FFItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.LocationCheckLootCondition;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.condition.TimeCheckLootCondition;
import net.minecraft.loot.condition.WeatherCheckLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.operator.BoundedIntUnaryOperator;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.predicate.NumberRange;
import net.minecraft.predicate.entity.LocationPredicate;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;

public class FFLootModifiers {
    public static Registerable<Biome> registerable;
    public static RegistryEntryLookup<Biome> biome = registerable.getRegistryLookup(RegistryKeys.BIOME);

    //TABLE IDENTIFIERS
    public static final Identifier FISH = Identifier.ofVanilla("gameplay/fishing/fish");
    public static final Identifier JUNK = Identifier.ofVanilla("gameplay/fishing/junk");
    public static final Identifier TREASURE = Identifier.ofVanilla("gameplay/fishing/treasure");

    //WEIGHTS
    private static final int EXTREMELY_COMMON = 60;
    private static final int VERY_COMMON = 45;
    private static final int COMMON = 25;
    private static final int UNCOMMON = 15;
    private static final int RARE = 7;
    private static final int VERY_RARE = 2;

    //LEVEL CONDITIONS
    public static final LootCondition.Builder NEEDS_NIGHT = TimeCheckLootCondition.create(BoundedIntUnaryOperator.create(12000, 24000)).period(24000);
    public static final LootCondition.Builder NEEDS_RAIN = WeatherCheckLootCondition.create().raining(true).or(WeatherCheckLootCondition.create().thundering(true));
    public static final LootCondition.Builder NEEDS_THUNDER = WeatherCheckLootCondition.create().thundering(true);

    //LOCATION CONDITIONS
    public static final LootCondition.Builder NEEDS_SKY = LocationCheckLootCondition.builder(LocationPredicate.Builder.create().canSeeSky(true));
    public static final LootCondition.Builder ABOVE_DEEPSLATE = LocationCheckLootCondition.builder(LocationPredicate.Builder.create().y(NumberRange.DoubleRange.atLeast(0)));
    public static final LootCondition.Builder AT_DEEPSLATE = LocationCheckLootCondition.builder(LocationPredicate.Builder.create().y(NumberRange.DoubleRange.atMost(0)));

    //BIOME CONDITIONS
    public static final LootCondition.Builder NEEDS_FOREST = LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
            .biome(RegistryEntryList.of(biome.getOrThrow(BiomeKeys.FOREST))));

    public static void modifyLoot() {
        LootTableEvents.MODIFY.register((key, builder, source, manager) -> {
            if (FISH.equals(key.getValue())) {

                //MACKEREL
                LootPool.Builder poolBuilder = LootPool.builder()
                        .conditionally(NEEDS_FOREST)
                        .with(ItemEntry.builder(FFItems.MACKEREL)
                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1, 1)))
                        .weight(COMMON).build());

                builder.pool(poolBuilder.build());
            }
        });
    }
}
