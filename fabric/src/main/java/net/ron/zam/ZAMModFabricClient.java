package net.ron.zam;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.TooltipComponentCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BundleContents;
import net.minecraft.world.level.block.ChestBlock;
import net.ron.zam.common.block.fortune.MarinersFortuneChestBlockEntity;
import net.ron.zam.common.client.RecordSleeveScrollHandler;
import net.ron.zam.common.client.ZAMModelLayers;
import net.ron.zam.common.client.model.CompletionBannerModel;
import net.ron.zam.common.client.renderer.CompletionBannerRenderer;
import net.ron.zam.common.client.renderer.MarinersFortuneChestRenderer;
import net.ron.zam.common.client.renderer.RecordRackBlockEntityRenderer;
import net.ron.zam.common.gui.cases.CaseMenu;
import net.ron.zam.common.gui.cases.CaseScreen;
import net.ron.zam.common.gui.cases.CaseSpinScreen;
import net.ron.zam.common.gui.record_rack.RecordRackScreen;
import net.ron.zam.common.packet.CaseRollResultPacket;
import net.ron.zam.registry.ZAMBlockEntities;
import net.ron.zam.registry.ZAMBlocks;
import net.ron.zam.registry.ZAMComponents;
import net.ron.zam.registry.ZAMItems;
import net.ron.zam.registry.ZAMMenuTypes;
import net.ron.zam.registry.ZAMSounds;
import net.ron.zam.util.cosmetic.CosmeticPatterns;
import net.ron.zam.util.cosmetic.CosmeticTarget;
import net.ron.zam.util.musicbox.SoundTracker;
import net.ron.zam.util.tooltip.*;

public class ZAMModFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ItemProperties.register(ZAMItems.RECORD_SLEEVE.get(), ZAMMod.id("filled"), (stack, level, entity, seed) -> stack.getOrDefault(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY).isEmpty() ? 0.0F : 1.0F);
        RecordSleeveScrollHandler.register();

        ModelLoadingPlugin.register(context -> {
            context.addModels(CosmeticPatterns.modelsForTarget(CosmeticTarget.HELMET));
            context.addModels(CosmeticPatterns.modelsForHandTarget(CosmeticTarget.SPEAR));
        });
        MenuScreens.register(ZAMMenuTypes.CASE.get(), CaseScreen::new);
        MenuScreens.register(ZAMMenuTypes.RECORD_RACK.get(), RecordRackScreen::new);

        BlockEntityRenderers.register(ZAMBlockEntities.COMPLETION_BANNER.get(), CompletionBannerRenderer::new);
        BlockEntityRenderers.register(ZAMBlockEntities.RECORD_RACK.get(), RecordRackBlockEntityRenderer::new);
        BlockEntityRenderers.register(ZAMBlockEntities.MARINERS_FORTUNE_CHEST.get(), MarinersFortuneChestRenderer::new);

        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.cutout(),
                ZAMBlocks.FAIRY_LANTERNS.white().get(), ZAMBlocks.FAIRY_LANTERNS.orange().get(),
                ZAMBlocks.FAIRY_LANTERNS.magenta().get(), ZAMBlocks.FAIRY_LANTERNS.lightBlue().get(),
                ZAMBlocks.FAIRY_LANTERNS.yellow().get(), ZAMBlocks.FAIRY_LANTERNS.lime().get(),
                ZAMBlocks.FAIRY_LANTERNS.pink().get(), ZAMBlocks.FAIRY_LANTERNS.gray().get(),
                ZAMBlocks.FAIRY_LANTERNS.lightGray().get(), ZAMBlocks.FAIRY_LANTERNS.cyan().get(),
                ZAMBlocks.FAIRY_LANTERNS.purple().get(), ZAMBlocks.FAIRY_LANTERNS.blue().get(),
                ZAMBlocks.FAIRY_LANTERNS.brown().get(), ZAMBlocks.FAIRY_LANTERNS.green().get(),
                ZAMBlocks.FAIRY_LANTERNS.red().get(), ZAMBlocks.FAIRY_LANTERNS.black().get());

        var fortuneChestItem = new MarinersFortuneChestBlockEntity(BlockPos.ZERO,
                ZAMBlocks.MARINERS_FORTUNE.get().defaultBlockState().setValue(ChestBlock.FACING, Direction.SOUTH));
        BuiltinItemRendererRegistry.INSTANCE.register(ZAMBlocks.MARINERS_FORTUNE.get(),
                (stack, mode, pose, buffers, light, overlay) ->
                        Minecraft.getInstance().getBlockEntityRenderDispatcher()
                                .renderItem(fortuneChestItem, pose, buffers, light, overlay));
        EntityModelLayerRegistry.registerModelLayer(ZAMModelLayers.COMPLETION_BANNER, CompletionBannerModel::createBodyLayer);

        TooltipComponentCallback.EVENT.register(data -> {
            if (data instanceof CosmeticPatternTooltip pattern) {
                return new CosmeticPatternClientTooltip(pattern);
            }

            if (data instanceof RecordSleeveTooltip sleeve) {
                return new RecordSleeveClientTooltip(sleeve);
            }

            if (data instanceof MusicBoxTooltip musicBox) {
                return new MusicBoxClientTooltip(musicBox);
            }

            if (data instanceof CompletionBannerTooltip banner) {
                return new CompletionBannerClientTooltip(banner);
            }
            if (data instanceof RowItemsTooltip rowItems) {
                return new RowItemsClientTooltip(rowItems);
            }

            return null;
        });

        ItemTooltipCallback.EVENT.register((stack, context, type, lines) -> {

            var playingRecord = stack.get(ZAMComponents.PLAYING_RECORD.get());
            if (playingRecord != null) {
                playingRecord.addToTooltip(stack, lines::add);
            }


        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            SoundTracker.tick();
        });

        ClientPlayNetworking.registerGlobalReceiver(CaseRollResultPacket.TYPE, (packet, context) -> {
            var player = context.player();
            if (!(player.containerMenu instanceof CaseMenu menu)) return;

            int slotIndex = packet.rewardIndex();
            if (slotIndex < 0 || slotIndex >= menu.getLootItems().size()) return;

            var entry = menu.getCaseEntry();
            var caseItem = BuiltInRegistries.ITEM.get(entry.id());
            var title = new ItemStack(caseItem).getHoverName();

            player.level().playLocalSound(
                    player.getX(), player.getY(), player.getZ(),
                    ZAMSounds.CASE_SPIN.get(), SoundSource.VOICE, 3.0F, 1.0F, false);

            context.client().setScreen(
                    new CaseSpinScreen(menu.getLootItems(), title, entry, slotIndex));
        });
    }
}
