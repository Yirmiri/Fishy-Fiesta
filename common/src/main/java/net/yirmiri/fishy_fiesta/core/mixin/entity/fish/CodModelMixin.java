package net.yirmiri.fishy_fiesta.core.mixin.entity.fish;

import net.minecraft.client.model.CodModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CodModel.class)
public class CodModelMixin implements FishPlaqueRenderable {
    @Unique private ModelPart fishfest$leftFin;
    @Unique private ModelPart fishfest$rightFin;

    @Shadow @Final private ModelPart tailFin;
    @Shadow @Final private ModelPart root;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void fishyFiesta$init(ModelPart root, CallbackInfo ci) {
        this.fishfest$leftFin = root.getChild("left_fin");
        this.fishfest$rightFin = root.getChild("right_fin");
    }

    @Override
    public void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks) {
        if (doingTheGriddy) {
            float mth = Mth.sin(0.6F * ageInTicks);

            this.tailFin.yRot = 1.0F * 0.45F * mth;
            this.fishfest$leftFin.zRot = 0.5F + (0.25F * mth);
            this.fishfest$rightFin.zRot = -0.5F - (0.25F * mth);
            //this.root.yRot =  0.2F * 0.45F * Mth.sin(0.5F * ageInTicks);
            //this.root.xRot =  0.025F * 0.45F * Mth.sin(0.7F * ageInTicks);
        }
        else {
            this.tailFin.yRot = 0;

            this.fishfest$leftFin.zRot = 0.7853982F;
            this.fishfest$rightFin.zRot = -0.7853982F;
            //this.root.yRot = 0;
            //this.root.xRot = 0;
        }
    }
}