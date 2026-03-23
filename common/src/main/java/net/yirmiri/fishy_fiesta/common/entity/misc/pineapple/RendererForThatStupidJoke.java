package net.yirmiri.fishy_fiesta.common.entity.misc.pineapple;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class RendererForThatStupidJoke extends EntityRenderer<PineappleEntity>
{
    private final BlockRenderDispatcher dispatcher;

    public RendererForThatStupidJoke(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0.5F;
        this.dispatcher = context.getBlockRenderDispatcher();
    }

    public void render(PineappleEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        Level level = entity.level();

        float ypos = getY(entity, partialTicks);

        BlockState pineapple = FFBlocks.PINEAPPLE.get().defaultBlockState();
        BlockState crown = FFBlocks.PINEAPPLE_CROWN.get().defaultBlockState();
        RandomSource source = RandomSource.create();

        poseStack.pushPose();
        BlockPos blockpos = BlockPos.containing(entity.getX(), entity.getBoundingBox().maxY, entity.getZ());
        poseStack.translate(0.0F, 0.5F + (ypos / 2.0F), 0.0F);
        poseStack.translate(-0.5, 0.0, -0.5);
        this.dispatcher.getModelRenderer().tesselateBlock(
                level,
                this.dispatcher.getBlockModel(pineapple),
                pineapple,
                blockpos,
                poseStack,
                buffer.getBuffer(ItemBlockRenderTypes.getMovingBlockRenderType(pineapple)),
                false,
                source,
                pineapple.getSeed(entity.getStartPos()), OverlayTexture.NO_OVERLAY
        );
        poseStack.translate(0.0, 1.0, 0.0);
        this.dispatcher.getModelRenderer().tesselateBlock(
                level,
                this.dispatcher.getBlockModel(crown),
                crown,
                blockpos,
                poseStack,
                buffer.getBuffer(RenderType.cutoutMipped()),
                false,
                source,
                crown.getSeed(entity.getStartPos()), OverlayTexture.NO_OVERLAY
        );
        poseStack.popPose();
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    public static float getY(PineappleEntity morePigs, float partialTick)
    {
        float f = (float)morePigs.life + partialTick;
        float f1 = Mth.sin(f * 0.2F) / 2.0F + 0.5F;
        f1 = (f1 * f1 + f1) * 0.4F;
        return f1 - 1.4F;
    }

    @Override public ResourceLocation getTextureLocation(PineappleEntity pineappleEntity) { return TextureAtlas.LOCATION_BLOCKS; }
}
