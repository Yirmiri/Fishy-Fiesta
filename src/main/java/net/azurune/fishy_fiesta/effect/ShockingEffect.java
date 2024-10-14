package net.azurune.fishy_fiesta.effect;

import net.azurune.fishy_fiesta.FFConfig;
import net.azurune.fishy_fiesta.registry.FFDamageTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.sound.SoundEvents;

public class ShockingEffect extends StatusEffect {
    public ShockingEffect(StatusEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public void onEntityDamage(LivingEntity user, int amplifier, DamageSource damageSource, float f) {
        Entity attacker = damageSource.getAttacker();
        DamageSource shockDamage = FFDamageTypes.of(user.getWorld(), FFDamageTypes.SHOCK);
        double luck = user.getAttributeValue(EntityAttributes.GENERIC_LUCK);
        if (attacker != null && Math.random() < FFConfig.SHOCKING_ACTIVATE_CHANCE.get() + luck / 10) {
            int SHOCK_DAMAGE = attacker.isTouchingWaterOrRain() ? FFConfig.SHOCKING_MAIN_DAMAGE.get() * 2 : FFConfig.SHOCKING_MAIN_DAMAGE.get();
            int SHOCK_AOE_DAMAGE = attacker.isTouchingWaterOrRain() ? FFConfig.SHOCKING_AOE_DAMAGE.get() * 2 : FFConfig.SHOCKING_AOE_DAMAGE.get();
            attacker.damage(shockDamage, SHOCK_DAMAGE);
            attacker.playSound(SoundEvents.BLOCK_FIRE_EXTINGUISH, 1.0F, 1.0F);
            if (attacker.isTouchingWaterOrRain()) {
                for (LivingEntity shockVictim : user.getWorld().getNonSpectatingEntities(LivingEntity.class, user.getBoundingBox().expand(8.0 + amplifier, 4.0 + amplifier, 8.0 + amplifier))) {
                    if (shockVictim != user && shockVictim != attacker && user.squaredDistanceTo(shockVictim) < 18.0 + amplifier) {
                        shockVictim.damage(shockDamage, SHOCK_AOE_DAMAGE);
                        shockVictim.playSound(SoundEvents.BLOCK_FIRE_EXTINGUISH, 1.0F, 1.0F);
                    }
                }
            } else
                for (LivingEntity shockVictim : user.getWorld().getNonSpectatingEntities(LivingEntity.class, user.getBoundingBox().expand(4.0 + amplifier, 2.0 + amplifier, 4.0 + amplifier))) {
                    if (shockVictim != user && shockVictim != attacker && user.squaredDistanceTo(shockVictim) < 9.0 + amplifier) {
                        shockVictim.damage(shockDamage, SHOCK_AOE_DAMAGE);
                        shockVictim.playSound(SoundEvents.BLOCK_FIRE_EXTINGUISH, 1.0F, 1.0F);
                    }
                }
        }

        super.onEntityDamage(user, amplifier, damageSource, f);
    }
}
