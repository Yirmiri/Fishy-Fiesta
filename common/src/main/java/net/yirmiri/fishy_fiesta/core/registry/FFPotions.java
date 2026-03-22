package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.RLServices;
import net.azurune.runiclib.core.register.RLMobEffects;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.yirmiri.fishy_fiesta.FishyFiesta;

import java.util.function.Supplier;

public class FFPotions {
    //BRIMSTONE VISION
    public static final Holder<Potion> BRIMSTONE_VISION = registerPotion("fishy_fiesta.brimstone_vision",
            () -> new Potion(new MobEffectInstance(RLMobEffects.BRIMSTONE_VISION, 3000, 0)));

    public static final Holder<Potion> LONG_BRIMSTONE_VISION = registerPotion("fishy_fiesta.long_brimstone_vision",
            () -> new Potion(new MobEffectInstance(RLMobEffects.BRIMSTONE_VISION, 6000, 0)));

    //WARDING
    public static final Holder<Potion> WARDING = registerPotion("fishy_fiesta.warding",
            () -> new Potion(new MobEffectInstance(FFEffects.WARDING, 2400, 0)));

    private static Holder<Potion> registerPotion(String id, Supplier<Potion> type) {
        return RLServices.REGISTRY.registerForHolder(BuiltInRegistries.POTION, FishyFiesta.MOD_ID, id, type);
    }

    public static void load() {
    }
}
