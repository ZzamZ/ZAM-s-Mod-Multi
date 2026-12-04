package net.ron.zam.common.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.ron.zam.common.block.record_rack.RecordRackBlockEntity;

public class RecordRackBlockEntityRenderer implements BlockEntityRenderer<RecordRackBlockEntity> {

    private static final double[] PEG_Z_OFFSETS = {
            2.0 / 16.0, 4.0 / 16.0, 6.0 / 16.0, 8.0 / 16.0, 10.0 / 16.0, 12.0 / 16.0, 14.0 / 16.0
    };

    public RecordRackBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(RecordRackBlockEntity rack, float tick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        Level level = rack.getLevel();
        if (level == null)
            return;

        BlockPos pos = rack.getBlockPos();
        Direction facing = rack.getBlockState().getValue(HorizontalDirectionalBlock.FACING);
        int light = LightTexture.pack(level.getBrightness(LightLayer.BLOCK, pos), level.getBrightness(LightLayer.SKY, pos));

        poseStack.pushPose();
        poseStack.translate(0.5, 0.0, 0.5);
        poseStack.mulPose(Axis.YP.rotationDegrees(facing.toYRot() + 90.0F));
        poseStack.translate(-0.5, 0.0, -0.5);

        for (int slot = 0; slot < RecordRackBlockEntity.SIZE; slot++) {
            var stack = rack.getItem(slot);
            if (stack.isEmpty())
                continue;

            int pegIndex = facing.getAxis() == Direction.Axis.Z
                    ? RecordRackBlockEntity.SIZE - 1 - slot
                    : slot;

            poseStack.pushPose();
            poseStack.translate(0.5, 0.2, PEG_Z_OFFSETS[pegIndex]);
            poseStack.scale(0.6F, 0.6F, 1.0F);
            Minecraft.getInstance().getItemRenderer().renderStatic(stack, ItemDisplayContext.FIXED, light,
                    OverlayTexture.NO_OVERLAY, poseStack, bufferSource, level, 0);
            poseStack.popPose();
        }

        poseStack.popPose();
    }
}
