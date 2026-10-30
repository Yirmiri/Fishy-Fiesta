package net.yirmiri.fishy_fiesta.core.mixin.client;

import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.AABB;
import net.yirmiri.fishy_fiesta.common.block.entity.fish_plaque.DancingBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.stream.Stream;

@Mixin(LevelRenderer.class)
public class LevelRendererMixin {
    @Inject(method = "notifyNearbyEntities", at = @At("TAIL"))
    private void fishfest$tryBlockEntities(Level level, BlockPos pos, boolean playing, CallbackInfo ci) {
        AABB zoner = new AABB(pos).inflate(3.0);
        if (level.hasChunksAt((int)zoner.minX, (int)zoner.minY, (int)zoner.minZ, (int)zoner.maxX, (int)zoner.maxY, (int)zoner.maxZ)) {
            Stream<BlockEntity> stream = BlockPos.betweenClosedStream(zoner).map(level::getBlockEntity);
            stream.forEach((blockEntity) -> {
                if (blockEntity instanceof DancingBlockEntity dancer) dancer.setDancing(pos, playing);
            });
        }
    }
}
