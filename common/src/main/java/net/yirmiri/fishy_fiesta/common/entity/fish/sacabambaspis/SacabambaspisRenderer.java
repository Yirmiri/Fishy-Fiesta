package net.yirmiri.fishy_fiesta.common.entity.fish.sacabambaspis;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.azurune.runiclib.RunicLib;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.FishyFiestaClient;
import net.yirmiri.fishy_fiesta.core.init.FFModelLayers;

public class SacabambaspisRenderer extends MobRenderer<SacabambaspisEntity, SacabambaspisModel<SacabambaspisEntity>> {
    public SacabambaspisRenderer(EntityRendererProvider.Context context) {
        super(context, new SacabambaspisModel<>(context.bakeLayer(FFModelLayers.SACABAMBASPIS)), 0.3F);
    }

    @Override
    public ResourceLocation getTextureLocation(SacabambaspisEntity entity) {
        String evilString = "textures/entity/fish/sacabambaspis" + ((FishyFiestaClient.EVILbool) ? "_layer0.png" : ".png");
        return RunicLib.customid(FishyFiesta.MOD_ID, evilString);
    }

    @Override
    protected void setupRotations(SacabambaspisEntity entity, PoseStack poseStack, float ageInTicks, float rotationYaw, float partialTicks, float scale) {
        super.setupRotations(entity, poseStack, ageInTicks, rotationYaw, partialTicks, scale);
        float j = 4.3F * Mth.sin(0.4F * ageInTicks);

        poseStack.mulPose(Axis.YP.rotationDegrees(j));
        if (!entity.isInWater()) {
            poseStack.translate(0.1F, 0.1F, -0.1F);
            poseStack.mulPose(Axis.ZP.rotationDegrees(90.0F));
        }

        float angle = 4.3F * Mth.sin(0.6F * ageInTicks);
        poseStack.mulPose(Axis.YP.rotationDegrees(angle));

        //float pitch = entity.getPitch(partialTicks);
        //poseStack.mulPose(Axis.XP.rotationDegrees(pitch));

        float pitch = Mth.lerp(partialTicks, entity.xRotO, entity.getXRot());
        poseStack.mulPose(Axis.XP.rotationDegrees(-pitch));

        if (!entity.isInWater()) {
            poseStack.translate(0.1F, 0.1F, -0.1F);
            poseStack.mulPose(Axis.ZP.rotationDegrees(90.0F));
        }
    }
}