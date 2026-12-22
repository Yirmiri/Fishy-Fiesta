package net.yirmiri.fishy_fiesta.core.mixin.entity.fish;

import net.minecraft.world.entity.animal.frog.Tadpole;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Tadpole.class)
public abstract class TadpoleMixin extends WaterAnimalMixin {
    //@Override public int fishyfiesta$getTilt() { return 60; }
}