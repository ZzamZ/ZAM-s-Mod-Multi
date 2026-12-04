package net.ron.zam;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.ron.zam.common.packet.CaseRollResultPacket;
import net.ron.zam.common.packet.ClaimRewardPacket;
import net.ron.zam.common.packet.ConsumeLootBoxItemsPacket;
import net.ron.zam.common.packet.SelectRecordSleeveTrackPacket;
import net.minecraft.world.level.block.Blocks;
import net.ron.zam.mixin.ShovelItemAccessor;
import net.ron.zam.registry.ZAMBlocks;
import net.ron.zam.registry.ZAMCosmetics;
import net.ron.zam.registry.ZAMCreativeModeTab;
import net.ron.zam.registry.ZAMEntitySpawns;
import net.ron.zam.registry.ZAMFabricLoot;
import net.ron.zam.registry.ZAMVillagerTrades;

public class ZAMModFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        ZAMMod.init();
        ZAMCosmetics.registerCosmetics();
        ShovelItemAccessor.zam$getFlattenables().put(Blocks.SAND, ZAMBlocks.SAND_PATH.get().defaultBlockState());
        ZAMCreativeModeTab.registerCreativeModeTab();
        ZAMEntitySpawns.addSpawns();
        ZAMFabricLoot.registerLoot();
        ZAMVillagerTrades.registerOffers();
        registerPayloads();
    }

    private static void registerPayloads() {
        PayloadTypeRegistry.playS2C().register(CaseRollResultPacket.TYPE, CaseRollResultPacket.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(ClaimRewardPacket.TYPE, ClaimRewardPacket.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(ConsumeLootBoxItemsPacket.TYPE, ConsumeLootBoxItemsPacket.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(SelectRecordSleeveTrackPacket.TYPE, SelectRecordSleeveTrackPacket.STREAM_CODEC);

        ServerPlayNetworking.registerGlobalReceiver(ClaimRewardPacket.TYPE, (packet, context) -> ClaimRewardPacket.handle(packet, context.player()));
        ServerPlayNetworking.registerGlobalReceiver(ConsumeLootBoxItemsPacket.TYPE, (packet, context) -> ConsumeLootBoxItemsPacket.handle(packet, context.player()));
        ServerPlayNetworking.registerGlobalReceiver(SelectRecordSleeveTrackPacket.TYPE, (packet, context) -> SelectRecordSleeveTrackPacket.handle(packet, context.player()));

    }
}