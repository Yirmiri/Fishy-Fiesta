package net.yirmiri.fishy_fiesta.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.yirmiri.fishy_fiesta.common.advancement.OpenCrateAdvancement;
import net.yirmiri.fishy_fiesta.common.advancement.OpenRustyCrateAdvancement;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFAdvancements;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFSounds;

import java.util.List;

public class OpenableCrateBlock extends Block {
    private final TagKey<Item> itemTag;
    protected BlockState baseState;
    private final ResourceKey<LootTable> lootTable;

    public OpenableCrateBlock(TagKey<Item> itemTag, BlockState baseState, ResourceKey<LootTable> lootTable, BlockBehaviour.Properties properties) {
        super(properties);
        this.itemTag = itemTag;
        this.baseState = baseState;
        this.lootTable = lootTable;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult result) {
        if (player.getItemInHand(hand).is(itemTag)) {
            if (!level.isClientSide && level.getServer() != null) {
                LootParams lootParams = new LootParams.Builder((ServerLevel) level)
                        .withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(pos))
                        .withParameter(LootContextParams.TOOL, ItemStack.EMPTY)
                        .withParameter(LootContextParams.BLOCK_STATE, state)
                        .create(LootContextParamSets.BLOCK);

                List<ItemStack> drops = level.getServer().reloadableRegistries().getLootTable(this.lootTable).getRandomItems(lootParams);

                for (ItemStack stackDropped : drops) {
                    popResource(level, pos, stackDropped);
                }
            }

            openCrate(level, pos);
            if (player instanceof ServerPlayer serverPlayer) {
                ((OpenCrateAdvancement) FFAdvancements.OPEN_CRATE.get()).trigger(serverPlayer);
            }

            if (player instanceof ServerPlayer serverPlayer && (baseState.getBlock().defaultBlockState().is(FFBlocks.MOSSY_RUSTY_CRATE.get()) || baseState.getBlock().defaultBlockState().is(FFBlocks.CHAINED_RUSTY_CRATE.get()))) {
                ((OpenRustyCrateAdvancement) FFAdvancements.OPEN_RUSTY_CRATE.get()).trigger(serverPlayer);
            }

            if (!player.isCreative()) {
                stack.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
                if (!stack.isDamageableItem()) {
                    stack.shrink(1);
                }
            }

            return ItemInteractionResult.sidedSuccess(level.isClientSide);
        } else {
            RandomSource random = level.getRandom();
            //level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), SoundEvents.VAULT_INSERT_ITEM_FAIL, SoundSource.BLOCKS, 0.8F, 0.8F + random.nextFloat() * 0.2F);
        }
        return super.useItemOn(stack, state, level, pos, player, hand, result);
    }

    public void openCrate(Level level, BlockPos pos) {
        RandomSource random = level.getRandom();

        level.setBlock(pos, baseState.getBlock().defaultBlockState().setValue(BlockStateProperties.OPEN, true), 3);

        if (itemTag == FFTags.ItemT.WOODEN_CRATE_KEYS || itemTag == FFTags.ItemT.METAL_CRATE_KEYS || itemTag == FFTags.ItemT.RUSTY_CRATE_KEYS) {
            level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), SoundEvents.VAULT_INSERT_ITEM, SoundSource.BLOCKS, 0.8F, 0.8F + random.nextFloat() * 0.2F);
        } else {
            level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), FFSounds.CRATE_OPEN, SoundSource.BLOCKS, 0.8F, 0.8F + random.nextFloat() * 0.2F);
        }

        for (int i = 0; i < 50 + random.nextInt(0, 16); i++) {
            level.addParticle(
                    new BlockParticleOption(ParticleTypes.BLOCK, baseState.getBlock().defaultBlockState()),
                    (pos.getX() - 0.1) + (random.nextFloat() * 1.2),
                    pos.getY() + (random.nextFloat() * 0.2) + 1,
                    (pos.getZ() - 0.1) + (random.nextFloat() * 1.2),
                    (random.nextFloat() - 0.5) / 8,
                    (random.nextFloat() - 0.3) / 4,
                    (random.nextFloat() - 0.5) / 8
            );
        }
    }
}