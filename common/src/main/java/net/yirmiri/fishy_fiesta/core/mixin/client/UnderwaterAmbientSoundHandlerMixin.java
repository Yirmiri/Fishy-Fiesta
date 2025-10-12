package net.yirmiri.fishy_fiesta.core.mixin.client;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.UnderwaterAmbientSoundHandler;
import net.yirmiri.fishy_fiesta.core.registry.FFBiomes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(UnderwaterAmbientSoundHandler.class)
public class UnderwaterAmbientSoundHandlerMixin {
    @Shadow @Final private LocalPlayer player;

    @Inject(method = "tick", at = @At(value = "HEAD"), cancellable = true)
    private void fishyFiesta$tick(CallbackInfo ci) {
        if (player.level().getBiome(player.blockPosition()).is(FFBiomes.DUNES)) {
            ci.cancel();
        }
    }
}
