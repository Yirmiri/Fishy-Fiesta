package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.library.misc.RLTrade;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;

import java.util.Optional;

public class FFTrades {
    public static void load() {
        fisherman();
        wanderer();
    }

    private static void fisherman() {
        int emeralds = 8;
        int level = 4;

        RLTrade.professionTrade(VillagerProfession.FISHERMAN, level, (entity, random) -> new MerchantOffer(
                new ItemCost(Items.EMERALD, emeralds),
                Optional.empty(),
                new ItemStack(FFBlocks.TROPICAL_FISH_ROE.get(), 1),
                3,
                30,
                RLTrade.LOW_MULT)
        );

        RLTrade.professionTrade(VillagerProfession.FISHERMAN, level, (entity, random) -> new MerchantOffer(
                new ItemCost(Items.EMERALD, emeralds),
                Optional.empty(),
                new ItemStack(FFBlocks.TETRA_ROE.get(), 1),
                3,
                30,
                RLTrade.LOW_MULT)
        );

        RLTrade.professionTrade(VillagerProfession.FISHERMAN, level, (entity, random) -> new MerchantOffer(
                new ItemCost(Items.EMERALD, emeralds),
                Optional.empty(),
                new ItemStack(FFBlocks.RED_SNAPPER_ROE.get(), 1),
                3,
                30,
                RLTrade.LOW_MULT)
        );
    }

    private static void wanderer() {
        int emeralds = 8;

        RLTrade.wanderingTrade(false, (entity, random) -> new MerchantOffer(
                new ItemCost(Items.EMERALD, emeralds),
                Optional.empty(),
                new ItemStack(FFBlocks.CARBONFIN_ROE.get(), 1),
                3,
                30,
                RLTrade.LOW_MULT)
        );

        RLTrade.wanderingTrade(false, (entity, random) -> new MerchantOffer(
                new ItemCost(Items.EMERALD, emeralds),
                Optional.empty(),
                new ItemStack(FFBlocks.AMEFISH_ROE.get(), 1),
                3,
                30,
                RLTrade.LOW_MULT)
        );
    }
}