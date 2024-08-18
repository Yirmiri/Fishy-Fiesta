package net.azurune.fishy_fiesta.util;

import net.azurune.fishy_fiesta.registry.FFItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.*;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.operator.BoundedIntUnaryOperator;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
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

public class FFLootModifiers {
    //TABLE IDENTIFIERS
    public static final Identifier FISH = Identifier.ofVanilla("gameplay/fishing/fish");
    public static final Identifier JUNK = Identifier.ofVanilla("gameplay/fishing/junk");
    public static final Identifier TREASURE = Identifier.ofVanilla("gameplay/fishing/treasure");

    //WEIGHTS
    private static final float VERY_COMMON = 0.60F; //60% chance
    private static final float COMMON = 0.45F; //45% chance
    private static final float UNCOMMON = 0.25F; //25% chance
    private static final float RARE = 0.15F; //15% chance
    private static final float VERY_RARE = 0.7F; //7% chance
    private static final float ULTRA_RARE = 0.2F; //2% chance

    //QUALITY (luck makes higher quality items appear more and unluck doing the opposite, quality has 0 influence without the luck attribute)
    private static final int EXTREME_QUALITY = 6;
    private static final int HIGH_QUALITY = 3;
    private static final int DECENT_QUALITY = 1;
    private static final int GENERIC = 0; //used for most generic fish and items
    private static final int LOW_QUALITY = -3;
    private static final int TERRIBLE_QUALITY = -5;

    //LEVEL CONDITIONS
    public static final LootCondition.Builder NEEDS_NIGHT = TimeCheckLootCondition.create(BoundedIntUnaryOperator.create(12000, 24000)).period(24000);
    public static final LootCondition.Builder NEEDS_RAIN = WeatherCheckLootCondition.create().raining(true).or(WeatherCheckLootCondition.create().thundering(true));
    public static final LootCondition.Builder NEEDS_THUNDER = WeatherCheckLootCondition.create().thundering(true);

    //LOCATION CONDITIONS
    public static final LootCondition.Builder NEEDS_SKY = LocationCheckLootCondition.builder(LocationPredicate.Builder.create().canSeeSky(true));
    public static final LootCondition.Builder ABOVE_DEEPSLATE = LocationCheckLootCondition.builder(LocationPredicate.Builder.create().y(NumberRange.DoubleRange.atLeast(0)));
    public static final LootCondition.Builder AT_DEEPSLATE = LocationCheckLootCondition.builder(LocationPredicate.Builder.create().y(NumberRange.DoubleRange.atMost(0)));

//    public static void replaceLoot() {
//        LootTableEvents.REPLACE.register((key, builder, source, manager) -> {
//            RegistryWrapper.Impl<Biome> impl = manager.getWrapperOrThrow(RegistryKeys.BIOME);
//            if (FISH.equals(key.getValue())) {
//
//                LootPool.Builder poolBuilder = LootPool.builder()
//                        .conditionally(RandomChanceLootCondition.builder(UNCOMMON))
//                        .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create()
//                                .biome(RegistryEntryList.of(impl.getOrThrow(BiomeKeys.FOREST)))))
//                        .with(ItemEntry.builder(FFItems.MACKEREL).quality(DECENT_QUALITY)
//                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1, 1))).build());
//
//                builder.pool(poolBuilder.build());
//            }
//        });
//    }
}
