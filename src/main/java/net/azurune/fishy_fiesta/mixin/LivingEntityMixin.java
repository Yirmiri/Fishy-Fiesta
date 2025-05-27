package net.azurune.fishy_fiesta.mixin;

import net.azurune.fishy_fiesta.registry.FFDamageTypes;
import net.azurune.fishy_fiesta.registry.FFEffects;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.azurune.fishy_fiesta.util.FFTags;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Unique @Final LivingEntity living = (LivingEntity) (Object) this;

    @Inject(at = @At("HEAD"), method = "damage", cancellable = true)
    public void fishyFiesta$damage(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (living.getType().isIn(FFTags.EntityT.SHOCKING_IMMUNE) && source.isOf(FFDamageTypes.SHOCK)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(at = @At("TAIL"), method = "dropEquipment")
    private void fishyFiesta$dropEquipment(ServerWorld world, DamageSource source, boolean causedByPlayer, CallbackInfo ci) {
        if (living.isPlayer()) {
            if (causedByPlayer && living.getUuidAsString().equals("1cedf927-5c8f-4650-95e9-808fc8f94d00")) {
                living.dropItem(FFItems.CROWN);
            }
        }
    }

    @Inject(at = @At("HEAD"), method = "onStatusEffectRemoved")
    public void fishyFiesta$onStatusEffectRemoved(StatusEffectInstance effect, CallbackInfo ci) {
//        if (effect.equals(FFEffects.SUGAR_RUSH)) {
//            living.addStatusEffect(new StatusEffectInstance(FFEffects.SUGAR_CRASH, 1200, 0));
//        }
    }
}
