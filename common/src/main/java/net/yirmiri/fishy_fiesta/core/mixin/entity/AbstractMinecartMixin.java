package net.yirmiri.fishy_fiesta.core.mixin.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.yirmiri.fishy_fiesta.common.advancement.DisturbanceRailAdvancement;
import net.yirmiri.fishy_fiesta.common.block.DisturbanceRailBlock;
import net.yirmiri.fishy_fiesta.core.registry.FFAdvancements;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractMinecart.class)
public abstract class AbstractMinecartMixin {
    AbstractMinecart minecart = (AbstractMinecart) (Object) this;

    private Vec3 fishyFiesta$storedVelocity = Vec3.ZERO;
    private boolean fishyFiesta$frozen = false;

    @Inject(method = "moveAlongTrack", at = @At("HEAD"), cancellable = true)
    private void disturbanceRail(BlockPos pos, BlockState state, CallbackInfo ci) {
        if (state.is(FFBlocks.DISTURBANCE_RAIL.get())) {
            if (state.getValue(DisturbanceRailBlock.POWERED)) {
                if (!fishyFiesta$frozen) {
                    fishyFiesta$storedVelocity = minecart.getDeltaMovement();
                    fishyFiesta$frozen = true;

                    if (minecart.getFirstPassenger() instanceof ServerPlayer serverPlayer) {
                        ((DisturbanceRailAdvancement) FFAdvancements.DISTURBANCE_RAIL.get()).trigger(serverPlayer);
                    }
                }
                minecart.setDeltaMovement(Vec3.ZERO);
                ci.cancel();
            } else {
                if (fishyFiesta$frozen) {
                    minecart.setDeltaMovement(fishyFiesta$storedVelocity);
                    fishyFiesta$storedVelocity = Vec3.ZERO;
                    fishyFiesta$frozen = false;
                }
            }
        }
    }
}