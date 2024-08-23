package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.client.render.RenderLayer;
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

                        for (String string : FFBlocks.CRATE_TYPES) {
                            entries.add(FFBlocks.FISHING_CRATES.get("mossy_" + string + "_fishing_crate"));
                            entries.add(FFBlocks.FISHING_CRATES.get(string + "_fishing_crate"));
                            entries.add(FFBlocks.FISHING_CRATES.get("chained_" + string + "_fishing_crate"));
                            entries.add(FFBlocks.CRATES.get(string + "_crate"));
                        }
                        entries.add(FFItems.SILVER_PEARL);
                        entries.add(FFBlocks.SILVER_PEARL_BLOCK);
                        entries.add(FFBlocks.SILVER_PEARL_LANTERN);
                        entries.add(FFItems.MURKY_PEARL);
                        entries.add(FFBlocks.MURKY_PEARL_BLOCK);
                        entries.add(FFBlocks.MURKY_PEARL_LANTERN);
                        entries.add(FFItems.ROSE_PEARL);
                        entries.add(FFBlocks.ROSE_PEARL_BLOCK);
                        entries.add(FFBlocks.ROSE_PEARL_LANTERN);
                    }).build());
    public static void registerItemGroups () {

    }
}
