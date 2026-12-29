package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.util.FFSeasonalEvents;

import java.util.function.Supplier;

public class FFCreativeTabs {

    public static final Supplier<CreativeModeTab> FISHY_FIESTA = RLServices.REGISTRY.registerCreativeModeTab(
            FishyFiesta.MOD_ID, "fishy_fiesta", () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                    .title(Component.translatable("itemgroup.fishy_fiesta"))
                    .icon(() -> new ItemStack(FFItems.ICON_ITEM.get()))
                    .displayItems((displayParameters, entry) -> {
                        //HOOKS
                        entry.accept(FFItems.IRON_HOOK.get());
                        entry.accept(FFItems.COPPER_HOOK.get());
                        entry.accept(FFItems.GOLDEN_HOOK.get());
                        entry.accept(FFItems.ILMENITE_HOOK.get());
                        entry.accept(FFItems.EMERALD_HOOK.get());
                        //entry.accept(FFItems.OBSIDIAN_HOOK.get());
                        entry.accept(FFItems.PEARL_HOOK.get());
                        entry.accept(FFItems.STEELTIDE_HOOK.get());
                        entry.accept(FFItems.ANTIQUE_HOOK.get());

                        //IMPORTANT BLOCKS
                        //entry.accept(FFBlocks.ANGLING_TABLE.get());
                        entry.accept(FFBlocks.FISH_PLAQUE.get());

                        entry.accept(FFBlocks.CRATE.get());
                        entry.accept(FFBlocks.MOSSY_CRATE.get());
                        entry.accept(FFBlocks.CHAINED_CRATE.get());

                        entry.accept(FFBlocks.METAL_CRATE.get());
                        entry.accept(FFBlocks.MOSSY_METAL_CRATE.get());
                        entry.accept(FFBlocks.CHAINED_METAL_CRATE.get());

                        //entry.accept(FFBlocks.RUSTY_CRATE.get());
                        //entry.accept(FFBlocks.MOSSY_RUSTY_CRATE.get());
                        //entry.accept(FFBlocks.CHAINED_RUSTY_CRATE.get());

                        //TREASURE
                        entry.accept(FFItems.STEELTIDE_MATTOCK.get());
                        entry.accept(FFItems.CROWN.get());

                        entry.accept(FFItems.MUSIC_DISC_CHA.get());
                        //entry.accept(FFItems.MUSIC_DISC_PROPEL.get());
                        entry.accept(FFItems.MUSIC_DISC_PUFFER.get());

                        entry.accept(FFItems.VENTO_MOLDING_TEMPLATE.get());
                        entry.accept(FFItems.CLOCKWORK_MOLDING_TEMPLATE.get());
                        entry.accept(FFItems.ANCHOR_MOLDING_TEMPLATE.get());
                        entry.accept(FFItems.SHARP_MOLDING_TEMPLATE.get());
                        entry.accept(FFItems.RADIANT_MOLDING_TEMPLATE.get());

                        entry.accept(FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE.get());
                        entry.accept(FFItems.REEF_ARMOR_TRIM_SMITHING_TEMPLATE.get());
                        entry.accept(FFItems.SELENE_ARMOR_TRIM_SMITHING_TEMPLATE.get());

                        entry.accept(FFItems.WAVETIDE_POTTERY_SHERD.get());
                        entry.accept(FFItems.CELESTIAL_POTTERY_SHERD.get());

                        entry.accept(FFItems.MEANDER_BANNER_PATTERN.get());
                        entry.accept(FFItems.UNIVERSE_BANNER_PATTERN.get());
                        entry.accept(FFItems.LUNARY_BANNER_PATTERN.get());

                        if (FFSeasonalEvents.isAprilFools()) { entry.accept(FFItems.GET_BAITED.get()); }

                        entry.accept(FFBlocks.PINEAPPLE.get());
                        entry.accept(FFBlocks.PINEAPPLE_CROWN.get());
                        entry.accept(FFItems.PINEAPPLE_SLICE.get());

                        entry.accept(FFBlocks.PUFFER_BLOCK.get());

                        entry.accept(FFItems.MESSAGE_IN_A_BOTTLE.get());

                        //MISC ENTITIES
                        //entry.accept(FFItems.SEA_OTTER_SPAWN_EGG.get());

                        //entry.accept(FFItems.SEA_URCHIN_BUCKET.get());
                        //entry.accept(FFItems.SEA_URCHIN_SPAWN_EGG.get());

                        //FISH
                        entry.accept(FFItems.MACKEREL.get());
                        entry.accept(FFItems.COOKED_MACKEREL.get());
                        entry.accept(FFItems.MACKEREL_BUCKET.get());
                        entry.accept(FFItems.MACKEREL_SPAWN_EGG.get());

                        entry.accept(FFItems.GOLDFISH.get());
                        entry.accept(FFItems.COOKED_GOLDFISH.get());
                        entry.accept(FFItems.GOLDFISH_BUCKET.get());
                        entry.accept(FFItems.GOLDFISH_SPAWN_EGG.get());

                        entry.accept(FFItems.BASS.get());
                        entry.accept(FFItems.COOKED_BASS.get());
                        entry.accept(FFItems.BASS_BUCKET.get());
                        entry.accept(FFItems.BASS_SPAWN_EGG.get());

                        entry.accept(FFItems.CARP.get());
                        entry.accept(FFItems.COOKED_CARP.get());
                        entry.accept(FFItems.CARP_BUCKET.get());
                        entry.accept(FFItems.CARP_SPAWN_EGG.get());

                        entry.accept(FFItems.RAINBOW_TROUT.get());
                        entry.accept(FFItems.RAINBOW_TROUT_BUCKET.get());
                        entry.accept(FFItems.RAINBOW_TROUT_SPAWN_EGG.get());

                        entry.accept(FFItems.BLUEGILL.get());
                        entry.accept(FFItems.COOKED_BLUEGILL.get());
                        entry.accept(FFItems.BLUEGILL_BUCKET.get());
                        entry.accept(FFItems.BLUEGILL_SPAWN_EGG.get());

                        entry.accept(FFItems.HERRING.get());
                        entry.accept(FFItems.COOKED_HERRING.get());
                        entry.accept(FFItems.HERRING_BUCKET.get());
                        entry.accept(FFItems.HERRING_SPAWN_EGG.get());

                        if (FFSeasonalEvents.isAprilFools()) {
                            entry.accept(FFItems.RED_HERRING.get());
                            entry.accept(FFItems.RED_HERRING_BUCKET.get());
                            entry.accept(FFItems.RED_HERRING_SPAWN_EGG.get());
                        }

                        entry.accept(FFItems.RED_SNAPPER.get());
                        entry.accept(FFItems.COOKED_RED_SNAPPER.get());
                        entry.accept(FFItems.RED_SNAPPER_BUCKET.get());
                        entry.accept(FFItems.RED_SNAPPER_SPAWN_EGG.get());

                        entry.accept(FFItems.TILAPIA.get());
                        entry.accept(FFItems.COOKED_TILAPIA.get());
                        entry.accept(FFItems.TILAPIA_BUCKET.get());
                        entry.accept(FFItems.TILAPIA_SPAWN_EGG.get());

                        entry.accept(FFItems.PARROTFISH.get());
                        entry.accept(FFItems.PARROTFISH_BUCKET.get());
                        entry.accept(FFItems.PARROTFISH_SPAWN_EGG.get());

//                        entry.accept(FFItems.SWORDFISH.get());
//                        entry.accept(FFItems.SWORDFISH_BUCKET.get());
//                        entry.accept(FFItems.SWORDFISH_SPAWN_EGG.get());

                        entry.accept(FFItems.TETRA.get());
                        entry.accept(FFItems.COOKED_TETRA.get());
                        entry.accept(FFItems.TETRA_BUCKET.get());
                        entry.accept(FFItems.TETRA_SPAWN_EGG.get());

                        entry.accept(FFItems.OARFISH_SPAWN_EGG.get());

                        entry.accept(FFItems.RAZORBACK.get());
                        entry.accept(FFItems.COOKED_RAZORBACK.get());
                        entry.accept(FFItems.RAZORBACK_BUCKET.get());
                        entry.accept(FFItems.RAZORBACK_SPAWN_EGG.get());

                        entry.accept(FFItems.SANDFISH.get());
                        entry.accept(FFItems.COOKED_SANDFISH.get());
                        entry.accept(FFItems.SANDFISH_BUCKET.get());
                        entry.accept(FFItems.SANDFISH_SPAWN_EGG.get());

                        entry.accept(FFItems.FUR_BEARING_TROUT.get());
                        entry.accept(FFItems.COOKED_FUR_BEARING_TROUT.get());
                        entry.accept(FFItems.FUR_BEARING_TROUT_BUCKET.get());
                        entry.accept(FFItems.FUR_BEARING_TROUT_SPAWN_EGG.get());

                        //SACABAMBASPIS
                        entry.accept(FFItems.SACABAMBASPIS.get());
                        entry.accept(FFItems.COOKED_SACABAMBASPIS.get());
                        entry.accept(FFItems.SACABAMBASPIS_BUCKET.get());
                        entry.accept(FFItems.SACABAMBASPIS_SPAWN_EGG.get());

                        //UNDERGROUND FISH
                        entry.accept(FFItems.SILVER_FISH.get());
                        entry.accept(FFItems.COOKED_SILVER_FISH.get());
                        entry.accept(FFItems.SILVER_FISH_BUCKET.get());
                        entry.accept(FFItems.SILVER_FISH_SPAWN_EGG.get());

                        entry.accept(FFItems.CARBONFIN.get());
                        entry.accept(FFItems.CARBONFIN_BUCKET.get());
                        entry.accept(FFItems.CARBONFIN_SPAWN_EGG.get());

                        entry.accept(FFItems.AMEFISH.get());
                        entry.accept(FFItems.AMEFISH_BUCKET.get());
                        entry.accept(FFItems.AMEFISH_SPAWN_EGG.get());

                        entry.accept(FFItems.SLIMEFISH.get());
                        entry.accept(FFItems.SLIMEFISH_BUCKET.get());
                        entry.accept(FFItems.SLIMEFISH_SPAWN_EGG.get());

                        entry.accept(FFItems.CROWNFISH.get());
                        entry.accept(FFItems.CROWNFISH_BUCKET.get());
                        entry.accept(FFItems.CROWNFISH_SPAWN_EGG.get());

                        //SKY FISH
                        entry.accept(FFItems.STRATUSPAWN.get());
                        entry.accept(FFItems.STRATUSPAWN_BUCKET.get());
                        entry.accept(FFItems.STRATUSPAWN_SPAWN_EGG.get());

                        entry.accept(FFItems.CUMULONIMBASS.get());
                        entry.accept(FFItems.CUMULONIMBASS_BUCKET.get());
                        entry.accept(FFItems.CUMULONIMBASS_SPAWN_EGG.get());

                        //NETHER FISH
                        //entry.accept(FFItems.BONE_FISH.get());
                        //entry.accept(FFItems.KINDLEFIN.get());
                        //entry.accept(FFItems.QUARTZFIN.get());

                        //entry.accept(FFItems.MAGMAFIN.get());
                        //entry.accept(FFItems.MAGMAFIN_BUCKET.get());
                        //entry.accept(FFItems.MAGMAFIN_SPAWN_EGG.get());

                        //entry.accept(FFItems.ANIMA_SOLA.get());

                        //ROE
//                        entry.accept(FFBlocks.COD_ROE.get());
//                        entry.accept(FFBlocks.SALMON_ROE.get());
//                        entry.accept(FFBlocks.TROPICAL_FISH_ROE.get());
//                        entry.accept(FFBlocks.PUFFERFISH_ROE.get());
//
//                        entry.accept(FFBlocks.MACKEREL_ROE.get());
//                        entry.accept(FFBlocks.GOLDFISH_ROE.get());
//                        entry.accept(FFBlocks.BASS_ROE.get());
//                        entry.accept(FFBlocks.CARP_ROE.get());
//                        entry.accept(FFBlocks.HERRING_ROE.get());
//                        entry.accept(FFBlocks.RED_SNAPPER_ROE.get());
//                        entry.accept(FFBlocks.TILAPIA_ROE.get());
//                        entry.accept(FFBlocks.TETRA_ROE.get());
//                        entry.accept(FFBlocks.SANDFISH_ROE.get());
//                        entry.accept(FFBlocks.FUR_BEARING_TROUT_ROE.get());

                        entry.accept(FFBlocks.SACABAMBASPIS_ROE.get());

//                        entry.accept(FFBlocks.SILVER_FISH_ROE.get());
//                        entry.accept(FFBlocks.CARBONFIN_ROE.get());
//                        entry.accept(FFBlocks.AMEFISH_ROE.get());
//                        entry.accept(FFBlocks.SLIMEFISH_ROE.get());
//
//                        entry.accept(FFBlocks.STRATUSPAWN_ROE.get());
//                        entry.accept(FFBlocks.CUMULONIMBASS_ROE.get());
//
//                        entry.accept(FFBlocks.MAGMAFIN_ROE.get());

                        //ILMENITE
                        entry.accept(FFBlocks.ILMENITE_ORE.get());
                        entry.accept(FFItems.RAW_ILMENITE.get());
                        entry.accept(FFBlocks.RAW_ILMENITE_BLOCK.get());
                        entry.accept(FFItems.ILMENITE_INGOT.get());
                        entry.accept(FFItems.ILMENITE_NUGGET.get());

                        entry.accept(FFBlocks.ILMENITE_BLOCK.get());
                        entry.accept(FFBlocks.CUT_ILMENITE.get());
                        entry.accept(FFBlocks.CUT_ILMENITE_STAIRS.get());
                        entry.accept(FFBlocks.CUT_ILMENITE_SLAB.get());
                        entry.accept(FFBlocks.ILMENITE_BRICKS.get());
                        entry.accept(FFBlocks.ILMENITE_BRICK_STAIRS.get());
                        entry.accept(FFBlocks.ILMENITE_BRICK_SLAB.get());
                        entry.accept(FFBlocks.ILMENITE_TILES.get());
                        entry.accept(FFBlocks.ILMENITE_TILE_STAIRS.get());
                        entry.accept(FFBlocks.ILMENITE_TILE_SLAB.get());

                        entry.accept(FFBlocks.CHISELED_ILMENITE.get());
                        entry.accept(FFBlocks.ILMENITE_PILLAR.get());
                        entry.accept(FFBlocks.ILMENITE_LAMP.get());
                        entry.accept(FFBlocks.ILMENITE_GRATE.get());
                        entry.accept(FFBlocks.BOLSTERED_SCAFFOLDING.get());
                        entry.accept(FFBlocks.ILMENITE_LADDER.get());
                        entry.accept(FFBlocks.ILMENITE_BARS.get());
                        entry.accept(FFBlocks.ILMENITE_CHAIN.get());
                        entry.accept(FFBlocks.ILMENITE_DOOR.get());
                        entry.accept(FFBlocks.ILMENITE_TRAPDOOR.get());

                        entry.accept(FFBlocks.PERCEPTIVE_PRESSURE_PLATE.get());
                        entry.accept(FFBlocks.VALVE.get());

                        entry.accept(FFItems.MOON_DIAL.get());

                        entry.accept(FFItems.ILMENITE_SWORD.get());
                        entry.accept(FFItems.ILMENITE_PICKAXE.get());
                        entry.accept(FFItems.ILMENITE_AXE.get());
                        entry.accept(FFItems.ILMENITE_SHOVEL.get());
                        entry.accept(FFItems.ILMENITE_HOE.get());

//                        entry.accept(FFItems.ILMENITE_HELMET.get());
//                        entry.accept(FFItems.ILMENITE_CHESTPLATE.get());
//                        entry.accept(FFItems.ILMENITE_LEGGINGS.get());
                        entry.accept(FFItems.ILMENITE_BOOTS.get());

                        entry.accept(FFItems.ILMENITE_ARROW.get());

                        entry.accept(FFItems.ILMENITE_BUCKET.get());
                        ItemStack ilmeniteWaterBucket = new ItemStack(FFItems.ILMENITE_WATER_BUCKET.get()); ilmeniteWaterBucket.set(FFComponents.USES_LEFT.get(), 8); entry.accept(ilmeniteWaterBucket);
                        ItemStack ilmeniteLavaBucket = new ItemStack(FFItems.ILMENITE_LAVA_BUCKET.get()); ilmeniteLavaBucket.set(FFComponents.USES_LEFT.get(), 8); entry.accept(ilmeniteLavaBucket);
                        ItemStack ilmenitePowderSnowBucket = new ItemStack(FFItems.ILMENITE_POWDER_SNOW_BUCKET.get()); ilmenitePowderSnowBucket.set(FFComponents.USES_LEFT.get(), 8); entry.accept(ilmenitePowderSnowBucket);
                        ItemStack ilmeniteMilkBucket = new ItemStack(FFItems.ILMENITE_MILK_BUCKET.get()); ilmeniteMilkBucket.set(FFComponents.USES_LEFT.get(), 8); entry.accept(ilmeniteMilkBucket);

                        //PEARL
                        entry.accept(FFItems.SILVER_PEARL.get());
                        entry.accept(FFItems.MURKY_PEARL.get());
                        entry.accept(FFItems.ROSE_PEARL.get());

                        entry.accept(FFBlocks.SILVER_PEARL_BLOCK.get());
                        entry.accept(FFBlocks.MURKY_PEARL_BLOCK.get());
                        entry.accept(FFBlocks.ROSE_PEARL_BLOCK.get());

                        entry.accept(FFBlocks.SILVER_SEA_GLASS.get());
                        entry.accept(FFBlocks.MURKY_SEA_GLASS.get());
                        entry.accept(FFBlocks.ROSE_SEA_GLASS.get());

                        entry.accept(FFBlocks.SILVER_PEARL_LANTERN.get());
                        entry.accept(FFBlocks.MURKY_PEARL_LANTERN.get());
                        entry.accept(FFBlocks.ROSE_PEARL_LANTERN.get());

                        entry.accept(FFItems.SILVER_KEY.get());
                        entry.accept(FFItems.MURKY_KEY.get());
                        //entry.accept(FFItems.ROSE_KEY.get());

                        //NOVAJELLY
                        entry.accept(FFItems.NOVAJELLY_BUCKET.get());
                        entry.accept(FFItems.NOVAJELLY_SPAWN_EGG.get());

                        entry.accept(FFItems.NOVAJELLY.get());
                        entry.accept(FFItems.NOVAJELLY_TORCH.get());
                        entry.accept(FFBlocks.NOVAJELLY_CANDLE.get());

                        entry.accept(FFItems.NOVAJELLY_ARROW.get());

                        //entry.accept(FFBlocks.SHOCKER.get());
                        entry.accept(FFBlocks.DISTURBANCE_RAIL.get());

                        //MISC
                        entry.accept(FFBlocks.CLAM.get());
                        entry.accept(FFItems.COOKED_ROE.get());

                        entry.accept(FFBlocks.BARNACLES.get());
                        entry.accept(FFBlocks.DUNE_SAND.get());
                        entry.accept(FFBlocks.DUNE_SAND_LAYER.get());
                        entry.accept(FFBlocks.MOSSY_SANDSTONE.get());
                        entry.accept(FFBlocks.MOSSY_CHISELED_SANDSTONE.get());
                        entry.accept(FFBlocks.CLOUD_BLOCK.get());
                        entry.accept(FFBlocks.RAINY_CLOUD_BLOCK.get());
                        entry.accept(FFBlocks.STORMY_CLOUD_BLOCK.get());

                        //NATURAL
                        entry.accept(FFBlocks.SCARLET_ROTALA.get());
                        entry.accept(FFBlocks.BROMELIAD.get());
                        entry.accept(FFBlocks.VIOLA_BELLS.get());

                        //MUSHROOM FIELDS
                        //entry.accept(FFBlocks.MYCELIUM_INCLINATA.get());

                        //SCARLET SHALLOWS
//                        entry.accept(FFBlocks.SCARLET_MOSS_BLOCK.get());
//                        entry.accept(FFBlocks.SCARLET_MOSS_CARPET.get());
//                        entry.accept(FFBlocks.SCARLET_SEAGRASS.get());
//                        entry.accept(FFBlocks.SCARLET_KELP.get());

                        entry.accept(FFBlocks.PITCH_BLOCK.get());
                        entry.accept(FFBlocks.PITCH_BRICKS.get());
                        entry.accept(FFBlocks.PITCH_BRICK_STAIRS.get());
                        entry.accept(FFBlocks.PITCH_BRICK_SLAB.get());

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

                        //THERMOSLATE
                        entry.accept(FFBlocks.COLD_THERMOSLATE.get());
                        entry.accept(FFBlocks.COLD_THERMOSLATE_STAIRS.get());
                        entry.accept(FFBlocks.COLD_THERMOSLATE_SLAB.get());
                        entry.accept(FFBlocks.COLD_THERMOSLATE_WALL.get());

                        entry.accept(FFBlocks.COLD_THERMOSLATE_BRICKS.get());
                        entry.accept(FFBlocks.COLD_THERMOSLATE_BRICK_STAIRS.get());
                        entry.accept(FFBlocks.COLD_THERMOSLATE_BRICK_SLAB.get());
                        entry.accept(FFBlocks.COLD_THERMOSLATE_BRICK_WALL.get());

                        entry.accept(FFBlocks.COLD_THERMOSLATE_VENT.get());

                        entry.accept(FFBlocks.WARM_THERMOSLATE.get());
                        entry.accept(FFBlocks.WARM_THERMOSLATE_STAIRS.get());
                        entry.accept(FFBlocks.WARM_THERMOSLATE_SLAB.get());
                        entry.accept(FFBlocks.WARM_THERMOSLATE_WALL.get());

                        entry.accept(FFBlocks.WARM_THERMOSLATE_BRICKS.get());
                        entry.accept(FFBlocks.WARM_THERMOSLATE_BRICK_STAIRS.get());
                        entry.accept(FFBlocks.WARM_THERMOSLATE_BRICK_SLAB.get());
                        entry.accept(FFBlocks.WARM_THERMOSLATE_BRICK_WALL.get());

                        entry.accept(FFBlocks.WARM_THERMOSLATE_VENT.get());

                        //TETRITE
                        entry.accept(FFBlocks.CLEMENT_TETRITE.get());
                        entry.accept(FFBlocks.CLEMENT_TETRITE_STAIRS.get());
                        entry.accept(FFBlocks.CLEMENT_TETRITE_SLAB.get());
                        entry.accept(FFBlocks.CLEMENT_TETRITE_WALL.get());

                        entry.accept(FFBlocks.SMOOTH_CLEMENT_TETRITE.get());
                        entry.accept(FFBlocks.SMOOTH_CLEMENT_TETRITE_STAIRS.get());
                        entry.accept(FFBlocks.SMOOTH_CLEMENT_TETRITE_SLAB.get());

                        entry.accept(FFBlocks.TEPID_TETRITE.get());
                        entry.accept(FFBlocks.TEPID_TETRITE_STAIRS.get());
                        entry.accept(FFBlocks.TEPID_TETRITE_SLAB.get());
                        entry.accept(FFBlocks.TEPID_TETRITE_WALL.get());

                        entry.accept(FFBlocks.SMOOTH_TEPID_TETRITE.get());
                        entry.accept(FFBlocks.SMOOTH_TEPID_TETRITE_STAIRS.get());
                        entry.accept(FFBlocks.SMOOTH_TEPID_TETRITE_SLAB.get());

                        entry.accept(FFBlocks.ALGID_TETRITE.get());
                        entry.accept(FFBlocks.ALGID_TETRITE_STAIRS.get());
                        entry.accept(FFBlocks.ALGID_TETRITE_SLAB.get());
                        entry.accept(FFBlocks.ALGID_TETRITE_WALL.get());

                        entry.accept(FFBlocks.SMOOTH_ALGID_TETRITE.get());
                        entry.accept(FFBlocks.SMOOTH_ALGID_TETRITE_STAIRS.get());
                        entry.accept(FFBlocks.SMOOTH_ALGID_TETRITE_SLAB.get());

                        entry.accept(FFBlocks.MURKY_TETRITE.get());
                        entry.accept(FFBlocks.MURKY_TETRITE_STAIRS.get());
                        entry.accept(FFBlocks.MURKY_TETRITE_SLAB.get());
                        entry.accept(FFBlocks.MURKY_TETRITE_WALL.get());

                        entry.accept(FFBlocks.SMOOTH_MURKY_TETRITE.get());
                        entry.accept(FFBlocks.SMOOTH_MURKY_TETRITE_STAIRS.get());
                        entry.accept(FFBlocks.SMOOTH_MURKY_TETRITE_SLAB.get());

                        //SOLESTITE
                        entry.accept(FFItems.SOLESTITE_SHARD.get());

                        entry.accept(FFBlocks.SOLESTITE.get());
                        entry.accept(FFBlocks.SOLESTITE_STAIRS.get());
                        entry.accept(FFBlocks.SOLESTITE_SLAB.get());
                        entry.accept(FFBlocks.SOLESTITE_WALL.get());

                        entry.accept(FFBlocks.PRISTINE_SOLESTITE.get());
                        entry.accept(FFBlocks.PRISTINE_SOLESTITE_STAIRS.get());
                        entry.accept(FFBlocks.PRISTINE_SOLESTITE_SLAB.get());

                        entry.accept(FFBlocks.SOLESTITE_BRICKS.get());
                        entry.accept(FFBlocks.SOLESTITE_BRICK_STAIRS.get());
                        entry.accept(FFBlocks.SOLESTITE_BRICK_SLAB.get());

                        entry.accept(FFBlocks.SOLESTITE_TILES.get());
                        entry.accept(FFBlocks.SOLESTITE_TILE_STAIRS.get());
                        entry.accept(FFBlocks.SOLESTITE_TILE_SLAB.get());
                        entry.accept(FFBlocks.SOLESTITE_TILE_WALL.get());

                        entry.accept(FFBlocks.CHISELED_SOLESTITE.get());
                        //entry.accept(FFBlocks.SOLESTITE_PILLAR.get());
                        entry.accept(FFBlocks.SOL_LANTERN.get());

                        //DARK SOLESTITE
                        entry.accept(FFBlocks.DARK_SOLESTITE.get());
                        entry.accept(FFBlocks.DARK_SOLESTITE_STAIRS.get());
                        entry.accept(FFBlocks.DARK_SOLESTITE_SLAB.get());

                        entry.accept(FFBlocks.PRISTINE_DARK_SOLESTITE.get());
                        entry.accept(FFBlocks.PRISTINE_DARK_SOLESTITE_STAIRS.get());
                        entry.accept(FFBlocks.PRISTINE_DARK_SOLESTITE_SLAB.get());

                        entry.accept(FFBlocks.DARK_SOLESTITE_BRICKS.get());
                        entry.accept(FFBlocks.DARK_SOLESTITE_BRICK_STAIRS.get());
                        entry.accept(FFBlocks.DARK_SOLESTITE_BRICK_SLAB.get());

                        entry.accept(FFBlocks.DARK_SOLESTITE_TILES.get());
                        entry.accept(FFBlocks.DARK_SOLESTITE_TILE_STAIRS.get());
                        entry.accept(FFBlocks.DARK_SOLESTITE_TILE_SLAB.get());
                        entry.accept(FFBlocks.DARK_SOLESTITE_TILE_WALL.get());

                        entry.accept(FFBlocks.CHISELED_DARK_SOLESTITE.get());
                        //entry.accept(FFBlocks.DARK_SOLESTITE_PILLAR.get());
                        
                        //PRISMARINE
                        entry.accept(Items.PRISMARINE_SHARD);
                        entry.accept(Items.PRISMARINE_CRYSTALS);
                        
                        entry.accept(Blocks.PRISMARINE);
                        entry.accept(Blocks.PRISMARINE_STAIRS);
                        entry.accept(Blocks.PRISMARINE_SLAB);
                        entry.accept(Blocks.PRISMARINE_WALL);
                        
                        entry.accept(FFBlocks.PRISTINE_PRISMARINE.get());
                        entry.accept(FFBlocks.PRISTINE_PRISMARINE_STAIRS.get());
                        entry.accept(FFBlocks.PRISTINE_PRISMARINE_SLAB.get());

                        entry.accept(Blocks.PRISMARINE_BRICKS);
                        entry.accept(Blocks.PRISMARINE_BRICK_STAIRS);
                        entry.accept(Blocks.PRISMARINE_BRICK_SLAB);

                        entry.accept(FFBlocks.PRISMARINE_TILES.get());
                        entry.accept(FFBlocks.PRISMARINE_TILE_STAIRS.get());
                        entry.accept(FFBlocks.PRISMARINE_TILE_SLAB.get());
                        entry.accept(FFBlocks.PRISMARINE_TILE_WALL.get());

                        entry.accept(FFBlocks.CHISELED_PRISMARINE.get());
                        //entry.accept(FFBlocks.PRISMARINE_PILLAR.get());

                        entry.accept(Blocks.SEA_LANTERN);

                        //DARK PRISMARINE
                        entry.accept(Blocks.DARK_PRISMARINE);
                        entry.accept(Blocks.DARK_PRISMARINE_STAIRS);
                        entry.accept(Blocks.DARK_PRISMARINE_SLAB);

                        entry.accept(FFBlocks.PRISTINE_DARK_PRISMARINE.get());
                        entry.accept(FFBlocks.PRISTINE_DARK_PRISMARINE_STAIRS.get());
                        entry.accept(FFBlocks.PRISTINE_DARK_PRISMARINE_SLAB.get());

                        entry.accept(FFBlocks.DARK_PRISMARINE_BRICKS.get());
                        entry.accept(FFBlocks.DARK_PRISMARINE_BRICK_STAIRS.get());
                        entry.accept(FFBlocks.DARK_PRISMARINE_BRICK_SLAB.get());

                        entry.accept(FFBlocks.DARK_PRISMARINE_TILES.get());
                        entry.accept(FFBlocks.DARK_PRISMARINE_TILE_STAIRS.get());
                        entry.accept(FFBlocks.DARK_PRISMARINE_TILE_SLAB.get());
                        entry.accept(FFBlocks.DARK_PRISMARINE_TILE_WALL.get());

                        entry.accept(FFBlocks.CHISELED_DARK_PRISMARINE.get());
                        //entry.accept(FFBlocks.DARK_PRISMARINE_PILLAR.get());

                        //CORAL
                        entry.accept(FFBlocks.FLOWER_CORAL_BLOCK.get());
                        entry.accept(FFBlocks.FLOWER_CORAL.get());
                        entry.accept(FFItems.FLOWER_CORAL_FAN.get());

                        entry.accept(FFBlocks.SUN_CORAL_BLOCK.get());
                        entry.accept(FFBlocks.SUN_CORAL.get());
                        entry.accept(FFItems.SUN_CORAL_FAN.get());

                        entry.accept(FFBlocks.LEAF_CORAL_BLOCK.get());
                        entry.accept(FFBlocks.LEAF_CORAL.get());
                        entry.accept(FFItems.LEAF_CORAL_FAN.get());

                        entry.accept(FFBlocks.HAMMER_CORAL_BLOCK.get());
                        entry.accept(FFBlocks.HAMMER_CORAL.get());
                        entry.accept(FFItems.HAMMER_CORAL_FAN.get());

                        entry.accept(FFBlocks.PILLAR_CORAL_BLOCK.get());
                        entry.accept(FFBlocks.PILLAR_CORAL.get());
                        entry.accept(FFItems.PILLAR_CORAL_FAN.get());

                        entry.accept(FFBlocks.DEAD_FLOWER_CORAL_BLOCK.get());
                        entry.accept(FFBlocks.DEAD_FLOWER_CORAL.get());
                        entry.accept(FFItems.DEAD_FLOWER_CORAL_FAN.get());

                        entry.accept(FFBlocks.DEAD_SUN_CORAL_BLOCK.get());
                        entry.accept(FFBlocks.DEAD_SUN_CORAL.get());
                        entry.accept(FFItems.DEAD_SUN_CORAL_FAN.get());

                        entry.accept(FFBlocks.DEAD_LEAF_CORAL_BLOCK.get());
                        entry.accept(FFBlocks.DEAD_LEAF_CORAL.get());
                        entry.accept(FFItems.DEAD_LEAF_CORAL_FAN.get());

                        entry.accept(FFBlocks.DEAD_HAMMER_CORAL_BLOCK.get());
                        entry.accept(FFBlocks.DEAD_HAMMER_CORAL.get());
                        entry.accept(FFItems.DEAD_HAMMER_CORAL_FAN.get());

                        entry.accept(FFBlocks.DEAD_PILLAR_CORAL_BLOCK.get());
                        entry.accept(FFBlocks.DEAD_PILLAR_CORAL.get());
                        entry.accept(FFItems.DEAD_PILLAR_CORAL_FAN.get());

                        //MUCK TUFF
                        entry.accept(FFBlocks.MUCKTUFF.get());
                        entry.accept(FFBlocks.getDyedMucktuff(DyeColor.WHITE.getId()).get());
                        entry.accept(FFBlocks.getDyedMucktuff(DyeColor.LIGHT_GRAY.getId()).get());
                        entry.accept(FFBlocks.getDyedMucktuff(DyeColor.GRAY.getId()).get());
                        entry.accept(FFBlocks.getDyedMucktuff(DyeColor.BLACK.getId()).get());
                        entry.accept(FFBlocks.getDyedMucktuff(DyeColor.BROWN.getId()).get());
                        entry.accept(FFBlocks.getDyedMucktuff(DyeColor.RED.getId()).get());
                        entry.accept(FFBlocks.getDyedMucktuff(DyeColor.ORANGE.getId()).get());
                        entry.accept(FFBlocks.getDyedMucktuff(DyeColor.YELLOW.getId()).get());
                        entry.accept(FFBlocks.getDyedMucktuff(DyeColor.LIME.getId()).get());
                        entry.accept(FFBlocks.getDyedMucktuff(DyeColor.GREEN.getId()).get());
                        entry.accept(FFBlocks.getDyedMucktuff(DyeColor.CYAN.getId()).get());
                        entry.accept(FFBlocks.getDyedMucktuff(DyeColor.LIGHT_BLUE.getId()).get());
                        entry.accept(FFBlocks.getDyedMucktuff(DyeColor.BLUE.getId()).get());
                        entry.accept(FFBlocks.getDyedMucktuff(DyeColor.PURPLE.getId()).get());
                        entry.accept(FFBlocks.getDyedMucktuff(DyeColor.MAGENTA.getId()).get());
                        entry.accept(FFBlocks.getDyedMucktuff(DyeColor.PINK.getId()).get());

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

                        //CREATIVE
                        entry.accept(FFItems.AMBIENCE_DISC_SIREN.get());
                        entry.accept(FFItems.AMBIENCE_DISC_ARRHYTHMIA.get());

                        //POTIONS
//                        entry.accept(PotionContents.createItemStack(Items.POTION, FFPotions.BRIMSTONE_VISION));
//                        entry.accept(PotionContents.createItemStack(Items.POTION, FFPotions.LONG_BRIMSTONE_VISION));
//                        entry.accept(PotionContents.createItemStack(Items.SPLASH_POTION, FFPotions.BRIMSTONE_VISION));
//                        entry.accept(PotionContents.createItemStack(Items.SPLASH_POTION, FFPotions.LONG_BRIMSTONE_VISION));
//                        entry.accept(PotionContents.createItemStack(Items.LINGERING_POTION, FFPotions.BRIMSTONE_VISION));
//                        entry.accept(PotionContents.createItemStack(Items.LINGERING_POTION, FFPotions.LONG_BRIMSTONE_VISION));
//                        entry.accept(PotionContents.createItemStack(Items.TIPPED_ARROW, FFPotions.BRIMSTONE_VISION));
//                        entry.accept(PotionContents.createItemStack(Items.TIPPED_ARROW, FFPotions.LONG_BRIMSTONE_VISION));
//
//                        entry.accept(PotionContents.createItemStack(Items.POTION, FFPotions.WARDING));
//                        entry.accept(PotionContents.createItemStack(Items.SPLASH_POTION, FFPotions.WARDING));
//                        entry.accept(PotionContents.createItemStack(Items.LINGERING_POTION, FFPotions.WARDING));
//                        entry.accept(PotionContents.createItemStack(Items.TIPPED_ARROW, FFPotions.WARDING));
                    }).build());

    public static void load() {
    }
}