package net.yirmiri.fishy_fiesta.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.yirmiri.fishy_fiesta.core.init.FFDamageTypes;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFEffects;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;
import org.apache.commons.lang3.StringUtils;

import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class FFLangProvider extends FabricLanguageProvider {
    public FFLangProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider provider, TranslationBuilder build) {
        for (DyeColor colors : DyeColor.values()) {
            String dyeString = StringUtils.capitalize(StringUtils.replace(StringUtils.replace(StringUtils.replace(colors.getName(),
                    "_", " "), "gray", "Gray"), "blue", "Blue"));

            build.add(FFBlocks.getDyedRiverRocks(colors.getId()).get(), dyeString + " River Rocks");
        }

        //MISC
        build.add("itemgroup.fishy_fiesta", "Fishy Fiesta");
        build.add("trim_pattern.fishy_fiesta.wave", "Wave Armor Trim");
        build.add("trim_material.fishy_fiesta.silver_pearl", "Silver Material");
        build.add("trim_material.fishy_fiesta.murky_pearl", "Murky Material");
        build.add("trim_material.fishy_fiesta.rose_pearl", "Rose Material");
        build.add("item.fishy_fiesta.meander_banner_pattern.desc", "Meander");
        build.add("block.fishy_fiesta.banner.meander.white", "White Meander");
        build.add("block.fishy_fiesta.banner.meander.light_gray", "Light Gray Meander");
        build.add("block.fishy_fiesta.banner.meander.gray", "Gray Meander");
        build.add("block.fishy_fiesta.banner.meander.black", "Black Meander");
        build.add("block.fishy_fiesta.banner.meander.brown", "Brown Meander");
        build.add("block.fishy_fiesta.banner.meander.red", "Red Meander");
        build.add("block.fishy_fiesta.banner.meander.orange", "Orange Meander");
        build.add("block.fishy_fiesta.banner.meander.yellow", "Yellow Meander");
        build.add("block.fishy_fiesta.banner.meander.lime", "Lime Meander");
        build.add("block.fishy_fiesta.banner.meander.green", "Green Meander");
        build.add("block.fishy_fiesta.banner.meander.cyan", "Cyan Meander");
        build.add("block.fishy_fiesta.banner.meander.light_blue", "Light Blue Meander");
        build.add("block.fishy_fiesta.banner.meander.blue", "Blue Meander");
        build.add("block.fishy_fiesta.banner.meander.purple", "Purple Meander");
        build.add("block.fishy_fiesta.banner.meander.magenta", "Magenta Meander");
        build.add("block.fishy_fiesta.banner.meander.pink", "Pink Meander");

        //BLOCKS
        build.add(FFBlocks.RIVER_ROCKS.get(), "River Rocks");
        build.add(FFBlocks.BLUEPETRA.get(), "Bluepetra");
        build.add(FFBlocks.BLUEPETRA_STAIRS.get(), "Bluepetra Stairs");
        build.add(FFBlocks.BLUEPETRA_SLAB.get(), "Bluepetra Slab");
        build.add(FFBlocks.BLUEPETRA_WALL.get(), "Bluepetra Wall");
        build.add(FFBlocks.POLISHED_BLUEPETRA.get(), "Polished Bluepetra");
        build.add(FFBlocks.POLISHED_BLUEPETRA_STAIRS.get(), "Polished Bluepetra Stairs");
        build.add(FFBlocks.POLISHED_BLUEPETRA_SLAB.get(), "Polished Bluepetra Slab");
        build.add(FFBlocks.POLISHED_BLUEPETRA_WALL.get(), "Polished Bluepetra Wall");
        build.add(FFBlocks.BLUEPETRA_BRICKS.get(), "Bluepetra Bricks");
        build.add(FFBlocks.BLUEPETRA_BRICK_STAIRS.get(), "Bluepetra Brick Stairs");
        build.add(FFBlocks.BLUEPETRA_BRICK_SLAB.get(), "Bluepetra Brick Slab");
        build.add(FFBlocks.BLUEPETRA_BRICK_WALL.get(), "Bluepetra Brick Wall");
        build.add(FFBlocks.CLAM.get(), "Clam");
        build.add(FFBlocks.COLD_THERMOSLATE_VENT.get(), "Cold Thermoslate Vent");
        build.add(FFBlocks.COLD_THERMOSLATE.get(), "Cold Thermoslate");
        build.add(FFBlocks.COLD_THERMOSLATE_STAIRS.get(), "Cold Thermoslate Stairs");
        build.add(FFBlocks.COLD_THERMOSLATE_SLAB.get(), "Cold Thermoslate Slab");
        build.add(FFBlocks.COLD_THERMOSLATE_WALL.get(), "Cold Thermoslate Wall");
        build.add(FFBlocks.DEAD_SEAGRASS.get(), "Dead Seagrass");
        build.add(FFBlocks.WARM_THERMOSLATE_VENT.get(), "Warm Thermoslate Vent");
        build.add(FFBlocks.WARM_THERMOSLATE.get(), "Warm Thermoslate");
        build.add(FFBlocks.WARM_THERMOSLATE_STAIRS.get(), "Warm Thermoslate Stairs");
        build.add(FFBlocks.WARM_THERMOSLATE_SLAB.get(), "Warm Thermoslate Slab");
        build.add(FFBlocks.WARM_THERMOSLATE_WALL.get(), "Warm Thermoslate Wall");
        build.add(FFBlocks.DUNE_SAND.get(), "Dune Sand");
        build.add(FFBlocks.DUNE_SAND_LAYER.get(), "Dune Sand Layer");
        build.add(FFBlocks.MOSSY_SANDSTONE.get(), "Mossy Sandstone");
        build.add(FFBlocks.MOSSY_CHISELED_SANDSTONE.get(), "Mossy Chiseled Sandstone");
        build.add(FFBlocks.CRACKED_BLUEPETRA_BRICKS.get(), "Cracked Bluepetra Bricks");
        build.add(FFBlocks.COLD_THERMOSLATE_BRICKS.get(), "Cold Thermoslate Bricks");
        build.add(FFBlocks.COLD_THERMOSLATE_BRICK_STAIRS.get(), "Cold Thermoslate Brick Stairs");
        build.add(FFBlocks.COLD_THERMOSLATE_BRICK_SLAB.get(), "Cold Thermoslate Brick Slab");
        build.add(FFBlocks.COLD_THERMOSLATE_BRICK_WALL.get(), "Cold Thermoslate Brick Wall");
        build.add(FFBlocks.WARM_THERMOSLATE_BRICKS.get(), "Warm Thermoslate Bricks");
        build.add(FFBlocks.WARM_THERMOSLATE_BRICK_STAIRS.get(), "Warm Thermoslate Brick Stairs");
        build.add(FFBlocks.WARM_THERMOSLATE_BRICK_SLAB.get(), "Warm Thermoslate Brick Slab");
        build.add(FFBlocks.WARM_THERMOSLATE_BRICK_WALL.get(), "Warm Thermoslate Brick Wall");
        build.add(FFBlocks.SILVER_PEARL_LANTERN.get(), "Silver Pearl Lantern");
        build.add(FFBlocks.MURKY_PEARL_LANTERN.get(), "Murky Pearl Lantern");
        build.add(FFBlocks.ROSE_PEARL_LANTERN.get(), "Rose Pearl Lantern");
        build.add(FFBlocks.SILVER_PEARL_BLOCK.get(), "Block of Silver Pearl");
        build.add(FFBlocks.MURKY_PEARL_BLOCK.get(), "Block of Murky Pearl");
        build.add(FFBlocks.ROSE_PEARL_BLOCK.get(), "Block of Rose Pearl");
        build.add(FFBlocks.BLUEPETRA_STATUE.get(), "Bluepetra Statue");
        build.add(FFBlocks.SILVER_ENAMELED_GLASS.get(), "Silver Enameled Glass");
        build.add(FFBlocks.MURKY_ENAMELED_GLASS.get(), "Murky Enameled Glass");
        build.add(FFBlocks.ROSE_ENAMELED_GLASS.get(), "Rose Enameled Glass");
        build.add(FFItems.MEANDER_BANNER_PATTERN.get(), "Banner Pattern");
        build.add(FFBlocks.RED_SEAGRASS.get(), "Red Seagrass");
        build.add(FFBlocks.TALL_RED_SEAGRASS.get(), "Tall Red Seagrass");
        build.add(FFBlocks.RED_KELP.get(), "Red Kelp");
        build.add(FFBlocks.RED_KELP_PLANT.get(), "Red Kelp Plant");
        build.add(FFBlocks.RED_MOSS_BLOCK.get(), "Red Moss Block");
        build.add(FFBlocks.RED_MOSS_CARPET.get(), "Red Moss Carpet");
        build.add(FFBlocks.RED_MOSSY_COBBLESTONE.get(), "Red Mossy Cobblestone");
        build.add(FFBlocks.RED_MOSSY_COBBLESTONE_STAIRS.get(), "Red Mossy Cobblestone Stairs");
        build.add(FFBlocks.RED_MOSSY_COBBLESTONE_SLAB.get(), "Red Mossy Cobblestone Slab");
        build.add(FFBlocks.RED_MOSSY_COBBLESTONE_WALL.get(), "Red Mossy Cobblestone Wall");
        build.add(FFBlocks.RED_MOSSY_STONE_BRICKS.get(), "Red Mossy Stone Bricks");
        build.add(FFBlocks.RED_MOSSY_STONE_BRICK_STAIRS.get(), "Red Mossy Stone Brick Stairs");
        build.add(FFBlocks.RED_MOSSY_STONE_BRICK_SLAB.get(), "Red Mossy Stone Brick Slab");
        build.add(FFBlocks.INFESTED_RED_MOSSY_STONE_BRICKS.get(), "Infested Red Mossy Stone Bricks");

        //ITEMS
        build.add(FFItems.CROWN.get(), "Crown");
        build.add(FFItems.IRON_HOOK.get(), "Iron Hook");
        build.add(FFItems.GOLDEN_HOOK.get(), "Golden Hook");
        build.add(FFItems.MACKEREL.get(), "Mackerel");
        build.add(FFItems.COOKED_MACKEREL.get(), "Cooked Mackerel");
        build.add(FFItems.MACKEREL_BUCKET.get(), "Mackerel Bucket");
        build.add(FFItems.MACKEREL_SPAWN_EGG.get(), "Mackerel Spawn Egg");
        build.add(FFItems.SILVER_PEARL.get(), "Silver Pearl");
        build.add(FFItems.MURKY_PEARL.get(), "Murky Pearl");
        build.add(FFItems.ROSE_PEARL.get(), "Rose Pearl");
        build.add(FFItems.SACABAMBASPIS.get(), "Sacabambaspis");
        build.add(FFItems.SACABAMBASPIS_BUCKET.get(), "Sacabambaspis Bucket");
        build.add(FFItems.SACABAMBASPIS_SPAWN_EGG.get(), "Sacabambaspis Spawn Egg");
        build.add(FFItems.GOLDFISH.get(), "Goldfish");
        build.add(FFItems.GOLDFISH_BUCKET.get(), "Goldfish Bucket");
        build.add(FFItems.GOLDFISH_SPAWN_EGG.get(), "Goldfish Spawn Egg");
        build.add(FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE.get(), "Smithing Template");

        //ENTITIES
        build.add("entity.fishy_fiesta.mackerel", "Mackerel");
        build.add("entity.fishy_fiesta.sacabambaspis", "Sacabambaspis");

        //EFFECTS
        build.add(FFEffects.ALLUREMENT.value(), "Allurement");

        //EFFECT DESCRIPTIONS
        build.add("effect.fishy_fiesta.allurement.description", "The user's gaze is directed towards clams with pearls.");

        //DAMAGE
        addDamage(build, FFDamageTypes.CLAM_BITE, "%1$s had their hand bitten off by Clam",
                "%2$s watched %1$s get their hand bitten off by Clam");

        //YAPPING TOOLTIPS COMPAT
        for (DyeColor colors : DyeColor.values()) {
            String dyeString = StringUtils.capitalize(StringUtils.replace(StringUtils.replace(StringUtils.replace(colors.getName(),
                    "_", " "), "gray", "Gray"), "blue", "Blue"));

            addYT(build, FFBlocks.getDyedRiverRocks(colors.getId()), "Not safe for consumption");
        }

        addYT(build, FFBlocks.RIVER_ROCKS.get(), "Not safe for consumption");
        addYT(build, FFItems.CROWN.get(), "Fit for a queen!");
        addYT(build, FFItems.IRON_HOOK.get(), "An iron attachment to improve a fishing rod"); //todo maybe add proper description?
        addYT(build, FFItems.GOLDEN_HOOK.get(), "A golden attachment to improve a fishing rod"); //todo maybe add proper description?
        addYT(build, FFBlocks.BLUEPETRA.get(), "A tough pale rock found within boulders underwater");
        addYT(build, FFBlocks.BLUEPETRA_STAIRS.get(), "Tough stairs constructed from bluepetra");
        addYT(build, FFBlocks.BLUEPETRA_SLAB.get(), "Tough slabs constructed from bluepetra");
        addYT(build, FFBlocks.BLUEPETRA_WALL.get(), "A tough wall that can connect to other walls, too high to jump over");
        addYT(build, FFBlocks.POLISHED_BLUEPETRA.get(), "A block of bluepetra that has been polished");
        addYT(build, FFBlocks.POLISHED_BLUEPETRA_STAIRS.get(), "Tough stairs constructed from polished bluepetra");
        addYT(build, FFBlocks.POLISHED_BLUEPETRA_SLAB.get(), "Tough slabs constructed from polished bluepetra");
        addYT(build, FFBlocks.POLISHED_BLUEPETRA_WALL.get(), "A tough wall that can connect to other walls, too high to jump over");
        addYT(build, FFBlocks.BLUEPETRA_BRICKS.get(), "Bluepetra compacted into bricks");
        addYT(build, FFBlocks.BLUEPETRA_BRICK_STAIRS.get(), "Tough stairs constructed from bluepetra bricks");
        addYT(build, FFBlocks.BLUEPETRA_BRICK_SLAB.get(), "Tough slabs constructed from bluepetra bricks");
        addYT(build, FFBlocks.BLUEPETRA_BRICK_WALL.get(), "A tough wall that can connect to other walls, too high to jump over");
        addYT(build, FFItems.MACKEREL.get(), "A common size 1 fish found in forest lakes");
        addYT(build, FFItems.COOKED_MACKEREL.get(), "A small searing piece of delicious meat");
        addYT(build, FFItems.MACKEREL_SPAWN_EGG.get(), "A size 1 fish that lives in forest lakes");
        addYT(build, FFBlocks.CLAM.get(), "Watch your fingers!");
        addYT(build, FFItems.SILVER_PEARL.get(), "A cold orb that shimmers faintly in the moonlight");
        addYT(build, FFItems.MURKY_PEARL.get(), "A cold orb that shimmers adequately in the moonlight");
        addYT(build, FFItems.ROSE_PEARL.get(), "A cold orb that shimmers immensely in the moonlight");
        addYT(build, FFItems.SACABAMBASPIS.get(), "A thought to be lost size 1 fish found in deep ancient oceans");
        addYT(build, FFItems.SACABAMBASPIS_SPAWN_EGG.get(), "A size 1 fish that lives in deep ancient oceans");
        addYT(build, FFBlocks.COLD_THERMOSLATE.get(), "A tough rock found forming thermal vents");
        addYT(build, FFBlocks.COLD_THERMOSLATE_STAIRS.get(), "Tough stairs constructed from cold thermoslate");
        addYT(build, FFBlocks.COLD_THERMOSLATE_SLAB.get(), "Tough slabs constructed from cold thermoslate");
        addYT(build, FFBlocks.COLD_THERMOSLATE_WALL.get(), "A tough wall that can connect to other walls, too high to jump over");
        addYT(build, FFBlocks.COLD_THERMOSLATE_VENT.get(), "Burns to the touch!");
        addYT(build, FFBlocks.DEAD_SEAGRASS.get(), "Seagrass that has died out and been covered in sand");
        addYT(build, FFBlocks.WARM_THERMOSLATE.get(), "A tough rock found forming thermal vents");
        addYT(build, FFBlocks.WARM_THERMOSLATE_STAIRS.get(), "Tough stairs constructed from warm thermoslate");
        addYT(build, FFBlocks.WARM_THERMOSLATE_SLAB.get(), "Tough slabs constructed from warm thermoslate");
        addYT(build, FFBlocks.WARM_THERMOSLATE_WALL.get(), "A tough wall that can connect to other walls, too high to jump over");
        addYT(build, FFBlocks.WARM_THERMOSLATE_VENT.get(), "Burns even more to the touch!!!");
        addYT(build, FFBlocks.DUNE_SAND.get(), "Sand that has been pushed into wavy patterns");
        addYT(build, FFBlocks.DUNE_SAND_LAYER.get(), "Wavy sand that has built up in a layer");
        addYT(build, FFBlocks.MOSSY_SANDSTONE.get(), "Yet another mossy block");
        addYT(build, FFBlocks.MOSSY_CHISELED_SANDSTONE.get(), "Yet another yet another mossy block");
        addYT(build, FFBlocks.CRACKED_BLUEPETRA_BRICKS.get(), "Bluepetra bricks that took a beating");
        addYT(build, FFBlocks.COLD_THERMOSLATE_BRICKS.get(), "Cold thermoslate compacted into bricks");
        addYT(build, FFBlocks.COLD_THERMOSLATE_BRICK_STAIRS.get(), "Tough stairs constructed from cold thermoslate bricks");
        addYT(build, FFBlocks.COLD_THERMOSLATE_BRICK_SLAB.get(), "Tough slabs constructed from cold thermoslate bricks");
        addYT(build, FFBlocks.COLD_THERMOSLATE_BRICK_WALL.get(), "A tough wall that can connect to other walls, too high to jump over");
        addYT(build, FFBlocks.WARM_THERMOSLATE_BRICKS.get(), "Warm thermoslate compacted into bricks");
        addYT(build, FFBlocks.WARM_THERMOSLATE_BRICK_STAIRS.get(), "Tough stairs constructed from warm thermoslate bricks");
        addYT(build, FFBlocks.WARM_THERMOSLATE_BRICK_SLAB.get(), "Tough slabs constructed from warm thermoslate bricks");
        addYT(build, FFBlocks.WARM_THERMOSLATE_BRICK_WALL.get(), "A tough wall that can connect to other walls, too high to jump over");
        addYT(build, FFItems.GOLDFISH.get(), "A large size 1 fish found in rivers");
        addYT(build, FFItems.GOLDFISH_SPAWN_EGG.get(), "A large size 1 fish that lives in rivers");
        addYT(build, FFBlocks.SILVER_PEARL_LANTERN.get(), "A cold light that shimmers based on the moon phase");
        addYT(build, FFBlocks.MURKY_PEARL_LANTERN.get(), "A cold light that shimmers based on the moon phase");
        addYT(build, FFBlocks.ROSE_PEARL_LANTERN.get(), "A cold light that shimmers based on the moon phase");
        addYT(build, FFBlocks.SILVER_PEARL_BLOCK.get(), "A heap of cold orbs that faintly shimmer in the moonlight");
        addYT(build, FFBlocks.MURKY_PEARL_BLOCK.get(), "A heap of cold orbs that adequately shimmer in the moonlight");
        addYT(build, FFBlocks.ROSE_PEARL_BLOCK.get(), "A heap of cold orbs that immensely shimmer in the moonlight");
        addYT(build, FFBlocks.BLUEPETRA_STATUE.get(), "An ancient statue from an unknown civilization");
        addYT(build, FFBlocks.SILVER_ENAMELED_GLASS.get(), "The light faintly passes through the glimmering stained panels");
        addYT(build, FFBlocks.MURKY_ENAMELED_GLASS.get(), "The light faintly passes through the glimmering stained panels");
        addYT(build, FFBlocks.ROSE_ENAMELED_GLASS.get(), "The light faintly passes through the glimmering stained panels");
        addYT(build, FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE.get(), "A silver pearl tablet that can be used to trim armor");
        addYT(build, FFItems.MEANDER_BANNER_PATTERN.get(), "A wave that can be dyed onto banners");
        addYT(build, FFBlocks.RED_SEAGRASS.get(), "i forgot the tooltip for this, tell yirmiri if u see this"); //todo
        addYT(build, FFBlocks.RED_KELP.get(), "i forgot the tooltip for this, tell yirmiri if u see this"); //todo
        addYT(build, FFBlocks.RED_MOSS_BLOCK.get(), "i forgot the tooltip for this, tell yirmiri if u see this"); //todo
        addYT(build, FFBlocks.RED_MOSS_CARPET.get(), "i forgot the tooltip for this, tell yirmiri if u see this"); //todo
        addYT(build, FFBlocks.RED_MOSSY_COBBLESTONE.get(), "i forgot the tooltip for this, tell yirmiri if u see this"); //todo
        addYT(build, FFBlocks.RED_MOSSY_COBBLESTONE_STAIRS.get(), "i forgot the tooltip for this, tell yirmiri if u see this"); //todo
        addYT(build, FFBlocks.RED_MOSSY_COBBLESTONE_SLAB.get(), "i forgot the tooltip for this, tell yirmiri if u see this"); //todo
        addYT(build, FFBlocks.RED_MOSSY_COBBLESTONE_WALL.get(), "i forgot the tooltip for this, tell yirmiri if u see this"); //todo
        addYT(build, FFBlocks.RED_MOSSY_STONE_BRICKS.get(), "i forgot the tooltip for this, tell yirmiri if u see this"); //todo
        addYT(build, FFBlocks.RED_MOSSY_STONE_BRICK_STAIRS.get(), "i forgot the tooltip for this, tell yirmiri if u see this"); //todo
        addYT(build, FFBlocks.RED_MOSSY_STONE_BRICK_SLAB.get(), "i forgot the tooltip for this, tell yirmiri if u see this"); //todo
        addYT(build, FFBlocks.INFESTED_RED_MOSSY_STONE_BRICKS.get(), "i forgot the tooltip for this, tell yirmiri if u see this"); //todo
    }

    private void addDamage(TranslationBuilder build, ResourceKey<DamageType> type, String deathMsg, String killMsg) {
        build.add(type.location().toLanguageKey(), deathMsg);
        build.add("death.attack." + type.location().toLanguageKey(), deathMsg);
        build.add("death.attack." + type.location().toLanguageKey() + ".player", killMsg);
    }

    public static void addYT(FabricLanguageProvider.TranslationBuilder build, Block block, String tooltip) {
        build.add("yapping_tooltips." + block.getDescriptionId() + ".desc", tooltip);
    }

    public static void addYT(FabricLanguageProvider.TranslationBuilder build, Supplier<Block> block, String tooltip) {
        build.add("yapping_tooltips." + block.get().getDescriptionId() + ".desc", tooltip);
    }

    public static void addYT(FabricLanguageProvider.TranslationBuilder builder, Item item, String tooltip) {
        builder.add("yapping_tooltips." + item.getDescriptionId() + ".desc", tooltip);
    }
}
