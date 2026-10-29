package net.yirmiri.fishy_fiesta.core.mixin.entity.fish;

import net.minecraft.client.model.PufferfishBigModel;
import net.minecraft.client.model.SalmonModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(PufferfishBigModel.class)
public class PuffBigModelMixin implements FishPlaqueRenderable {
    @Shadow @Final private ModelPart root;
    @Shadow @Final private ModelPart leftBlueFin;
    @Shadow @Final private ModelPart rightBlueFin;

    @Override
    public void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks) {
        if (doingTheGriddy) {
            this.root.xRot = 0.0F + 0.025F * Mth.sin(ageInTicks * 0.25F);
            this.root.yRot = 0.0F + 0.2F * Mth.sin(ageInTicks * 0.5F);
            this.rightBlueFin.zRot = -0.2F + 0.4F * Mth.sin(ageInTicks * 0.5F);
            this.leftBlueFin.zRot = 0.2F - 0.4F * Mth.sin(ageInTicks * 0.5F);
        }
        else {
            this.root.xRot = 0.0F;
            this.root.yRot = 0.0F;
            this.rightBlueFin.zRot = 0.2F;
            this.leftBlueFin.zRot = -0.2F;
        }
    }
}