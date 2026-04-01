package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.loot_condition.HookMaterialLootCondition;
import net.yirmiri.fishy_fiesta.common.loot_condition.IsAprilFoolsLootCondition;
import net.yirmiri.fishy_fiesta.common.loot_condition.IsNightLootCondition;

import java.util.function.Supplier;

public class FFLootConditions {
    public static final Supplier<LootItemConditionType> HOOK_MATERIAL = register("hook_material", () -> new LootItemConditionType(HookMaterialLootCondition.CODEC));
    public static final Supplier<LootItemConditionType> IS_NIGHT = register("is_night", () -> new LootItemConditionType(IsNightLootCondition.CODEC));
    public static final Supplier<LootItemConditionType> IS_APRIL_FOOLS = register("is_april_fools", () -> new LootItemConditionType(IsAprilFoolsLootCondition.CODEC));

    public static Supplier<LootItemConditionType> register(String id, Supplier<LootItemConditionType> supplier) {
        return RLServices.REGISTRY.register(BuiltInRegistries.LOOT_CONDITION_TYPE, FishyFiesta.MOD_ID, id, supplier);
    }

    public static void load() {
    }
}
