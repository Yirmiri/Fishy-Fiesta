package net.yirmiri.fishy_fiesta.core.mixin.client;

import com.mojang.math.Axis;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.yirmiri.fishy_fiesta.common.util.FFUtil;
import net.yirmiri.fishy_fiesta.common.util.FFSeasonalEvents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class GuiMixin {
    @Unique private static long fishyFiesta$startTime = -1L;
    @Unique private static float fishyFiesta$rotation = 0F;

    @Inject(method = "render", at = @At("TAIL"))
    private void fishyFiesta$render(GuiGraphics graphics, DeltaTracker delta, CallbackInfo ci) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!FFSeasonalEvents.isAprilFools() && minecraft.level == null) return;

        long now = System.currentTimeMillis();

        if (now > FFUtil.time || FFUtil.stack.isEmpty()) {
            fishyFiesta$startTime = -1L;
            return;
        }

        if (fishyFiesta$startTime == -1L) {
            fishyFiesta$startTime = now;
        }

        int width = minecraft.getWindow().getGuiScaledWidth() / 2;
        int height = minecraft.getWindow().getGuiScaledHeight() / 2;

        float animDuration = 200F;

        float life = (FFUtil.time - now);
        float existed = (float) (now - fishyFiesta$startTime);
        float scaleAnim;

        if (life < animDuration) {
            scaleAnim = life / animDuration;
        } else {
            scaleAnim = Math.min(1F, existed / animDuration);
        }

        scaleAnim = (float) Math.sin(scaleAnim * Math.PI * 0.5);

        fishyFiesta$rotation += 0.5F;

        graphics.pose().pushPose();
        graphics.pose().translate(width, height, 300);
        graphics.pose().mulPose(Axis.YP.rotationDegrees(fishyFiesta$rotation));

        float scale = 120.0F * scaleAnim;
        graphics.pose().scale(scale, -scale, scale);

        minecraft.getItemRenderer().renderStatic(FFUtil.stack, ItemDisplayContext.GUI, 15728880,
                OverlayTexture.NO_OVERLAY, graphics.pose(), graphics.bufferSource(), minecraft.level, 0);

        graphics.flush();
        graphics.pose().popPose();
    }
}