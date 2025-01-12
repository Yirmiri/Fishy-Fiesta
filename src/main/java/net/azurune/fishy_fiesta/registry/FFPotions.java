package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FFConfig;
import net.azurune.fishy_fiesta.FishyFiesta;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.potion.Potion;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class FFPotions {
    public static int JELLYPUNCH_AMPLIFIER = FFConfig.JELLYPUNCH_LEVEL.get() - 1;

    public static final RegistryEntry<Potion> SHOCKING = Registry.registerReference(Registries.POTION, Identifier.of(FishyFiesta.MOD_ID, "shocking_potion"),
            new Potion(new StatusEffectInstance(FFEffects.SHOCKING, FFConfig.JELLYPUNCH_DURATION.get() * 2, JELLYPUNCH_AMPLIFIER)));

    public static final RegistryEntry<Potion> ANTIDOTE = Registry.registerReference(Registries.POTION, Identifier.of(FishyFiesta.MOD_ID, "antidote_potion"),
            new Potion(new StatusEffectInstance(FFEffects.IMMUNITY, FFConfig.ANTIDOTE_POTION_DURATION.get(), 0)));

    public static final RegistryEntry<Potion> LUCK = Registry.registerReference(Registries.POTION, Identifier.of(FishyFiesta.MOD_ID, "luck_potion"),
            new Potion(new StatusEffectInstance(StatusEffects.LUCK, FFConfig.LUCK_I_POTION_DURATION.get(), 0)));

    public static final RegistryEntry<Potion> LONG_LUCK = Registry.registerReference(Registries.POTION, Identifier.of(FishyFiesta.MOD_ID, "long_luck_potion"),
            new Potion(new StatusEffectInstance(StatusEffects.LUCK, FFConfig.LUCK_II_POTION_DURATION.get(), 1)));

    public static final RegistryEntry<Potion> SUPER_LONG_LUCK = Registry.registerReference(Registries.POTION, Identifier.of(FishyFiesta.MOD_ID, "super_long_luck_potion"),
            new Potion(new StatusEffectInstance(StatusEffects.LUCK, FFConfig.LUCK_III_POTION_DURATION.get(), 2)));

    public static void loadPotions() {
    }
}
