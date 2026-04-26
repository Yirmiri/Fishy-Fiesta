package net.yirmiri.fishy_fiesta.core.mixin.client;

import net.azurune.runiclib.RunicLib;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ModelBakery.class)
public abstract class ModelBakeryMixin {

    @Shadow protected abstract void loadSpecialItemModelAndDependencies(ModelResourceLocation modelLocation);

    @Inject(method = "<init>", at = {@At(value = "INVOKE", ordinal = 0, target = "net/minecraft/client/resources/model/ModelBakery.loadSpecialItemModelAndDependencies (Lnet/minecraft/client/resources/model/ModelResourceLocation;)V")})
    private void fishyFiesta$addModels(CallbackInfo info) {
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "crown_head")));

        //SHARP
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "fishing_rod_molded_sharp")));
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "fishing_rod_cast_molded_sharp")));

        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "bow_molded_sharp")));
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "bow_pulling_0_molded_sharp")));
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "bow_pulling_1_molded_sharp")));
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "bow_pulling_2_molded_sharp")));
        
        //CLOCKWORK
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "fishing_rod_molded_clockwork")));
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "fishing_rod_cast_molded_clockwork")));

        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "bow_molded_clockwork")));
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "bow_pulling_0_molded_clockwork")));
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "bow_pulling_1_molded_clockwork")));
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "bow_pulling_2_molded_clockwork")));

        //RADIANT
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "fishing_rod_molded_radiant")));
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "fishing_rod_cast_molded_radiant")));

        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "bow_molded_radiant")));
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "bow_pulling_0_molded_radiant")));
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "bow_pulling_1_molded_radiant")));
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "bow_pulling_2_molded_radiant")));

        //ANCHOR
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "fishing_rod_molded_anchor")));
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "fishing_rod_cast_molded_anchor")));

        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "bow_molded_anchor")));
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "bow_pulling_0_molded_anchor")));
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "bow_pulling_1_molded_anchor")));
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "bow_pulling_2_molded_anchor")));

        //VENTO
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "fishing_rod_molded_vento")));
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "fishing_rod_cast_molded_vento")));

        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "bow_molded_vento")));
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "bow_pulling_0_molded_vento")));
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "bow_pulling_1_molded_vento")));
        loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(RunicLib.customid(FishyFiesta.MOD_ID, "bow_pulling_2_molded_vento")));
    }
}
