package net.yirmiri.fishy_fiesta.core.mixin.entity.fish;

import net.minecraft.world.entity.animal.Pufferfish;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Pufferfish.class)
public abstract class PufferfishMixin extends WaterAnimalMixin {
    @Override public int fishyfiesta$getTilt() { return 45; }
}
