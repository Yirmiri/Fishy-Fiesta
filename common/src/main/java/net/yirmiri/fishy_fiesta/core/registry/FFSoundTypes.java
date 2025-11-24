package net.yirmiri.fishy_fiesta.core.registry;

import net.minecraft.world.level.block.SoundType;

public class FFSoundTypes {
    public static final SoundType SOFT_ROCK = new SoundType(0.9F, 1.4F,
            FFSounds.SOFT_ROCK_BREAK.value(),
            FFSounds.SOFT_ROCK_STEP.value(),
            FFSounds.SOFT_ROCK_PLACE.value(),
            FFSounds.SOFT_ROCK_HIT.value(),
            FFSounds.SOFT_ROCK_FALL.value()
    );
}
