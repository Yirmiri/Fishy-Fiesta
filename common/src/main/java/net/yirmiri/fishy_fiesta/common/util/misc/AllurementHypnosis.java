package net.yirmiri.fishy_fiesta.common.util.misc;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.yirmiri.fishy_fiesta.common.block.ClamBlock;
import net.yirmiri.fishy_fiesta.common.block.enums.PearlState;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFEffects;

public class AllurementHypnosis {
    public static void onTick(Minecraft mc) {
        if (mc.level != null || mc.player != null) {
            LocalPlayer player = mc.player;

            if (!mc.isPaused() && player.getEffect(FFEffects.ALLUREMENT) != null) {
                BlockPos clamPos = findNearestClam(player);
                if (clamPos != null) {
                    nudgeLookAt(player, clamPos, 0.05F);
                }
            }
        }
    }

    private static BlockPos findNearestClam(LocalPlayer player) {
        int searchRadius = 10;

        BlockPos closest = null;
        double closestDistanceSq = Double.MAX_VALUE;

        for (int dx = -searchRadius; dx <= searchRadius; dx++) {
            for (int dy = -searchRadius; dy <= searchRadius; dy++) {
                for (int dz = -searchRadius; dz <= searchRadius; dz++) {
                    BlockPos checkPos = player.blockPosition().offset(dx, dy, dz);
                    BlockState state = player.level().getBlockState(checkPos);
                    if (state.is(FFBlocks.CLAM.get()) && state.getValue(BlockStateProperties.WATERLOGGED)
                            && state.getValue(ClamBlock.PEARL_STATE) != PearlState.NONE && state.getValue(ClamBlock.OPEN)) {
                        double distSq = player.position().distanceToSqr(checkPos.getCenter());
                        if (distSq < closestDistanceSq) {
                            closestDistanceSq = distSq;
                            closest = checkPos;
                        }
                    }
                }
            }
        }
        return closest;
    }

    private static void nudgeLookAt(LocalPlayer player, BlockPos targetPos, float baseSpeed) {
        double dx = targetPos.getX() + 0.5 - player.getX();
        double dy = targetPos.getY() + 0.5 - player.getEyeY();
        double dz = targetPos.getZ() + 0.5 - player.getZ();

        float targetYaw = (float)(Mth.atan2(-dx, dz) * (180F / Math.PI));
        float targetPitch = (float)(-Mth.atan2(dy, Math.sqrt(dx * dx + dz * dz)) * (180F / Math.PI));
        float yawDiff = Mth.wrapDegrees(targetYaw - player.getYRot());

        if (Math.abs(yawDiff) > 90F) return;

        float scaledSpeed = baseSpeed + 1.0F / (float) Math.max(dx * dx + dy * dy + dz * dz, 1.0 * 0.3F);
        scaledSpeed = Math.min(scaledSpeed, 0.5F);

        player.setYRot(lerpAngle(player.getYRot(), targetYaw, scaledSpeed));
        player.setXRot(lerpAngle(player.getXRot(), targetPitch, scaledSpeed));
    }

    private static float lerpAngle(float current, float target, float alpha) {
        alpha = Mth.clamp(alpha, 0.0F, 1.0F);

        float delta = Mth.wrapDegrees(target - current);
        if (Math.abs(delta) < 0.001F) {
            return target;
        }
        return current + delta * alpha;
    }
}