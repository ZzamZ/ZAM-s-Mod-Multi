package net.ron.zam;

import net.neoforged.bus.api.IEventBus;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.ron.zam.common.packet.CaseRollResultPacket;
import net.ron.zam.common.packet.ClaimRewardPacket;
import net.ron.zam.common.packet.ConsumeLootBoxItemsPacket;
import net.ron.zam.common.packet.SelectRecordSleeveTrackPacket;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.ron.zam.mixin.ShovelItemAccessor;
import net.ron.zam.platform.NeoForgePlatformHelper;
import net.ron.zam.registry.ZAMBlocks;
import net.ron.zam.registry.ZAMCosmetics;
import net.ron.zam.registry.ZAMCreativeModeTab;
import net.minecraft.world.level.block.Blocks;

@Mod(ZAMMod.MOD_ID)
public class ZAMModNeoForge {
    public ZAMModNeoForge(IEventBus modBus) {
        NeoForgePlatformHelper.initialize(modBus);
        ZAMMod.init();
        modBus.addListener(this::finishRegistries);
        modBus.addListener(this::registerPayloads);
        modBus.addListener(ZAMCreativeModeTab::addCreativeItems);
    }

    private void finishRegistries(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ZAMCosmetics.registerCosmetics();
            ShovelItemAccessor.zam$getFlattenables().put(Blocks.SAND, ZAMBlocks.SAND_PATH.get().defaultBlockState());
        });
    }

    private void registerPayloads(RegisterPayloadHandlersEvent event) {
        var registrar = event.registrar("1");
        registrar.playToServer(ClaimRewardPacket.TYPE, ClaimRewardPacket.STREAM_CODEC,
                (packet, context) -> ClaimRewardPacket.handle(packet, (ServerPlayer) context.player()));
        registrar.playToServer(ConsumeLootBoxItemsPacket.TYPE, ConsumeLootBoxItemsPacket.STREAM_CODEC,
                (packet, context) -> ConsumeLootBoxItemsPacket.handle(packet, (ServerPlayer) context.player()));
        registrar.playToServer(SelectRecordSleeveTrackPacket.TYPE, SelectRecordSleeveTrackPacket.STREAM_CODEC,
                (packet, context) -> SelectRecordSleeveTrackPacket.handle(packet, (ServerPlayer) context.player()));
        registrar.playToClient(CaseRollResultPacket.TYPE, CaseRollResultPacket.STREAM_CODEC,
                (packet, context) -> ZAMModNeoForgeClient.handleCaseRoll(packet, context.player()));
    }
}