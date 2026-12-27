package net.yirmiri.fishy_fiesta.core.mixin.entity;

import net.minecraft.world.entity.player.Player;
import net.yirmiri.fishy_fiesta.core.mixin_impl.IFFPlayer;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Player.class)
public class PlayerMixin implements IFFPlayer {
    // Just adds IFFP intf
}
