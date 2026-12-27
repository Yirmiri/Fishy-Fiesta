package net.yirmiri.fishy_fiesta.core.mixin_impl;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

public interface IFFPlayer
{
    default void fishyFiesta$openBottleScreen(ItemStack stack, InteractionHand hand) {};
}
