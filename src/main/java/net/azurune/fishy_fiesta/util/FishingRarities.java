package net.azurune.fishy_fiesta.util;

public interface FishingRarities {
    //WEIGHTS
    int WOW_THIS_IS_COMMON = 90;
    int ULTRA_COMMON = 75;
    int VERY_COMMON = 60;
    int COMMON = 53;
    int SLIGHTLY_COMMON = 45;
    int UNCOMMON = 35;
    int RARE = 25;
    int VERY_RARE = 15;
    int ULTRA_RARE = 7;
    int GL_BRO = 2;

    //QUALITY (luck makes higher quality items appear more and unluck doing the opposite, quality has 0 influence without the luck attribute)
    int EXTREME_QUALITY = 6;
    int HIGH_QUALITY = 3;
    int DECENT_QUALITY = 1;
    int NO_QUALITY = 0; //used for most generic fish and items
    int LOW_QUALITY = -1;
    int TERRIBLE_QUALITY = -3;
}