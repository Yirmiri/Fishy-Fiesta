package net.yirmiri.fishy_fiesta.core.mixin.entity.fish;

import net.minecraft.world.entity.animal.Cod;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Cod.class)
public abstract class CodMixin extends WaterAnimalMixin {
    @Override public int fishyfiesta$getTilt() { return 45; }
}