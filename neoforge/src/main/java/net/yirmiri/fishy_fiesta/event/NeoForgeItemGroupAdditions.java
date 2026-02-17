package net.yirmiri.fishy_fiesta.event;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

public class NeoForgeItemGroupAdditions {

    public static void buildCreativeTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.OP_BLOCKS && event.hasPermissions()) {
            putItemAfter(event, Items.DEBUG_STICK, FFItems.CREATIVE_HOOK.get());
        }
    }

    private static void putItemAfter(BuildCreativeModeTabContentsEvent event, Item itemBefore, Item itemAfter) {
        event.insertAfter(itemBefore.getDefaultInstance(),
                itemAfter.getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
    }
}