package net.azurune.fishy_fiesta.mixin;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.ModelIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemRenderer.class)
public abstract class ItemRendererMixin {
    @ModifyVariable(method = "renderItem", at = @At(value = "HEAD"), argsOnly = true)
    public BakedModel fishyFiesta$renderItem(BakedModel value, ItemStack stack, ModelTransformationMode renderMode, boolean leftHanded, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) {
        if (stack.isOf(FFItems.FORGOTTEN_CROWN) && renderMode == ModelTransformationMode.HEAD) {
            return ((ItemRendererAccessorMixin) this).fishyFiesta$getModels().getModelManager().getModel(ModelIdentifier.ofInventoryVariant(Identifier.of(FishyFiesta.MOD_ID, "forgotten_crown_head")));
        }

        if (stack.isOf(FFItems.CROWN) && renderMode == ModelTransformationMode.HEAD) {
            return ((ItemRendererAccessorMixin) this).fishyFiesta$getModels().getModelManager().getModel(ModelIdentifier.ofInventoryVariant(Identifier.of(FishyFiesta.MOD_ID, "crown_head")));
        }
        return value;
    }
}
