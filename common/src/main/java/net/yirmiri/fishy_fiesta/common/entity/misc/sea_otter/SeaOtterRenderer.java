package net.yirmiri.fishy_fiesta.common.entity.misc.sea_otter;

import com.mojang.blaze3d.vertex.PoseStack;
import net.azurune.runiclib.RunicLib;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.core.init.FFModelLayers;

public class SeaOtterRenderer extends MobRenderer<SeaOtterEntity, SeaOtterModel<SeaOtterEntity>> {
    public SeaOtterRenderer(EntityRendererProvider.Context context) {
        super(context, new SeaOtterModel<>(context.bakeLayer(FFModelLayers.SEA_OTTER)), 0.6F);
    }

    @Override
    public ResourceLocation getTextureLocation(SeaOtterEntity entity) {
        return RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/sea_otter.png");
    }

    protected void setupRotations(SeaOtterEntity entity, PoseStack poseStack, float ageInTicks, float rotationYaw, float partialTicks, float scale) {
        super.setupRotations(entity, poseStack, ageInTicks, rotationYaw, partialTicks, scale);
    }
}