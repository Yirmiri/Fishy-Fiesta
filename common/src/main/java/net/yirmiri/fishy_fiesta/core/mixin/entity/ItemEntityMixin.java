package net.yirmiri.fishy_fiesta.core.mixin.entity;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.yirmiri.fishy_fiesta.common.util.AprilFoolsUtil;
import net.yirmiri.fishy_fiesta.common.util.FFSeasonalEvents;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFSounds;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemEntity.class)
public abstract class ItemEntityMixin {
    @Shadow public abstract ItemStack getItem();

    @Shadow
    public abstract boolean hasPickUpDelay();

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

    @Inject(method = "playerTouch", at = @At("HEAD"))
    private void fishyFiesta$playerTouch(Player player, CallbackInfo ci) {
        boolean isAprilFools = FFSeasonalEvents.isAprilFools();
        boolean isWhitelisted = getItem().is(FFTags.ItemT.APRIL_FOOLS_TOOLTIP_WHITELISTED);
        boolean hasDelay = !hasPickUpDelay();

        if (!(isAprilFools && isWhitelisted && hasDelay)) return;

        AprilFoolsUtil.stack = getItem().copy();
        AprilFoolsUtil.time = System.currentTimeMillis() + 4000;

        player.displayClientMessage(Component.translatable("fishy_fiesta.april_fools.catch", getItem().getHoverName())
                .withStyle(ChatFormatting.BOLD), true);

        player.playSound(FFSounds.ILMENITE_NOTE.value(), 0.7F, 1.0F);
    }
}
