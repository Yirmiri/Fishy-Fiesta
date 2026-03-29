package net.yirmiri.fishy_fiesta.common.entity.fish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;
import net.yirmiri.fishy_fiesta.common.entity.lava.LavaBoundPathNavigation;
import net.yirmiri.fishy_fiesta.common.entity.lava.LavaFishMoveControl;

public abstract class AbstractLavaFish extends AbstractCoolerFish {
    public AbstractLavaFish(int tilt, EntityType<? extends AbstractCoolerFish> entityType, Level level) {
        super(tilt, entityType, level);
        setPathfindingMalus(PathType.LAVA, 0.0F);
        moveControl = new LavaFishMoveControl(this);
    }

    @Override
    public boolean isOnFire() {
        return false;
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    @Override
    protected boolean canRandomSwim() {
        return true;
    }

    @Override
    public PathNavigation createNavigation(Level level) {
        return new LavaBoundPathNavigation(this, level);
    }

    @Override
    public void travel(Vec3 travelVector) {
        if (isEffectiveAi() && isInLava()) {
            moveRelative(0.01F, travelVector);
            move(MoverType.SELF, getDeltaMovement());
            setDeltaMovement(getDeltaMovement().scale(0.9));
            if (getTarget() == null) {
                setDeltaMovement(getDeltaMovement().add(0.0F, -0.005, 0.0F));
            }
        } else {
            super.travel(travelVector);
        }
    }

    @Override
    public void aiStep() {
        if (!isInLava() && onGround() && verticalCollision) {
            setDeltaMovement(getDeltaMovement().add((random.nextFloat() * 2.0F - 1.0F) * 0.05F, 0.4F, (random.nextFloat() * 2.0F - 1.0F) * 0.05F));
            setOnGround(false);
            hasImpulse = true;
            makeSound(getFlopSound());
        }
        super.aiStep();
    }

    @Override
    protected void handleAirSupply(int airSupply) {
        if (isAlive() && !isInLava()) {
            setAirSupply(airSupply - 1);
            if (getAirSupply() == -20) {
                setAirSupply(0);
                hurt(damageSources().drown(), 2.0F);
            }
        } else {
            setAirSupply(300);
        }
    }
}
