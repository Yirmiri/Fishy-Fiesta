package net.yirmiri.fishy_fiesta.core.mixin.entity;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.yirmiri.fishy_fiesta.common.networking.PineapplePayload;
import net.yirmiri.fishy_fiesta.common.networking.UltrakillReferencePayload;
import net.yirmiri.fishy_fiesta.common.util.FFUtil;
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

    @Inject(method = "playerTouch", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;onItemPickup(Lnet/minecraft/world/entity/item/ItemEntity;)V", shift = At.Shift.AFTER))
    private void fishyFiesta$playerTouch(Player player, CallbackInfo ci) {
        boolean isAprilFools = FFSeasonalEvents.isAprilFools();
        boolean isWhitelisted = getItem().is(FFTags.ItemT.APRIL_FOOLS_TOOLTIP_WHITELISTED);

        if (isAprilFools && isWhitelisted && player instanceof ServerPlayer svpl) {
            RLServices.NETWORK.sendToPlayer(svpl, new UltrakillReferencePayload(this.getItem()));
        }
    }
}
