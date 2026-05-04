package net.yirmiri.fishy_fiesta.core.mixin.entity.fish;

import net.minecraft.client.model.PufferfishBigModel;
import net.minecraft.client.model.SalmonModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(PufferfishBigModel.class)
public class PuffBigModelMixin implements FishPlaqueRenderable {
    @Override
    public void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks) {

    }
}