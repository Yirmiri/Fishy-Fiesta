package net.yirmiri.fishy_fiesta.core.mixin.entity;

import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemEntity.class)
public abstract class ItemEntityMixin {

    @Shadow
    public abstract ItemStack getItem();

    @Inject(at = @At("TAIL"), method = "fireImmune", cancellable = true)
    private void fishyFiesta$fireImmune(CallbackInfoReturnable<Boolean> cir) {
        if (
                getItem().is(FFBlocks.METAL_CRATE.get().asItem()) ||
                        getItem().is(FFBlocks.MOSSY_METAL_CRATE.get().asItem()) ||
                        getItem().is(FFBlocks.CHAINED_METAL_CRATE.get().asItem()) ||
                        getItem().is(FFBlocks.RUSTY_CRATE.get().asItem()) ||
                        getItem().is(FFBlocks.MOSSY_RUSTY_CRATE.get().asItem()) ||
                        getItem().is(FFBlocks.CHAINED_RUSTY_CRATE.get().asItem())
        ) {
            cir.setReturnValue(true);
        }
    }
}
