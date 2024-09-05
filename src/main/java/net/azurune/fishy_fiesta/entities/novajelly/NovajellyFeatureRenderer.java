package net.azurune.fishy_fiesta.entities.novajelly;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;

import java.util.List;

@Environment(EnvType.CLIENT)
public class NovajellyFeatureRenderer<T extends NovajellyEntity, M extends NovajellyEntityModel<T>> extends FeatureRenderer<T, M> {
    private final Identifier texture;
    private final NovajellyFeatureRenderer.AnimationAngleAdjuster<T> animationAngleAdjuster;
    private final NovajellyFeatureRenderer.ModelPartVisibility<T, M> modelPartVisibility;

    public NovajellyFeatureRenderer(FeatureRendererContext<T, M> context, Identifier texture, NovajellyFeatureRenderer.AnimationAngleAdjuster<T> animationAngleAdjuster, NovajellyFeatureRenderer.ModelPartVisibility<T, M> modelPartVisibility) {
        super(context);
        this.texture = texture;
        this.animationAngleAdjuster = animationAngleAdjuster;
        this.modelPartVisibility = modelPartVisibility;
    }

    public void render(MatrixStack matrixStack, VertexConsumerProvider vertexConsumerProvider, int i, T novajellyEntity, float f, float g, float h, float j, float k, float l) {
        if (!novajellyEntity.isInvisible()) {
            this.updateModelPartVisibility();
            VertexConsumer vertexConsumer = vertexConsumerProvider.getBuffer(RenderLayer.getBeaconBeam(this.texture, true));
            float m = this.animationAngleAdjuster.apply(novajellyEntity, h, j);
            if (novajellyEntity.getDarkTicksRemaining() == 0) {
                int n = ColorHelper.Argb.getArgb(MathHelper.floor(m * 255.0F), 255, 255, 255);
                (this.getContextModel()).render(matrixStack, vertexConsumer, i, LivingEntityRenderer.getOverlay(novajellyEntity, 0.0F), n);
            }
            this.unhideAllModelParts();
        }
    }

    private void updateModelPartVisibility() {
        List<ModelPart> list = this.modelPartVisibility.getPartsToDraw(this.getContextModel());
        (this.getContextModel()).getPart().traverse().forEach((part) -> {
            part.hidden = true;
        });
        list.forEach((part) -> {
            part.hidden = false;
        });
    }

    private void unhideAllModelParts() {
        (this.getContextModel()).getPart().traverse().forEach((part) -> {
            part.hidden = false;
        });
    }

    @Environment(EnvType.CLIENT)
    public interface AnimationAngleAdjuster<T extends NovajellyEntity> {
        float apply(T warden, float tickDelta, float animationProgress);
    }

    @Environment(EnvType.CLIENT)
    public interface ModelPartVisibility<T extends NovajellyEntity, M extends EntityModel<T>> {
        List<ModelPart> getPartsToDraw(M model);
    }
}