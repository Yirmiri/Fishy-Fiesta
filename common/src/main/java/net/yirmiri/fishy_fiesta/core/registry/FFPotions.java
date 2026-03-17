package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.RLServices;
import net.azurune.runiclib.core.register.RLMobEffects;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.yirmiri.fishy_fiesta.FishyFiesta;

public class FFPotions {
    public static final Holder<Potion> BRIMSTONE_VISION = RLServices.REGISTRY.registerForHolder(BuiltInRegistries.POTION, FishyFiesta.MOD_ID,
            "fishy_fiesta.brimstone_vision", new Potion(new MobEffectInstance(RLMobEffects.BRIMSTONE_VISION, 6000, 0)));

    public static final Holder<Potion> LONG_BRIMSTONE_VISION = RLServices.REGISTRY.registerForHolder(BuiltInRegistries.POTION, FishyFiesta.MOD_ID,
            "fishy_fiesta.long_brimstone_vision", new Potion(new MobEffectInstance(RLMobEffects.BRIMSTONE_VISION, 3000, 0)));

    public static void load() {
    }
}
