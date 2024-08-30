package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

public class FFDamageTypes {
    public static final RegistryKey<DamageType> BOTTLE = RegistryKey.of(RegistryKeys.DAMAGE_TYPE, Identifier.of(FishyFiesta.MOD_ID, "bottle"));
    public static final RegistryKey<DamageType> SWORDFISH = RegistryKey.of(RegistryKeys.DAMAGE_TYPE, Identifier.of(FishyFiesta.MOD_ID, "swordfish"));
    public static final RegistryKey<DamageType> SHOCK = RegistryKey.of(RegistryKeys.DAMAGE_TYPE, Identifier.of(FishyFiesta.MOD_ID, "shock"));

    public static DamageSource of(World world, RegistryKey<DamageType> key) {
        return new DamageSource(world.getRegistryManager().get(RegistryKeys.DAMAGE_TYPE).entryOf(key));
    }
}
