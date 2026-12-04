package net.ron.zam;

import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterClientTooltipComponentFactoriesEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.common.NeoForge;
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
import net.ron.zam.registry.ZAMMenuTypes;
import net.ron.zam.registry.ZAMSounds;
import net.ron.zam.util.musicbox.SoundTracker;
import net.ron.zam.util.tooltip.*;

@Mod(value = ZAMMod.MOD_ID, dist = Dist.CLIENT)
public final class ZAMModNeoForgeClient {
    public ZAMModNeoForgeClient(IEventBus bus) {
        bus.addListener(this::registerScreens);
        bus.addListener(this::registerRenderers);
        bus.addListener(this::registerLayers);
        bus.addListener(this::registerTooltips);
        NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post event) -> SoundTracker.tick());
    }

    private void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ZAMMenuTypes.CASE.get(), CaseScreen::new);
        event.register(ZAMMenuTypes.RECORD_RACK.get(), RecordRackScreen::new);
    }

    private void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ZAMBlockEntities.COMPLETION_BANNER.get(), CompletionBannerRenderer::new);
        event.registerBlockEntityRenderer(ZAMBlockEntities.RECORD_RACK.get(), RecordRackBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ZAMBlockEntities.MARINERS_FORTUNE_CHEST.get(), MarinersFortuneChestRenderer::new);
    }

    private void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ZAMModelLayers.COMPLETION_BANNER, CompletionBannerModel::createBodyLayer);
    }

    private void registerTooltips(RegisterClientTooltipComponentFactoriesEvent event) {
        event.register(CosmeticPatternTooltip.class, CosmeticPatternClientTooltip::new);
        event.register(RecordSleeveTooltip.class, RecordSleeveClientTooltip::new);
        event.register(MusicBoxTooltip.class, MusicBoxClientTooltip::new);
        event.register(CompletionBannerTooltip.class, CompletionBannerClientTooltip::new);
    }

    static void handleCaseRoll(CaseRollResultPacket packet) {
        var client = Minecraft.getInstance();
        var player = client.player;
        if (player == null || !(player.containerMenu instanceof CaseMenu menu)) return;

        int index = packet.rewardIndex();
        if (index < 0 || index >= menu.getLootItems().size()) return;

        var entry = menu.getCaseEntry();
        var title = new ItemStack(BuiltInRegistries.ITEM.getValue(entry.id())).getHoverName();
        player.level().playLocalSound(player.getX(), player.getY(), player.getZ(), ZAMSounds.CASE_SPIN.get(),
                SoundSource.UI, 3.0F, 1.0F, false);
        client.gui.setScreen(new CaseSpinScreen(menu.getLootItems(), title, entry, index));
    }
}
