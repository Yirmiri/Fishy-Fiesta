package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.effect.ImmunityEffect;
import net.azurune.fishy_fiesta.effect.ShockingEffect;
import net.azurune.fishy_fiesta.effect.SugarCrashEffect;
import net.azurune.fishy_fiesta.effect.SugarRushEffect;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class FFEffects {
    //BENEFICIAL
    public static final RegistryEntry<StatusEffect> SHOCKING = register("shocking", new ShockingEffect(StatusEffectCategory.BENEFICIAL, 0x29d2b0));

    private static RegistryEntry<StatusEffect> register(String id, StatusEffect effect) {
        return Registry.registerReference(Registries.STATUS_EFFECT, Identifier.of(FishyFiesta.MOD_ID, id), effect);
    }

    public static void loadEffects() {
    }
}
