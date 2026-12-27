package net.yirmiri.fishy_fiesta.common.util;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.storage.DimensionDataStorage;
import net.yirmiri.fishy_fiesta.FishyFiesta;

import java.util.ArrayList;
import java.util.List;

public class FFSavedData extends SavedData {
    // Bottle Messages
    private static final String BOTTLE_MESSAGES = "bottle_messages";
    private static final String BOTTLE_ID_STRING = "ID";

    public List<ItemStack> bottleItems = new ArrayList<>();

    ///////////////////////////////////////////////////////////////////////////

    @Override
    public CompoundTag save(CompoundTag nbt, HolderLookup.Provider registryLookup) {
        ListTag bottlesNbt = new ListTag();

        for (int i = 0; i < bottleItems.size(); i++) {
            ItemStack itemStack = bottleItems.get(i);
            if (!itemStack.isEmpty()) {
                CompoundTag nbtCompound = new CompoundTag();
                nbtCompound.putByte(BOTTLE_ID_STRING, (byte)i);
                bottlesNbt.add(itemStack.save(registryLookup, nbtCompound));
            }
        }
        nbt.put(BOTTLE_MESSAGES, bottlesNbt);

        return nbt;
    }

    public static FFSavedData createFromNbt(CompoundTag tag, HolderLookup.Provider registryLookup) {
        FFSavedData state = new FFSavedData();

        ListTag bottlesNbt = tag.getList(BOTTLE_MESSAGES, Tag.TAG_COMPOUND);
        for (int i = 0; i < bottlesNbt.size(); i++) {
            CompoundTag nbtCompound = bottlesNbt.getCompound(i);
            int j = nbtCompound.getByte(BOTTLE_ID_STRING) & 255;
            if (j >= 0) {
                ItemStack stack = ItemStack.parse(registryLookup, nbtCompound).orElse(ItemStack.EMPTY);
                if (!stack.isEmpty())
                {
                    state.bottleItems.add(stack);
                }
            }
        }

        return state;
    }

    public static FFSavedData createNew() {
        FFSavedData state = new FFSavedData();
        state.bottleItems = new ArrayList<>();
        return state;
    }

    // Gets server state & creates it if it doesn't exist
    public static FFSavedData getServerState(MinecraftServer server) {
        DimensionDataStorage persistentStateManager = server.getLevel(Level.OVERWORLD).getDataStorage();

        FFSavedData state = persistentStateManager.computeIfAbsent(type, FishyFiesta.MOD_ID);
        state.setDirty();
        return state;
    }

    ////////////////////////////////////////

    private static Factory<FFSavedData> type = new Factory<>(
            FFSavedData::createNew,
            FFSavedData::createFromNbt,
            null    // might be weird if null but hasn't caused me problems in the past, fuck it i guess - patch with datafixer info if actually fucked
    );
}
