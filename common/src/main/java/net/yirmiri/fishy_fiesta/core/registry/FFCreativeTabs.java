package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.Services;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.yirmiri.fishy_fiesta.FishyFiesta;

import java.util.function.Supplier;

public class FFCreativeTabs {

    public static final Supplier<CreativeModeTab> FISHY_FIESTA = Services.REGISTRY.registerCreativeModeTab(
            FishyFiesta.MOD_ID, "fishy_fiesta", () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                    .title(Component.translatable("itemgroup.fishy_fiesta"))
                    .icon(() -> new ItemStack(FFItems.CROWN.get()))
                    .displayItems((displayParameters, entry) -> {
                        //RIVER ROCKS
                        entry.accept(FFBlocks.RIVER_ROCKS.get());
                        entry.accept(FFBlocks.getDyedRiverRocks(DyeColor.WHITE.getId()).get());
                        entry.accept(FFBlocks.getDyedRiverRocks(DyeColor.LIGHT_GRAY.getId()).get());
                        entry.accept(FFBlocks.getDyedRiverRocks(DyeColor.GRAY.getId()).get());
                        entry.accept(FFBlocks.getDyedRiverRocks(DyeColor.BLACK.getId()).get());
                        entry.accept(FFBlocks.getDyedRiverRocks(DyeColor.BROWN.getId()).get());
                        entry.accept(FFBlocks.getDyedRiverRocks(DyeColor.RED.getId()).get());
                        entry.accept(FFBlocks.getDyedRiverRocks(DyeColor.ORANGE.getId()).get());
                        entry.accept(FFBlocks.getDyedRiverRocks(DyeColor.YELLOW.getId()).get());
                        entry.accept(FFBlocks.getDyedRiverRocks(DyeColor.LIME.getId()).get());
                        entry.accept(FFBlocks.getDyedRiverRocks(DyeColor.GREEN.getId()).get());
                        entry.accept(FFBlocks.getDyedRiverRocks(DyeColor.CYAN.getId()).get());
                        entry.accept(FFBlocks.getDyedRiverRocks(DyeColor.LIGHT_BLUE.getId()).get());
                        entry.accept(FFBlocks.getDyedRiverRocks(DyeColor.BLUE.getId()).get());
                        entry.accept(FFBlocks.getDyedRiverRocks(DyeColor.PURPLE.getId()).get());
                        entry.accept(FFBlocks.getDyedRiverRocks(DyeColor.MAGENTA.getId()).get());
                        entry.accept(FFBlocks.getDyedRiverRocks(DyeColor.PINK.getId()).get());

                        //MISC
                        entry.accept(FFItems.CROWN.get());
                    }).build());

    public static void loadItemGroups() {
    }
}