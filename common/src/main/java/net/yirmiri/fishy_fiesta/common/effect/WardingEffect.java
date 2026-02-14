package net.yirmiri.fishy_fiesta.common.effect;

import net.azurune.runiclib.common.publicized.PublicMobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.yirmiri.fishy_fiesta.core.registry.FFEffects;

public class WardingEffect extends PublicMobEffect {
    private static final double BASE_RADIUS = 64.0; //move to config?

    public WardingEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    public static boolean preventMobSpawn(LivingEntity living) {
        if (!(living instanceof Enemy)) return false;

        final double x = living.getX();
        final double y = living.getY();
        final double z = living.getZ();

        AABB radius = new AABB(
                x - BASE_RADIUS, y - BASE_RADIUS, z - BASE_RADIUS,
                x + BASE_RADIUS, y + BASE_RADIUS, z + BASE_RADIUS);

        for (Player player : living.level().players()) {
            if (!player.hasEffect(FFEffects.WARDING)) continue;

            if (player.getBoundingBox().intersects(radius)) {
                return true;
            }
        }
        return false;
    }
}
