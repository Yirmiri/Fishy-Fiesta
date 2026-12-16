package net.yirmiri.fishy_fiesta.core.init;

import com.google.common.collect.ImmutableMap;
import net.azurune.runiclib.core.library.misc.RLTrade;
import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.entity.npc.VillagerType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

import java.util.Optional;

public class FFTrades {
    public static void load() {
        fisherman();
        wanderer();
    }

    private static void fisherman() {
        //ROE
        int emeralds = 8;
        int level = 4;
//        add(VillagerProfession.FISHERMAN, level, (entity, random) -> new MerchantOffer(
//                new ItemCost(Items.EMERALD, emeralds),
//                Optional.empty(),
//                new ItemStack(FFBlocks.TROPICAL_FISH_ROE.get(), 1),
//                3,
//                30,
//                RLTrade.LOW_MULT)
//        );
//        add(VillagerProfession.FISHERMAN, level, (entity, random) -> new MerchantOffer(
//                new ItemCost(Items.EMERALD, emeralds),
//                Optional.empty(),
//                new ItemStack(FFBlocks.TETRA_ROE.get(), 1),
//                3,
//                30,
//                RLTrade.LOW_MULT)
//        );
//        add(VillagerProfession.FISHERMAN, level, (entity, random) -> new MerchantOffer(
//                new ItemCost(Items.EMERALD, emeralds),
//                Optional.empty(),
//                new ItemStack(FFBlocks.RED_SNAPPER_ROE.get(), 1),
//                3,
//                30,
//                RLTrade.LOW_MULT)
//        );

        //Fish + Cooking
        add(VillagerProfession.FISHERMAN, 1, (entity, random) -> new MerchantOffer(
                new ItemCost(Items.EMERALD, 1),
                Optional.of(new ItemCost(FFItems.MACKEREL.get(), 6)),
                new ItemStack(FFItems.COOKED_MACKEREL.get(), 6),
                16,
                1,
                RLTrade.LOW_MULT)
        );
        add(VillagerProfession.FISHERMAN, 2, (entity, random) -> new MerchantOffer(
                new ItemCost(FFItems.MACKEREL.get(), 15),
                Optional.empty(),
                new ItemStack(Items.EMERALD, 1),
                16,
                10,
                RLTrade.LOW_MULT)
        );
    }

    private static void wanderer() {
        int emeralds = 8;

//        add(false, (entity, random) -> new MerchantOffer(
//                new ItemCost(Items.EMERALD, emeralds),
//                Optional.empty(),
//                new ItemStack(FFBlocks.CARBONFIN_ROE.get(), 1),
//                3,
//                30,
//                RLTrade.LOW_MULT)
//        );
//
//        add(false, (entity, random) -> new MerchantOffer(
//                new ItemCost(Items.EMERALD, emeralds),
//                Optional.empty(),
//                new ItemStack(FFBlocks.AMEFISH_ROE.get(), 1),
//                3,
//                30,
//                RLTrade.LOW_MULT)
//        );
    }

    private static void add(VillagerProfession prof, int level, VillagerTrades.ItemListing offer) { RLServices.REGISTRY.registerVillagerTrade(() -> new RLTrade.Profession(prof, level, offer)); }
    private static void add(boolean isRare, VillagerTrades.ItemListing offer) { RLServices.REGISTRY.registerWanderingTrade(() -> new RLTrade.Wandering(isRare, offer)); }
}