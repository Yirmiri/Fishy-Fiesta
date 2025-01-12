package net.azurune.fishy_fiesta;

import net.minecraftforge.common.ForgeConfigSpec;

public class FFConfig {
    public static final ForgeConfigSpec COMMON;
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    //CONTENT
    public static final ForgeConfigSpec.BooleanValue ENABLE_WEIGHT_TOOLTIPS;
    public static final ForgeConfigSpec.IntValue BOTTLED_MESSAGES_COUNT;

    //BALANCE
    public static final ForgeConfigSpec.BooleanValue HIGH_SHRIMP_STACKS;
    public static final ForgeConfigSpec.FloatValue SHOCKING_ACTIVATE_CHANCE;
    public static final ForgeConfigSpec.IntValue SHOCKING_DIRECT_DAMAGE;
    public static final ForgeConfigSpec.IntValue SHOCKING_AOE_DAMAGE;
    public static final ForgeConfigSpec.IntValue LUCK_I_POTION_DURATION;
    public static final ForgeConfigSpec.IntValue LUCK_II_POTION_DURATION;
    public static final ForgeConfigSpec.IntValue LUCK_III_POTION_DURATION;
    public static final ForgeConfigSpec.IntValue JELLYPUNCH_DURATION;
    public static final ForgeConfigSpec.IntValue JELLYPUNCH_LEVEL;
    public static final ForgeConfigSpec.IntValue ANTIDOTE_POTION_DURATION;

    static {
        //CONTENT CONFIGURATION
        BUILDER.push("Content Configuration").comment("Configuration for to enable/disable specific features in the mod.");

        ENABLE_WEIGHT_TOOLTIPS = BUILDER
                .comment("Should fish have tooltips to display their weight? Does not impact gameplay. (default: true)")
                .define("enableWeightTooltips", true);

        BOTTLED_MESSAGES_COUNT = BUILDER
                .comment("How many messages should the message in a bottle contain? Only add more than the default if you are adding custom messages. (default: 67)")
                .defineInRange("bottledMessagesCount", 67, 0,2048);

        BUILDER.pop();

        //BALANCE CONFIGURATION
        BUILDER.push("Balance Configuration").comment("Configuration for features that may impact gameplay in a large way.");

        HIGH_SHRIMP_STACKS = BUILDER
                .comment("Should Shrimp and Fried Shrimp stack to 96? (default: true)")
                .define("highShrimpStacks", true);

        SHOCKING_ACTIVATE_CHANCE = BUILDER
                .comment("What percent chance should the Shocking effect have to activate? (default: 0.75 / 75%)")
                .defineInRange("shockingActivateChance", 0.75F, 0.0F, 1.0F);

        SHOCKING_DIRECT_DAMAGE = BUILDER
                .comment("How much damage should be done to the direct target of Shocking? (default: 4)")
                .defineInRange("shockingDirectDamage", 4, 0, 1024);

        SHOCKING_AOE_DAMAGE = BUILDER
                .comment("How much damage should be done to nearby targets of Shocking? (default: 2)")
                .defineInRange("shockingAoEDamage", 2, 0, 1024);

        LUCK_I_POTION_DURATION = BUILDER
                .comment("How long in ticks should Luck I potions grant the Shocking effect for? (default: 6000)")
                .defineInRange("luckIPotionDuration", 6000, 0, 72000);

        LUCK_II_POTION_DURATION = BUILDER
                .comment("How long in ticks should Luck II potions grant the Shocking effect for? (default: 6000)")
                .defineInRange("luckIIPotionDuration", 6000, 0, 72000);

        LUCK_III_POTION_DURATION = BUILDER
                .comment("How long in ticks should Luck III potions grant the Shocking effect for? (default: 6000)")
                .defineInRange("luckIIIPotionDuration", 6000, 0, 72000);

        JELLYPUNCH_DURATION = BUILDER
                .comment("How long in ticks should Jellypunch grant the Shocking effect for? (default: 2600)")
                .defineInRange("jellypunchDuration", 2600, 0, 72000);

        JELLYPUNCH_LEVEL = BUILDER
                .comment("What level of the Shocking effect should Jellypunch grant? (default: 1)")
                .defineInRange("jellypunchLevel", 1, 1, 256);

        ANTIDOTE_POTION_DURATION = BUILDER
                .comment("How long in ticks should Antidote potions grant the Immunity effect for? (default: 6000)")
                .defineInRange("antidotePotionDuration", 6000, 0, 72000);

        BUILDER.pop();

        COMMON = BUILDER.build();
    }
}
