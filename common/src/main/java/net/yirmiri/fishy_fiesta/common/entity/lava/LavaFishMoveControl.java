package net.yirmiri.fishy_fiesta.common.entity.lava;

import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.animal.AbstractFish;

public class LavaFishMoveControl extends MoveControl {
    private final AbstractFish fish;

    public LavaFishMoveControl(AbstractFish fish) {
        super(fish);
        this.fish = fish;
    }

    @Override
    public void tick() {
        if (this.fish.isEyeInFluid(FluidTags.LAVA)) {
            this.fish.setDeltaMovement(this.fish.getDeltaMovement().add(0.0F, 0.005, 0.0F));
        }

        if (this.operation == Operation.MOVE_TO && !this.fish.getNavigation().isDone()) {
            float f = (float) (this.speedModifier * this.fish.getAttributeValue(Attributes.MOVEMENT_SPEED));
            this.fish.setSpeed(Mth.lerp(0.125F, this.fish.getSpeed(), f));
            double d0 = this.wantedX - this.fish.getX();
            double d1 = this.wantedY - this.fish.getY();
            double d2 = this.wantedZ - this.fish.getZ();
            if (d1 != (double) 0.0F) {
                double d3 = Math.sqrt(d0 * d0 + d1 * d1 + d2 * d2);
                this.fish.setDeltaMovement(this.fish.getDeltaMovement().add(0.0F, (double) this.fish.getSpeed() * (d1 / d3) * 0.1, 0.0F));
            }

            if (d0 != (double)0.0F || d2 != (double)0.0F) {
                float f1 = (float) (Mth.atan2 (d2, d0) * (double) 180.0F / (double) (float) Math.PI) - 90.0F;
                this.fish.setYRot(this.rotlerp(this.fish.getYRot(), f1, 90.0F));
                this.fish.yBodyRot = this.fish.getYRot();
            }
        } else {
            this.fish.setSpeed(0.0F);
        }
    }
}
