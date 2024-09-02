package net.azurune.fishy_fiesta.entities.goals;

import net.azurune.fishy_fiesta.entities.novajelly.NovajellyEntity;
import net.minecraft.block.BlockState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.passive.NovajellyEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class NovajellyFleeGoal extends Goal {
    private static final float field_30375 = 3.0F;
    private static final float field_30376 = 5.0F;
    private static final float field_30377 = 10.0F;
    private int timer;

    NovajellyFleeGoal() {
    }

    public boolean canStart() {
        LivingEntity livingEntity = NovajellyEntity.this.getAttacker();
        if (NovajellyEntity.this.isTouchingWater() && livingEntity != null) {
            return NovajellyEntity.this.squaredDistanceTo(livingEntity) < 100.0;
        } else {
            return false;
        }
    }

    public void start() {
        this.timer = 0;
    }

    public boolean shouldRunEveryTick() {
        return true;
    }

    public void tick() {
        ++this.timer;
        LivingEntity livingEntity = NovajellyEntity.this.getAttacker();
        if (livingEntity != null) {
            Vec3d vec3d = new Vec3d(NovajellyEntity.this.getX() - livingEntity.getX(), NovajellyEntity.this.getY() - livingEntity.getY(), NovajellyEntity.this.getZ() - livingEntity.getZ());
            BlockState blockState = NovajellyEntity.this.getWorld().getBlockState(BlockPos.ofFloored(NovajellyEntity.this.getX() + vec3d.x, NovajellyEntity.this.getY() + vec3d.y, NovajellyEntity.this.getZ() + vec3d.z));
            FluidState fluidState = NovajellyEntity.this.getWorld().getFluidState(BlockPos.ofFloored(NovajellyEntity.this.getX() + vec3d.x, NovajellyEntity.this.getY() + vec3d.y, NovajellyEntity.this.getZ() + vec3d.z));
            if (fluidState.isIn(FluidTags.WATER) || blockState.isAir()) {
                double d = vec3d.length();
                if (d > 0.0) {
                    vec3d.normalize();
                    double e = 3.0;
                    if (d > 5.0) {
                        e -= (d - 5.0) / 5.0;
                    }

                    if (e > 0.0) {
                        vec3d = vec3d.multiply(e);
                    }
                }

                if (blockState.isAir()) {
                    vec3d = vec3d.subtract(0.0, vec3d.y, 0.0);
                }

                NovajellyEntity.this.setSwimmingVector((float)vec3d.x / 20.0F, (float)vec3d.y / 20.0F, (float)vec3d.z / 20.0F);
            }

            if (this.timer % 10 == 5) {
                NovajellyEntity.this.getWorld().addParticle(ParticleTypes.BUBBLE, NovajellyEntity.this.getX(), NovajellyEntity.this.getY(), NovajellyEntity.this.getZ(), 0.0, 0.0, 0.0);
            }
        }
    }
}
