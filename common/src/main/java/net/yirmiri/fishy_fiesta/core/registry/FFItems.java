package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.Services;
import net.minecraft.world.item.Item;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.item.CrownItem;
import net.yirmiri.fishy_fiesta.common.util.FFProperties;

import java.util.function.Supplier;

public class FFItems {
    //MISC
    public static final Supplier<Item> CROWN = register("crown", () -> new CrownItem(FFProperties.ItemP.GENERIC_UNSTACKABLE));

    public static Supplier<Item> register(String id, Supplier<Item> supplier) {
        return Services.REGISTRY.registerItem(FishyFiesta.MOD_ID, id, supplier);
    }

    public static void loadItems() {
    }
}
