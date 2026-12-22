package net.yirmiri.fishy_fiesta.common.entity.fish;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.AbstractSchoolingFish;
import net.minecraft.world.level.Level;

public abstract class AbstractCoolerFish extends AbstractSchoolingFish { //even though this is mostly replaced by smooth swim look control id still keep this around
    private final int tilt;
    private float previousPitch;
    private float currentPitch;

    public AbstractCoolerFish(int tilt, EntityType<? extends AbstractCoolerFish> entityType, Level level) {
        super(entityType, level);
        this.tilt = tilt;
    }

    @Override
    public void tick() {
        super.tick();
        this.previousPitch = this.currentPitch;
        this.currentPitch = Mth.lerp(0.2F, this.currentPitch, (float) Mth.clamp(this.getDeltaMovement().y * 100, -tilt, tilt));
    }

    public float getPitch(float partialTicks) {
        return Mth.lerp(partialTicks, this.previousPitch, this.currentPitch);
    }
}
