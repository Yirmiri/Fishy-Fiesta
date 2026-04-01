package net.yirmiri.fishy_fiesta.mixin;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.yirmiri.fishy_fiesta.core.registry.FFRegistries;
import net.yirmiri.fishy_fiesta.core.registry.FFSounds;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.Arrays;

//** NEOFORGE SIDE NOTE: These will be replaced in the {@link net.yirmiri.fishy_fiesta.mixin.NoteBlockMixinFabric Fabric package}! */
@Mixin(NoteBlockInstrument.class)
public class NoteBlockMixinNF {
    @SuppressWarnings("InvokerTarget")
    @Invoker("<init>")
    private static NoteBlockInstrument newNoteType(String internalName,
                                                   int ordinal,
                                                   String name,
                                                   Holder<SoundEvent> sound,
                                                   NoteBlockInstrument.Type type)
    {
        throw new AssertionError();
    }

    @SuppressWarnings("ShadowTarget")
    @Shadow private static @Final @Mutable NoteBlockInstrument[] $VALUES;

    @SuppressWarnings("UnresolvedMixinReference")
    @Inject(method = "<clinit>", at = @At(
            value = "FIELD",
            opcode = 179,
            target = "Lnet/minecraft/world/level/block/state/properties/NoteBlockInstrument;$VALUES:[Lnet/minecraft/world/level/block/state/properties/NoteBlockInstrument;",
            shift = At.Shift.AFTER))
    private static void addCustomNotes(CallbackInfo ci)
    {
        var notesounds = new ArrayList<>(Arrays.asList($VALUES));
        var last = notesounds.get(notesounds.size() - 1);
        var i = 1;

        // Fishy: Guitar
        var ff_guitar = newNoteType(
                "FISHY_FIESTA_GUITAR",
                last.ordinal() + i,
                "fishy_fiesta_guitar",
                SoundEvents.NOTE_BLOCK_BELL,
                NoteBlockInstrument.Type.BASE_BLOCK
        );
        FFRegistries.NoteBlockInst.FF_GUITAR = ff_guitar;
        notesounds.add(ff_guitar);
        i++;

        $VALUES = notesounds.toArray(new NoteBlockInstrument[0]);
    }
}
