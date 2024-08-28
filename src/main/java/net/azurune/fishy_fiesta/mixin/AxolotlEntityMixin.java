package net.azurune.fishy_fiesta.mixin;

import net.azurune.fishy_fiesta.registry.FFItems;
import net.minecraft.entity.passive.AxolotlEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AxolotlEntity.class)
public abstract class AxolotlEntityMixin {

    @Inject(at = @At("HEAD"), method = "eat")
    private void eat(PlayerEntity player, Hand hand, ItemStack stack, CallbackInfo ci) {
        if (stack.isOf(Items.TROPICAL_FISH_BUCKET) || stack.isOf(FFItems.MOSSFIN_BUCKET)) {
            player.setStackInHand(hand, ItemUsage.exchangeStack(stack, player, new ItemStack(Items.WATER_BUCKET)));
        } else {
            this.eat(player, hand, stack);
        }
    }

    @Unique
    protected void eat(PlayerEntity player, Hand hand, ItemStack stack) {
        stack.decrementUnlessCreative(1, player);
    }
}