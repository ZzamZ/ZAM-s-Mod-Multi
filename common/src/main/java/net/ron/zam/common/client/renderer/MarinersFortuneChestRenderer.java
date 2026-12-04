package net.ron.zam.common.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import it.unimi.dsi.fastutil.floats.Float2FloatFunction;
import it.unimi.dsi.fastutil.ints.Int2IntFunction;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BrightnessCombiner;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.ron.zam.common.block.fortune.MarinersFortuneChestBlockEntity;

public class MarinersFortuneChestRenderer implements BlockEntityRenderer<MarinersFortuneChestBlockEntity> {
    private static final Material SINGLE = material("mariners_fortune");
    private static final Material LEFT = material("mariners_fortune_left");
    private static final Material RIGHT = material("mariners_fortune_right");

    private final ModelPart lid;
    private final ModelPart bottom;
    private final ModelPart lock;
    private final ModelPart doubleLeftLid;
    private final ModelPart doubleLeftBottom;
    private final ModelPart doubleLeftLock;
    private final ModelPart doubleRightLid;
    private final ModelPart doubleRightBottom;
    private final ModelPart doubleRightLock;

    public MarinersFortuneChestRenderer(BlockEntityRendererProvider.Context context) {
        ModelPart single = context.bakeLayer(ModelLayers.CHEST);
        this.bottom = single.getChild("bottom");
        this.lid = single.getChild("lid");
        this.lock = single.getChild("lock");

        ModelPart doubleLeft = context.bakeLayer(ModelLayers.DOUBLE_CHEST_LEFT);
        this.doubleLeftBottom = doubleLeft.getChild("bottom");
        this.doubleLeftLid = doubleLeft.getChild("lid");
        this.doubleLeftLock = doubleLeft.getChild("lock");

        ModelPart doubleRight = context.bakeLayer(ModelLayers.DOUBLE_CHEST_RIGHT);
        this.doubleRightBottom = doubleRight.getChild("bottom");
        this.doubleRightLid = doubleRight.getChild("lid");
        this.doubleRightLock = doubleRight.getChild("lock");
    }

    @Override
    public void render(MarinersFortuneChestBlockEntity blockEntity, float partialTick, PoseStack pose, net.minecraft.client.renderer.MultiBufferSource buffers, int packedLight, int packedOverlay) {
        var state = blockEntity.getBlockState();
        ChestType type = state.getValue(ChestBlock.TYPE);
        Level level = blockEntity.getLevel();
        BlockPos pos = blockEntity.getBlockPos();
        float open;
        int light = packedLight;

        if (level != null && state.getBlock() instanceof ChestBlock chest) {
            var result = chest.combine(state, level, pos, true);
                Float2FloatFunction openness = (Float2FloatFunction) result.apply(ChestBlock.opennessCombiner(blockEntity));
            open = openness.get(partialTick);
            if (type != ChestType.SINGLE) {
                Int2IntFunction brightness = (Int2IntFunction) result.apply(new BrightnessCombiner());
                light = brightness.applyAsInt(packedLight);
            }
        } else {
            open = blockEntity.getOpenNess(partialTick);
        }

        open = 1.0F - open;
        open = 1.0F - open * open * open;

        ModelPart lid = this.lid;
        ModelPart bottom = this.bottom;
        ModelPart lock = this.lock;
        Material material = SINGLE;
        if (type == ChestType.LEFT) {
            lid = this.doubleLeftLid;
            bottom = this.doubleLeftBottom;
            lock = this.doubleLeftLock;
            material = LEFT;
        } else if (type == ChestType.RIGHT) {
            lid = this.doubleRightLid;
            bottom = this.doubleRightBottom;
            lock = this.doubleRightLock;
            material = RIGHT;
        }

        var facing = state.getValue(ChestBlock.FACING);
        pose.pushPose();
        pose.translate(0.5F, 0.5F, 0.5F);
        pose.mulPose(Axis.YP.rotationDegrees(-facing.toYRot()));
        pose.translate(-0.5F, -0.5F, -0.5F);

        VertexConsumer consumer = material.buffer(buffers, atlas -> Sheets.chestSheet());
        renderParts(pose, consumer, lid, lock, bottom, open, light, packedOverlay);
        pose.popPose();
    }

    private static void renderParts(PoseStack pose, VertexConsumer consumer, ModelPart lid, ModelPart lock, ModelPart bottom, float open, int packedLight, int packedOverlay) {
        lid.xRot = -open * ((float) Math.PI / 2.0F);
        lock.xRot = lid.xRot;
        lid.render(pose, consumer, packedLight, packedOverlay);
        lock.render(pose, consumer, packedLight, packedOverlay);
        bottom.render(pose, consumer, packedLight, packedOverlay);
    }

    private static Material material(String texture) {
        return new Material(Sheets.CHEST_SHEET, ResourceLocation.fromNamespaceAndPath("zam", "entity/chest/" + texture));
    }
}
