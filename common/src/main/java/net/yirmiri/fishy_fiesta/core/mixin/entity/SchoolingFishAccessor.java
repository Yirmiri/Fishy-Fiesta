package net.yirmiri.fishy_fiesta.core.mixin.entity;

import net.minecraft.world.entity.animal.AbstractSchoolingFish;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AbstractSchoolingFish.class)
public interface SchoolingFishAccessor {
    @Accessor("leader")
    AbstractSchoolingFish fishyFiesta$leader();
}