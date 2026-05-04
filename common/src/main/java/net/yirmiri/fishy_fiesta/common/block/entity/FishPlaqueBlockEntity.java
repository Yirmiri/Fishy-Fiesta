package net.yirmiri.fishy_fiesta.common.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.ByteTag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.ticks.ContainerSingleItem;
import net.yirmiri.fishy_fiesta.common.block.FishPlaqueBlock;
import net.yirmiri.fishy_fiesta.common.block.PearlLanternBlock;
import net.yirmiri.fishy_fiesta.core.registry.FFBlockEntities;
import org.jetbrains.annotations.Nullable;

public class FishPlaqueBlockEntity extends BlockEntity implements ContainerSingleItem.BlockContainerSingleItem, DancingBlockEntity {
    private static final String ITEM_NBT = "item";
    private static final String DYE_1_NBT = "dye_1";
    private static final String DYE_2_NBT = "dye_2";
    private static final String TROP_NBT = "trop_size";

    private ItemStack item;
    private DyeColor fishColor1;
    private DyeColor fishColor2;
    private boolean tropBig;

    // Client-only
    private boolean dancing = false;
    private int danceTime = 0;

    public FishPlaqueBlockEntity(BlockPos pos, BlockState state) {
        super(FFBlockEntities.FISH_PLAQUE.get(), pos, state);
        this.item = ItemStack.EMPTY;
        this.fishColor1 = DyeColor.WHITE;
        this.fishColor2 = DyeColor.ORANGE;
        this.tropBig = false;
    }

    @Nullable @Override public Packet<ClientGamePacketListener> getUpdatePacket() { return ClientboundBlockEntityDataPacket.create(this); }
    @Override public CompoundTag getUpdateTag(HolderLookup.Provider registryLookup) { return this.saveCustomAndMetadata(registryLookup); }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (!this.item.isEmpty()) tag.put(ITEM_NBT, this.item.save(registries));
        tag.putString(DYE_1_NBT, this.fishColor1.name());
        tag.putString(DYE_2_NBT, this.fishColor2.name());
        tag.putBoolean(TROP_NBT, this.tropBig);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);

        if (tag.contains(ITEM_NBT, ByteTag.TAG_COMPOUND)) this.item = ItemStack.parse(registries, tag.getCompound(ITEM_NBT)).orElse(ItemStack.EMPTY);
        else this.item = ItemStack.EMPTY;

        this.fishColor1 = DyeColor.byName(tag.getString(DYE_1_NBT), DyeColor.ORANGE);
        this.fishColor2 = DyeColor.byName(tag.getString(DYE_2_NBT), DyeColor.WHITE);
        this.tropBig = tag.getBoolean(TROP_NBT);
    }

    public static <T extends BlockEntity> void clientTick(Level world, BlockPos pos, BlockState state, T blockEntity) {
        if (blockEntity instanceof FishPlaqueBlockEntity plaque && plaque.dancing) plaque.danceTime++;
    }

    public int getColorA() { return this.fishColor1.getTextureDiffuseColor(); }
    public int getColorB() { return this.fishColor2.getTextureDiffuseColor(); }
    public Item getItem() { return this.item.getItem(); }
    public String getItemString() {
        if (this.item.isEmpty() || !FishPlaqueBlock.getOrInitMap().containsKey(this.item.getItem())) return "";
        else return FishPlaqueBlock.getOrInitMap().get(this.item.getItem());
    }
    public void randomizeColor(RandomSource randomSource) {
        this.fishColor1 = randomColor(randomSource);
        this.fishColor2 = randomColor(randomSource);
        this.tropBig = randomSource.nextBoolean();
    }

    public float danceTicks(float delta) { return this.danceTime + delta; }
    public boolean isDancing() { return this.dancing; }

    public static DyeColor randomColor(RandomSource random) {
        return DyeColor.byId(random.nextIntBetweenInclusive(0, DyeColor.values().length));
    }

    @Override public BlockEntity getContainerBlockEntity() { return this; }
    @Override public ItemStack getTheItem() { return this.item; }
    @Override public void setTheItem(ItemStack itemStack) { this.item = itemStack; }

    @Override
    public void setDancing(BlockPos jukebox, boolean started) {
        this.danceTime = 0;
        this.dancing = started;
    }
}
