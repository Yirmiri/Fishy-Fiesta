package net.yirmiri.fishy_fiesta.core.registry;

import net.minecraft.core.Holder;
import net.minecraft.sounds.Music;
import net.minecraft.sounds.SoundEvent;

public class FFMusics {
    public static final Music MUSIC_BRINELANDS = createGameMusic(FFSounds.MUSIC_BRINELANDS);
    public static final Music MUSIC_DEEP_END = createGameMusic(FFSounds.MUSIC_DEEP_END);

    public static Music createGameMusic(Holder<SoundEvent> event) {
        return new Music(event, 12000, 24000, true);
    }

    public static void load() {
    }
}
