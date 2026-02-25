package net.yirmiri.fishy_fiesta.event;

import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.BasicItemListing;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;
import net.neoforged.neoforge.event.village.WandererTradesEvent;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

import java.util.List;

@EventBusSubscriber(modid = FishyFiesta.MOD_ID)
public class FFEvents {

    @SubscribeEvent
    public static void onVillagerTrades(VillagerTradesEvent event) {
        if (event.getType() == VillagerProfession.FISHERMAN) {
            //LEVEL 4
            event.getTrades().get(4).add(new BasicItemListing(
                    new ItemStack(Items.EMERALD, 8), new ItemStack(FFBlocks.TROPICAL_FISH_ROE.get(), 1), 3, 30, 0.05F));

            event.getTrades().get(4).add(new BasicItemListing(
                    new ItemStack(Items.EMERALD, 8), new ItemStack(FFBlocks.TETRA_ROE.get(), 1), 3, 30, 0.05F));

            event.getTrades().get(4).add(new BasicItemListing(
                    new ItemStack(Items.EMERALD, 8), new ItemStack(FFBlocks.RED_SNAPPER_ROE.get(), 1), 3, 30, 0.05F));

            //LEVEL 5
            event.getTrades().get(5).add(new BasicItemListing(
                    new ItemStack(Items.EMERALD, 52), new ItemStack(FFItems.EMERALD_HOOK.get(), 1), 3, 30, 0.05F));
        }
    }

    @SubscribeEvent
    public static void onWandererTrades(WandererTradesEvent event) {
        List<VillagerTrades.ItemListing> trade = event.getGenericTrades();
        List<VillagerTrades.ItemListing> rareTrade = event.getRareTrades();

        trade.add(new BasicItemListing(
                new ItemStack(Items.EMERALD, 8), new ItemStack(FFBlocks.CARBONFIN_ROE.get(), 1), 3, 30, 0.05F));

        trade.add(new BasicItemListing(
                new ItemStack(Items.EMERALD, 8), new ItemStack(FFBlocks.AMEFISH_ROE.get(), 1), 3, 30, 0.05F));

        rareTrade.add(new BasicItemListing(
                new ItemStack(Items.EMERALD, 16), new ItemStack(FFItems.EMERALD_HOOK.get(), 1), 3, 30, 0.05F));
    }
}
