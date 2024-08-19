package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class FFSounds {
    public static final SoundEvent CRATE_OPEN = registerSoundEvent("crate_open");
    private static SoundEvent registerSoundEvent(String name) {
        Identifier identifier = Identifier.of(FishyFiesta.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, identifier, SoundEvent.of(identifier));
    }

    public static void loadSounds() {
    }
}
