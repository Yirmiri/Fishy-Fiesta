package net.yirmiri.fishy_fiesta.core.mixin;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.yirmiri.fishy_fiesta.core.registry.FFEffects;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Final LivingEntity living = (LivingEntity) (Object) this;

    @Inject(at = @At("TAIL"), method = "dropFromLootTable")
    private void fishyFiesta$dropFromLootTable(DamageSource damageSource, boolean hitByPlayer, CallbackInfo ci) {
        if (living instanceof Player player) {
            if (hitByPlayer && player.getStringUUID().equals("1cedf927-5c8f-4650-95e9-808fc8f94d00")) {
                living.spawnAtLocation(FFItems.CROWN.get());
            }
        }
    }

    @ModifyArg(method = "travel", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;moveRelative(FLnet/minecraft/world/phys/Vec3;)V", ordinal = 0))
    private float fishyFiesta$travel(float v) {
        if (!living.hasEffect(FFEffects.IRON_LUNG)) {
            return v;
        } else return v + ((float) living.getEffect(FFEffects.IRON_LUNG).getAmplifier() / 10) + 0.05F;
    }
}
