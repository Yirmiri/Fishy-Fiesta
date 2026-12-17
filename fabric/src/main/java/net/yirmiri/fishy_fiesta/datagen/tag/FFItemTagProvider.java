package net.yirmiri.fishy_fiesta.datagen.tag;

import net.azurune.runiclib.RunicLib;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

import java.util.concurrent.CompletableFuture;

public class FFItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public FFItemTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> future) {
        super(output, future);
    }

    @Override
    protected void addTags(HolderLookup.Provider arg) {
        appendFishingHooks();
        appendFishes();
        appendTrimMaterials();
        appendTrimTemplates();
        appendWalls();
        appendFilledIlmeniteBuckets();
        appendPickaxes();
        appendMoldingTemplates();
        appendMoldable();
        appendHookable();
        appendDecoratedPotSherds();
        appendWoodenCrateKeys();
        appendMetalCrateKeys();
        appendRustyCrateKeys();
        appendFootArmor();
        appendTrimmableArmor();
        appendFootArmorEnchantable();
        appendArmorEnchantable();
        appendCandles();
        appendArrows();
        appendRails();
        appendAprilFoolsTooltipWhitelisted();
        appendHasAprilFoolsWeight();
        appendHoes();
        appendShovels();
        appendAxes();
        appendSwords();
        appendPearls();
        appendLegArmor();
        appendLegArmorEnchantable();
        appendChestArmor();
        appendChestArmorEnchantable();
        appendHeadArmor();
        appendHeadArmorEnchantable();
        appendCatFood();
        appendOcelotFood();
        appendSmallFlowers();
        appendTallFlowers();
    }

    private void appendFishes() {
        getOrCreateTagBuilder(ItemTags.FISHES)
                .add(FFItems.MACKEREL.get())
                .add(FFItems.COOKED_MACKEREL.get())
                .add(FFItems.SACABAMBASPIS.get())
                .add(FFItems.COOKED_SACABAMBASPIS.get())
                .add(FFItems.GOLDFISH.get())
                .add(FFItems.COOKED_GOLDFISH.get())
                .add(FFItems.TETRA.get())
                .add(FFItems.COOKED_TETRA.get())
                .add(FFItems.BASS.get())
                .add(FFItems.COOKED_BASS.get())
                .add(FFItems.CARBONFIN.get())
                .add(FFItems.AMEFISH.get())
                .add(FFItems.CARP.get())
                .add(FFItems.COOKED_CARP.get())
                .add(FFItems.SANDFISH.get())
                .add(FFItems.COOKED_SANDFISH.get())
                .add(FFItems.KINDLEFIN.get())
                .add(FFItems.ANIMA_SOLA.get())
                .add(FFItems.MAGMAFIN.get())
                .add(FFItems.QUARTZFIN.get())
                .add(FFItems.BONE_FISH.get())
                .add(FFItems.SILVER_FISH.get())
                .add(FFItems.COOKED_SILVER_FISH.get())
                .add(FFItems.TILAPIA.get())
                .add(FFItems.COOKED_TILAPIA.get())
                .add(FFItems.MAGMAFIN.get())
                .add(FFItems.SLIMEFISH.get())
                .add(FFItems.CUMULONIMBASS.get())
                .add(FFItems.STRATUSPAWN.get())
                .add(FFItems.FUR_BEARING_TROUT.get())
                .add(FFItems.COOKED_FUR_BEARING_TROUT.get())
                .add(FFItems.HERRING.get())
                .add(FFItems.COOKED_HERRING.get())
                .add(FFItems.RED_HERRING.get())
                .add(FFItems.RAINBOW_TROUT.get())
                .add(FFItems.PARROTFISH.get())
                .add(FFItems.BLUEGILL.get())
                .add(FFItems.RED_SNAPPER.get())
                .add(FFItems.CROWNFISH.get())
                .add(FFItems.RAZORBACK.get())
        ;
    }

    private void appendHasAprilFoolsWeight() {
        getOrCreateTagBuilder(FFTags.ItemT.HAS_APRIL_FOOLS_WEIGHT)
                .add(Items.COD)
                .add(Items.SALMON)
                .add(Items.TROPICAL_FISH)
                .add(Items.PUFFERFISH)
                .add(FFItems.MACKEREL.get())
                .add(FFItems.SACABAMBASPIS.get())
                .add(FFItems.GOLDFISH.get())
                .add(FFItems.TETRA.get())
                .add(FFItems.BASS.get())
                .add(FFItems.CARBONFIN.get())
                .add(FFItems.AMEFISH.get())
                .add(FFItems.CARP.get())
                .add(FFItems.SANDFISH.get())
                .add(FFItems.KINDLEFIN.get())
                .add(FFItems.ANIMA_SOLA.get())
                .add(FFItems.MAGMAFIN.get())
                .add(FFItems.QUARTZFIN.get())
                .add(FFItems.BONE_FISH.get())
                .add(FFItems.SILVER_FISH.get())
                .add(FFItems.TILAPIA.get())
                .add(FFItems.MAGMAFIN.get())
                .add(FFItems.SLIMEFISH.get())
                .add(FFItems.CUMULONIMBASS.get())
                .add(FFItems.STRATUSPAWN.get())
                .add(FFItems.FUR_BEARING_TROUT.get())
                .add(FFItems.HERRING.get())
                .add(FFItems.RED_HERRING.get())
                .add(FFItems.RAINBOW_TROUT.get())
                .add(FFItems.PARROTFISH.get())
                .add(FFItems.BLUEGILL.get())
                .add(FFItems.RED_SNAPPER.get())
                .add(FFItems.CROWNFISH.get())
                .add(FFItems.RAZORBACK.get())
        ;
    }

    private void appendCatFood() {
        getOrCreateTagBuilder(ItemTags.CAT_FOOD)
                .add(FFItems.MACKEREL.get())
                .add(FFItems.GOLDFISH.get())
                .add(FFItems.TETRA.get())
                .add(FFItems.CARP.get())
                .add(FFItems.BASS.get())
                .add(FFItems.TILAPIA.get())
                .add(FFItems.FUR_BEARING_TROUT.get())
                .add(FFItems.SILVER_FISH.get())
                .add(FFItems.HERRING.get())
                .add(FFItems.RED_HERRING.get())
                .add(FFItems.RAINBOW_TROUT.get())
                .add(FFItems.PARROTFISH.get())
                .add(FFItems.BLUEGILL.get())
                .add(FFItems.RED_SNAPPER.get())
                .add(FFItems.SACABAMBASPIS.get())
                .add(FFItems.RAZORBACK.get())
        ;
    }

    private void appendOcelotFood() {
        getOrCreateTagBuilder(ItemTags.OCELOT_FOOD)
                .add(FFItems.MACKEREL.get())
                .add(FFItems.GOLDFISH.get())
                .add(FFItems.TETRA.get())
                .add(FFItems.CARP.get())
                .add(FFItems.BASS.get())
                .add(FFItems.TILAPIA.get())
                .add(FFItems.FUR_BEARING_TROUT.get())
                .add(FFItems.SILVER_FISH.get())
                .add(FFItems.HERRING.get())
                .add(FFItems.RED_HERRING.get())
                .add(FFItems.RAINBOW_TROUT.get())
                .add(FFItems.PARROTFISH.get())
                .add(FFItems.BLUEGILL.get())
                .add(FFItems.RED_SNAPPER.get())
                .add(FFItems.SACABAMBASPIS.get())
                .add(FFItems.RAZORBACK.get())
        ;
    }

    private void appendFishingHooks() {
        getOrCreateTagBuilder(FFTags.ItemT.FISHING_HOOKS)
                .add(FFItems.IRON_HOOK.get())
                .add(FFItems.GOLDEN_HOOK.get())
                .add(FFItems.ILMENITE_HOOK.get())
                .add(FFItems.STEELTIDE_HOOK.get())
                .add(FFItems.ANTIQUE_HOOK.get())
                .add(FFItems.OBSIDIAN_HOOK.get())
                .add(FFItems.COPPER_HOOK.get())
                .add(FFItems.PEARL_HOOK.get())
                .add(FFItems.DEBUG_HOOK.get())
                .add(FFItems.EMERALD_HOOK.get())
        ;
    }

    private void appendMoldingTemplates() {
        getOrCreateTagBuilder(FFTags.ItemT.MOLDING_TEMPLATES)
                .add(FFItems.SHARP_MOLDING_TEMPLATE.get())
                .add(FFItems.CLOCKWORK_MOLDING_TEMPLATE.get())
                .add(FFItems.RADIANT_MOLDING_TEMPLATE.get())
                .add(FFItems.ANCHOR_MOLDING_TEMPLATE.get())
                .add(FFItems.VENTO_MOLDING_TEMPLATE.get())
        ;
    }

    private void appendHookable() {
        getOrCreateTagBuilder(FFTags.ItemT.HOOKABLE)
                .add(Items.FISHING_ROD)
                .addOptional(RunicLib.customid("frontiers", "cobalt_fishing_rod"))
        ;
    }

    private void appendMoldable() {
        getOrCreateTagBuilder(FFTags.ItemT.MOLDABLE)
                .add(Items.FISHING_ROD)
                .addOptional(RunicLib.customid("frontiers", "cobalt_fishing_rod"))
                .add(Items.BOW)
                .addOptional(RunicLib.customid("frontiers", "copper_bow"))
                .addOptional(RunicLib.customid("frontiers", "iron_bow"))
                .addOptional(RunicLib.customid("frontiers", "diamond_bow"))
                .addOptional(RunicLib.customid("frontiers", "echo_bow"))
                .addOptional(RunicLib.customid("frontiers", "netherite_bow"))
                .addOptional(RunicLib.customid("frontiers", "verdinite_bow"))
        ;
    }

    private void appendDecoratedPotSherds() {
        getOrCreateTagBuilder(ItemTags.DECORATED_POT_SHERDS)
                .add(FFItems.WAVETIDE_POTTERY_SHERD.get())
                .add(FFItems.CELESTIAL_POTTERY_SHERD.get())
        ;
    }

    private void appendSmallFlowers() {
        getOrCreateTagBuilder(ItemTags.SMALL_FLOWERS)
                .add(FFBlocks.VIOLA_BELLS.get().asItem())
                .add(FFBlocks.BROMELIAD.get().asItem())
        ;
    }

    private void appendTallFlowers() {
        getOrCreateTagBuilder(ItemTags.TALL_FLOWERS)
                .add(FFBlocks.SCARLET_ROTALA.get().asItem())
        ;
    }

    private void appendWalls() {
        getOrCreateTagBuilder(ItemTags.WALLS)
                .add(FFBlocks.BLUEPETRA_BRICK_WALL.get().asItem())
                .add(FFBlocks.WARM_THERMOSLATE_WALL.get().asItem())
                .add(FFBlocks.COLD_THERMOSLATE_WALL.get().asItem())
                .add(FFBlocks.COLD_THERMOSLATE_BRICK_WALL.get().asItem())
                .add(FFBlocks.POLISHED_BLUEPETRA_WALL.get().asItem())
                .add(FFBlocks.BLUEPETRA_WALL.get().asItem())
                .add(FFBlocks.WARM_THERMOSLATE_BRICK_WALL.get().asItem())
                .add(FFBlocks.MURKY_TETRITE_WALL.get().asItem())
                .add(FFBlocks.CLEMENT_TETRITE_WALL.get().asItem())
                .add(FFBlocks.ALGID_TETRITE_WALL.get().asItem())
                .add(FFBlocks.TEPID_TETRITE_WALL.get().asItem())
                .add(FFBlocks.PRISMARINE_TILE_WALL.get().asItem())
                .add(FFBlocks.DARK_PRISMARINE_TILE_WALL.get().asItem())
                .add(FFBlocks.SOLESTITE_WALL.get().asItem())
                .add(FFBlocks.SOLESTITE_TILE_WALL.get().asItem())
                .add(FFBlocks.DARK_SOLESTITE_TILE_WALL.get().asItem())
        ;
    }

    private void appendTrimTemplates() {
        getOrCreateTagBuilder(ItemTags.TRIM_TEMPLATES)
                .add(FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE.get())
                .add(FFItems.SELENE_ARMOR_TRIM_SMITHING_TEMPLATE.get())
                .add(FFItems.REEF_ARMOR_TRIM_SMITHING_TEMPLATE.get())
        ;
    }

    private void appendTrimMaterials() {
        getOrCreateTagBuilder(ItemTags.TRIM_MATERIALS)
                .add(FFItems.SILVER_PEARL.get())
                .add(FFItems.MURKY_PEARL.get())
                .add(FFItems.ROSE_PEARL.get())
                .add(FFItems.ILMENITE_INGOT.get())
        ;
    }

    private void appendFilledIlmeniteBuckets() {
        getOrCreateTagBuilder(FFTags.ItemT.FILLED_ILMENITE_BUCKETS)
                .add(FFItems.ILMENITE_WATER_BUCKET.get())
                .add(FFItems.ILMENITE_LAVA_BUCKET.get())
                .add(FFItems.ILMENITE_MILK_BUCKET.get())
                .add(FFItems.ILMENITE_POWDER_SNOW_BUCKET.get())
        ;
    }

    private void appendHoes() {
        getOrCreateTagBuilder(ItemTags.HOES)
                .add(FFItems.ILMENITE_HOE.get())
                .add(FFItems.STEELTIDE_MATTOCK.get())
        ;
    }

    private void appendShovels() {
        getOrCreateTagBuilder(ItemTags.SHOVELS)
                .add(FFItems.ILMENITE_SHOVEL.get())
                .add(FFItems.STEELTIDE_MATTOCK.get())
        ;
    }

    private void appendSwords() {
        getOrCreateTagBuilder(ItemTags.SWORDS)
                .add(FFItems.ILMENITE_SWORD.get())
        ;
    }

    private void appendPickaxes() {
        getOrCreateTagBuilder(ItemTags.PICKAXES)
                .add(FFItems.ILMENITE_PICKAXE.get())
                .add(FFItems.STEELTIDE_MATTOCK.get())
        ;
    }

    private void appendAxes() {
        getOrCreateTagBuilder(ItemTags.AXES)
                .add(FFItems.ILMENITE_AXE.get())
                .add(FFItems.STEELTIDE_MATTOCK.get())
        ;
    }

    private void appendTrimmableArmor() {
        getOrCreateTagBuilder(ItemTags.TRIMMABLE_ARMOR)
                .add(FFItems.ILMENITE_BOOTS.get())
//                .add(FFItems.ILMENITE_LEGGINGS.get())
//                .add(FFItems.ILMENITE_CHESTPLATE.get())
//                .add(FFItems.ILMENITE_HELMET.get())
        ;
    }

    private void appendArmorEnchantable() {
        getOrCreateTagBuilder(ItemTags.ARMOR_ENCHANTABLE)
                .add(FFItems.ILMENITE_BOOTS.get())
//                .add(FFItems.ILMENITE_LEGGINGS.get())
//                .add(FFItems.ILMENITE_CHESTPLATE.get())
//                .add(FFItems.ILMENITE_HELMET.get())
        ;
    }

    private void appendFootArmor() {
        getOrCreateTagBuilder(ItemTags.FOOT_ARMOR)
                .add(FFItems.ILMENITE_BOOTS.get())
        ;
    }

    private void appendFootArmorEnchantable() {
        getOrCreateTagBuilder(ItemTags.FOOT_ARMOR_ENCHANTABLE)
                .add(FFItems.ILMENITE_BOOTS.get())
        ;
    }

    private void appendLegArmor() {
        getOrCreateTagBuilder(ItemTags.LEG_ARMOR)
                //.add(FFItems.ILMENITE_LEGGINGS.get())
        ;
    }

    private void appendLegArmorEnchantable() {
        getOrCreateTagBuilder(ItemTags.LEG_ARMOR_ENCHANTABLE)
                //.add(FFItems.ILMENITE_LEGGINGS.get())
        ;
    }

    private void appendChestArmor() {
        getOrCreateTagBuilder(ItemTags.CHEST_ARMOR)
                //.add(FFItems.ILMENITE_CHESTPLATE.get())
        ;
    }

    private void appendChestArmorEnchantable() {
        getOrCreateTagBuilder(ItemTags.CHEST_ARMOR_ENCHANTABLE)
                //.add(FFItems.ILMENITE_CHESTPLATE.get())
        ;
    }

    private void appendHeadArmor() {
        getOrCreateTagBuilder(ItemTags.HEAD_ARMOR)
                //.add(FFItems.ILMENITE_HELMET.get())
        ;
    }

    private void appendHeadArmorEnchantable() {
        getOrCreateTagBuilder(ItemTags.HEAD_ARMOR_ENCHANTABLE)
                //.add(FFItems.ILMENITE_HELMET.get())
        ;
    }

    private void appendCandles() {
        getOrCreateTagBuilder(ItemTags.CANDLES)
                .add(FFBlocks.NOVAJELLY_CANDLE.get().asItem())
        ;
    }

    private void appendWoodenCrateKeys() {
        getOrCreateTagBuilder(FFTags.ItemT.WOODEN_CRATE_KEYS)
                .add(FFItems.SILVER_KEY.get())
        ;
    }

    private void appendMetalCrateKeys() {
        getOrCreateTagBuilder(FFTags.ItemT.METAL_CRATE_KEYS)
                .add(FFItems.MURKY_KEY.get())
        ;
    }

    private void appendRustyCrateKeys() {
        getOrCreateTagBuilder(FFTags.ItemT.RUSTY_CRATE_KEYS)
                .add(FFItems.ROSE_KEY.get())
        ;
    }

    private void appendArrows() {
        getOrCreateTagBuilder(ItemTags.ARROWS)
                .add(FFItems.NOVAJELLY_ARROW.get())
                .add(FFItems.ILMENITE_ARROW.get())
        ;
    }

    private void appendRails() {
        getOrCreateTagBuilder(ItemTags.RAILS)
                .add(FFBlocks.DISTURBANCE_RAIL.get().asItem())
        ;
    }

    private void appendAprilFoolsTooltipWhitelisted() {
        getOrCreateTagBuilder(FFTags.ItemT.APRIL_FOOLS_TOOLTIP_WHITELISTED)
                .addTag(ItemTags.FISHES)
                .add(FFBlocks.MOSSY_CRATE.get().asItem())
                .add(FFBlocks.CHAINED_CRATE.get().asItem())
                .add(FFBlocks.MOSSY_METAL_CRATE.get().asItem())
                .add(FFBlocks.CHAINED_METAL_CRATE.get().asItem())
                .add(FFBlocks.MOSSY_RUSTY_CRATE.get().asItem())
                .add(FFBlocks.CHAINED_RUSTY_CRATE.get().asItem())
        ;
    }

    private void appendPearls() {
        getOrCreateTagBuilder(FFTags.ItemT.PEARLS)
                .add(FFItems.SILVER_PEARL.get())
                .add(FFItems.MURKY_PEARL.get())
                .add(FFItems.ROSE_PEARL.get())
        ;
    }

}
