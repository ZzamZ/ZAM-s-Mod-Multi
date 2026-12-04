package net.ron.zam;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.item.v1.BlockTransformerHelper;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;



import net.minecraft.world.level.block.Blocks;
import net.ron.zam.common.packet.CaseRollResultPacket;
import net.ron.zam.common.packet.ClaimRewardPacket;
import net.ron.zam.common.packet.ConsumeLootBoxItemsPacket;
import net.ron.zam.registry.*;




public class ZAMModFabric implements ModInitializer {

	@Override
	public void onInitialize() {
        ZAMMod.init();
        ZAMCosmetics.registerCosmetics();
        ZAMEntitySpawns.addSpawns();
		ZAMCreativeModeTab.registerCreativeModeTab();
		ZAMFabricLoot.registerLoot();
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> ZAMCaseCommands.register(dispatcher));
		BlockTransformerHelper.registerFlattening(Blocks.SAND, ZAMBlocks.SAND_PATH.get());

		PayloadTypeRegistry.clientboundPlay().register(CaseRollResultPacket.TYPE, CaseRollResultPacket.STREAM_CODEC);
		PayloadTypeRegistry.serverboundPlay().register(ConsumeLootBoxItemsPacket.TYPE, ConsumeLootBoxItemsPacket.STREAM_CODEC);
		ServerPlayNetworking.registerGlobalReceiver(ConsumeLootBoxItemsPacket.TYPE, (packet, context) -> ConsumeLootBoxItemsPacket.handle(packet, context.player()));
		PayloadTypeRegistry.serverboundPlay().register(ClaimRewardPacket.TYPE, ClaimRewardPacket.STREAM_CODEC);
		ServerPlayNetworking.registerGlobalReceiver(ClaimRewardPacket.TYPE, (packet, context) -> ClaimRewardPacket.handle(packet, context.player()));
	}
}
