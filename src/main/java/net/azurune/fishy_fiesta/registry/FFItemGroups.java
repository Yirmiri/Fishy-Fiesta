package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentLevelEntry;
import net.minecraft.item.EnchantedBookItem;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class FFItemGroups {
    public static ItemGroup FEESH = Registry.register(Registries.ITEM_GROUP, Identifier.of(FishyFiesta.MOD_ID, "feesh"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.feesh"))
                    .icon(() -> new ItemStack(FFItems.MACKEREL)).entries((displayContext, entries) -> {
                        entries.add(FFItems.MACKEREL_SPAWN_EGG);
                        entries.add(FFItems.MACKEREL);
                        entries.add(FFItems.COOKED_MACKEREL);
                        entries.add(FFItems.MACKEREL_BUCKET);

                        entries.add(FFItems.BASS_SPAWN_EGG);
                        entries.add(FFItems.BASS);
                        entries.add(FFItems.COOKED_BASS);
                        entries.add(FFItems.BASS_BUCKET);

                        entries.add(FFItems.CARP_SPAWN_EGG);
                        entries.add(FFItems.CARP);
                        entries.add(FFItems.COOKED_CARP);
                        entries.add(FFItems.CARP_BUCKET);

                        entries.add(FFItems.RAINBOW_TROUT_SPAWN_EGG);
                        entries.add(FFItems.RAINBOW_TROUT);
                        entries.add(FFItems.COOKED_RAINBOW_TROUT);
                        entries.add(FFItems.RAINBOW_TROUT_BUCKET);

                        entries.add(FFItems.JUNE_SUCKER_SPAWN_EGG);
                        entries.add(FFItems.JUNE_SUCKER);
                        entries.add(FFItems.COOKED_JUNE_SUCKER);
                        entries.add(FFItems.JUNE_SUCKER_BUCKET);

                        entries.add(FFItems.RED_SNAPPER_SPAWN_EGG);
                        entries.add(FFItems.RED_SNAPPER);
                        entries.add(FFItems.COOKED_RED_SNAPPER);
                        entries.add(FFItems.RED_SNAPPER_BUCKET);

                        entries.add(FFItems.RAZORBACK_SPAWN_EGG);
                        entries.add(FFItems.RAZORBACK);
                        entries.add(FFItems.COOKED_RAZORBACK);
                        entries.add(FFItems.RAZORBACK_BUCKET);

                        entries.add(FFItems.KOI_SPAWN_EGG);
                        entries.add(FFItems.KOI);
                        entries.add(FFItems.KOI_BUCKET);

                        entries.add(FFItems.GOLDFISH_SPAWN_EGG);
                        entries.add(FFItems.GOLDFISH);
                        entries.add(FFItems.GOLDFISH_BUCKET);

                        entries.add(FFItems.SILVER_FISH_SPAWN_EGG);
                        entries.add(FFItems.SILVER_FISH);
                        entries.add(FFItems.SILVER_FISH_BUCKET);

                        entries.add(FFItems.PARROTFISH_SPAWN_EGG);
                        entries.add(FFItems.PARROTFISH);
                        entries.add(FFItems.PARROTFISH_BUCKET);

                        entries.add(FFItems.SACABAMBASPIS_SPAWN_EGG);
                        entries.add(FFItems.SACABAMBASPIS);
                        entries.add(FFItems.SACABAMBASPIS_BUCKET);

                        entries.add(FFItems.TETRA_SPAWN_EGG);
                        entries.add(FFItems.TETRA);
                        entries.add(FFItems.TETRA_BUCKET);

                        entries.add(FFItems.MOSSFIN_SPAWN_EGG);
                        entries.add(FFItems.MOSSFIN);
                        entries.add(FFItems.MOSSFIN_BUCKET);

                        entries.add(FFItems.CROWNFISH_SPAWN_EGG);
                        entries.add(FFItems.CROWNFISH);
                        entries.add(FFItems.CROWNFISH_BUCKET);

                        entries.add(FFItems.OARFISH_SPAWN_EGG);
                        entries.add(FFItems.OARFISH);
                        entries.add(FFItems.OARFISH_BUCKET);

                        entries.add(FFItems.CORNETFISH_SPAWN_EGG);
                        entries.add(FFItems.CORNETFISH);
                        entries.add(FFItems.CORNETFISH_BUCKET);

                        entries.add(FFItems.SHRIMP_SPAWN_EGG);
                        entries.add(FFItems.SHRIMP);
                        entries.add(FFItems.FRIED_SHRIMP);
                        entries.add(FFItems.SHRIMP_BUCKET);

                        //entries.add(FFItems.HORSESHOE_CRAB_SPAWN_EGG);
                        entries.add(FFItems.HORSESHOE_CRAB_BLOOD);
                        entries.add(PotionContentsComponent.createStack(Items.POTION, FFPotions.ANTIDOTE));
                        //entries.add(FFItems.HORSESHOE_CRAB_BUCKET);

                        entries.add(FFItems.NOVAJELLY_SPAWN_EGG);
                        entries.add(FFItems.NOVAJELLY);
                        entries.add(FFBlocks.NOVAJELLY_BLOCK);
                        entries.add(FFItems.JELLYPUNCH_JUICE);
                        entries.add(PotionContentsComponent.createStack(Items.POTION, FFPotions.SHOCKING));
                        entries.add(FFItems.NOVAJELLY_BUCKET);

                        entries.add(FFBlocks.TEPID_TETRITE);
                        entries.add(FFBlocks.TEPID_TETRITE_STAIRS);
                        entries.add(FFBlocks.TEPID_TETRITE_SLAB);
                        entries.add(FFBlocks.TEPID_TETRITE_WALL);
                        entries.add(FFBlocks.SMOOTH_TEPID_TETRITE);
                        entries.add(FFBlocks.SMOOTH_TEPID_TETRITE_STAIRS);
                        entries.add(FFBlocks.SMOOTH_TEPID_TETRITE_SLAB);

                        entries.add(FFBlocks.CLEMENT_TETRITE);
                        entries.add(FFBlocks.CLEMENT_TETRITE_STAIRS);
                        entries.add(FFBlocks.CLEMENT_TETRITE_SLAB);
                        entries.add(FFBlocks.CLEMENT_TETRITE_WALL);
                        entries.add(FFBlocks.SMOOTH_CLEMENT_TETRITE);
                        entries.add(FFBlocks.SMOOTH_CLEMENT_TETRITE_STAIRS);
                        entries.add(FFBlocks.SMOOTH_CLEMENT_TETRITE_SLAB);

                        entries.add(FFBlocks.ALGID_TETRITE);
                        entries.add(FFBlocks.ALGID_TETRITE_STAIRS);
                        entries.add(FFBlocks.ALGID_TETRITE_SLAB);
                        entries.add(FFBlocks.ALGID_TETRITE_WALL);
                        entries.add(FFBlocks.SMOOTH_ALGID_TETRITE);
                        entries.add(FFBlocks.SMOOTH_ALGID_TETRITE_STAIRS);
                        entries.add(FFBlocks.SMOOTH_ALGID_TETRITE_SLAB);

                        entries.add(FFBlocks.MURKY_TETRITE);
                        entries.add(FFBlocks.MURKY_TETRITE_STAIRS);
                        entries.add(FFBlocks.MURKY_TETRITE_SLAB);
                        entries.add(FFBlocks.MURKY_TETRITE_WALL);
                        entries.add(FFBlocks.SMOOTH_MURKY_TETRITE);
                        entries.add(FFBlocks.SMOOTH_MURKY_TETRITE_STAIRS);
                        entries.add(FFBlocks.SMOOTH_MURKY_TETRITE_SLAB);
                        
                        entries.add(FFBlocks.BLUEPETRA);
                        entries.add(FFBlocks.BLUEPETRA_STAIRS);
                        entries.add(FFBlocks.BLUEPETRA_SLAB);
                        entries.add(FFBlocks.BLUEPETRA_WALL);

                        entries.add(FFBlocks.POLISHED_BLUEPETRA);
                        entries.add(FFBlocks.POLISHED_BLUEPETRA_STAIRS);
                        entries.add(FFBlocks.POLISHED_BLUEPETRA_SLAB);

                        entries.add(FFBlocks.BLUEPETRA_BRICKS);
                        entries.add(FFBlocks.CRACKED_BLUEPETRA_BRICKS);
                        entries.add(FFBlocks.BLUEPETRA_BRICK_STAIRS);
                        entries.add(FFBlocks.BLUEPETRA_BRICK_SLAB);
                        entries.add(FFBlocks.BLUEPETRA_BRICK_WALL);

                        entries.add(FFBlocks.CORALS.get("sun_coral_block"));
                        entries.add(FFBlocks.CORALS.get("hammer_coral_block"));
                        entries.add(FFBlocks.CORALS.get("leaf_coral_block"));
                        entries.add(FFBlocks.CORALS.get("flower_coral_block"));
                        entries.add(FFBlocks.CORALS.get("pillar_coral_block"));

                        entries.add(FFBlocks.CORALS.get("dead_sun_coral_block"));
                        entries.add(FFBlocks.CORALS.get("dead_hammer_coral_block"));
                        entries.add(FFBlocks.CORALS.get("dead_leaf_coral_block"));
                        entries.add(FFBlocks.CORALS.get("dead_flower_coral_block"));
                        entries.add(FFBlocks.CORALS.get("dead_pillar_coral_block"));

                        entries.add(FFBlocks.CORALS.get("sun_coral"));
                        entries.add(FFBlocks.CORALS.get("hammer_coral"));
                        entries.add(FFBlocks.CORALS.get("leaf_coral"));
                        entries.add(FFBlocks.CORALS.get("flower_coral"));
                        entries.add(FFBlocks.CORALS.get("pillar_coral"));

                        entries.add(FFBlocks.CORALS.get("dead_sun_coral"));
                        entries.add(FFBlocks.CORALS.get("dead_hammer_coral"));
                        entries.add(FFBlocks.CORALS.get("dead_leaf_coral"));
                        entries.add(FFBlocks.CORALS.get("dead_flower_coral"));
                        entries.add(FFBlocks.CORALS.get("dead_pillar_coral"));

                        entries.add(FFItems.CORAL_ITEMS.get("sun_coral_fan"));
                        entries.add(FFItems.CORAL_ITEMS.get("hammer_coral_fan"));
                        entries.add(FFItems.CORAL_ITEMS.get("leaf_coral_fan"));
                        entries.add(FFItems.CORAL_ITEMS.get("flower_coral_fan"));
                        entries.add(FFItems.CORAL_ITEMS.get("pillar_coral_fan"));

                        entries.add(FFItems.CORAL_ITEMS.get("dead_sun_coral_fan"));
                        entries.add(FFItems.CORAL_ITEMS.get("dead_hammer_coral_fan"));
                        entries.add(FFItems.CORAL_ITEMS.get("dead_leaf_coral_fan"));
                        entries.add(FFItems.CORAL_ITEMS.get("dead_flower_coral_fan"));
                        entries.add(FFItems.CORAL_ITEMS.get("dead_pillar_coral_fan"));

                        entries.add(FFItems.SILVER_PEARL);
                        entries.add(FFBlocks.SILVER_PEARL_BLOCK);
                        entries.add(FFBlocks.SILVER_PEARL_LANTERN);
                        entries.add(FFItems.MURKY_PEARL);
                        entries.add(FFBlocks.MURKY_PEARL_BLOCK);
                        entries.add(FFBlocks.MURKY_PEARL_LANTERN);
                        entries.add(FFItems.ROSE_PEARL);
                        entries.add(FFBlocks.ROSE_PEARL_BLOCK);
                        entries.add(FFBlocks.ROSE_PEARL_LANTERN);

                        entries.add(PotionContentsComponent.createStack(Items.POTION, FFPotions.LUCK));
                        entries.add(PotionContentsComponent.createStack(Items.POTION, FFPotions.LONG_LUCK));
                        entries.add(PotionContentsComponent.createStack(Items.POTION, FFPotions.SUPER_LONG_LUCK));

                        entries.add(FFItems.MEANDER_BANNER_PATTERN);
                        entries.add(FFItems.WAVETIDE_POTTERY_SHERD);
                        entries.add(FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE);

                        entries.add(FFItems.MESSAGE_IN_A_BOTTLE);
                        entries.add(FFItems.BRITTLE_BOTTLE);

                        entries.add(FFBlocks.PUFFER_BLOCK);

                        for (String string : FFBlocks.CRATE_TYPES) {
                            entries.add(FFBlocks.CRATES.get(string + "_crate"));
                            entries.add(FFBlocks.FISHING_CRATES.get("mossy_" + string + "_crate"));
                            entries.add(FFBlocks.FISHING_CRATES.get("chained_" + string + "_crate"));
                        }

                        //COMMON JUNK (no order)
                        entries.add(FFItems.IRON_CAN);
                        entries.add(FFItems.COPPER_CAN);
                        entries.add(FFItems.EMERALD_AMULET);
                        entries.add(FFItems.CERAMIC_SHARDS);
                        entries.add(FFItems.CLUMP_OF_MOSS);

                        //UNCOMMON JUNK (mostly alphabetical order)
                        entries.add(FFItems.ANCIENT_GADGET);
                        entries.add(FFItems.ANOMALOUS_DEVICE);
                        entries.add(FFItems.BIZARRE_CD);
                        entries.add(FFItems.CROWN);
                        entries.add(FFItems.FORGOTTEN_CROWN);
                        entries.add(FFItems.FRACTURED_BLADE);
                        entries.add(FFItems.FRAGMENTED_UTENSIL);
                        entries.add(FFItems.FRAGMENTED_STAFF);
                        entries.add(FFItems.SACRILEGIOUS_HALO);
                        entries.add(FFItems.SHATTERED_PIKE);
                        entries.add(FFItems.STAINED_LENS);
                        entries.add(FFItems.TWISTED_BEAK);
                    }).build());

    public static void loadItemGroups() {
    }
}
