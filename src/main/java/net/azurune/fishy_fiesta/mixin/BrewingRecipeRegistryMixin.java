package net.azurune.fishy_fiesta.mixin;

import net.azurune.fishy_fiesta.registry.FFItems;
import net.azurune.fishy_fiesta.registry.FFPotions;
import net.minecraft.potion.Potions;
import net.minecraft.recipe.BrewingRecipeRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BrewingRecipeRegistry.class)
public abstract class BrewingRecipeRegistryMixin {
    @Inject(method = "registerDefaults", at = @At("TAIL"))
    private static void fishyFiesta_registerDefaults(BrewingRecipeRegistry.Builder builder, CallbackInfo ci) {
        builder.registerPotionRecipe(Potions.AWKWARD, FFItems.NOVAJELLY, FFPotions.SHOCKING);
    }
}
