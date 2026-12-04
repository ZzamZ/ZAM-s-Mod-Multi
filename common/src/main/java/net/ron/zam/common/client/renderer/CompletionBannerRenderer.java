package net.ron.zam.common.client.renderer;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.ron.zam.common.block.banner.CompletionBannerBlock;
import net.ron.zam.common.block.banner.CompletionBannerBlockEntity;
import net.ron.zam.common.client.ZAMModelLayers;
import net.ron.zam.common.client.model.CompletionBannerModel;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class CompletionBannerRenderer implements BlockEntityRenderer<CompletionBannerBlockEntity> {
    private static final ResourceLocation STICK_TEXTURE = ResourceLocation.fromNamespaceAndPath("zam", "textures/block/completion_banner_stick.png");
    private final CompletionBannerModel model;
    private final Map<ResourceLocation, CompletionBannerModel> clothModels = new HashMap<>();

    public CompletionBannerRenderer(BlockEntityRendererProvider.Context context) {
        this.model = new CompletionBannerModel(context.bakeLayer(ZAMModelLayers.COMPLETION_BANNER));
    }

    @Override
    public void render(CompletionBannerBlockEntity blockEntity, float partialTick, PoseStack pose, MultiBufferSource buffers, int packedLight, int packedOverlay) {
        var state = blockEntity.getBlockState();
        var facing = state.getValue(CompletionBannerBlock.FACING);
        Block block = state.getBlock();
        ResourceLocation clothTexture = textureFor(block);
        CompletionBannerModel clothModel = this.clothModels.computeIfAbsent(clothTexture, CompletionBannerRenderer::readClothModel);

        long time = blockEntity.getLevel() != null ? blockEntity.getLevel().getGameTime() : 0L;
        var pos = blockEntity.getBlockPos();
        long offset = pos.getX() * 7L + pos.getY() * 9L + pos.getZ() * 13L;
        float cycle = (Math.floorMod(time + offset, 100L) + partialTick) / 100.0F;
        float phase = cycle * ((float) Math.PI * 2.0F);

        float yaw = switch (facing) {
            case NORTH -> 180.0F;
            case SOUTH -> 0.0F;
            case WEST -> 90.0F;
            case EAST -> -90.0F;
            default -> 0.0F;
        };

        pose.pushPose();
        pose.translate(0.5D, 0.5D, 0.5D);
        pose.translate(0.0F, -0.625F, 0.0F);
        pose.scale(1.0F, -1.0F, -1.0F);
        pose.mulPose(Axis.YP.rotationDegrees(yaw));

        renderPart(this.model, STICK_TEXTURE, phase, pose, buffers, packedLight);
        if (clothModel != null) {
            renderPart(clothModel, clothTexture, phase, pose, buffers, packedLight);
        }
        pose.popPose();
    }

    private static void renderPart(CompletionBannerModel model, ResourceLocation texture, float phase, PoseStack pose, MultiBufferSource buffers, int packedLight) {
        model.setupAnimation(phase);
        VertexConsumer consumer = buffers.getBuffer(RenderType.entityCutout(texture));
        model.renderToBuffer(pose, consumer, packedLight, OverlayTexture.NO_OVERLAY, -1);
    }

    private static CompletionBannerModel readClothModel(ResourceLocation texture) {
        var resource = Minecraft.getInstance().getResourceManager().getResource(texture).orElse(null);
        if (resource == null) {
            return null;
        }
        try (var stream = resource.open(); NativeImage image = NativeImage.read(stream)) {
            int clothRows = image.getHeight();
            if (image.getWidth() == 64 && image.getHeight() == 64) {
                for (int y = 40; y <= 45; y++) {
                    boolean rod = true;
                    for (int row = 0; row < 4 && rod; row++) {
                        for (int x = 0; x < 44; x++) {
                            boolean expected = row >= 2 || (x >= 2 && x < 42);
                            if (((image.getPixelRGBA(x, y + row) >>> 24) == 0) == expected) {
                                rod = false;
                                break;
                            }
                        }
                    }
                    if (rod) {
                        clothRows = y;
                        break;
                    }
                }
            }
            return new CompletionBannerModel(CompletionBannerModel.createClothLayer(image, clothRows).bakeRoot());
        } catch (IOException ignored) {
        }
        return null;
    }

    private static ResourceLocation textureFor(Block block) {
        ResourceLocation blockId = BuiltInRegistries.BLOCK.getKey(block);
        return ResourceLocation.fromNamespaceAndPath(blockId.getNamespace(), "textures/block/" + blockId.getPath() + ".png");
    }
}
