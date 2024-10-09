package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class FFEnchantments {
    //public static final RegistryKey<Enchantment> PLUNDERING = of("plundering");
    public static final RegistryKey<Enchantment> MISFORTUNE_CURSE = of("misfortune_curse");

    private static RegistryKey<Enchantment> of(String id) {
        return RegistryKey.of(RegistryKeys.ENCHANTMENT, Identifier.of(FishyFiesta.MOD_ID, id));
    }
}
