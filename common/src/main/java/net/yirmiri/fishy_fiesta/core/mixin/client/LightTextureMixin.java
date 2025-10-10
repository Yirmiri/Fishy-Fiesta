package net.yirmiri.fishy_fiesta.core.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.dimension.DimensionType;
import net.yirmiri.fishy_fiesta.core.registry.FFBiomes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LightTexture.class)
public abstract class LightTextureMixin {

    @Inject(method = "getBrightness", at = @At("HEAD"), cancellable = true)
    private static void fishyFiesta$getBrightness(DimensionType dimensionType, int lightLevel, CallbackInfoReturnable<Float> cir) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player != null && minecraft.level != null) {
            ResourceKey<Biome> currentBiomeKey = minecraft.level.getBiome(minecraft.player.blockPosition()).unwrapKey().orElse(null);
            if (currentBiomeKey != null && currentBiomeKey == FFBiomes.DUNES) {
                float f = (float) lightLevel / 15.0F;
                float f1 = f / (4.0F - 3.0F * f);
                float ambientLight = 0.0F;

                float brightness = Mth.lerp(ambientLight, f1, 1.0F);
                cir.setReturnValue(brightness / 3);
            }
        }
    }
}
