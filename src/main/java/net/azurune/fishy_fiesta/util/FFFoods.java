package net.azurune.fishy_fiesta.util;

import net.minecraft.component.type.FoodComponent;

public class FFFoods {
    //MISC
    public static final FoodComponent NOTHING = new FoodComponent.Builder().build();

    //FISH
    public static final FoodComponent MACKEREL = new FoodComponent.Builder().nutrition(2).saturationModifier(0.4F).build();
    public static final FoodComponent COOKED_MACKEREL = new FoodComponent.Builder().nutrition(5).saturationModifier(6.0F).build();

    public static final FoodComponent GOLDFISH = new FoodComponent.Builder().nutrition(6).saturationModifier(1.2F).build();

    public static final FoodComponent JUNE_SUCKER = new FoodComponent.Builder().nutrition(2).saturationModifier(0.4F).build();
    public static final FoodComponent COOKED_JUNE_SUCKER = new FoodComponent.Builder().nutrition(6).saturationModifier(4.2F).build();

    public static final FoodComponent SHRIMP = new FoodComponent.Builder().nutrition(2).saturationModifier(0.2F).snack().build();
    public static final FoodComponent COOKED_SHRIMP = new FoodComponent.Builder().nutrition(4).saturationModifier(1.0F).snack().build();

    public static final FoodComponent SACABAMBASPIS = new FoodComponent.Builder().nutrition(2).saturationModifier(0.8F).build();
}
