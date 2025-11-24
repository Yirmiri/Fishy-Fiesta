package net.yirmiri.fishy_fiesta.core.registry;

import net.minecraft.core.Holder;
import net.minecraft.sounds.Music;
import net.minecraft.sounds.SoundEvent;

public class FFMusics {
    public static final Music MUSIC_SCARLET_SHALLOWS = createGameMusic(FFSounds.SCARLET_SHALLOWS);

    public static Music createGameMusic(Holder<SoundEvent> event) {
        return new Music(event, 12000, 24000, false);
    }

    public static void loadMusics() {
    }
}
