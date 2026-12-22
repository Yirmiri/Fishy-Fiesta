package net.yirmiri.fishy_fiesta.common.entity.fish.mackerel;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.azurune.runiclib.RunicLib;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.FishyFiestaClient;
import net.yirmiri.fishy_fiesta.common.util.FFSeasonalEvents;
import net.yirmiri.fishy_fiesta.core.init.FFModelLayers;

public class MackerelRenderer extends MobRenderer<MackerelEntity, MackerelModel<MackerelEntity>> {
    public MackerelRenderer(EntityRendererProvider.Context context) {
        super(context, new MackerelModel<>(context.bakeLayer(FFModelLayers.MACKEREL)), 0.3F);
    }

    @Override
    public ResourceLocation getTextureLocation(MackerelEntity entity) {
        if (FFSeasonalEvents.isAprilFools()) {
            return RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/mackerel_april_fools.png");
        }
        return RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/mackerel.png");
    }

    @Override
    protected void setupRotations(MackerelEntity entity, PoseStack poseStack, float ageInTicks, float rotationYaw, float partialTicks, float scale) {
        super.setupRotations(entity, poseStack, ageInTicks, rotationYaw, partialTicks, scale);

        float angle = 4.3F * Mth.sin(0.6F * ageInTicks);
        poseStack.mulPose(Axis.YP.rotationDegrees(angle));

        //float pitch = entity.getPitch(partialTicks);
        //poseStack.mulPose(Axis.XP.rotationDegrees(pitch));

        if (!entity.isInWater()) {
            poseStack.translate(0.1F, 0.1F, -0.1F);
            poseStack.mulPose(Axis.ZP.rotationDegrees(90.0F));
        } else {
            float pitch = Mth.lerp(partialTicks, entity.xRotO, entity.getXRot());
            poseStack.mulPose(Axis.XP.rotationDegrees(-pitch));
        }
    }
}
