package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.RunicLib;
import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.yirmiri.fishy_fiesta.FishyFiesta;

import java.util.function.Supplier;

public class FFSounds {
    //BIOME MUSIC
    public static final Holder<SoundEvent> SCARLET_SHALLOWS = register("music.biome.scarlet_shallows");

    //MISC
    public static final Holder<SoundEvent> CRATE_OPEN = register("block.crate.open");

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

    private static Holder<SoundEvent> register(String id) {
        return RLServices.REGISTRY.registerForHolder(BuiltInRegistries.SOUND_EVENT, FishyFiesta.MOD_ID, id, SoundEvent.createVariableRangeEvent(RunicLib.customid(FishyFiesta.MOD_ID, id)));
    }

    public static void loadSounds() {
    }
}
