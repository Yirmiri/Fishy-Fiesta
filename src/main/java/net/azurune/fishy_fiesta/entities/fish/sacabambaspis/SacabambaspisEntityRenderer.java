package net.azurune.fishy_fiesta.entities.fish.sacabambaspis;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.FishyFiestaClient;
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
public class SacabambaspisEntityRenderer extends MobEntityRenderer<SacabambaspisEntity, SacabambaspisEntityModel<SacabambaspisEntity>> {
    private static final Identifier TEXTURE = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/fish/sacabambaspis.png");
    private static final Identifier EVIL_TEXTURE = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/fish/sacabambaspis_layer0.png");
    public SacabambaspisEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new SacabambaspisEntityModel<>(context.getPart(FFModelLayers.SACABAMBASPIS)), 0.3F);
    }

    @Override
    public Identifier getTexture(SacabambaspisEntity entity) {
        if (FishyFiestaClient.EVILbool) {
            return EVIL_TEXTURE;
        }
        
        return TEXTURE;
    }
    protected void setupTransforms(SacabambaspisEntity entity, MatrixStack matrixStack, float f, float g, float h, float i) {
        super.setupTransforms(entity, matrixStack, f, g, h, i);
        float j = 4.3F * MathHelper.sin(0.4F * f);
        matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(j));
        if (!entity.isTouchingWater()) {
            matrixStack.translate(0.1F, 0.1F, -0.1F);
            matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(90.0F));
        }
    }
}