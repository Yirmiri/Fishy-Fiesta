package net.yirmiri.fishy_fiesta.core.mixin.client;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.azurune.runiclib.RunicLib;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.core.registry.FFEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class GuiMixin {
    private static final ResourceLocation ALLUREMENT_LOCATION = RunicLib.customid(FishyFiesta.MOD_ID, "textures/misc/allurement.png");

    @Inject(method = "renderCameraOverlays", at = @At("HEAD"))
    private void fishyFiesta$renderCameraOverlays(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        Entity cameraEntity = Minecraft.getInstance().getCameraEntity();

        if (cameraEntity instanceof Player player && player.hasEffect(FFEffects.ALLUREMENT)) {
            float time = (Minecraft.getInstance().level.getGameTime() % 200) / 200.0F;
            float t = (Mth.sin(time * Mth.TWO_PI) + 1.0F) / 2.0F;
            float r = Mth.lerp(t, 0.0F, 1.0F);
            float g = 1.0F;
            float b = 0.0F;

            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.enableBlend();
            RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.ZERO, GlStateManager.DestFactor.ONE_MINUS_SRC_COLOR, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            guiGraphics.setColor(r, g, b, 1.0F);
            guiGraphics.blit(ALLUREMENT_LOCATION, 0, 0, -90, 0.0F, 0.0F, guiGraphics.guiWidth(), guiGraphics.guiHeight(), guiGraphics.guiWidth(), guiGraphics.guiHeight());
            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
            guiGraphics.setColor(r, g, b, 1.0F);
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableBlend();
        }
    }
}
