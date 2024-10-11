package net.azurune.fishy_fiesta.mixin;

import net.azurune.fishy_fiesta.registry.FFDamageTypes;
import net.azurune.fishy_fiesta.registry.FFEffects;
import net.azurune.fishy_fiesta.util.FFTags;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Unique @Final LivingEntity living = (LivingEntity) (Object) this;

    @Inject(at = @At("HEAD"), method = "damage", cancellable = true)
    public void fishyFiesta_damage(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (living.getType().isIn(FFTags.EntityT.SHOCKING_IMMUNE) || living.hasStatusEffect(FFEffects.SHOCKING) && source.isOf(FFDamageTypes.SHOCK)) {
            cir.setReturnValue(false);
        }
    }
}
