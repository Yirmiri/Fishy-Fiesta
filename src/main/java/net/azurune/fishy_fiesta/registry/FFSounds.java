package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class FFSounds {
    public static final SoundEvent CRATE_OPEN = registerSoundEvent("crate_open");

    public static SoundEvent PUFFER_BLOCK_BREAK = registerSoundEvent("puffer_block_break");
    public static SoundEvent PUFFER_BLOCK_WALK = registerSoundEvent("puffer_block_walk");
    public static SoundEvent PUFFER_BLOCK_PLACE = registerSoundEvent("puffer_block_place");
    public static SoundEvent PUFFER_BLOCK_HIT = registerSoundEvent("puffer_block_hit");
    public static SoundEvent PUFFER_BLOCK_BURP = registerSoundEvent("puffer_block_burp");

    public static final BlockSoundGroup PUFFER_BLOCK = new BlockSoundGroup(1f, 1f,
            PUFFER_BLOCK_BREAK, PUFFER_BLOCK_WALK, PUFFER_BLOCK_PLACE,
            PUFFER_BLOCK_HIT, PUFFER_BLOCK_WALK);
    private static SoundEvent registerSoundEvent(String name) {
        Identifier identifier = Identifier.of(FishyFiesta.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, identifier, SoundEvent.of(identifier));
    }

    public static void loadSounds() {
    }
}
