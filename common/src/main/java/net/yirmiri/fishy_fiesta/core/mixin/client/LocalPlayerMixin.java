package net.yirmiri.fishy_fiesta.core.mixin.client;

import net.minecraft.client.player.LocalPlayer;
import net.yirmiri.fishy_fiesta.core.registry.FFBiomes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LocalPlayer.class)
public class LocalPlayerMixin {
    LocalPlayer localPlayer = (LocalPlayer) (Object) this;

    @Inject(method = "getWaterVision", at = @At(value = "HEAD"), cancellable = true)
    private void fishyFiesta$getWaterVision(CallbackInfoReturnable<Float> cir) {
        if (localPlayer.level().getBiome(localPlayer.blockPosition()).is(FFBiomes.DUNES) && !localPlayer.isSpectator()) {
            cir.setReturnValue(0.45F);
        }
//        if (localPlayer.level().getBiome(localPlayer.blockPosition()).is(FFBiomes.SCARLET_SHALLOWS) && !localPlayer.isSpectator()) {
//            cir.setReturnValue(1.0F);
//        }
    }
}
