package net.ron.zam.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.ron.zam.platform.Services;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.ZombieVillager;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.ron.zam.registry.ZAMComponents;
import net.ron.zam.util.cosmetic.CosmeticTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HumanoidArmorLayer.class)
public abstract class HumanoidArmorLayerCosmeticMixin {
    @Inject(method = "renderArmorPiece", at = @At("HEAD"), cancellable = true)
    private void zam$renderCosmeticHelmet(PoseStack poseStack, MultiBufferSource buffers, LivingEntity entity,
                                          EquipmentSlot slot, int packedLight, HumanoidModel<?> model,
                                          CallbackInfo ci) {
        if (slot != EquipmentSlot.HEAD)
            return;

        ItemStack helmet = entity.getItemBySlot(EquipmentSlot.HEAD);
        var cosmetic = helmet.get(ZAMComponents.APPLIED_COSMETIC.get());
        if (cosmetic == null)
            return;

        var definition = cosmetic.currentPatternDefinition().orElse(null);
        if (definition == null || !definition.targets().contains(CosmeticTarget.HELMET))
            return;

        ResourceLocation modelId = definition.model();
        if (modelId.getPath().startsWith("item/")) {
            modelId = modelId.withPath(path -> path.substring("item/".length()));
        }
        ResourceLocation headModelId = modelId.withPath(path -> "item/" + path + "_3d");
        ResourceLocation modelFile = headModelId.withPath(path -> "models/" + path + ".json");
        var minecraft = Minecraft.getInstance();
        if (minecraft.getResourceManager().getResource(modelFile).isEmpty())
            return;

        var itemRenderer = minecraft.getItemRenderer();
        var modelManager = itemRenderer.getItemModelShaper().getModelManager();
        BakedModel headModel = Services.PLATFORM.getStandaloneModel(modelManager, headModelId);
        if (headModel == modelManager.getMissingModel())
            return;

        ClientLevel clientLevel = entity.level() instanceof ClientLevel client ? client : null;
        headModel = headModel.getOverrides().resolve(headModel, helmet, clientLevel, entity, entity.getId());

        HumanoidModel<?> parentModel = (HumanoidModel<?>) ((HumanoidArmorLayer) (Object) this).getParentModel();
        poseStack.pushPose();
        boolean villager = entity instanceof Villager || entity instanceof ZombieVillager;
        if (entity.isBaby() && !(entity instanceof Villager)) {
            poseStack.translate(0.0F, 0.03125F, 0.0F);
            poseStack.scale(0.7F, 0.7F, 0.7F);
            poseStack.translate(0.0F, 1.0F, 0.0F);
        }
        parentModel.head.translateAndRotate(poseStack);
        zam$translateToHead(poseStack, villager);
        itemRenderer.render(helmet, ItemDisplayContext.HEAD, false, poseStack, buffers, packedLight,
                OverlayTexture.NO_OVERLAY, headModel);
        poseStack.popPose();
        ci.cancel();
    }

    private static void zam$translateToHead(PoseStack poseStack, boolean villager) {
        poseStack.translate(0.0F, -0.25F, 0.0F);
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
        poseStack.scale(0.625F, -0.625F, -0.625F);
        if (villager) {
            poseStack.translate(0.0F, 0.1875F, 0.0F);
        }
    }
}
