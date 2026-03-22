package net.yirmiri.fishy_fiesta.core.init;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.yirmiri.fishy_fiesta.core.registry.FFSoundTypes;

public class FFBlockSets {
    public static final BlockSetType ILMENITE = new BlockSetType("ilmenite",
            true, false, false,
            BlockSetType.PressurePlateSensitivity.EVERYTHING, FFSoundTypes.ILMENITE,
            SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN,
            SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
            SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON,
            SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON)
            ;
}
