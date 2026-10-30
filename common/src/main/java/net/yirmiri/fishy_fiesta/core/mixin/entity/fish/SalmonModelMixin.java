package net.yirmiri.fishy_fiesta.core.mixin.entity.fish;

import net.minecraft.client.model.CodModel;
import net.minecraft.client.model.SalmonModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;
import net.yirmiri.fishy_fiesta.common.util.FFUtil;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(SalmonModel.class)
public class SalmonModelMixin implements FishPlaqueRenderable {
    @Shadow @Final private ModelPart bodyBack;
    @Shadow @Final private ModelPart root;

    @Override
    public void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks) {
        if (doingTheGriddy) {
            float mth1 = Mth.sin(0.4F * ageInTicks);
            this.bodyBack.yRot = 1.2F * (0.25F * mth1);
            if (this.bodyBack.yRot <= 0.0F) {
                this.root.yRot = this.bodyBack.yRot;
                this.root.x = 0.0F - (2.35F * mth1);
                this.root.z = 0.0F - (0.6F * mth1);
                this.bodyBack.yRot = -this.root.yRot;
            }
            else {
                this.root.yRot = 0;
                this.root.x = 0.0F;
                this.root.z = 0.0F;
            }
        }
        else {
            this.bodyBack.yRot = 0;
            this.root.x = 0.0F;
            this.root.z = 0.0F;
            this.root.yRot = 0;
        }
    }
}