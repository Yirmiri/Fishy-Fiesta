package net.yirmiri.fishy_fiesta.common.entity.misc.sea_urchin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.azurune.runiclib.RunicLib;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.core.init.FFModelLayers;

public class SeaUrchinRenderer extends MobRenderer<SeaUrchinEntity, SeaUrchinModel<SeaUrchinEntity>> {
    public SeaUrchinRenderer(EntityRendererProvider.Context context) {
        super(context, new SeaUrchinModel<>(context.bakeLayer(FFModelLayers.SEA_URCHIN)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(SeaUrchinEntity entity) {
        return RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/sea_urchin.png");
    }

    protected void setupRotations(SeaUrchinEntity entity, PoseStack poseStack, float ageInTicks, float rotationYaw, float partialTicks, float scale) {
        super.setupRotations(entity, poseStack, ageInTicks, rotationYaw, partialTicks, scale);
    }
}