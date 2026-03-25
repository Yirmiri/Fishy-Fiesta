package net.yirmiri.fishy_fiesta.core.mixin.client.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.entity.CodRenderer;
import net.minecraft.world.entity.animal.Cod;
import net.yirmiri.fishy_fiesta.core.mixin_impl.SchoolBecomeCool;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CodRenderer.class)
public abstract class CodRendererMixin {
    @Inject(
            method = "setupRotations(Lnet/minecraft/world/entity/animal/Cod;Lcom/mojang/blaze3d/vertex/PoseStack;FFFF)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/entity/MobRenderer;setupRotations(Lnet/minecraft/world/entity/LivingEntity;Lcom/mojang/blaze3d/vertex/PoseStack;FFFF)V",
                    shift = At.Shift.AFTER
            )
    )
    private void fishyfest$mojangCouldNever(Cod entity, PoseStack poseStack, float bob, float yBodyRot, float partialTick, float scale, CallbackInfo ci) {
        float pitch = ((SchoolBecomeCool)entity).fishyfiesta$getPitch(partialTick);
        poseStack.mulPose(Axis.XP.rotationDegrees(pitch));
    }
}
