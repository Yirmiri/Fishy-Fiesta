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
    private static void fishyFiesta$registerDefaults(BrewingRecipeRegistry.Builder builder, CallbackInfo ci) {
        //MUNDANE
        builder.registerPotionRecipe(Potions.WATER, FFItems.NOVAJELLY, Potions.MUNDANE);
        builder.registerPotionRecipe(Potions.WATER, FFItems.SILVER_PEARL, Potions.MUNDANE);
        builder.registerPotionRecipe(Potions.WATER, FFItems.MURKY_PEARL, Potions.MUNDANE);
        builder.registerPotionRecipe(Potions.WATER, FFItems.ROSE_PEARL, Potions.MUNDANE);

        //ACTUAL RECIPES
        builder.registerPotionRecipe(Potions.AWKWARD, FFItems.NOVAJELLY, FFPotions.SHOCKING);

        //builder.registerPotionRecipe(Potions.AWKWARD, FFItems.HORSESHOE_CRAB_BLOOD, FFPotions.ANTIDOTE);

        builder.registerPotionRecipe(Potions.AWKWARD, FFItems.SILVER_PEARL, FFPotions.LUCK);
        builder.registerPotionRecipe(Potions.AWKWARD, FFItems.MURKY_PEARL, FFPotions.LONG_LUCK);
        builder.registerPotionRecipe(Potions.AWKWARD, FFItems.ROSE_PEARL, FFPotions.SUPER_LONG_LUCK);
    }
}
