package net.yirmiri.fishy_fiesta.common.entity.fish.fur_bearing_trout;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.azurune.runiclib.RunicLib;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.core.init.FFModelLayers;

public class FurBearingTroutRenderer extends MobRenderer<FurBearingTroutEntity, FurBearingTroutModel<FurBearingTroutEntity>> {
    public FurBearingTroutRenderer(EntityRendererProvider.Context context) {
        super(context, new FurBearingTroutModel<>(context.bakeLayer(FFModelLayers.FUR_BEARING_TROUT)), 0.4F);
    }

    @Override
    public ResourceLocation getTextureLocation(FurBearingTroutEntity entity) {
        return RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/fur_bearing_trout.png");
    }

    @Override
    protected void setupRotations(FurBearingTroutEntity entity, PoseStack poseStack, float ageInTicks, float rotationYaw, float partialTicks, float scale) {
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
