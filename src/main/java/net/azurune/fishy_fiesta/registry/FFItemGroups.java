package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class FFItemGroups {
    public static ItemGroup FEESH = Registry.register(Registries.ITEM_GROUP, Identifier.of(FishyFiesta.MOD_ID, "feesh"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.feesh"))
                    .icon(() -> new ItemStack(FFItems.MACKEREL)).entries((displayContext, entries) -> {
                        entries.add(FFItems.MACKEREL);
                        entries.add(FFItems.COOKED_MACKEREL);

                        entries.add(FFBlocks.MOSSY_FISHING_CRATE);
                        entries.add(FFBlocks.FISHING_CRATE);
                        entries.add(FFBlocks.CHAINED_FISHING_CRATE);
                        entries.add(FFBlocks.CRATE);
                    }).build());
    public static void registerItemGroups () {

    }
}
