package net.azurune.fishy_fiesta.effect;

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
        if (attacker != null && Math.random() < 0.5 + (user.getAttributeValue(EntityAttributes.GENERIC_LUCK) / 100)) {
            if (attacker.isTouchingWaterOrRain()) {
                attacker.damage(shockDamage, 6);
            } else {
                attacker.damage(shockDamage, 4);
            }
            attacker.playSound(SoundEvents.BLOCK_FIRE_EXTINGUISH, 1.0F, 1.0F);

            if (attacker.isTouchingWaterOrRain()) {
                for (LivingEntity shockVictim : user.getWorld().getNonSpectatingEntities(LivingEntity.class, attacker.getBoundingBox().expand(8.0 + amplifier, 4.0 + amplifier, 8.0 + amplifier))) {
                    if (shockVictim != user && shockVictim != attacker && user.squaredDistanceTo(shockVictim) < 18.0 + amplifier) {
                        shockVictim.damage(shockDamage, 4);
                        shockVictim.playSound(SoundEvents.BLOCK_FIRE_EXTINGUISH, 1.0F, 1.0F);
                    }
                }
            } else {
                for (LivingEntity shockVictim : user.getWorld().getNonSpectatingEntities(LivingEntity.class, attacker.getBoundingBox().expand(4.0 + amplifier, 2.0 + amplifier, 4.0 + amplifier))) {
                    if (shockVictim != user && shockVictim != attacker && user.squaredDistanceTo(shockVictim) < 9.0 + amplifier) {
                        shockVictim.damage(shockDamage, 2);
                        shockVictim.playSound(SoundEvents.BLOCK_FIRE_EXTINGUISH, 1.0F, 1.0F);
                    }
                }
            }
        }
        super.onEntityDamage(user, amplifier, damageSource, f);
    }
}
