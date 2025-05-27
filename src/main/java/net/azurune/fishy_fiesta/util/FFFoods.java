package net.azurune.fishy_fiesta.util;

import net.azurune.fishy_fiesta.FFConfig;
import net.azurune.fishy_fiesta.registry.FFEffects;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class FFFoods {
    public static int JELLYPUNCH_DURATION = FFConfig.JELLYPUNCH_DURATION.get();
    public static int JELLYPUNCH_AMPLIFIER = FFConfig.JELLYPUNCH_LEVEL.get() - 1;

    //MISC
    public static final FoodComponent NOTHING = new FoodComponent.Builder().build();

    public static final FoodComponent JELLYPUNCH = new FoodComponent.Builder()
            .statusEffect(new StatusEffectInstance(FFEffects.SHOCKING, JELLYPUNCH_DURATION, JELLYPUNCH_AMPLIFIER), 1.0F).alwaysEdible().build();

//    public static final FoodComponent RED_FISH = new FoodComponent.Builder().nutrition(4).saturationModifier(6.9F)
//            .statusEffect(new StatusEffectInstance(FFEffects.SUGAR_RUSH, 1200, 0), 1.0F).alwaysEdible().build();

    //FISH
    public static final FoodComponent MACKEREL = new FoodComponent.Builder().nutrition(2).saturationModifier(0.4F).build();
    public static final FoodComponent COOKED_MACKEREL = new FoodComponent.Builder().nutrition(5).saturationModifier(6.0F).build();

    public static final FoodComponent GOLDFISH = new FoodComponent.Builder().nutrition(6).saturationModifier(1.6F).build();

    public static final FoodComponent JUNE_SUCKER = new FoodComponent.Builder().nutrition(2).saturationModifier(0.6F).build();
    public static final FoodComponent COOKED_JUNE_SUCKER = new FoodComponent.Builder().nutrition(3).saturationModifier(3.2F).build();

    public static final FoodComponent SHRIMP = new FoodComponent.Builder().nutrition(2).saturationModifier(0.2F).snack().build();
    public static final FoodComponent FRIED_SHRIMP = new FoodComponent.Builder().nutrition(4).saturationModifier(2.0F).snack().build();

    public static final FoodComponent SACABAMBASPIS = new FoodComponent.Builder().nutrition(4).saturationModifier(0.8F).build();

    public static final FoodComponent TETRA = new FoodComponent.Builder().nutrition(1).saturationModifier(0.0F).snack().build();

    public static final FoodComponent RED_SNAPPER = new FoodComponent.Builder().nutrition(4).saturationModifier(0.8F).build();
    public static final FoodComponent COOKED_RED_SNAPPER = new FoodComponent.Builder().nutrition(6).saturationModifier(4.2F).build();

    public static final FoodComponent CROWNFISH = new FoodComponent.Builder().nutrition(7).saturationModifier(4.20F).build();

    public static final FoodComponent MOSSFIN = new FoodComponent.Builder().nutrition(-2).saturationModifier(0.0F).snack().build();

    public static final FoodComponent RAINBOW_TROUT = new FoodComponent.Builder().nutrition(3).saturationModifier(1.25F).build();
    public static final FoodComponent COOKED_RAINBOW_TROUT = new FoodComponent.Builder().nutrition(6).saturationModifier(6.0F).build();

    public static final FoodComponent CARP = new FoodComponent.Builder().nutrition(3).saturationModifier(0.5F).build();
    public static final FoodComponent COOKED_CARP = new FoodComponent.Builder().nutrition(5).saturationModifier(5.0F).build();
    public static final FoodComponent PARROTFISH = new FoodComponent.Builder().nutrition(3).saturationModifier(1f).build();
    public static final FoodComponent SILVER_FISH = new FoodComponent.Builder().nutrition(3).saturationModifier(1f).statusEffect(new StatusEffectInstance(StatusEffects.POISON, 30), 1.0f).statusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 15), 0.5f).build();
    public static final FoodComponent KOI = new FoodComponent.Builder().nutrition(2).saturationModifier(0.1f).build();
    public static final FoodComponent HECTORFISH = new FoodComponent.Builder().nutrition(3).saturationModifier(0.75f).build(); //HE SAID 3 QUARTERS SO .75 SATURATION
    public static final FoodComponent BASS = new FoodComponent.Builder().nutrition(4).saturationModifier(0.8F).build();
    public static final FoodComponent COOKED_BASS = new FoodComponent.Builder().nutrition(6).saturationModifier(4.2F).build();
    public static final FoodComponent CORNETFISH = new FoodComponent.Builder().nutrition(3).saturationModifier(0.3F).build();
    public static final FoodComponent RAZORBACK = new FoodComponent.Builder().nutrition(4).saturationModifier(0.8F).build();
    public static final FoodComponent COOKED_RAZORBACK = new FoodComponent.Builder().nutrition(6).saturationModifier(4.2F).build();
}
