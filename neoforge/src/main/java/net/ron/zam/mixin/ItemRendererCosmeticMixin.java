package net.ron.zam.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.ron.zam.registry.ZAMComponents;
import net.ron.zam.util.cosmetic.CosmeticTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemRenderer.class)
public abstract class ItemRendererCosmeticMixin {
    @Inject(method = "getModel", at = @At("HEAD"), cancellable = true)
    private void zam$renderAppliedCosmetic(ItemStack stack, Level level, LivingEntity entity, int seed, CallbackInfoReturnable<BakedModel> cir) {
        var cosmetic = stack.get(ZAMComponents.APPLIED_COSMETIC.get());
        if (cosmetic == null)
            return;

        ResourceLocation modelId = cosmetic.currentPatternDefinition().map(definition -> definition.model())
                .orElse(cosmetic.appliedModel());
        if (modelId.getPath().startsWith("item/")) {
            modelId = modelId.withPath(path -> path.substring("item/".length()));
        }

        var modelManager = Minecraft.getInstance().getModelManager();
        BakedModel model = modelManager.getModel(ModelResourceLocation.inventory(modelId));
        ClientLevel clientLevel = level instanceof ClientLevel client ? client : null;
        ItemOverrides overrides = model.getOverrides();
        cir.setReturnValue(overrides.resolve(model, stack, clientLevel, entity, seed));
    }

    @ModifyArg(
            method = "render(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;ZLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IILnet/minecraft/client/resources/model/BakedModel;)V",
            at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/client/ClientHooks;handleCameraTransforms(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/resources/model/BakedModel;Lnet/minecraft/world/item/ItemDisplayContext;Z)Lnet/minecraft/client/resources/model/BakedModel;"),
            index = 1,
            require = 1)
    private BakedModel zam$renderAppliedSpearInHand(BakedModel model, @Local(argsOnly = true) ItemStack stack, @Local(argsOnly = true) ItemDisplayContext context) {
        BakedModel separateModel = getAppliedSpearInHandModel(stack, context);
        return separateModel == null ? model : separateModel;
    }

    private BakedModel getAppliedSpearInHandModel(ItemStack stack, ItemDisplayContext context) {
        var cosmetic = stack.get(ZAMComponents.APPLIED_COSMETIC.get());
        if (cosmetic == null || !isHandContext(context)) {
            return null;
        }

        var definition = cosmetic.currentPatternDefinition().orElse(null);
        if (definition == null || !definition.targets().contains(CosmeticTarget.SPEAR)) {
            return null;
        }

        ResourceLocation modelId = definition.model();
        if (modelId.getPath().startsWith("item/")) {
            modelId = modelId.withPath(path -> path.substring("item/".length()));
        }

        ResourceLocation spearInHandModel = modelId.withPath(path -> "item/" + path + "_in_hand");
        ResourceLocation modelFile = spearInHandModel.withPath(path -> "models/" + path + ".json");
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.getResourceManager().getResource(modelFile).isEmpty()) {
            return null;
        }

        var modelManager = minecraft.getModelManager();
        BakedModel separateModel = modelManager.getModel(
                ModelResourceLocation.standalone(spearInHandModel));
        return separateModel == modelManager.getMissingModel() ? null : separateModel;
    }

    private static boolean isHandContext(ItemDisplayContext context) {
        return context == ItemDisplayContext.FIRST_PERSON_LEFT_HAND
                || context == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND
                || context == ItemDisplayContext.THIRD_PERSON_LEFT_HAND
                || context == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND;
    }
}