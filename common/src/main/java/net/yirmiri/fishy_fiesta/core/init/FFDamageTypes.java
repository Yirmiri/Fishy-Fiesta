package net.yirmiri.fishy_fiesta.core.init;

import net.azurune.runiclib.RunicLib;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.yirmiri.fishy_fiesta.FishyFiesta;

public class FFDamageTypes {
    public static final ResourceKey<DamageType> CLAM_BITE = register("clam_bite");
    public static final ResourceKey<DamageType> PINEAPPLE = register("pineapple");
    public static final ResourceKey<DamageType> SHOCK = register("shock");

    private static ResourceKey<DamageType> register(String id) {
        return ResourceKey.create(Registries.DAMAGE_TYPE, RunicLib.customid(FishyFiesta.MOD_ID, id));
    }

    public static DamageSource getDamageSource(Level level, ResourceKey<DamageType> type) {
        return new DamageSource(level.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(type));
    }

    public static DamageSource getDamageSource(Level world, ResourceKey<DamageType> key, Vec3 vec3) {
        return new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(key), vec3);
    }
}
