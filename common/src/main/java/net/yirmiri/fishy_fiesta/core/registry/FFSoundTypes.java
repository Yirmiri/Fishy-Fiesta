package net.yirmiri.fishy_fiesta.core.registry;

import net.minecraft.world.level.block.SoundType;

public class FFSoundTypes {
    public static final SoundType SOFT_ROCK = new SoundType(0.9F, 1.4F,
            FFSounds.SOFT_ROCK_BREAK.get(),
            FFSounds.SOFT_ROCK_STEP.get(),
            FFSounds.SOFT_ROCK_PLACE.get(),
            FFSounds.SOFT_ROCK_HIT.get(),
            FFSounds.SOFT_ROCK_FALL.get()
    );
}
