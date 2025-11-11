package net.yirmiri.fishy_fiesta.core.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.dimension.DimensionType;
import net.yirmiri.fishy_fiesta.core.registry.FFBiomes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LightTexture.class)
public abstract class LightTextureMixin {
    private static int lastX = Integer.MIN_VALUE;
    private static int lastZ = Integer.MIN_VALUE;
    private static float cachedBrightnessMultiplier = 1.0F;
    private static int ticksSinceUpdate = 0;
    private static final int UPDATE_INTERVAL = 10;

    @Inject(method = "getBrightness(Lnet/minecraft/world/level/dimension/DimensionType;I)F", cancellable = true, at = @At(value = "TAIL"))
    private static void fishyFiesta$getBrightnessKelpForest(DimensionType dimensionType, int lightLevel, CallbackInfoReturnable<Float> cir) {
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel clientlevel = minecraft.level;
        Player player = minecraft.player;

        if (clientlevel != null && player != null && player.isUnderWater()) {
            int x = player.blockPosition().getX();
            int z = player.blockPosition().getZ();

            ticksSinceUpdate++;
            if (ticksSinceUpdate > UPDATE_INTERVAL || x != lastX || z != lastZ) {
                lastX = x;
                lastZ = z;
                ticksSinceUpdate = 0;

                int radius = 8;
                int dunesCount = 0;
                int total = 0;

                for (int dx = -radius; dx <= radius; dx++) {
                    for (int dz = -radius; dz <= radius; dz++) {
                        ResourceKey<Biome> biomeKey = minecraft.level.getBiome(player.blockPosition().offset(dx, 0, dz)).unwrapKey().orElse(null);
                        if (biomeKey == FFBiomes.SCARLET_SHALLOWS) {
                            dunesCount++;
                        }
                        total++;
                    }
                }
                cachedBrightnessMultiplier = Mth.lerp((float) dunesCount / (float) total, 1.0F, 2.0F);
            }

            float f = (float) lightLevel / 15.0F;
            float f1 = f / (4.0F - 3.0F * f);
            float ambientLight = dimensionType.ambientLight();
            float baseBrightness = Mth.lerp(ambientLight, f1, 1.0F);

            cir.setReturnValue(baseBrightness * cachedBrightnessMultiplier);
        }
    }

    @Inject(method = "getBrightness(Lnet/minecraft/world/level/dimension/DimensionType;I)F", cancellable = true, at = @At(value = "TAIL"))
    private static void fishyFiesta$getBrightnessDunes(DimensionType dimensionType, int lightLevel, CallbackInfoReturnable<Float> cir) {
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel clientlevel = minecraft.level;
        Player player = minecraft.player;

        if (clientlevel != null && player != null && player.isUnderWater()) {
            int x = player.blockPosition().getX();
            int z = player.blockPosition().getZ();

            ticksSinceUpdate++;
            if (ticksSinceUpdate > UPDATE_INTERVAL || x != lastX || z != lastZ) {
                lastX = x;
                lastZ = z;
                ticksSinceUpdate = 0;

                int radius = 8;
                int dunesCount = 0;
                int total = 0;

                for (int dx = -radius; dx <= radius; dx++) {
                    for (int dz = -radius; dz <= radius; dz++) {
                        ResourceKey<Biome> biomeKey = minecraft.level.getBiome(player.blockPosition().offset(dx, 0, dz)).unwrapKey().orElse(null);
                        if (biomeKey == FFBiomes.DUNES) {
                            dunesCount++;
                        }
                        total++;
                    }
                }
                cachedBrightnessMultiplier = Mth.lerp((float) dunesCount / (float) total, 1.0F, 0.4F);
            }

            float f = (float) lightLevel / 15.0F;
            float f1 = f / (4.0F - 3.0F * f);
            float ambientLight = dimensionType.ambientLight();
            float baseBrightness = Mth.lerp(ambientLight, f1, 1.0F);

            cir.setReturnValue(baseBrightness * cachedBrightnessMultiplier);
        }
    }
}
