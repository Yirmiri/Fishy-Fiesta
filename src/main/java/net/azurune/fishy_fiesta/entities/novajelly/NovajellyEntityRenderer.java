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
    private static final Identifier TEXTURE = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/fish/goldfish.png");

    public NovajellyEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new NovajellyEntityModel<>(context.getPart(FFModelLayers.NOVAJELLY)), 0.5F);
    }

    @Override
    public Identifier getTexture(NovajellyEntity entity) {
        return TEXTURE;
    }
    protected void setupTransforms(NovajellyEntity entity, MatrixStack matrixStack, float f, float g, float h, float i) {
        super.setupTransforms(entity, matrixStack, f, g, h, i);
        float j = 4.3F * MathHelper.sin(0.4F * f);
        matrixStack.translate(0, 0.38f, 0);
        if (!entity.isTouchingWater()) {
            matrixStack.translate(0.1F, -0.1f, -0.1F);
            matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(90.0F));
        } else {
            matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(j));
        }
    }
}
