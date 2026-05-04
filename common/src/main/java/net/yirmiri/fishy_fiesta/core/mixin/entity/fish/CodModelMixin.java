package net.yirmiri.fishy_fiesta.core.mixin.entity.fish;

import net.minecraft.client.model.CodModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(CodModel.class)
public class CodModelMixin implements FishPlaqueRenderable {
    @Shadow @Final private ModelPart tailFin;
    @Shadow @Final private ModelPart root;

    @Override
    public void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks) {
        if (doingTheGriddy) {
            this.tailFin.yRot = 1.0F * 0.45F * Mth.sin(0.6F * ageInTicks);
            this.root.yRot =  0.2F * 0.45F * Mth.sin(0.5F * ageInTicks);
            this.root.xRot =  0.025F * 0.45F * Mth.sin(0.7F * ageInTicks);
        }
        else {
            this.tailFin.yRot = 0;
            this.root.yRot = 0;
            this.root.xRot = 0;
        }
    }
}