package net.yirmiri.fishy_fiesta.core.mixin;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.Potions;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;
import net.yirmiri.fishy_fiesta.core.registry.FFPotions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PotionBrewing.class)
public abstract class BrewingRecipeRegistryMixin {

    @Inject(method = "addVanillaMixes", at = @At("TAIL"))
    private static void fishyFiesta$addVanillaMixes(PotionBrewing.Builder builder, CallbackInfo ci) {
        builder.addMix(Potions.AWKWARD, FFItems.MAGMAFISH.get(), FFPotions.BRIMSTONE_VISION);
        builder.addMix(FFPotions.BRIMSTONE_VISION, Items.REDSTONE, FFPotions.LONG_BRIMSTONE_VISION);

        builder.addMix(Potions.AWKWARD, FFItems.ANIMA_SOLA.get(), FFPotions.WARDING);
    }
}