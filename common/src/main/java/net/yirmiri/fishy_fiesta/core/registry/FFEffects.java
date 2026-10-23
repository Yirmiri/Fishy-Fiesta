package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.RunicLib;
import net.azurune.runiclib.common.publicized.PublicMobEffect;
import net.azurune.runiclib.core.platform.RLServices;
import net.azurune.runiclib.core.register.RLAttributes;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.effect.ShudderingEffect;
import net.yirmiri.fishy_fiesta.common.effect.WardingEffect;

public class FFEffects {
    //BENEFICIAL
    public static final Holder<MobEffect> WARDING = register("warding", new WardingEffect(MobEffectCategory.BENEFICIAL, 0x3ac6c8));
    public static final Holder<MobEffect> IRON_LUNG = register("iron_lung", new PublicMobEffect(MobEffectCategory.BENEFICIAL, 0x9aa0cf)
            .addAttributeModifier(Attributes.OXYGEN_BONUS, RunicLib.modid("iron_lung.oxygen_bonus"), 1.0, AttributeModifier.Operation.ADD_VALUE)
            .addAttributeModifier(Attributes.SUBMERGED_MINING_SPEED, RunicLib.modid("iron_lung.submerged_mining_speed"), 0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
            .addAttributeModifier(RLAttributes.SWIMMING_SPEED, RunicLib.modid("iron_lung.swimming_speed"), 0.02, AttributeModifier.Operation.ADD_VALUE)
    );
    public static final Holder<MobEffect> CATCH_BOOST = register("catch_boost", new PublicMobEffect(MobEffectCategory.BENEFICIAL, 0x1bd2a0));

    //NEGATIVE
//    public static final Holder<MobEffect> SHUDDERING = register("shuddering", new ShudderingEffect(MobEffectCategory.HARMFUL, 0x8ddba5)
//            .addAttributeModifier(Attributes.MOVEMENT_SPEED, RunicLib.modid("shuddering.movement_speed"), -1.0, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
//            .addAttributeModifier(Attributes.JUMP_STRENGTH, RunicLib.modid("shuddering.jump_strength"), -1.0, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
//            .addAttributeModifier(Attributes.GRAVITY, RunicLib.modid("shuddering.gravity"), 0.08, AttributeModifier.Operation.ADD_VALUE)
//            .addAttributeModifier(Attributes.WATER_MOVEMENT_EFFICIENCY, RunicLib.modid("shuddering.water_movement_efficiency"), -1.0, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
//    );

    private static Holder<MobEffect> register(String id, MobEffect effect) {
        return RLServices.REGISTRY.registerForHolder(BuiltInRegistries.MOB_EFFECT, FishyFiesta.MOD_ID, id, effect);
    }

    public static void load() {
    }
}
