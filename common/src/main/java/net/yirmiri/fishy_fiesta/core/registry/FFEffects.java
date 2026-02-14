package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.effect.WardingEffect;

public class FFEffects {
    public static final Holder<MobEffect> WARDING = register("warding", new WardingEffect(MobEffectCategory.BENEFICIAL, 0x3ac6c8));

    private static Holder<MobEffect> register(String id, MobEffect effect) {
        return RLServices.REGISTRY.registerForHolder(BuiltInRegistries.MOB_EFFECT, FishyFiesta.MOD_ID, id, effect);
    }

    public static void load() {
    }
}
