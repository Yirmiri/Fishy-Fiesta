package net.yirmiri.fishy_fiesta.core.mixin.client;

import net.azurune.runiclib.RunicLib;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.entity.fish.sacabambaspis.SacabambaspisEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Shadow private void loadEffect(ResourceLocation resourceLocation) {}
    @Shadow PostChain postEffect;

    @Inject(method = "checkEntityPostEffect", at = @At("TAIL"))
    private void fishyFiesta$checkEntityPostEffect(Entity entity, CallbackInfo ci) {
        if (this.postEffect == null) {
            if (entity instanceof SacabambaspisEntity) {
                loadEffect(RunicLib.customid("minecraft", "shaders/post/blur.json"));
            }
        }
    }
}