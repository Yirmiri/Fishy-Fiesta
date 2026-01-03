package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.common.publicized.PublicMobEffect;
import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.yirmiri.fishy_fiesta.FishyFiesta;

public class FFEffects {
    //HARMFUL
    public static final Holder<MobEffect> ALLUREMENT = register("allurement", new PublicMobEffect(MobEffectCategory.HARMFUL, 0xd691f2));

    public static Holder<MobEffect> register(String id, MobEffect holder) {
        return RLServices.REGISTRY.registerEffect(FishyFiesta.MOD_ID, id, holder);
    }

    public static void loadEffects() {
    }
}
