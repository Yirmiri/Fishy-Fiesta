package net.yirmiri.fishy_fiesta.core.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.NaturalSpawner;
import net.yirmiri.fishy_fiesta.common.effect.WardingEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(NaturalSpawner.class)
public class NaturalSpawnerMixin {

    @Inject(at = @At("HEAD"), method = "isValidPositionForMob", cancellable = true)
    private static void fishyFiesta$isValidPositionForMob(ServerLevel level, Mob mob, double v, CallbackInfoReturnable<Boolean> cir) {
        if (WardingEffect.preventMobSpawn(mob)) {
            cir.setReturnValue(false);
        }
    }
}