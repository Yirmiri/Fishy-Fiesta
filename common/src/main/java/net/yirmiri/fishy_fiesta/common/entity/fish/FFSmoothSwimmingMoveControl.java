package net.yirmiri.fishy_fiesta.common.entity.fish;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.animal.AbstractSchoolingFish;
import net.yirmiri.fishy_fiesta.core.mixin.entity.SchoolingFishAccessor;

public class FFSmoothSwimmingMoveControl extends MoveControl {
    private final int maxTurnX;
    private final int maxTurnY;
    private final float inWaterSpeedModifier;
    private final float outsideWaterSpeedModifier;
    private final boolean applyGravity;

    public FFSmoothSwimmingMoveControl(Mob mob, int maxTurnX, int maxTurnY, float inWaterSpeedModifier, float outsideWaterSpeedModifier, boolean applyGravity) {
        super(mob);
        this.maxTurnX = maxTurnX;
        this.maxTurnY = maxTurnY;
        this.inWaterSpeedModifier = inWaterSpeedModifier;
        this.outsideWaterSpeedModifier = outsideWaterSpeedModifier;
        this.applyGravity = applyGravity;
    }

    @Override
    public void tick() {
        if (this.applyGravity && this.mob.isInWater()) {
            this.mob.setDeltaMovement(this.mob.getDeltaMovement().add(0.0, 0.005, 0.0));
            BlockPos pos = this.mob.blockPosition();

            if (this.mob.getEyeY() > pos.getY() + this.mob.level().getFluidState(pos).getHeight(this.mob.level(), pos) - 0.05) {
                this.mob.setDeltaMovement(this.mob.getDeltaMovement().add(0.0, -0.08, 0.0));
                this.mob.yya = Math.min(this.mob.yya, -0.08F);
            }
        }

        if (this.mob instanceof AbstractSchoolingFish fish && fish.isFollower()) {
            AbstractSchoolingFish leader = ((SchoolingFishAccessor) fish).fishyFiesta$leader();

            if (leader != null) {
                double d0 = leader.getX() - this.mob.getX();
                double d1 = leader.getY() - this.mob.getY();
                double d2 = leader.getZ() - this.mob.getZ();
                double d3 = Math.sqrt(d0 * d0 + d2 * d2);

                float f = (float) (Mth.atan2(d2, d0) * 180.0F / Mth.PI) - 90.0F;
                float f1 = (float) (-Mth.atan2(d1, d3) * 180.0F / Mth.PI);

                this.mob.setYRot(this.rotlerp(this.mob.getYRot(), f, this.maxTurnY));
                this.mob.yBodyRot = this.rotlerp(this.mob.yBodyRot, this.mob.getYRot(), 5.0F);
                this.mob.yHeadRot = this.rotlerp(this.mob.yHeadRot, this.mob.getYRot(), 5.0F);
                this.mob.setXRot(this.rotlerp(this.mob.getXRot(), f1, this.maxTurnX));
            }
        }

        if (this.operation == Operation.MOVE_TO && !this.mob.getNavigation().isDone()) {
            double d0 = this.wantedX - this.mob.getX();
            double d1 = this.wantedY - this.mob.getY();
            double d2 = this.wantedZ - this.mob.getZ();
            double d3 = d0 * d0 + d1 * d1 + d2 * d2;

            if (d3 < 2.5000003E-7F) {
                this.mob.setZza(0.0F);
            } else {
                float f = (float) (Mth.atan2(d2, d0) * 180.0F / Mth.PI) - 90.0F;
                float f1 = Math.abs(Mth.wrapDegrees(this.mob.getYRot() - f));
                float f2 = getTurningSpeedFactor(f1);

                this.mob.setYRot(this.rotlerp(this.mob.getYRot(), f, Mth.clamp(f1 * 0.12F, 1.0F, (float) this.maxTurnY)));
                this.mob.yBodyRot = this.rotlerp(this.mob.yBodyRot, this.mob.getYRot(), 5.0F);
                this.mob.yHeadRot = this.rotlerp(this.mob.yHeadRot, this.mob.getYRot(), 5.0F);

                float f3 = (float) (this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED));

                if (this.mob.isInWater()) {
                    this.mob.setSpeed(f3 * this.inWaterSpeedModifier);

                    double d4 = Math.sqrt(d0 * d0 + d2 * d2);

                    if (Math.abs(d1) > 1.0E-5F || Math.abs(d4) > 1.0E-5F) {
                        float f4 = -((float) (Mth.atan2(d1, d4) * 180.0F / Mth.PI));
                        f4 = Mth.clamp(Mth.wrapDegrees(f4), (float) (-this.maxTurnX), (float) this.maxTurnX);

                        float f5 = Math.abs(Mth.wrapDegrees(this.mob.getXRot() - f4));
                        this.mob.setXRot(this.rotlerp(this.mob.getXRot(), f4, Mth.clamp(f5 * 0.08F, 0.5F, 3.0F)));
                    }

                    float f6 = Mth.cos(this.mob.getXRot() * (Mth.PI / 180.0F));
                    float f7 = Mth.sin(this.mob.getXRot() * (Mth.PI / 180.0F));

                    this.mob.zza = f6 * f3;
                    this.mob.yya = -f7 * f3;
                } else {
                    this.mob.setSpeed(f3 * this.outsideWaterSpeedModifier * Math.max(0.5F, f2));
                    this.mob.zza = f3;
                }
            }
        } else {
            this.mob.setSpeed((float) this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED) * this.inWaterSpeedModifier);
            this.mob.setZza(1.0F);
        }
    }

    private static float getTurningSpeedFactor(float degreesToTurn) {
        float f = Mth.clamp(degreesToTurn / 180.0F, 0.0F, 1.0F);
        return 1.0F - f * f * (3.0F - 2.0F * f);
    }
}