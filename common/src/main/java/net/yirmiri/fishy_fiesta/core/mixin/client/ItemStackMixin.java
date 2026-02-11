package net.yirmiri.fishy_fiesta.core.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.yirmiri.fishy_fiesta.common.item.IlmeniteBucketItem;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFComponents;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

import java.util.List;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
    @Shadow public abstract DataComponentMap getComponents();
    @Shadow public abstract boolean is(TagKey<Item> tag);

    @WrapOperation(method = "getTooltipLines", at = @At(value = "INVOKE", target = "Ljava/util/List;add(Ljava/lang/Object;)Z", ordinal = 1), slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;isDamaged()Z"), to = @At(value = "INVOKE", target = "Lnet/minecraft/core/component/PatchedDataComponentMap;size()I")))
    private boolean fishyFiesta$getTooltipLines(List list, Object component, Operation<Boolean> operation) {
        if (this.is(FFTags.ItemT.FILLED_ILMENITE_BUCKETS) && this.getComponents().has(FFComponents.USES_LEFT.get())) {
            int usesLeft = this.getComponents().getOrDefault(FFComponents.USES_LEFT.get(), IlmeniteBucketItem.MAX_USES);

            if (usesLeft > 0) {
                list.add(Component.translatable("component.fishy_fiesta.uses_left", usesLeft, IlmeniteBucketItem.MAX_USES));
            }
        }
        return operation.call(list, component);
    }
}