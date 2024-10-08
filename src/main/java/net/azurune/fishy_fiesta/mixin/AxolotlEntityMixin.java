package net.azurune.fishy_fiesta.mixin;

import net.azurune.fishy_fiesta.registry.FFItems;
import net.minecraft.entity.AngledModelEntity;
import net.minecraft.entity.Bucketable;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.VariantHolder;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.AxolotlEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AxolotlEntity.class)
public abstract class AxolotlEntityMixin extends AnimalEntity {
    protected AxolotlEntityMixin(EntityType<? extends AnimalEntity> entityType, World world) {
        super(entityType, world);
    }

    @Inject(at = @At("HEAD"), method = "eat")
    private void fishyfiesta_eat(PlayerEntity player, Hand hand, ItemStack stack, CallbackInfo ci) {
        if (stack.isOf(FFItems.MOSSFIN_BUCKET)) {
            player.setStackInHand(hand, ItemUsage.exchangeStack(stack, player, new ItemStack(Items.WATER_BUCKET)));
        }

        if (stack.isOf(FFItems.HECTORFISH_BUCKET)) {
            explode();
        }
    }

    private void explode() {
        if (!getWorld().isClient) {
            dead = true;
            getWorld().createExplosion(this, this.getX(), this.getY(), this.getZ(), 64, World.ExplosionSourceType.MOB);
            onRemoval(RemovalReason.KILLED);
            discard();
        }
    }
}