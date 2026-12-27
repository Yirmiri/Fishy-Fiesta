package net.yirmiri.fishy_fiesta.core.init;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.Filterable;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.component.BottleContentComponent;
import net.yirmiri.fishy_fiesta.common.entity.misc.pineapple.PineappleEntity;
import net.yirmiri.fishy_fiesta.common.networking.BottleMessageWritePayload;
import net.yirmiri.fishy_fiesta.common.networking.PineapplePayload;
import net.yirmiri.fishy_fiesta.common.networking.UltrakillReferencePayload;
import net.yirmiri.fishy_fiesta.common.util.FFUtil;
import net.yirmiri.fishy_fiesta.core.registry.FFComponents;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;
import net.yirmiri.fishy_fiesta.core.registry.FFSounds;

public class FFPayloads {
    // CLIENTBOUND
    public static final ResourceLocation PINEAPPLE = FishyFiesta.id("pineapple");
    public static final ResourceLocation ULTRAKILL_REFERENCE = FishyFiesta.id("ultrakill_reference");
    // SERVERBOUND
    public static final ResourceLocation MESSAGE_BOTTLE = FishyFiesta.id("message_bottle");

    public static class Client {
        public static void sizeOne(UltrakillReferencePayload payload, LocalPlayer player) {
            FFUtil.stack = payload.stack().copy();
            FFUtil.time = System.currentTimeMillis() + 4000;

            player.displayClientMessage(Component.translatable("fishy_fiesta.april_fools.catch", payload.stack().getHoverName())
                    .withStyle(ChatFormatting.BOLD), true);

            Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forLocalAmbience(FFSounds.SUCCESS.value(), 1.0F, 1.0F));
        }

        public static void areYouReadyKids(PineapplePayload payload, LocalPlayer player) {
            Vec3 vec = new Vec3(payload.x(), payload.y(), payload.z());
            int data = payload.data();
            Level level = player.level();

            if (data == 0) {
                for (int i = 0; i < 20; ++i) {
                    double d0 = level.random.nextGaussian() * 0.02;
                    double d1 = level.random.nextGaussian() * 0.02;
                    double d2 = level.random.nextGaussian() * 0.02;
                    level.addParticle(ParticleTypes.POOF, vec.x() - d0 * 10.0, (vec.y() + 0.8F) - d1 * 10.0, vec.z() - d2 * 10.0, d0, d1, d2);
                }

                SoundEvent toPlay = SoundEvents.WOOD_BREAK;
                BlockState of = level.getBlockState(payload.hitBlock());
                if (!of.isAir()) {
                    toPlay = of.getSoundType().getBreakSound();
                }

                level.playLocalSound(BlockPos.containing(vec), toPlay, SoundSource.NEUTRAL, 0.8F, 1.0F / (level.getRandom().nextFloat() * 0.4F + 0.8F), false);
            } else if (data == 1) {
                for (int i = 0; i < 20; ++i) {
                    double d0 = level.random.nextGaussian() * 0.02;
                    double d1 = level.random.nextGaussian() * 0.02;
                    double d2 = level.random.nextGaussian() * 0.02;
                    level.addParticle(PineappleEntity.PINEAPPLE_POP, vec.x() - d0 * 10.0, (vec.y() + 0.8F) - d1 * 10.0, vec.z() - d2 * 10.0, d0, d1, d2);

                    double d3 = level.random.nextGaussian() * 0.02;
                    double d4 = level.random.nextGaussian() * 0.02;
                    double d5 = level.random.nextGaussian() * 0.02;
                    level.addParticle(PineappleEntity.PINEAPPLE_CHUNKS, vec.x() - d3 * 10.0, (vec.y() + 0.8F) - d4 * 10.0, vec.z() - d5 * 10.0, d3, d4, d5);
                }

                level.playLocalSound(BlockPos.containing(vec), FFSounds.PINEAPPLE_SMACK.value(), SoundSource.NEUTRAL, 0.8F, 1.0F / (level.getRandom().nextFloat() * 0.4F + 0.8F), false);
            }
        }
    }

    public static class Server {
        public static void bottleMessageWrite(BottleMessageWritePayload payload, ServerPlayer player) {
            int slot = payload.slot();
            String text = payload.text();

            ItemStack signed = new ItemStack(FFItems.BOTTLED_MESSAGE.get());
            signed.set(FFComponents.BOTTLE_CONTENT.get(), new BottleContentComponent(Filterable.passThrough(text)));

            player.getInventory().setItem(slot, signed);
        }
    }
}
