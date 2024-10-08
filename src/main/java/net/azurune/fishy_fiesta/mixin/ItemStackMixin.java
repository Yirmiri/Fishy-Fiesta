package net.azurune.fishy_fiesta.mixin;

import net.azurune.fishy_fiesta.FFConfig;
import net.azurune.fishy_fiesta.util.FFTags;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Environment(EnvType.CLIENT)
@Mixin(Item.class)
public abstract class ItemStackMixin {
    @Shadow
    public abstract String getTranslationKey();

    @Inject(at = @At("HEAD"), method = "appendTooltip")
    private void fishyfiesta_appendTooltip(ItemStack stack, Item.TooltipContext ctx, List<Text> tooltip, TooltipType type, CallbackInfo ci) {
        if (stack.isIn(FFTags.ItemT.WEIGHTED_FISH) && FFConfig.ENABLE_WEIGHT_TOOLTIPS.get()) {
            tooltip.add(Text.translatable(this.getTranslationKey() + ".weight").formatted(Formatting.GRAY));
        }
    }
}
