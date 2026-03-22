package net.yirmiri.fishy_fiesta.common.entity.misc.novajelly;

import net.azurune.runiclib.RunicLib;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.core.init.FFModelLayers;

public class NovajellyRenderer extends MobRenderer<NovajellyEntity, NovajellyModel<NovajellyEntity>> {
    private static final ResourceLocation TEXTURE = RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/novajelly_fused.png"); //todo make have layer
    private static final ResourceLocation BIOLUMINESCENT_TEXTURE = RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/novajelly_glow.png");

    public NovajellyRenderer(EntityRendererProvider.Context context) {
        super(context, new NovajellyModel<>(context.bakeLayer(FFModelLayers.NOVAJELLY)), 0.7F);
        this.addLayer(new NovajellyFeatureRenderer<>(this, BIOLUMINESCENT_TEXTURE,
                (entity, tickDelta, animationProgress) -> 1.0F, NovajellyModel::getModel));
    }

    @Override
    public ResourceLocation getTextureLocation(NovajellyEntity entity) {
        return TEXTURE;
    }

    protected void setupRotations(NovajellyEntity entity, PoseStack matrixStack, float f, float g, float h, float i) {
        float j = Mth.lerp(h, entity.prevTiltAngle, entity.tiltAngle);
        float k = Mth.lerp(h, entity.prevRollAngle, entity.rollAngle);
        matrixStack.translate(0.0F, 0.5F, 0.0F);
        matrixStack.mulPose(Axis.YP.rotationDegrees(180.0F - g));
        matrixStack.mulPose(Axis.XP.rotationDegrees(j));
        matrixStack.mulPose(Axis.YP.rotationDegrees(k));
        matrixStack.translate(0.0F, -1.2F, 0.0F);
    }

    @Override
    public void render(NovajellyEntity entity, float f, float g, PoseStack matrixStack, MultiBufferSource buffer, int i) {
        super.render(entity, f, g, matrixStack, buffer, i);
    }

    @Override
    protected RenderType getRenderType(NovajellyEntity entity, boolean showBody, boolean translucent, boolean showOutline) {
        return RenderType.entityCutout(TEXTURE);
    }
}