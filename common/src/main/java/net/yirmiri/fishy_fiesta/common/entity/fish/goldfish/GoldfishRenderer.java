package net.yirmiri.fishy_fiesta.common.entity.fish.goldfish;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.azurune.runiclib.RunicLib;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.core.init.FFModelLayers;

public class GoldfishRenderer extends MobRenderer<GoldfishEntity, GoldfishModel<GoldfishEntity>> {
    public GoldfishRenderer(EntityRendererProvider.Context context) {
        super(context, new GoldfishModel<>(context.bakeLayer(FFModelLayers.GOLDFISH)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(GoldfishEntity entity) {
        return RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/goldfish.png");
    }

    protected void setupRotations(GoldfishEntity entity, PoseStack poseStack, float ageInTicks, float rotationYaw, float partialTicks, float scale) {
        super.setupRotations(entity, poseStack, ageInTicks, rotationYaw, partialTicks, scale);
        float j = 4.3F * Mth.sin(0.4F * ageInTicks);
        poseStack.translate(0, 0.38f, 0);

        if (entity.isInWater() || !entity.onGround()) {
            float pitch = entity.getPitch(partialTicks);
            poseStack.mulPose(Axis.XP.rotationDegrees(pitch));
        }

        if (!entity.isInWater()) {
            poseStack.translate(0.1F, -0.1f, -0.1F);
            poseStack.mulPose(Axis.ZP.rotationDegrees(90.0F));
        } else {
            poseStack.mulPose(Axis.YP.rotationDegrees(j));
        }
    }
}