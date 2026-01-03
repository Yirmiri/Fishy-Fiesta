package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.yirmiri.fishy_fiesta.FishyFiesta;

import java.util.function.Supplier;

public class FFCreativeTabs {

    public static final Supplier<CreativeModeTab> FISHY_FIESTA = RLServices.REGISTRY.registerCreativeModeTab(
            FishyFiesta.MOD_ID, "fishy_fiesta", () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                    .title(Component.translatable("itemgroup.fishy_fiesta"))
                    .icon(() -> new ItemStack(FFItems.IRON_HOOK.get()))
                    .displayItems((displayParameters, entry) -> {
                        //FISHING HOOKS
                        entry.accept(FFItems.IRON_HOOK.get());
                        entry.accept(FFItems.GOLDEN_HOOK.get());

                        //FISH
                        entry.accept(FFItems.MACKEREL.get());
                        entry.accept(FFItems.COOKED_MACKEREL.get());
                        entry.accept(FFItems.MACKEREL_BUCKET.get());
                        entry.accept(FFItems.MACKEREL_SPAWN_EGG.get());

                        entry.accept(FFItems.GOLDFISH.get());
                        entry.accept(FFItems.GOLDFISH_BUCKET.get());
                        entry.accept(FFItems.GOLDFISH_SPAWN_EGG.get());

                        entry.accept(FFItems.SACABAMBASPIS.get());
                        entry.accept(FFItems.SACABAMBASPIS_BUCKET.get());
                        entry.accept(FFItems.SACABAMBASPIS_SPAWN_EGG.get());

                        //PEARL
                        entry.accept(FFItems.SILVER_PEARL.get());
                        entry.accept(FFItems.MURKY_PEARL.get());
                        entry.accept(FFItems.ROSE_PEARL.get());

                        entry.accept(FFBlocks.SILVER_PEARL_BLOCK.get());
                        entry.accept(FFBlocks.MURKY_PEARL_BLOCK.get());
                        entry.accept(FFBlocks.ROSE_PEARL_BLOCK.get());

                        entry.accept(FFBlocks.SILVER_PEARL_LANTERN.get());
                        entry.accept(FFBlocks.MURKY_PEARL_LANTERN.get());
                        entry.accept(FFBlocks.ROSE_PEARL_LANTERN.get());

                        entry.accept(FFBlocks.SILVER_ENAMELED_GLASS.get());
                        entry.accept(FFBlocks.MURKY_ENAMELED_GLASS.get());
                        entry.accept(FFBlocks.ROSE_ENAMELED_GLASS.get());

                        //COLLECTABLES
                        entry.accept(FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE.get());
                        entry.accept(FFItems.MEANDER_BANNER_PATTERN.get());

                        //MISC
                        entry.accept(FFBlocks.CLAM.get());
                        entry.accept(FFBlocks.BLUEPETRA_STATUE.get());
                        entry.accept(FFItems.CROWN.get());

                        entry.accept(FFBlocks.DUNE_SAND.get());
                        entry.accept(FFBlocks.DUNE_SAND_LAYER.get());
                        entry.accept(FFBlocks.MOSSY_SANDSTONE.get());
                        entry.accept(FFBlocks.MOSSY_CHISELED_SANDSTONE.get());

                        entry.accept(FFBlocks.RED_MOSSY_COBBLESTONE.get());
                        entry.accept(FFBlocks.RED_MOSSY_COBBLESTONE_STAIRS.get());
                        entry.accept(FFBlocks.RED_MOSSY_COBBLESTONE_SLAB.get());
                        entry.accept(FFBlocks.RED_MOSSY_COBBLESTONE_WALL.get());
                        entry.accept(FFBlocks.RED_MOSSY_STONE_BRICKS.get());
                        entry.accept(FFBlocks.RED_MOSSY_STONE_BRICK_STAIRS.get());
                        entry.accept(FFBlocks.RED_MOSSY_STONE_BRICK_SLAB.get());
                        entry.accept(FFBlocks.INFESTED_RED_MOSSY_STONE_BRICKS.get());

                        //NATURE
                        entry.accept(FFBlocks.RED_MOSS_BLOCK.get());
                        entry.accept(FFBlocks.RED_MOSS_CARPET.get());
                        entry.accept(FFBlocks.RED_KELP.get());
                        entry.accept(FFBlocks.RED_SEAGRASS.get());
                        entry.accept(FFBlocks.DEAD_SEAGRASS.get());

                        //BLUEPETRA
                        entry.accept(FFBlocks.BLUEPETRA.get());
                        entry.accept(FFBlocks.BLUEPETRA_STAIRS.get());
                        entry.accept(FFBlocks.BLUEPETRA_SLAB.get());
                        entry.accept(FFBlocks.BLUEPETRA_WALL.get());

                        entry.accept(FFBlocks.POLISHED_BLUEPETRA.get());
                        entry.accept(FFBlocks.POLISHED_BLUEPETRA_STAIRS.get());
                        entry.accept(FFBlocks.POLISHED_BLUEPETRA_SLAB.get());
                        entry.accept(FFBlocks.POLISHED_BLUEPETRA_WALL.get());

                        entry.accept(FFBlocks.BLUEPETRA_BRICKS.get());
                        entry.accept(FFBlocks.CRACKED_BLUEPETRA_BRICKS.get());
                        entry.accept(FFBlocks.BLUEPETRA_BRICK_STAIRS.get());
                        entry.accept(FFBlocks.BLUEPETRA_BRICK_SLAB.get());
                        entry.accept(FFBlocks.BLUEPETRA_BRICK_WALL.get());

                        //THERMALSLATE
                        entry.accept(FFBlocks.COLD_THERMOSLATE.get());
                        entry.accept(FFBlocks.COLD_THERMOSLATE_STAIRS.get());
                        entry.accept(FFBlocks.COLD_THERMOSLATE_SLAB.get());
                        entry.accept(FFBlocks.COLD_THERMOSLATE_WALL.get());
                        entry.accept(FFBlocks.COLD_THERMOSLATE_VENT.get());

                        entry.accept(FFBlocks.COLD_THERMOSLATE_BRICKS.get());
                        entry.accept(FFBlocks.COLD_THERMOSLATE_BRICK_STAIRS.get());
                        entry.accept(FFBlocks.COLD_THERMOSLATE_BRICK_SLAB.get());
                        entry.accept(FFBlocks.COLD_THERMOSLATE_BRICK_WALL.get());

                        entry.accept(FFBlocks.WARM_THERMOSLATE.get());
                        entry.accept(FFBlocks.WARM_THERMOSLATE_STAIRS.get());
                        entry.accept(FFBlocks.WARM_THERMOSLATE_SLAB.get());
                        entry.accept(FFBlocks.WARM_THERMOSLATE_WALL.get());
                        entry.accept(FFBlocks.WARM_THERMOSLATE_VENT.get());

                        entry.accept(FFBlocks.WARM_THERMOSLATE_BRICKS.get());
                        entry.accept(FFBlocks.WARM_THERMOSLATE_BRICK_STAIRS.get());
                        entry.accept(FFBlocks.WARM_THERMOSLATE_BRICK_SLAB.get());
                        entry.accept(FFBlocks.WARM_THERMOSLATE_BRICK_WALL.get());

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
                    }).build());

    public static void loadItemGroups() {
    }
}