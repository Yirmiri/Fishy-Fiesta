package net.yirmiri.fishy_fiesta.core.registry;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;

public class FFSoundTypes {
    public static final SoundType SOFT_ROCK = new SoundType(1.0F, 0.75F,
            FFSounds.SOFT_ROCK_BREAK.value(),
            FFSounds.SOFT_ROCK_STEP.value(),
            FFSounds.SOFT_ROCK_PLACE.value(),
            FFSounds.SOFT_ROCK_HIT.value(),
            FFSounds.SOFT_ROCK_FALL.value()
    );

    public static final SoundType PEBBLES = new SoundType(0.8F, 1.4F,
            FFSounds.SOFT_ROCK_BREAK.value(),
            FFSounds.SOFT_ROCK_STEP.value(),
            FFSounds.SOFT_ROCK_PLACE.value(),
            FFSounds.SOFT_ROCK_HIT.value(),
            FFSounds.SOFT_ROCK_FALL.value()
    );

    public static final SoundType PUFFER_BLOCK = new SoundType(1.0F, 1.0F,
            FFSounds.PUFFER_BLOCK_BREAK.value(),
            FFSounds.PUFFER_BLOCK_STEP.value(),
            FFSounds.PUFFER_BLOCK_PLACE.value(),
            FFSounds.PUFFER_BLOCK_HIT.value(),
            FFSounds.PUFFER_BLOCK_FALL.value()
    );

    public static final SoundType ILMENITE = new SoundType(1.0F, 1.0F,
            FFSounds.ILMENITE_BREAK.value(),
            FFSounds.ILMENITE_STEP.value(),
            FFSounds.ILMENITE_PLACE.value(),
            FFSounds.ILMENITE_HIT.value(),
            FFSounds.ILMENITE_FALL.value()
    );

    public static final SoundType ILMENITE_CHAIN = new SoundType(1.0F, 1.0F,
            FFSounds.ILMENITE_CHAIN_BREAK.value(),
            FFSounds.ILMENITE_CHAIN_STEP.value(),
            FFSounds.ILMENITE_CHAIN_PLACE.value(),
            FFSounds.ILMENITE_CHAIN_HIT.value(),
            FFSounds.ILMENITE_CHAIN_FALL.value()
    );

    public static final SoundType CLOUD = new SoundType(1.0F, 1.0F,
            SoundEvents.POWDER_SNOW_BREAK,
            SoundEvents.EMPTY,
            SoundEvents.POWDER_SNOW_PLACE,
            SoundEvents.POWDER_SNOW_HIT,
            SoundEvents.EMPTY
    );
}
