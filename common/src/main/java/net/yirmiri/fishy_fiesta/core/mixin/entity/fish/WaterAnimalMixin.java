package net.yirmiri.fishy_fiesta.core.mixin.entity.fish;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.yirmiri.fishy_fiesta.core.mixin.entity.LivingEntityMixin;
import net.yirmiri.fishy_fiesta.core.mixin_impl.SchoolBecomeCool;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WaterAnimal.class)
public abstract class WaterAnimalMixin extends LivingEntityMixin implements SchoolBecomeCool {
    @Unique private float fishyfiesta$previousPitch;
    @Unique private float fishyfiesta$currentPitch;

    @Inject(method = "baseTick", at = @At("TAIL"))
    private void fishfest$makeCool(CallbackInfo ci) {
        int tilt = this.fishyfiesta$getTilt();
        this.fishyfiesta$previousPitch = this.fishyfiesta$currentPitch;
        this.fishyfiesta$currentPitch = Mth.lerp(
                0.2F, this.fishyfiesta$currentPitch, (float) Mth.clamp(this.getDeltaMovement().y * 100, -tilt, tilt));
    }

    @Override public float fishyfiesta$getPitch(float partialTicks) { return Mth.lerp(partialTicks, this.fishyfiesta$previousPitch, this.fishyfiesta$currentPitch); }
}
