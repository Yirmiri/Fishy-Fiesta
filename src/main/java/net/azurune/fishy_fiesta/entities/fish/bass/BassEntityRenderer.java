package net.azurune.fishy_fiesta.entities.fish.bass;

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
public class BassEntityRenderer extends MobEntityRenderer<BassEntity, BassEntityModel<BassEntity>> {
    private static final Identifier TEXTURE = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/fish/bass.png");

    public BassEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new BassEntityModel<>(context.getPart(FFModelLayers.BASS)), 0.3F);
    }

    @Override
    public Identifier getTexture(BassEntity entity) {
        return TEXTURE;
    }
    protected void setupTransforms(BassEntity entity, MatrixStack matrixStack, float f, float g, float h, float i) {
        super.setupTransforms(entity, matrixStack, f, g, h, i);
        float j = 4.3F * MathHelper.sin(0.4F * f);
        matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(j));
        if (!entity.isTouchingWater()) {
            matrixStack.translate(0.1F, 0.1F, -0.1F);
            matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(90.0F));
        }
    }
}