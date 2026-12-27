package net.yirmiri.fishy_fiesta.core.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.yirmiri.fishy_fiesta.common.component.BottleContentComponent;
import net.yirmiri.fishy_fiesta.common.menu.BottledMessageScreen;
import net.yirmiri.fishy_fiesta.core.mixin_impl.IFFPlayer;
import net.yirmiri.fishy_fiesta.core.registry.FFComponents;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(LocalPlayer.class)
public class LocalPlayerMixin implements IFFPlayer
{
    @Shadow @Final protected Minecraft minecraft;

    @Override
    public void fishyFiesta$openBottleScreen(ItemStack stack, InteractionHand hand)
    {
        BottleContentComponent msgC = stack.getComponents().getOrDefault(FFComponents.BOTTLE_CONTENT.get(), BottleContentComponent.DEFAULT);
        String msg = msgC.getText();

        this.minecraft.setScreen(new BottledMessageScreen((LocalPlayer)(Object)this, stack, hand, msg));
    }
}
