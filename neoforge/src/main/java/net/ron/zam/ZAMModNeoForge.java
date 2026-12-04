package net.ron.zam;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.ron.zam.platform.NeoForgePlatformHelper;
import net.ron.zam.registry.ZAMCosmetics;
import net.ron.zam.registry.ZAMCreativeModeTab;
import net.ron.zam.registry.ZAMCaseCommands;
import net.ron.zam.common.packet.*;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.common.NeoForge;
import net.ron.zam.registry.ZAMNeoForgeLoot;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

@Mod(ZAMMod.MOD_ID)
public final class ZAMModNeoForge {
    public ZAMModNeoForge(IEventBus modBus) {
        NeoForgePlatformHelper.initialize(modBus);
        ZAMMod.init();
        modBus.addListener(this::setup);
        modBus.addListener(ZAMCreativeModeTab::addCreativeItems);
        modBus.addListener(this::registerPayloads);
        NeoForge.EVENT_BUS.addListener(ZAMNeoForgeLoot::modifyLoot);
        NeoForge.EVENT_BUS.addListener((RegisterCommandsEvent event) -> ZAMCaseCommands.register(event.getDispatcher()));
    }

    private void registerPayloads(RegisterPayloadHandlersEvent event) {
        var registrar = event.registrar("1");
        registrar.playToServer(ConsumeLootBoxItemsPacket.TYPE, ConsumeLootBoxItemsPacket.STREAM_CODEC,
                (packet, context) -> ConsumeLootBoxItemsPacket.handle(packet, (ServerPlayer) context.player()));
        registrar.playToServer(ClaimRewardPacket.TYPE, ClaimRewardPacket.STREAM_CODEC,
                (packet, context) -> ClaimRewardPacket.handle(packet, (ServerPlayer) context.player()));
        registrar.playToClient(CaseRollResultPacket.TYPE, CaseRollResultPacket.STREAM_CODEC,
                (packet, context) -> ZAMModNeoForgeClient.handleCaseRoll(packet));
    }

    private void setup(FMLCommonSetupEvent event) {
        event.enqueueWork(ZAMCosmetics::registerCosmetics);
    }
}
