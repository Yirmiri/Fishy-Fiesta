package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.RunicLib;
import net.azurune.runiclib.core.platform.Services;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.yirmiri.fishy_fiesta.FishyFiesta;

import java.util.function.Supplier;

public class FFSounds {
    //SOFT ROCK
    public static final Supplier<SoundEvent> SOFT_ROCK_PLACE = register("block.soft_rock.place");
    public static final Supplier<SoundEvent> SOFT_ROCK_STEP = register("block.soft_rock.step");
    public static final Supplier<SoundEvent> SOFT_ROCK_BREAK = register("block.soft_rock.break");
    public static final Supplier<SoundEvent> SOFT_ROCK_FALL = register("block.soft_rock.fall");
    public static final Supplier<SoundEvent> SOFT_ROCK_HIT = register("block.soft_rock.hit");

    private static Supplier<SoundEvent> register(String id) {
        return Services.REGISTRY.register(BuiltInRegistries.SOUND_EVENT, FishyFiesta.MOD_ID, id, () -> SoundEvent.createVariableRangeEvent(RunicLib.customid(FishyFiesta.MOD_ID, id)));
    }

    public static void loadSounds() {
    }
}
