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
    public void onEntityDamage(LivingEntity user, int amplifier, DamageSource damageSource, float amount) {
        Entity attacker = damageSource.getAttacker();
        DamageSource damageTypeShock = FFDamageTypes.of(user.getWorld(), FFDamageTypes.SHOCK);
        double luck = user.getAttributeValue(EntityAttributes.GENERIC_LUCK);

        if (amount > 3) { //Checks if the entity has taken at least 3 damage from the attacker
            if (attacker != null && Math.random() < FFConfig.SHOCKING_ACTIVATE_CHANCE.get() + luck / 10) {
                int SHOCK_DAMAGE = attacker.isTouchingWaterOrRain() ? FFConfig.SHOCKING_DIRECT_DAMAGE.get() * 2 : FFConfig.SHOCKING_DIRECT_DAMAGE.get();
                int SHOCK_AOE_DAMAGE = attacker.isTouchingWaterOrRain() ? FFConfig.SHOCKING_AOE_DAMAGE.get() * 2 : FFConfig.SHOCKING_AOE_DAMAGE.get();

                attacker.damage(damageTypeShock, SHOCK_DAMAGE);
                attacker.playSound(SoundEvents.BLOCK_FIRE_EXTINGUISH, 1.0F, 1.0F);

                for (LivingEntity shockVictim : user.getWorld().getNonSpectatingEntities(LivingEntity.class, user.getBoundingBox().expand(waterMultiplier(4.0, damageSource) + amplifier, waterMultiplier(2.0, damageSource) + amplifier, waterMultiplier(4.0, damageSource) + amplifier))) {
                    if (shockVictim != user && shockVictim != attacker && user.squaredDistanceTo(shockVictim) < waterMultiplier(9.0, damageSource) + amplifier) {
                        shockVictim.damage(damageTypeShock, SHOCK_AOE_DAMAGE);
                        shockVictim.playSound(SoundEvents.BLOCK_FIRE_EXTINGUISH, 1.0F, 1.0F);
                    }
                }
            }
            super.onEntityDamage(user, amplifier, damageSource, amount);
        }
    }

    private double waterMultiplier(double i, DamageSource source) {
        Entity attacker = source.getAttacker();
        if (attacker != null && attacker.isTouchingWaterOrRain()) {
            return i * 2;
        }
        return i;
    }
}
