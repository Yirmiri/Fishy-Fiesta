package net.yirmiri.fishy_fiesta.core.mixin.entity;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.yirmiri.fishy_fiesta.core.registry.FFEffects;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends EntityMixin {
    @Shadow
    public abstract ItemStack getItemInHand(InteractionHand hand);

    @Shadow
    public abstract ItemStack getMainHandItem();

    @Shadow
    public abstract LivingEntity getLastAttacker();

    @Final LivingEntity living = (LivingEntity) (Object) this;

    @Inject(at = @At("TAIL"), method = "hurt")
    private void fishyFiesta$hurt(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (source.getEntity() instanceof Player attackingPlayer) {
            if (attackingPlayer.getMainHandItem().is(FFItems.ILMENITE_SWORD.get())) {
                living.invulnerableTime /= 2;
            }
        }
    }

    @Inject(at = @At("TAIL"), method = "dropFromLootTable")
    private void fishyFiesta$dropFromLootTable(DamageSource damageSource, boolean hitByPlayer, CallbackInfo ci) {
        if (living instanceof Player player) {
            if (hitByPlayer && player.getStringUUID().equals("1cedf927-5c8f-4650-95e9-808fc8f94d00")) {
                living.spawnAtLocation(FFItems.CROWN.get());
            }
        }
    }

    @ModifyArg(method = "travel", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;moveRelative(FLnet/minecraft/world/phys/Vec3;)V", ordinal = 0))
    private float fishyFiesta$travel(float speed) {
        if (living.getItemBySlot(EquipmentSlot.FEET).is(FFItems.ILMENITE_BOOTS.get())) {
            speed += 0.03F;
        }
        if (living.hasEffect(FFEffects.IRON_LUNG)) {
            speed += 0.02F;
        }
        return speed;
    }

    @ModifyArg(method = "travel", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;moveRelative(FLnet/minecraft/world/phys/Vec3;)V", ordinal = 1))
    private float fishyFiesta$travelLava(float speed) {
        if (living.isInLava() && living.getItemBySlot(EquipmentSlot.FEET).is(FFItems.ILMENITE_BOOTS.get())) {
            speed *= 4.0F;
        }
        return speed;
    }
}
