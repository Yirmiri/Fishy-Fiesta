package net.yirmiri.fishy_fiesta.core.mixin.entity;

import net.minecraft.server.level.ServerPlayer;
import net.yirmiri.fishy_fiesta.core.mixin_impl.IFFPlayer;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ServerPlayer.class)
public class ServerPlayerMixin implements IFFPlayer {
    // Just adds IFFP intf
}