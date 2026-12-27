package net.yirmiri.fishy_fiesta.core.mixin.entity;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.biome.Biome;
import net.yirmiri.fishy_fiesta.common.networking.PineapplePayload;
import net.yirmiri.fishy_fiesta.common.networking.UltrakillReferencePayload;
import net.yirmiri.fishy_fiesta.common.util.FFSavedData;
import net.yirmiri.fishy_fiesta.common.util.FFUtil;
import net.yirmiri.fishy_fiesta.common.util.FFSeasonalEvents;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;
import net.yirmiri.fishy_fiesta.core.registry.FFSounds;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemEntity.class)
public abstract class ItemEntityMixin extends EntityMixin {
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

    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;tick()V", shift = At.Shift.AFTER))
    private void fishyFiesta$bottledMessageTick(CallbackInfo ci) {
        ItemStack stack = this.getItem();
        Holder<Biome> biome = this.level().getBiome(this.blockPosition());
        boolean in_valid_area = (biome.is(FFTags.BiomeT.BOTTLED_MESSAGE_COMPATIBLE));
        if (
                stack.is(FFItems.BOTTLED_MESSAGE.get()) &&
                        stack.getCount() == 1 &&
                        this.isUnderWater() &&
                        in_valid_area &&
                        this.getDeltaMovement().y < 0.0 &&
                        !this.level().isClientSide)
        {
            (this.level()).playSound(null,
                    this.getX(),
                    this.getY(),
                    this.getZ(),
                    FFSounds.MESSAGE_BOTTLE_DEPOSIT.value(),
                    SoundSource.NEUTRAL,
                    0.5F,
                    1.3F);

            ServerLevel svr = ((ServerLevel)(this.level()));
            for (int i = 0; i < 10; i++) {
                svr.sendParticles(
                        ParticleTypes.POOF,
                        this.position().x,
                        this.position().y  + 0.5,
                        this.position().z,
                        2,
                        0.0,
                        0.0,
                        0.0,
                        0.0
                );

                svr.sendParticles(
                        ParticleTypes.SPLASH,
                        this.position().x,
                        this.position().y + 0.5,
                        this.position().z,
                        1,
                        0.0,
                        0.0,
                        0.0,
                        0.0
                );
            }

            // Get MC server, and if not null add this item to the list.
            MinecraftServer server = level().getServer();
            if (server != null) {
                FFSavedData serverState = FFSavedData.getServerState(server);
                serverState.bottleItems.add(this.getItem());
            }

            this.discard();
        }
    }
}
