package net.yirmiri.fishy_fiesta.common.entity.fish;

public interface FishPlaqueRenderable {
    String[] basicNames = new String[]
    {
        "cod",
        "salmon",
        "tropical_fish",
        "pufferfish",
        "ff_bass",
        "ff_magmafin",
        "ff_mackerel",
        "ff_sacabambaspis",
        "ff_goldfish",
        "ff_tetra",
        "ff_red_snapper",
        "ff_silver_fish",
        "ff_carbonfin",
        "ff_amefish",
        "ff_carp",
        "ff_sandfish",
        "ff_tilapia",
        "ff_fur_bearing_trout",
        "ff_slimefish",
        "ff_cumulonimbass",
        "ff_stratuspawn",
        "ff_that_one_fish_that_combos_you_straight_into_enemy_walker",
        "ff_swordfish",
        "ff_herring",
        "ff_red_herring",
    };

    abstract void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks);
}
