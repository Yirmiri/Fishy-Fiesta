package net.azurune.fishy_fiesta.effect;

import net.azurune.fishy_fiesta.util.FFTags;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;

public class ImmunityEffect extends StatusEffect {
    public ImmunityEffect(StatusEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyUpdateEffect(LivingEntity living, int amplifier) {
        for (StatusEffectInstance statusEffect : living.getActiveStatusEffects().values()) {
            if (statusEffect.getEffectType().isIn(FFTags.EffectT.IMMUNITY_REMOVES) && statusEffect instanceof StatusEffectInstance effect) {
                living.removeStatusEffect(effect.getEffectType());
            }
        }
        return true;
    }

    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        return true;
    }
}
