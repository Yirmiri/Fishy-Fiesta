package net.yirmiri.fishy_fiesta.common.loot_condition;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.yirmiri.fishy_fiesta.common.component.HookTypeComponent;
import net.yirmiri.fishy_fiesta.core.registry.FFComponents;
import net.yirmiri.fishy_fiesta.core.registry.FFLootConditions;

public record HookMaterialLootCondition(HookTypeComponent.HookMaterial material) implements LootItemCondition {
    public static final MapCodec<HookMaterialLootCondition> CODEC =
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    HookTypeComponent.HookMaterial.CODEC.fieldOf("material")
                            .forGetter(condition -> condition.material)
            ).apply(instance, HookMaterialLootCondition::new));

    @Override
    public LootItemConditionType getType() {
        return FFLootConditions.HOOK_MATERIAL.get();
    }

    @Override
    public boolean test(LootContext context) {
        ItemStack stack = context.getParamOrNull(LootContextParams.TOOL);
        if (stack == null) return false;

        HookTypeComponent component = stack.get(FFComponents.HOOK_TYPE.get());
        return component != null && component.material() == this.material;
    }

    public static Builder hasMaterial(HookTypeComponent.HookMaterial material) {
        return () -> new HookMaterialLootCondition(material);
    }
}