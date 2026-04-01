package net.yirmiri.fishy_fiesta.common.loot_condition;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.yirmiri.fishy_fiesta.common.util.FFSeasonalEvents;
import net.yirmiri.fishy_fiesta.core.registry.FFLootConditions;

public record IsAprilFoolsLootCondition(boolean isAprilFools) implements LootItemCondition {
    public static final MapCodec<IsAprilFoolsLootCondition> CODEC =
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    Codec.BOOL.fieldOf("isAprilFools")
                            .forGetter(condition -> condition.isAprilFools)
            ).apply(instance, IsAprilFoolsLootCondition::new));

    @Override
    public LootItemConditionType getType() {
        return FFLootConditions.IS_APRIL_FOOLS.get();
    }

    @Override
    public boolean test(LootContext context) {
        return FFSeasonalEvents.isAprilFools();
    }

    public static LootItemCondition.Builder isAprilFools(boolean isAprilFools) {
        return () -> new IsAprilFoolsLootCondition(isAprilFools);
    }
}

