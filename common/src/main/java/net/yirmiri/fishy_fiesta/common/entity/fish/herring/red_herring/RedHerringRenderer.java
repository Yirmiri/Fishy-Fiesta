package net.yirmiri.fishy_fiesta.common.entity.fish.herring.red_herring;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.azurune.runiclib.RunicLib;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.core.init.FFModelLayers;

public class RedHerringRenderer extends MobRenderer<RedHerringEntity, RedHerringModel<RedHerringEntity>> {
    public RedHerringRenderer(EntityRendererProvider.Context context) {
        super(context, new RedHerringModel<>(context.bakeLayer(FFModelLayers.RED_HERRING)), 0.4F);
    }

    @Override
    public ResourceLocation getTextureLocation(RedHerringEntity entity) {
        return RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/red_herring.png");
    }

    protected void setupRotations(RedHerringEntity entity, PoseStack poseStack, float ageInTicks, float rotationYaw, float partialTicks, float scale) {
        super.setupRotations(entity, poseStack, ageInTicks, rotationYaw, partialTicks, scale);
        float j = 4.3F * Mth.sin(0.4F * ageInTicks);
        poseStack.translate(0, 0.38f, 0);

        //float pitch = entity.getPitch(partialTicks);
        //poseStack.mulPose(Axis.XP.rotationDegrees(pitch));

        if (!entity.isInWater()) {
            poseStack.translate(0.1F, -0.1f, -0.1F);
            poseStack.mulPose(Axis.ZP.rotationDegrees(90.0F));
        } else {
            float pitch = Mth.lerp(partialTicks, entity.xRotO, entity.getXRot());
            poseStack.mulPose(Axis.XP.rotationDegrees(-pitch));
            poseStack.mulPose(Axis.YP.rotationDegrees(j));
        }
    }
}