package net.yirmiri.fishy_fiesta.core.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.azurune.runiclib.RunicLib;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemModelShaper;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.component.MoldTypeComponent;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFComponents;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemRenderer.class)
public class ItemRendererMixin {

    @Shadow
    @Final
    private ItemModelShaper itemModelShaper;

    @ModifyVariable(method = "render", at = @At(value = "HEAD"), argsOnly = true)
    public BakedModel fishyFiesta$render(BakedModel value, ItemStack stack, ItemDisplayContext renderMode, boolean leftHanded, PoseStack matrices, MultiBufferSource vertexConsumers, int light, int overlay) {
        if (stack.is(FFItems.CROWN.get()) && renderMode == ItemDisplayContext.HEAD) {
            return itemModelShaper.getModelManager().getModel(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "crown_head")));
        }

        MoldTypeComponent moldTypeComponent = stack.get(FFComponents.MOLD_TYPE.get());

        if (moldTypeComponent != null && stack.is(FFTags.ItemT.MOLDABLE)) {
            Player player = Minecraft.getInstance().player;

            boolean isCasting = false;

            if (player != null) {
                isCasting = player.fishing != null && (player.getMainHandItem() == stack || player.getOffhandItem() == stack);
            }

            if (isCasting) {
                return itemModelShaper.getModelManager().getModel(ModelResourceLocation.inventory(
                        RunicLib.customid(FishyFiesta.MOD_ID, "fishing_rod_cast_molded_" + moldTypeComponent.getMaterial().getTooltip())));
            }

            if (stack.getItem() instanceof BowItem && player != null) {
                if (player.isUsingItem() && player.getUseItem() == stack) {
                    int useTime = stack.getUseDuration(player) - player.getUseItemRemainingTicks();
                    float pull = (float) useTime / 20.0F;

                    String suffix;
                    if (pull >= 1.0F) {
                        suffix = "_pulling_2";
                    } else if (pull > 0.65F) {
                        suffix = "_pulling_1";
                    } else if (pull > 0.1F) {
                        suffix = "_pulling_0";
                    } else {
                        suffix = "";
                    }

                    return itemModelShaper.getModelManager().getModel(ModelResourceLocation.inventory(
                            RunicLib.customid(FishyFiesta.MOD_ID, "bow" + suffix + "_molded_" + moldTypeComponent.getMaterial().getTooltip())));
                }
            }

            if (stack.getItem() instanceof BowItem) {
                return itemModelShaper.getModelManager().getModel(ModelResourceLocation.inventory(
                        RunicLib.customid(FishyFiesta.MOD_ID, "bow_molded_" + moldTypeComponent.getMaterial().getTooltip())));
            }

            return itemModelShaper.getModelManager().getModel(ModelResourceLocation.inventory(
                    RunicLib.customid(FishyFiesta.MOD_ID, "fishing_rod_molded_" + moldTypeComponent.getMaterial().getTooltip())));
        }
        return value;
    }
}
