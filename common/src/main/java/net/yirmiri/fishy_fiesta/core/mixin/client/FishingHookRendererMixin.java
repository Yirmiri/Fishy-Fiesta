package net.yirmiri.fishy_fiesta.core.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.FishingHookRenderer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.yirmiri.fishy_fiesta.common.component.HookTypeComponent;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFComponents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(FishingHookRenderer.class)
public abstract class FishingHookRendererMixin { //todo consider dying instead of hard locked to hooks, if not move to component maybe

    @Shadow
    private static void stringVertex(float x, float y, float z, VertexConsumer consumer, PoseStack.Pose pose, float section, float nextSection) {
    }

    @Redirect(method = "render(Lnet/minecraft/world/entity/projectile/FishingHook;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/FishingHookRenderer;stringVertex(FFFLcom/mojang/blaze3d/vertex/VertexConsumer;Lcom/mojang/blaze3d/vertex/PoseStack$Pose;FF)V"))
    private void fishyFiesta$render(float x, float y, float z, VertexConsumer consumer, PoseStack.Pose pose, float section, float nextSection) {
        HookTypeComponent.HookMaterial material = getHookMaterial();
        if (material == null) {
            stringVertex(x, y, z, consumer, pose, section, nextSection);
            return;
        }

        float startX = x * section;
        float startY = y * (section * section + section) * 0.5F + 0.25F;
        float startZ = z * section;

        float dx = x * nextSection - startX;
        float dy = y * (nextSection * nextSection + nextSection) * 0.5F + 0.25F - startY;
        float dz = z * nextSection - startZ;

        float length = Mth.sqrt(dx * dx + dy * dy + dz * dz);
        if (length == 0.0F) {
            stringVertex(x, y, z, consumer, pose, section, nextSection);
            return;
        }

        dx /= length;
        dy /= length;
        dz /= length;

        int startColor = 0x000000;
        int endColor = 0x000000;

        switch (material) {
            case DEBUG -> {
                startColor = 0xE60054;
                endColor = 0x7232E1;
            }
            case IRON -> {
                startColor = 0xFFFFFF;
                endColor = 0xC2C8E9;
            }
            case COPPER -> {
                startColor = 0xE77C56;
                endColor = 0x5AAE8D;
            }
            case ILMENITE -> {
                startColor = 0x4D3F88;
                endColor = 0x342A62;
            }
            case GOLDEN -> {
                startColor = 0xFDF55F;
                endColor = 0xE29415;
            }
            case AMETHYST -> {
                startColor = 0xD7A6FC;
                endColor = 0x9972E2;
            }
            case STEELTIDE -> {
                startColor = 0x734fbe;
                endColor = 0x63e2d8;
            }
            case CORRODED -> {
                startColor = 0x62373B;
                endColor = 0x62373B;
            }
            case OBSIDIAN -> {
                startColor = 0x36258B;
                endColor = 0x6222A0;
            }
            case PEARL -> {
                startColor = 0xF76894;
                endColor = 0x293B7F;
            }
            case EMERALD -> {
                startColor = 0x00aa2c;
                endColor = 0xaffdcd;
            }
            case DIAMOND -> {
                startColor = 0x29ebdc;
                endColor = 0xc5fef2;
            }
        }

        int startRed = (startColor >> 16) & 255;
        int startGreen = (startColor >> 8) & 255;
        int startBlue = startColor & 255;

        int endRed = (endColor >> 16) & 255;
        int endGreen = (endColor >> 8) & 255;
        int endBlue = endColor & 255;

        int red = (int) (endRed + (startRed - endRed) * section);
        int green = (int) (endGreen + (startGreen - endGreen) * section);
        int blue = (int) (endBlue + (startBlue - endBlue) * section);

        consumer.addVertex(pose, startX, startY, startZ).setColor((255 << 24) | (red << 16) | (green << 8) | blue).setNormal(pose, dx, dy, dz);
    }

    private HookTypeComponent getHookComponent() {
        Player player = Minecraft.getInstance().player;
        if (player == null) return null;

        ItemStack main = player.getMainHandItem();
        if (main.is(FFTags.ItemT.HOOKABLE)) {
            return main.get(FFComponents.HOOK_TYPE.get());
        }

        ItemStack off = player.getOffhandItem();
        if (off.is(FFTags.ItemT.HOOKABLE)) {
            return off.get(FFComponents.HOOK_TYPE.get());
        }
        return null;
    }

    private HookTypeComponent.HookMaterial getHookMaterial() {
        return getHookComponent() != null ? getHookComponent().getMaterial() : null;
    }
}