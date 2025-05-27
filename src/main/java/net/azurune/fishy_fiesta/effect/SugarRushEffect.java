package net.azurune.fishy_fiesta.effect;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.registry.FFEffects;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.util.Identifier;

public class SugarRushEffect extends StatusEffect {
    public SugarRushEffect(StatusEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyUpdateEffect(LivingEntity living, int amplifier) {
//        if (living.hasStatusEffect(FFEffects.SUGAR_CRASH)) {
//            living.removeStatusEffect(FFEffects.SUGAR_CRASH);
//        }

        float speedModifier = 1.0F - living.getHealth() / living.getMaxHealth();

        if (living.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED) == null) return false;
        var originalModifier = living.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED)
                .getModifier(Identifier.of(FishyFiesta.MOD_ID, "effect.sugar_rush"));

        if (originalModifier == null) {
            return false;
        }

        var newAttributeModifier = new EntityAttributeModifier(originalModifier.id(), speedModifier * (amplifier + 1.0F), originalModifier.operation());

        living.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED).removeModifier(originalModifier.id());
        living.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED).addTemporaryModifier(newAttributeModifier);
        return true;
    }

    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        return true;
    }
}
