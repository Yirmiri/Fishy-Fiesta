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
            float mth = Mth.sin(ageInTicks * 0.5F);
            float sq = 0.1F * mth;

            this.root.y = 0.0F + (mth * 1.7F);
            this.root.xScale = 1.0F - sq;
            this.root.yScale = 1.0F - sq;
            this.root.zScale = 1.0F - sq;

            this.rightBlueFin.zRot = -0.2F + 0.4F * mth;
            this.leftBlueFin.zRot = 0.2F - 0.4F * mth;
        }
        else {
            this.root.y = 0.0F;
            this.root.xScale = 1.0F;
            this.root.yScale = 1.0F;
            this.root.zScale = 1.0F;

            this.rightBlueFin.zRot = 0.2F;
            this.leftBlueFin.zRot = -0.2F;
        }
    }
}