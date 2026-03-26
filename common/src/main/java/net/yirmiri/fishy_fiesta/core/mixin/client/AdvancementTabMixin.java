package net.yirmiri.fishy_fiesta.core.mixin.client;

import net.azurune.runiclib.RunicLib;
import net.minecraft.advancements.DisplayInfo;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.advancements.AdvancementTab;
import net.minecraft.client.gui.screens.advancements.AdvancementWidget;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AdvancementTab.class) //todo configurable
public abstract class AdvancementTabMixin {
    @Shadow private double scrollX;
    @Shadow private double scrollY;
    @Shadow private boolean centered;
    @Shadow private int minX;
    @Shadow private int minY;
    @Shadow private int maxX;
    @Shadow private int maxY;
    @Shadow @Final private DisplayInfo display;
    @Shadow @Final private AdvancementWidget root;

    private static final ResourceLocation BACKGROUND = RunicLib.customid(FishyFiesta.MOD_ID, "textures/gui/advancements/parallax_background.png");
    private static final ResourceLocation FAR = RunicLib.customid(FishyFiesta.MOD_ID, "textures/gui/advancements/parallax_far.png");
    private static final ResourceLocation CLOSE = RunicLib.customid(FishyFiesta.MOD_ID, "textures/gui/advancements/parallax_close.png");

    int textureSize = 128;

    @Inject(method = "drawContents", at = @At("HEAD"), cancellable = true)
    private void fishyfiesta$drawContents(GuiGraphics guiGraphics, int x, int y, CallbackInfo ci) {
        if (!display.getBackground().isPresent() || !display.getBackground().get().getNamespace().equals(FishyFiesta.MOD_ID)) return;
        ci.cancel();

        if (!this.centered) {
            this.scrollX = 117 - (double)(this.maxX + this.minX) / 2;
            this.scrollY = 56 - (double)(this.maxY + this.minY) / 2;
            this.centered = true;
        }

        int baseX = Mth.floor(this.scrollX);
        int baseY = Mth.floor(this.scrollY);

        guiGraphics.enableScissor(x, y, x + 234, y + 113);

        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate((float)x, (float)y, 0.0F);

        guiGraphics.blit(BACKGROUND, 0, 0, 0, 0, 234, 113, 234, 113);

        drawLayer(guiGraphics, FAR, baseX, baseY, 0.5F);
        drawLayer(guiGraphics, CLOSE, baseX, baseY, 1.0F);

        this.root.drawConnectivity(guiGraphics, baseX, baseY, true);
        this.root.drawConnectivity(guiGraphics, baseX, baseY, false);
        this.root.draw(guiGraphics, baseX, baseY);

        guiGraphics.pose().popPose();
        guiGraphics.disableScissor();
    }

    private void drawLayer(GuiGraphics guiGraphics, ResourceLocation texture, int scrollX, int scrollY, float speed) {
        int size = textureSize;

        int offsetX = Mth.floor(scrollX * speed);
        int offsetY = Mth.floor(scrollY * speed);

        int startX = Math.floorMod(offsetX, size) - size;
        int startY = Math.floorMod(offsetY, size) - size;

        for (int x = startX; x < 234 + size; x += size) {
            for (int y = startY; y < 113 + size; y += size) {
                guiGraphics.blit(texture, x, y, 0, 0, size, size, size, size);
            }
        }
    }
}