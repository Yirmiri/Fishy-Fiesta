package net.azurune.fishy_fiesta.mixin;

import net.minecraft.structure.WoodlandMansionGenerator;
import net.minecraft.util.math.random.Random;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WoodlandMansionGenerator.FirstFloorRoomPool.class)
public class WoodlandMansionFirstFloorRoomPoolMixin {
    @Inject(method = "getSmallRoom", at = @At("HEAD"), cancellable = true)
    public void addGoldenAppleTreeRoom(Random random, CallbackInfoReturnable<String> cir) {
        if (random.nextFloat() < 0.5f) {
            cir.setReturnValue("1x1_gold_tree");
        }
    }
}