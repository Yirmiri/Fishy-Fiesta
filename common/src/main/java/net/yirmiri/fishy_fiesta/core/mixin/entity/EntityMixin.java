package net.yirmiri.fishy_fiesta.core.mixin.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.yirmiri.fishy_fiesta.common.component.HookTypeComponent;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFComponents;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @Final Entity entity = (Entity)(Object)this;

    @Shadow public abstract Vec3 getDeltaMovement();
    @Shadow public abstract Level level();
    @Shadow public abstract BlockPos blockPosition();
    @Shadow public abstract boolean isUnderWater();
    @Shadow public abstract double getY();
    @Shadow public abstract double getX();
    @Shadow public abstract double getZ();
    @Shadow public abstract void discard();

    @Shadow
    public abstract Vec3 position();

    @Inject(method = "isOnFire", at = @At("HEAD"), cancellable = true)
    private void fishyFiesta$noFireWhileLavaFishing(CallbackInfoReturnable<Boolean> cir) {
        if (isLavaFishing()) {
            cir.setReturnValue(false);
        }
    }

    private boolean isLavaFishing() {
        if (entity instanceof FishingHook hook) {
            Player player = hook.getPlayerOwner();

            if (player == null) return false;

            ItemStack main = player.getMainHandItem();
            ItemStack off = player.getOffhandItem();

            ItemStack rod = ItemStack.EMPTY;

            if (main.is(FFTags.ItemT.HOOKABLE)) {
                rod = main;
            } else if (off.is(FFTags.ItemT.HOOKABLE)) {
                rod = off;
            }

            if (rod.isEmpty()) return false;

            HookTypeComponent material = rod.get(FFComponents.HOOK_TYPE.get());
            if (material == null) return false;

            return material.getMaterial().canLavaFish() || material.getMaterial() == HookTypeComponent.HookMaterial.DEBUG;
        }
        else return false;
    }
}
