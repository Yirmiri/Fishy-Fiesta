package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.core.particles.SimpleParticleType;
import net.yirmiri.fishy_fiesta.FishyFiesta;

import java.util.function.Supplier;

public class FFParticles {
    public static final Supplier<SimpleParticleType> NOVA_FLAME = register("nova_flame");

    private static Supplier<SimpleParticleType> register(String id) {
        return RLServices.REGISTRY.registerParticle(FishyFiesta.MOD_ID, id);
    }

    public static void load() {
    }
}