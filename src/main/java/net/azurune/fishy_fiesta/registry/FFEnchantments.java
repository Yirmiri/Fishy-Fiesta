package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class FFEnchantments {
    public static final RegistryKey<Enchantment> CRATE_CATCHER = of("crate_catcher");

    private static RegistryKey<Enchantment> of(String id) {
        return RegistryKey.of(RegistryKeys.ENCHANTMENT, Identifier.of(FishyFiesta.MOD_ID, id));
    }
}
