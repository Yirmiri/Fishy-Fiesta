package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.RunicLib;
import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.JukeboxSong;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.util.AutoDiscoverSound;

import java.util.function.Supplier;

public class FFSounds {
    //JUKEBOX MUSIC
    public static final Holder<SoundEvent> CHA = register("cha");
    public static final ResourceKey<JukeboxSong> CHA_KEY = ResourceKey.create(Registries.JUKEBOX_SONG, RunicLib.customid(FishyFiesta.MOD_ID, "cha"));
    public static final Holder<SoundEvent> PROPEL = register("propel");
    public static final ResourceKey<JukeboxSong> PROPEL_KEY = ResourceKey.create(Registries.JUKEBOX_SONG, RunicLib.customid(FishyFiesta.MOD_ID, "propel"));
    public static final Holder<SoundEvent> PUFFER = register("puffer");
    public static final ResourceKey<JukeboxSong> PUFFER_KEY = ResourceKey.create(Registries.JUKEBOX_SONG, RunicLib.customid(FishyFiesta.MOD_ID, "puffer"));

    public static final Holder<SoundEvent> AMBIENCE_SIREN = register("siren_mono");
    public static final ResourceKey<JukeboxSong> AMBIENCE_SIREN_KEY = ResourceKey.create(Registries.JUKEBOX_SONG, RunicLib.customid(FishyFiesta.MOD_ID, "siren"));

    public static final Holder<SoundEvent> AMBIENCE_ARRHYTHMIA = register("arrhythmia_mono");
    public static final ResourceKey<JukeboxSong> AMBIENCE_ARRHYTHMIA_KEY = ResourceKey.create(Registries.JUKEBOX_SONG, RunicLib.customid(FishyFiesta.MOD_ID, "arrhythmia"));

    //BIOME MUSIC
    public static final Holder<SoundEvent> MUSIC_BRINELANDS = register("music.biome.brinelands");
    public static final Holder<SoundEvent> MUSIC_DEEP_END = register("music.biome.deep_end");

    //MISC
    public static final Holder<SoundEvent> CRATE_OPEN = register("block.crate.open");
    public static final Holder<SoundEvent> MESSAGE_BOTTLE_DEPOSIT = register("item.bottled_message.deposit");
    public static final Holder<SoundEvent> PINEAPPLE_SMACK = register("block.pineapple.smack");

    //PUFFER BLOCK
    public static final Holder<SoundEvent> PUFFER_BLOCK_BURP = register("block.puffer_block.burp");
    public static final Holder<SoundEvent> PUFFER_BLOCK_PLACE = register("block.puffer_block.place");
    public static final Holder<SoundEvent> PUFFER_BLOCK_STEP = register("block.puffer_block.step");
    public static final Holder<SoundEvent> PUFFER_BLOCK_BREAK = register("block.puffer_block.break");
    public static final Holder<SoundEvent> PUFFER_BLOCK_FALL = register("block.puffer_block.fall");
    public static final Holder<SoundEvent> PUFFER_BLOCK_HIT = register("block.puffer_block.hit");

    //SOFT ROCK
    public static final Holder<SoundEvent> SOFT_ROCK_PLACE = register("block.soft_rock.place");
    public static final Holder<SoundEvent> SOFT_ROCK_STEP = register("block.soft_rock.step");
    public static final Holder<SoundEvent> SOFT_ROCK_BREAK = register("block.soft_rock.break");
    public static final Holder<SoundEvent> SOFT_ROCK_FALL = register("block.soft_rock.fall");
    public static final Holder<SoundEvent> SOFT_ROCK_HIT = register("block.soft_rock.hit");

    //ILMENITE
    public static final Holder<SoundEvent> ILMENITE_PLACE = register("block.ilmenite.place");
    public static final Holder<SoundEvent> ILMENITE_STEP = register("block.ilmenite.step");
    public static final Holder<SoundEvent> ILMENITE_BREAK = register("block.ilmenite.break");
    public static final Holder<SoundEvent> ILMENITE_FALL = register("block.ilmenite.fall");
    public static final Holder<SoundEvent> ILMENITE_HIT = register("block.ilmenite.hit");

    public static final Holder<SoundEvent> ILMENITE_NOTE = register("block.ilmenite.note");
    public static final Holder<SoundEvent> VALVE_TURN = register("block.valve.turn");
    public static final Holder<SoundEvent> ARMOR_EQUIP_ILMENITE = register("armor.ilmenite.equip");

    //ILMENITE CHAIN
    public static final Holder<SoundEvent> ILMENITE_CHAIN_PLACE = register("block.ilmenite_chain.place");
    public static final Holder<SoundEvent> ILMENITE_CHAIN_STEP = register("block.ilmenite_chain.step");
    public static final Holder<SoundEvent> ILMENITE_CHAIN_BREAK = register("block.ilmenite_chain.break");
    public static final Holder<SoundEvent> ILMENITE_CHAIN_FALL = register("block.ilmenite_chain.fall");
    public static final Holder<SoundEvent> ILMENITE_CHAIN_HIT = register("block.ilmenite_chain.hit");

    //WHEN SIZE 2
    public static final Holder<SoundEvent> SUCCESS = register("misc.suck_cess");

    // DR ZEUS!!!
    public static final Holder<SoundEvent> MISC = register("dr_zeus_misc");
    public static final Holder<SoundEvent> RARE = register("dr_zeus_rare");
    @AutoDiscoverSound
    public static final Holder<SoundEvent> FUN_FACTS = register("fun_fact");
    @AutoDiscoverSound
    public static final Holder<SoundEvent> BOOM_1 = register("boom1");
    @AutoDiscoverSound
    public static final Holder<SoundEvent> BOOM_2 = register("boom2");
    @AutoDiscoverSound
    public static final Holder<SoundEvent> MITOSIS = register("mitosis");
    @AutoDiscoverSound
    public static final Holder<SoundEvent> INSPO = register("inspo");
    @AutoDiscoverSound
    public static final Holder<SoundEvent> SLEEP = register("sleep");
    @AutoDiscoverSound
    public static final Holder<SoundEvent> LOOK = register("look");

    private static Holder<SoundEvent> register(String id) {
        return RLServices.REGISTRY.registerForHolder(BuiltInRegistries.SOUND_EVENT, FishyFiesta.MOD_ID, id, SoundEvent.createVariableRangeEvent(RunicLib.customid(FishyFiesta.MOD_ID, id)));
    }

    public static void load() {
    }
}
