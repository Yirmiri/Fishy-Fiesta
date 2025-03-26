package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.registry.FFBlocks;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.azurune.fishy_fiesta.util.FishyFiestaUtil;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

import static net.azurune.fishy_fiesta.util.FishyFiestaUtil.toSentanceCase;

public class FFLangProvider extends FabricLanguageProvider {
    public static final String ID = "minecraft.";
    public static final String MOD_ID = "fishy_fiesta.";
    public static final String YT_ID = "yapping_tooltips.";

    Set<String> usedTranslationKeys = new HashSet<>();

    public FFLangProvider(FabricDataOutput dataGenerator, CompletableFuture<RegistryWrapper.WrapperLookup> lookup) {
        super(dataGenerator, "en_us", lookup);
    }

    private void generate(TranslationBuilder translationBuilder, String key, String translation) {
        if(usedTranslationKeys.contains(key)) {
            return;
        }
        translationBuilder.add(key, translation);
        usedTranslationKeys.add(key);
    }

    private void generate(TranslationBuilder translationBuilder, Block block, String translation) {
        generate(translationBuilder, block.getTranslationKey(), translation);
    }

    private void generate(TranslationBuilder translationBuilder, Item item, String translation) {
        generate(translationBuilder, item.getTranslationKey(), translation);
    }

    @Override
    public void generateTranslations(RegistryWrapper.WrapperLookup lookup, TranslationBuilder build) {
        //BUCKETS
        generate(build, FFItems.MACKEREL_BUCKET, "Bucket of Mackerel");
        generate(build, FFItems.GOLDFISH_BUCKET, "Bucket of Goldfish");
        generate(build, FFItems.JUNE_SUCKER_BUCKET, "Bucket of June Sucker");
        generate(build, FFItems.SHRIMP_BUCKET, "Bucket of Shrimp");
        generate(build, FFItems.SACABAMBASPIS_BUCKET, "Bucket of Sacabambaspis");
        generate(build, FFItems.TETRA_BUCKET, "Bucket of Tetra");
        generate(build, FFItems.RED_SNAPPER_BUCKET, "Bucket of Red Snapper");
        generate(build, FFItems.CROWNFISH_BUCKET, "Bucket of Crownfish");
        generate(build, FFItems.MOSSFIN_BUCKET, "Bucket of Mossfin");
        generate(build, FFItems.RAINBOW_TROUT_BUCKET, "Bucket of Rainbow Trout");
        generate(build, FFItems.NOVAJELLY_BUCKET, "Bucket of Novajelly");
        generate(build, FFItems.CARP_BUCKET, "Bucket of Carp");
        generate(build, FFItems.PARROTFISH_BUCKET, "Bucket of Parrotfish");
        generate(build, FFItems.SILVER_FISH_BUCKET, "Bucket of Silver Fish");
        generate(build, FFItems.KOI_BUCKET, "Bucket of Koi");
        generate(build, FFItems.BASS_BUCKET, "Bucket of Bass");
        generate(build, FFItems.CORNETFISH_BUCKET, "Bucket of Cornetfish");
        generate(build, FFItems.OARFISH_BUCKET, "Bucket of Oarfish");
        generate(build, FFItems.RAZORBACK_BUCKET, "Bucket of Razorback");

        //only if cooked variant is present
        generate(build, FFItems.MACKEREL, "Raw Mackerel");
        generate(build, FFItems.JUNE_SUCKER, "Raw June Sucker");
        generate(build, FFItems.SHRIMP, "Raw Shrimp");
        generate(build, FFItems.RED_SNAPPER, "Raw Red Snapper");
        generate(build, FFItems.RAINBOW_TROUT, "Raw Rainbow Trout");
        generate(build, FFItems.CARP, "Raw Carp");
        generate(build, FFItems.BASS, "Raw Bass");
        generate(build, FFItems.RAZORBACK, "Raw Razorback");

        //fake rarities cuz too much effort
        generate(build, FFItems.ANCIENT_GADGET, "§7Ancient Gadget");
        generate(build, FFItems.ANOMALOUS_DEVICE, "§7Anomalous Device");
        generate(build, FFItems.FRAGMENTED_UTENSIL, "§7Fragmented Utensil");
        generate(build, FFItems.STAINED_LENS, "§7Stained Lens");
        generate(build, FFItems.IRON_CAN, "§7Iron Can");
        generate(build, FFItems.RED_FISH, "Swedish Fish");
        generate(build, FFItems.COPPER_CAN, "§7Copper Can");
        generate(build, FFItems.CERAMIC_SHARDS, "§7Ceramic Shards");
        generate(build, FFItems.EMERALD_AMULET, "§7Emerald Amulet");
        generate(build, FFItems.SHATTERED_PIKE, "§7Shattered Pike");
        generate(build, FFItems.FRACTURED_BLADE, "§7Fractured Blade");
        generate(build, FFItems.FRAGMENTED_STAFF, "§7Fragmented Staff");
        generate(build, FFItems.BIZARRE_CD, "§7Bizarre CD");
        generate(build, FFItems.TWISTED_BEAK, "§7Twisted Beak");
        generate(build, FFItems.FORGOTTEN_CROWN, "§7Forgotten Crown");
        generate(build, FFItems.SACRILEGIOUS_HALO, "§7Sacrilegious Halo");

        //EVERYTHING ELSE
        generate(build, FFBlocks.SILVER_PEARL_BLOCK, "Block of Silver Pearls");
        generate(build, FFBlocks.MURKY_PEARL_BLOCK, "Block of Murky Pearls");
        generate(build, FFBlocks.ROSE_PEARL_BLOCK, "Block of Rose Pearls");

        generate(build, FFItems.CLUMP_OF_MOSS, "Clump of Moss");
        generate(build, FFItems.MESSAGE_IN_A_BOTTLE, "Message in a Bottle");
        generate(build, FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE, "Smithing Template");

        //MISC
        build.add("enchantment.fishy_fiesta.misfortune_curse", "Curse of Misfortune");
        build.add("tooltip.item.crown_lydia_birthday", "Happy Birthday Yirmiri!");
        generate(build, "itemgroup.feesh", "Fishy Fiesta");
        build.add("item.fishy_fiesta.meander_banner_pattern.desc", "Meander");

        //TRIMS
        build.add("trim_pattern.fishy_fiesta.wave", "Wave Armor Trim");

        generate(build, "trim_material.fishy_fiesta.silver_pearl", "Silver Material");
        generate(build, "trim_material.fishy_fiesta.murky_pearl", "Murky Material");
        generate(build, "trim_material.fishy_fiesta.rose_pearl", "Rose Material");

        //BANNER PATTERNS
        for (String color : FishyFiestaUtil.VANILLA_COLORS) {
            build.add("block.fishy_fiesta.banner.meander." + color, toSentanceCase(color) + " Meander");
        }

        //ENTITY
        generate(build, "entity.fishy_fiesta.brittle_bottle", "Brittle Bottle");
        generate(build, "entity.fishy_fiesta.swordfish", "Swordfish");
        generate(build, "entity.fishy_fiesta.mackerel", "Mackerel");
        generate(build, "entity.fishy_fiesta.goldfish", "Goldfish");
        generate(build, "entity.fishy_fiesta.june_sucker", "June Sucker");
        generate(build, "entity.fishy_fiesta.shrimp", "Shrimp");
        generate(build, "entity.fishy_fiesta.sacabambaspis", "Sacabambaspis");
        generate(build, "entity.fishy_fiesta.tetra", "Tetra");
        generate(build, "entity.fishy_fiesta.red_snapper", "Red Snapper");
        generate(build, "entity.fishy_fiesta.crownfish", "Crownfish");
        generate(build, "entity.fishy_fiesta.mossfin", "Mossfin");
        generate(build, "entity.fishy_fiesta.rainbow_trout", "Rainbow Trout");
        generate(build, "entity.fishy_fiesta.novajelly", "Novajelly");
        generate(build, "entity.fishy_fiesta.carp", "Carp");
        generate(build, "entity.fishy_fiesta.parrotfish", "Parrotfish");
        generate(build, "entity.fishy_fiesta.silver_fish", "Silver Fish");
        generate(build, "entity.fishy_fiesta.koi", "Koi");
        generate(build, "entity.fishy_fiesta.hectorfish", "Hectorfish");
        generate(build, "entity.fishy_fiesta.bass", "Bass");
        generate(build, "entity.fishy_fiesta.cornetfish", "Cornetfish");
        generate(build, "entity.fishy_fiesta.oarfish", "Oarfish");
        generate(build, "entity.fishy_fiesta.razorback", "Razorback");

        for (Identifier id : FishyFiestaUtil.allBlockIdsInNamespace(FishyFiesta.MOD_ID)) {
            String key = Registries.BLOCK.get(id).getTranslationKey();
            if (usedTranslationKeys.contains(key)) {
                continue;
            }

            usedTranslationKeys.add(key);
            build.add(key, toSentanceCase(id.getPath()));
        }

        for (Identifier id : FishyFiestaUtil.allItemIdsInNamespace(FishyFiesta.MOD_ID)) {
            String key = Registries.ITEM.get(id).getTranslationKey();
            if (usedTranslationKeys.contains(key)) {
                continue;
            }

            usedTranslationKeys.add(key);
            build.add(key, toSentanceCase(id.getPath()));
        }

        //SOUNDS
        build.add("sounds.fishy_fiesta.puffer_block.burp", "Puffer Block Burps");

        //EFFECTS
        build.add("effect.fishy_fiesta.shocking", "Shocking");
        build.add("effect.fishy_fiesta.shocking.description", "Chance to shock nearby attackers, does more damage when entities are wet");

        build.add("item.minecraft.potion.effect.shocking_potion", "Potion of Jellypunch");
        build.add("item.minecraft.splash_potion.effect.shocking_potion", "Splash Potion of Jellypunch");
        build.add("item.minecraft.lingering_potion.effect.shocking_potion", "Lingering Potion of Jellypunch");
        build.add("item.minecraft.tipped_arrow.effect.shocking_potion", "Arrow of Jellypunch");

        build.add("item.minecraft.potion.effect.luck_potion", "Potion of Luck");
        build.add("item.minecraft.splash_potion.effect.luck_potion", "Splash Potion of Luck");
        build.add("item.minecraft.lingering_potion.effect.luck_potion", "Lingering Potion of Luck");
        build.add("item.minecraft.tipped_arrow.effect.luck_potion", "Arrow of Luck");

        build.add("item.minecraft.potion.effect.long_luck_potion", "Potion of Luck");
        build.add("item.minecraft.splash_potion.effect.long_luck_potion", "Splash Potion of Luck");
        build.add("item.minecraft.lingering_potion.effect.long_luck_potion", "Lingering Potion of Luck");
        build.add("item.minecraft.tipped_arrow.effect.long_luck_potion", "Arrow of Luck");

        build.add("item.minecraft.potion.effect.super_long_luck_potion", "Potion of Luck");
        build.add("item.minecraft.splash_potion.effect.super_long_luck_potion", "Splash Potion of Luck");
        build.add("item.minecraft.lingering_potion.effect.super_long_luck_potion", "Lingering Potion of Luck");
        build.add("item.minecraft.tipped_arrow.effect.super_long_luck_potion", "Arrow of Luck");

        build.add("effect.fishy_fiesta.sugar_rush", "Sugar Rush");
        build.add("effect.fishy_fiesta.sugar_rush.description", "Increases movement speed the closer to death the user is, grants immunity to sugar crash but grants it upon ending this effect");

        build.add("effect.fishy_fiesta.sugar_crash", "Sugar Crash");
        build.add("effect.fishy_fiesta.sugar_crash.description", "Decreases movement speed the closer to death the user is");

        build.add("effect.fishy_fiesta.immunity", "Immunity");
        build.add("effect.fishy_fiesta.immunity.description", "Grants immunity to any effects in the immunity_removes tag (default: hunger, nausea, blindness, poison, and wither)");

        build.add("item.minecraft.potion.effect.antidote_potion", "Potion of Antidote");
        build.add("item.minecraft.splash_potion.effect.antidote_potion", "Splash Potion of Antidote");
        build.add("item.minecraft.lingering_potion.effect.antidote_potion", "Lingering Potion of Antidote");
        build.add("item.minecraft.tipped_arrow.effect.antidote_potion", "Arrow of Antidote");
        
        //DAMAGE
        build.add("death.attack.fishy_fiesta.bottle", "%1$s was filled with broken glass shards");
        build.add("death.attack.fishy_fiesta.bottle.player", "%2$s filled %1$s with broken glass shards");
        build.add("death.attack.fishy_fiesta.swordfish", "%1$s was pierced by a Swordfish");
        build.add("death.attack.fishy_fiesta.swordfish.player", "%1$s was pierced by a Swordfish thrown by %2$s");
        build.add("death.attack.fishy_fiesta.shock", "%1$s had their heart stopped");
        build.add("death.attack.fishy_fiesta.shock.player", "%1$s had their heart stopped by %2$s");

        //MESSAGES (IN BOTTLES)
        build.add("bottle_message.fishy_fiesta.red_msg", "Download grammar and spelling checker for Swedish");
        build.add("bottle_message.fishy_fiesta.msg", "This message will never show up in game");
        build.add("bottle_message.fishy_fiesta.msg0", "I forgot this message so now I'll share with the world that I forgot this message");
        build.add("bottle_message.fishy_fiesta.msg1", "You know what that means, FISH");
        build.add("bottle_message.fishy_fiesta.msg2", "So pick up your brush, and paint, the world, §4RED");
        build.add("bottle_message.fishy_fiesta.msg3", "We are gonna need a bigger rod");
        build.add("bottle_message.fishy_fiesta.msg4", "IT'S ME");
        build.add("bottle_message.fishy_fiesta.msg5", "Never suggest Swedish");
        build.add("bottle_message.fishy_fiesta.msg6", "According to all known laws of aviation...");
        build.add("bottle_message.fishy_fiesta.msg7", "This sentence is FALSE!");
        build.add("bottle_message.fishy_fiesta.msg8", "Tell em to make it count");
        build.add("bottle_message.fishy_fiesta.msg9", "The bears told me to.");
        build.add("bottle_message.fishy_fiesta.msg10", "You're gonna need a bigger ukulele");
        build.add("bottle_message.fishy_fiesta.msg11", "The factory must grow!");
        build.add("bottle_message.fishy_fiesta.msg12", "Still waiting on HeccoLib");
        build.add("bottle_message.fishy_fiesta.msg13", "§4Collect my pages");
        build.add("bottle_message.fishy_fiesta.msg14", "Go go gadget kill everyone I win");
        build.add("bottle_message.fishy_fiesta.msg15", "It has been weeks and still no sign of size 2");
        build.add("bottle_message.fishy_fiesta.msg16", "A chair is a piece of furniture with a raised surface supported by legs.");
        build.add("bottle_message.fishy_fiesta.msg17", "The juice makes you see faster");
        build.add("bottle_message.fishy_fiesta.msg18", "If you can read this, please help. I've been stranded on an island off the shore for weeks now... (1/7)");
        build.add("bottle_message.fishy_fiesta.msg19", "...so I set sail with a months work of cooked fish, but the waves sank my ship before I could find anything. (3/7)");
        build.add("bottle_message.fishy_fiesta.msg20", "...Set sail towards the big dipper, you will find... (6/7)");
        build.add("bottle_message.fishy_fiesta.msg21", "-2055 42 7009");
        build.add("bottle_message.fishy_fiesta.msg22", "appledog at 256 -69");
        build.add("bottle_message.fishy_fiesta.msg23", "Use your ability and find size 2");
        build.add("bottle_message.fishy_fiesta.msg24", "Did you know squids live between 1 and 3 years?");
        build.add("bottle_message.fishy_fiesta.msg25", "Say, you're good at murder. Could you - ow - murder this bird for me?");
        build.add("bottle_message.fishy_fiesta.msg26", "This is the part where he kills you!");
        build.add("bottle_message.fishy_fiesta.msg27", "Journey from a jar to the sky.");
        build.add("bottle_message.fishy_fiesta.msg28", "I'm gonna get my engineers to invent a combustible lemon that'll burn your house down!");
        build.add("bottle_message.fishy_fiesta.msg29", "Gamers, please open your rockstar energy drinks and let's freaking game");
        build.add("bottle_message.fishy_fiesta.msg30", "Welcome back gamer"); //redeyevain.com reference v_v
        build.add("bottle_message.fishy_fiesta.msg31", "https://discord.gg/jmHpajd");
        build.add("bottle_message.fishy_fiesta.msg32", "You're the moron they built to make me an idiot");
        build.add("bottle_message.fishy_fiesta.msg33", "Why do we all have to wear these ridiculous ties!");
        build.add("bottle_message.fishy_fiesta.msg34", "Finish The Fight");
        build.add("bottle_message.fishy_fiesta.msg35", "I'm writing this one during a category 5 hurricane");
        build.add("bottle_message.fishy_fiesta.msg36", "All gamblers quit before their big win");
        build.add("bottle_message.fishy_fiesta.msg37", "Guess we doin circles now");
        build.add("bottle_message.fishy_fiesta.msg38", "Were it so easy...");
        build.add("bottle_message.fishy_fiesta.msg39", "Wake up and… smell the ashes.");
        build.add("bottle_message.fishy_fiesta.msg40", "A Journey's End");
        build.add("bottle_message.fishy_fiesta.msg41", "Download Swedish.");
        build.add("bottle_message.fishy_fiesta.msg42", "Appledog content update when?");
        build.add("bottle_message.fishy_fiesta.msg43", "EkelCretions when Parts & Rafts creative tab");
        build.add("bottle_message.fishy_fiesta.msg44", "Snow Pig by Uraneptus is the best mod ever, go download");
        build.add("bottle_message.fishy_fiesta.msg45", "Guess we doin quotes now");
        build.add("bottle_message.fishy_fiesta.msg46", "Yummers");
        build.add("bottle_message.fishy_fiesta.msg47", "One man's trash is another man's treasure");
        build.add("bottle_message.fishy_fiesta.msg48", "The world looks §4RED.");
        build.add("bottle_message.fishy_fiesta.msg49", "The world looks WHITE.");
        build.add("bottle_message.fishy_fiesta.msg50", "Sam deserved it");
        build.add("bottle_message.fishy_fiesta.msg51", "It's only been a week, but it feels like a year");
        build.add("bottle_message.fishy_fiesta.msg52", "You are no god, but i shall feed on your essence regardless");
        build.add("bottle_message.fishy_fiesta.msg53", "Just give me one more day...");
        build.add("bottle_message.fishy_fiesta.msg54", "me ung gaga");
        build.add("bottle_message.fishy_fiesta.msg55", "If I am what I eat, then I truly am an innocent man");
        build.add("bottle_message.fishy_fiesta.msg56", "Psst, inside sources indicate that Aurynium will release 2055");
        build.add("bottle_message.fishy_fiesta.msg57", "My life is my job and im not getting bread from it this is ridiculous!");
        build.add("bottle_message.fishy_fiesta.msg58", "There aren’t any cheese and crackers in jail, gromit");
        build.add("bottle_message.fishy_fiesta.msg59", "Rebel is coming.");
        build.add("bottle_message.fishy_fiesta.msg60", "Jay is the best");
        build.add("bottle_message.fishy_fiesta.msg61", "Also try Bountiful Fares!");
        build.add("bottle_message.fishy_fiesta.msg62", "Also try Excessive Building!");
        build.add("bottle_message.fishy_fiesta.msg63", "Also try El's n L's Dye Mod!");
        build.add("bottle_message.fishy_fiesta.msg64", "Also try Fishy Fiesta... wait");
        build.add("bottle_message.fishy_fiesta.msg65", "Also try Hexed!");
        build.add("bottle_message.fishy_fiesta.msg66", "Also try Secure Craft Protect!");
        build.add("bottle_message.fishy_fiesta.msg67", "Would you like a bitter brew with that?");

        //PAINTINGS
        build.add("painting.fishy_fiesta.floorfish.title", "Floorfish");
        build.add("painting.fishy_fiesta.floorfish.author", "Hecco");
        build.add("painting.fishy_fiesta.shoefish.title", "Shoefish");
        build.add("painting.fishy_fiesta.shoefish.author", "Hecco");
        build.add("painting.fishy_fiesta.built_different.title", "Built Different");
        build.add("painting.fishy_fiesta.built_different.author", "Hecco");
        build.add("painting.fishy_fiesta.bubbles.title", "Bubbles");
        build.add("painting.fishy_fiesta.bubbles.author", "drisfsh");

        //FISH WEIGHTS
        build.add("item." + ID + "cod.weight", "12lbs");
        build.add("item." + ID + "salmon.weight", "9lbs");
        build.add("item." + ID + "pufferfish.weight", "20lbs");
        build.add("item." + ID + "tropical_fish.weight", "7lbs");
        build.add("item." + MOD_ID + "mackerel.weight", "4lbs");
        build.add("item." + MOD_ID + "goldfish.weight", "60lbs"); //based off the real fat goldfish weight
        build.add("item." + MOD_ID + "june_sucker.weight", "7lbs");
        build.add("item." + MOD_ID + "sacabambaspis.weight", "27lbs");
        build.add("item." + MOD_ID + "tetra.weight", "0.2lbs");
        build.add("item." + MOD_ID + "red_fish.weight", "0.0130073lbs");
        build.add("item." + MOD_ID + "red_snapper.weight", "28lbs");
        build.add("item." + MOD_ID + "crownfish.weight", "17lbs");
        build.add("item." + MOD_ID + "mossfin.weight", "3lbs");
        build.add("item." + MOD_ID + "rainbow_trout.weight", "6lbs");
        build.add("item." + MOD_ID + "carp.weight", "10lbs");
        build.add("item." + MOD_ID + "parrotfish.weight", "38lbs");
        build.add("item." + MOD_ID + "silver_fish.weight", "15lbs");
        build.add("item." + MOD_ID + "koi.weight", "16lbs");
        build.add("item." + MOD_ID + "bass.weight", "12lbs");
        build.add("item." + MOD_ID + "cornetfish.weight", "6lbs");
        build.add("item." + MOD_ID + "oarfish.weight", "600lbs");
        build.add("item." + MOD_ID + "razorback.weight", "15lbs");

        //YAPPING TOOLTIPS COMPAT
        build.add(YT_ID + "item." + MOD_ID + "crown.desc", "Heavy is the crown...");
        build.add(YT_ID + "item." + MOD_ID + "mackerel_spawn_egg.desc", "A size 1 fish that lives in forest lakes");
        build.add(YT_ID + "item." + MOD_ID + "mackerel.desc", "A common size 1 fish found in forest lakes");
        build.add(YT_ID + "item." + MOD_ID + "cooked_mackerel.desc", "A small searing piece of delicious meat");
        build.add(YT_ID + "item." + MOD_ID + "goldfish_spawn_egg.desc", "A large size 1 fish that lives in rivers");
        build.add(YT_ID + "item." + MOD_ID + "goldfish.desc", "The snack that smiles back!");
        build.add(YT_ID + "item." + MOD_ID + "june_sucker_spawn_egg.desc", "A size 1 fish that lives in rivers");
        build.add(YT_ID + "item." + MOD_ID + "june_sucker.desc", "A size 1 fish that is nearing extinction");
        build.add(YT_ID + "item." + MOD_ID + "cooked_june_sucker.desc", "A small searing piece of delicious meat");
        build.add(YT_ID + "item." + MOD_ID + "shrimp_spawn_egg.desc", "A size 1 critter that lives in most oceans");
        build.add(YT_ID + "item." + MOD_ID + "shrimp.desc", "$6 DOLLAR SHRIMP SPECIAL");
        build.add(YT_ID + "item." + MOD_ID + "fried_shrimp.desc", "$12 DOLLAR SHRIMP SPECIAL");
        build.add(YT_ID + "item." + MOD_ID + "sacabambaspis_spawn_egg.desc", "A size 1 fish that lives in ancient waters");
        build.add(YT_ID + "item." + MOD_ID + "sacabambaspis.desc", "An ancient size 1 fish- tastes rather strange");
        build.add(YT_ID + "item." + MOD_ID + "empty_bottle.desc", "A fragile bottle that can be thrown");
        build.add(YT_ID + "item." + MOD_ID + "message_in_a_bottle.desc", "Can be opened for a random message");
        build.add(YT_ID + "block." + MOD_ID + "puffer_block.desc", "A size 0.5 fish, can be fed carrots");
        build.add(YT_ID + "item." + MOD_ID + "red_snapper_spawn_egg.desc", "A size 1 fish that lives in warm waters");
        build.add(YT_ID + "item." + MOD_ID + "red_snapper.desc", "A common size 1 fish found in warm waters");
        build.add(YT_ID + "item." + MOD_ID + "cooked_red_snapper.desc", "A searing piece of delicious meat");
        build.add(YT_ID + "item." + MOD_ID + "tetra_spawn_egg.desc", "A size 1 fish, can barely breathe outside of water");
        build.add(YT_ID + "item." + MOD_ID + "tetra.desc", "A small common size 1 fish, a pathetic creature that isn't even worth eating");
        build.add(YT_ID + "item." + MOD_ID + "crownfish_spawn_egg.desc", "A stubborn size 1 fish that swims alone in deep caves");
        build.add(YT_ID + "item." + MOD_ID + "crownfish.desc", "A snack fit for a queen!");
        build.add(YT_ID + "item." + MOD_ID + "clump_of_moss.desc", "A disgusting clump of moss which can be fed to Mossfins");
        build.add(YT_ID + "item." + MOD_ID + "rainbow_trout_spawn_egg.desc", "A size 1 fish that lives in all kinds of rivers");
        build.add(YT_ID + "item." + MOD_ID + "rainbow_trout.desc", "A size 1 fish that is made up of many colors, hence it's name");
        build.add(YT_ID + "item." + MOD_ID + "cooked_rainbow_trout.desc", "A searing piece of not-so-colorful anymore meat");
        build.add(YT_ID + "item." + MOD_ID + "silver_fish_spawn_egg.desc", "A size 1 fish that lives in caves");
        build.add(YT_ID + "item." + MOD_ID + "silver_fish.desc", "Hey, isn't this fish already in the game?");
        //TODO - finish compatibility with Yapping Tooltips
    }
}
