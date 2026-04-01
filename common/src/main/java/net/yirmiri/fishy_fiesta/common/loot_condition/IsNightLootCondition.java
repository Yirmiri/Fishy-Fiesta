package net.yirmiri.fishy_fiesta.common.loot_condition;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.yirmiri.fishy_fiesta.core.registry.FFLootConditions;

public record IsNightLootCondition(boolean isNight) implements LootItemCondition {
    public static final MapCodec<IsNightLootCondition> CODEC =
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    Codec.BOOL.fieldOf("isAprilFools")
                            .forGetter(condition -> condition.isNight)
            ).apply(instance, IsNightLootCondition::new));

    @Override
    public LootItemConditionType getType() {
        return FFLootConditions.IS_NIGHT.get();
    }

    @Override
    public boolean test(LootContext context) {
        return context.getLevel().isNight();
    }

    public static Builder isNight(boolean isNight) {
        return () -> new IsNightLootCondition(isNight);
    }
}
