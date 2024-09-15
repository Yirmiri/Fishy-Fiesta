package net.azurune.fishy_fiesta.entities.novajelly;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.registry.FFModelLayers;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.feature.WardenFeatureRenderer;
import net.minecraft.client.render.entity.model.WardenEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.jetbrains.annotations.Nullable;

@Environment(EnvType.CLIENT)
public class NovajellyEntityRenderer extends MobEntityRenderer<NovajellyEntity, NovajellyEntityModel<NovajellyEntity>> {
    private static final Identifier TEXTURE = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/novajelly.png");
    private static final Identifier BIOLUMINESCENT_TEXTURE = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/novajelly_glow.png");

    public NovajellyEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new NovajellyEntityModel<>(context.getPart(FFModelLayers.NOVAJELLY)), 0.7F);
//        TODO: Add a specific render layer for the inverted cube, so that shading doesnt turn off when emissives are off
        addFeature(new NovajellyFeatureRenderer<>(this, BIOLUMINESCENT_TEXTURE, (warden, tickDelta, animationProgress) -> 1.0F, NovajellyEntityModel::getModel));
    }

    @Override
    public Identifier getTexture(NovajellyEntity entity) {
        return TEXTURE;
    }

    protected void setupTransforms(NovajellyEntity entity, MatrixStack matrixStack, float f, float g, float h, float i) {
        float j = MathHelper.lerp(h, entity.prevTiltAngle, entity.tiltAngle);
        float k = MathHelper.lerp(h, entity.prevRollAngle, entity.rollAngle);
        matrixStack.translate(0.0F, 0.5F, 0.0F);
        matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F - g));
        matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(j));
        matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(k));
        matrixStack.translate(0.0F, -1.2F, 0.0F);
    }

    @Override
    public void render(NovajellyEntity livingEntity, float f, float g, MatrixStack matrixStack, VertexConsumerProvider vertexConsumerProvider, int i) {
        super.render(livingEntity, f, g, matrixStack, vertexConsumerProvider, i);
    }

    @Nullable
    @Override
    protected RenderLayer getRenderLayer(NovajellyEntity entity, boolean showBody, boolean translucent, boolean showOutline) {
        return RenderLayer.getEntityCutout(TEXTURE);
    }
}
