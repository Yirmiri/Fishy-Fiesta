package net.azurune.fishy_fiesta.entities.novajelly;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.registry.FFModelLayers;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

@Environment(EnvType.CLIENT)
public class NovajellyEntityRenderer extends MobEntityRenderer<NovajellyEntity, NovajellyEntityModel<NovajellyEntity>> {
    private static final Identifier TEXTURE = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/novajelly.png");

    public NovajellyEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new NovajellyEntityModel<>(context.getPart(FFModelLayers.NOVAJELLY)), 0.7F);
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
}
