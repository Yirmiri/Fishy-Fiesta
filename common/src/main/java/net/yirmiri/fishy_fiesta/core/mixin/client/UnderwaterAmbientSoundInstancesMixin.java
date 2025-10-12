package net.yirmiri.fishy_fiesta.core.mixin.client;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.UnderwaterAmbientSoundInstances;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.yirmiri.fishy_fiesta.core.registry.FFBiomes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(UnderwaterAmbientSoundInstances.UnderwaterAmbientSoundInstance.class)
public abstract class UnderwaterAmbientSoundInstancesMixin extends AbstractTickableSoundInstance {
    @Shadow @Final private LocalPlayer player;

    @Shadow private int fade;

    protected UnderwaterAmbientSoundInstancesMixin(SoundEvent event, SoundSource source, RandomSource randomSource) {
        super(event, source, randomSource);
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void fishyFiesta$tick(CallbackInfo ci) {
        if (!this.player.isRemoved() && this.fade >= 0) {
            if (player.level().getBiome(player.blockPosition()).is(FFBiomes.DUNES)) {
                this.fade -= 2;
            } else if (player.isUnderWater()) {
                ++this.fade;
            }
            this.fade = Math.min(this.fade, 40);
            this.volume = Math.max(0.0F, Math.min((float) this.fade / 40.0F, 1.0F));
        }
    }
}
