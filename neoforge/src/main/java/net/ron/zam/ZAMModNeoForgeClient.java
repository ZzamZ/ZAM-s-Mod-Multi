package net.ron.zam;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BundleContents;
import net.minecraft.world.level.block.ChestBlock;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterClientTooltipComponentFactoriesEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.minecraft.world.entity.player.Player;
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

@Mod(value = ZAMMod.MOD_ID, dist = Dist.CLIENT)
public class ZAMModNeoForgeClient {
    public ZAMModNeoForgeClient(IEventBus modEventBus) {
        modEventBus.addListener(ZAMModNeoForgeClient::setupClient);
        modEventBus.addListener(ZAMModNeoForgeClient::registerModels);
        modEventBus.addListener(ZAMModNeoForgeClient::registerScreens);
        modEventBus.addListener(ZAMModNeoForgeClient::registerRenderers);
        modEventBus.addListener(ZAMModNeoForgeClient::registerLayers);
        modEventBus.addListener(ZAMModNeoForgeClient::registerTooltips);
        modEventBus.addListener(ZAMModNeoForgeClient::registerItemRenderer);

        RecordSleeveScrollHandler.register();
        NeoForge.EVENT_BUS.addListener(ZAMModNeoForgeClient::appendTooltip);
        NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post event) -> SoundTracker.tick());
    }

    private static void setupClient(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ItemProperties.register(ZAMItems.RECORD_SLEEVE.get(), ZAMMod.id("filled"),
                    (stack, level, entity, seed) -> stack.getOrDefault(DataComponents.BUNDLE_CONTENTS,
                            BundleContents.EMPTY).isEmpty() ? 0.0F : 1.0F);
            var lanterns = ZAMBlocks.FAIRY_LANTERNS;
            for (var lantern : java.util.List.of(lanterns.white(), lanterns.orange(), lanterns.magenta(),
                    lanterns.lightBlue(), lanterns.yellow(), lanterns.lime(), lanterns.pink(), lanterns.gray(),
                    lanterns.lightGray(), lanterns.cyan(), lanterns.purple(), lanterns.blue(), lanterns.brown(),
                    lanterns.green(), lanterns.red(), lanterns.black())) {
                ItemBlockRenderTypes.setRenderLayer(lantern.get(), RenderType.cutout());
            }
        });
    }

    private static void registerModels(ModelEvent.RegisterAdditional event) {
        CosmeticPatterns.modelsForTarget(CosmeticTarget.HELMET).forEach(model -> event.register(ModelResourceLocation.standalone(model)));
        CosmeticPatterns.modelsForHandTarget(CosmeticTarget.SPEAR).forEach(model -> event.register(ModelResourceLocation.standalone(model)));
    }

    private static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ZAMMenuTypes.CASE.get(), CaseScreen::new);
        event.register(ZAMMenuTypes.RECORD_RACK.get(), RecordRackScreen::new);
    }

    private static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ZAMBlockEntities.COMPLETION_BANNER.get(), CompletionBannerRenderer::new);
        event.registerBlockEntityRenderer(ZAMBlockEntities.RECORD_RACK.get(), RecordRackBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ZAMBlockEntities.MARINERS_FORTUNE_CHEST.get(), MarinersFortuneChestRenderer::new);
    }

    private static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ZAMModelLayers.COMPLETION_BANNER, CompletionBannerModel::createBodyLayer);
    }

    private static void registerTooltips(RegisterClientTooltipComponentFactoriesEvent event) {
        event.register(CosmeticPatternTooltip.class, CosmeticPatternClientTooltip::new);
        event.register(RecordSleeveTooltip.class, RecordSleeveClientTooltip::new);
        event.register(MusicBoxTooltip.class, MusicBoxClientTooltip::new);
        event.register(CompletionBannerTooltip.class, CompletionBannerClientTooltip::new);
        event.register(RowItemsTooltip.class, RowItemsClientTooltip::new);
    }

    private static void registerItemRenderer(RegisterClientExtensionsEvent event) {
        event.registerItem(new IClientItemExtensions() {
            private BlockEntityWithoutLevelRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (renderer == null) {
                    Minecraft minecraft = Minecraft.getInstance();
                    var dispatcher = minecraft.getBlockEntityRenderDispatcher();
                    var fortune = new MarinersFortuneChestBlockEntity(BlockPos.ZERO,
                            ZAMBlocks.MARINERS_FORTUNE.get().defaultBlockState().setValue(ChestBlock.FACING, Direction.SOUTH));
                    renderer = new BlockEntityWithoutLevelRenderer(dispatcher, minecraft.getEntityModels()) {
                        @Override
                        public void renderByItem(ItemStack stack, ItemDisplayContext mode, PoseStack pose,
                                                 MultiBufferSource buffers, int light, int overlay) {
                            dispatcher.renderItem(fortune, pose, buffers, light, overlay);
                        }
                    };
                }
                return renderer;
            }
        }, ZAMBlocks.MARINERS_FORTUNE.get().asItem());
    }

    private static void appendTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        var lines = event.getToolTip();
        var playingRecord = stack.get(ZAMComponents.PLAYING_RECORD.get());
        if (playingRecord != null) {
            playingRecord.addToTooltip(stack, lines::add);
        }
    }

    static void handleCaseRoll(CaseRollResultPacket packet, Player player) {
        if (!(player.containerMenu instanceof CaseMenu menu)) return;

        int slotIndex = packet.rewardIndex();
        if (slotIndex < 0 || slotIndex >= menu.getLootItems().size()) return;

        var entry = menu.getCaseEntry();
        var title = new ItemStack(BuiltInRegistries.ITEM.get(entry.id())).getHoverName();
        player.level().playLocalSound(player.getX(), player.getY(), player.getZ(),
                ZAMSounds.CASE_SPIN.get(), SoundSource.VOICE, 3.0F, 1.0F, false);

        Minecraft.getInstance().setScreen(new CaseSpinScreen(menu.getLootItems(), title, entry, slotIndex));
    }
}