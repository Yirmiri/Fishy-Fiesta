package net.azurune.fishy_fiesta.mixin;

import net.azurune.fishy_fiesta.registry.FFDecoratedPotPatterns;
import net.minecraft.block.DecoratedPotPattern;
import net.minecraft.block.DecoratedPotPatterns;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKey;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DecoratedPotPatterns.class)
public abstract class DecoratedPotPatternsMixin {
    @Inject(method = "fromSherd", at = @At("RETURN"), cancellable = true)
    private static void fishyFiesta_fromSherd(Item item, CallbackInfoReturnable<RegistryKey<DecoratedPotPattern>> cir) {
        if (FFDecoratedPotPatterns.SHERD_MAP.containsKey(item)) {
            cir.setReturnValue(FFDecoratedPotPatterns.SHERD_MAP.get(item));
        }
    }
}