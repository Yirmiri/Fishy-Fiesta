package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FFConfig;
import net.azurune.fishy_fiesta.FishyFiesta;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.potion.Potion;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class FFPotions {
    public static int JELLYPUNCH_AMPLIFIER = FFConfig.JELLYPUNCH_LEVEL.get() - 1;

    public static final RegistryEntry<Potion> SHOCKING = Registry.registerReference(Registries.POTION, Identifier.of(FishyFiesta.MOD_ID, "shocking_potion"),
            new Potion(new StatusEffectInstance(FFEffects.SHOCKING, FFConfig.JELLYPUNCH_DURATION.get(), JELLYPUNCH_AMPLIFIER)));

    public static void loadPotions() {
    }
}
