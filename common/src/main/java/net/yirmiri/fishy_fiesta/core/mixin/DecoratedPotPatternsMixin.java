package net.yirmiri.fishy_fiesta.core.mixin;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.entity.DecoratedPotPattern;
import net.minecraft.world.level.block.entity.DecoratedPotPatterns;
import net.yirmiri.fishy_fiesta.core.init.FFDecoratedPotPatterns;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DecoratedPotPatterns.class)
public abstract class DecoratedPotPatternsMixin {

    @Inject(method = "getPatternFromItem", at = @At("RETURN"), cancellable = true)
    private static void fishyFiesta$getPatternFromItem(Item item, CallbackInfoReturnable<ResourceKey<DecoratedPotPattern>> cir) {
        if (item == FFItems.WAVETIDE_POTTERY_SHERD.get()) {
            cir.setReturnValue(FFDecoratedPotPatterns.WAVETIDE);
        }
        if (item == FFItems.CELESTIAL_POTTERY_SHERD.get()) {
            cir.setReturnValue(FFDecoratedPotPatterns.CELESTIAL);
        }
    }

    @Inject(method = "bootstrap", at = @At("TAIL"))
    private static void fishyFiesta$bootstrap(Registry<DecoratedPotPattern> registry, CallbackInfoReturnable<DecoratedPotPattern> cir) {
        FFDecoratedPotPatterns.register(registry, FFDecoratedPotPatterns.WAVETIDE, "wavetide_pottery_pattern");
        FFDecoratedPotPatterns.register(registry, FFDecoratedPotPatterns.CELESTIAL, "celestial_pottery_pattern");
    }
}