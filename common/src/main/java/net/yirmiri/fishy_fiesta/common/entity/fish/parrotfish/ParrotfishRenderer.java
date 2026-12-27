package net.yirmiri.fishy_fiesta.common.entity.fish.parrotfish;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.azurune.runiclib.RunicLib;
import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.core.init.FFModelLayers;

import java.util.Locale;

public class ParrotfishRenderer extends MobRenderer<ParrotfishEntity, ParrotfishModel<ParrotfishEntity>> {
    public ParrotfishRenderer(EntityRendererProvider.Context context) {
        super(context, new ParrotfishModel<>(context.bakeLayer(FFModelLayers.PARROTFISH)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(ParrotfishEntity entity) {
        if (ParrotfishEntity.isAParrot(ChatFormatting.stripFormatting(entity.getName().getString()).toLowerCase(Locale.ROOT))) {
            return RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/parrot_fish.png");
        }
        return RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/parrotfish.png");
    }

    protected void setupRotations(ParrotfishEntity entity, PoseStack poseStack, float ageInTicks, float rotationYaw, float partialTicks, float scale) {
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
            poseStack.mulPose(Axis.YP.rotationDegrees(j));
            poseStack.mulPose(Axis.XP.rotationDegrees(-pitch));
        }
    }
}