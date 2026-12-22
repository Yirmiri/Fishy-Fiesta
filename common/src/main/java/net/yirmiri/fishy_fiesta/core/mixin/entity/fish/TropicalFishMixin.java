package net.yirmiri.fishy_fiesta.core.mixin.entity.fish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.animal.AbstractSchoolingFish;
import net.minecraft.world.entity.animal.TropicalFish;
import net.minecraft.world.level.Level;
import net.yirmiri.fishy_fiesta.common.entity.fish.FFSmoothSwimmingMoveControl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TropicalFish.class)
public abstract class TropicalFishMixin  extends AbstractSchoolingFish {
    public TropicalFishMixin(EntityType<? extends AbstractSchoolingFish> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "<init>(Lnet/minecraft/world/entity/EntityType;Lnet/minecraft/world/level/Level;)V", at = @At("TAIL"))
    public void fishyFiesta$init(EntityType<?> entityType, Level level, CallbackInfo cb) {
        moveControl = new FFSmoothSwimmingMoveControl(this, 85, 10, 0.05F, 0.1F, true);
        lookControl = new SmoothSwimmingLookControl(this, 10);
    }

    //@Override public int fishyfiesta$getTilt() { return 45; }
}
