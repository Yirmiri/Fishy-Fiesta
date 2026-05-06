package net.yirmiri.fishy_fiesta.core.mixin.entity.fish;

import net.minecraft.world.entity.animal.TropicalFish;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(TropicalFish.class)
public abstract class TropicalFishMixin extends WaterAnimalMixin {
    @Override public int fishyfiesta$getTilt() { return 45; }
}
