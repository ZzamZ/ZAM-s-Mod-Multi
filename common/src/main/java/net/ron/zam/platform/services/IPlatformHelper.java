package net.ron.zam.platform.services;

import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.BiFunction;
import java.util.function.Supplier;

import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.ron.zam.util.casesystem.CaseEntry;
import net.ron.zam.common.gui.cases.CaseMenu;
import net.ron.zam.common.gui.record_rack.RecordRackMenu;
import net.ron.zam.util.RegistryEntry;

public interface IPlatformHelper {

    boolean isModLoaded(String modId);

    void sendToServer(CustomPacketPayload payload);

    void sendToPlayer(ServerPlayer player, CustomPacketPayload payload);

    <T extends BlockEntity> BlockEntityType<T> createBlockEntityType(BiFunction<BlockPos, BlockState, T> factory, Block... blocks);

    MenuType<CaseMenu> createCaseMenuType();

    MenuType<RecordRackMenu> createRecordRackMenuType();

    void openCaseMenu(ServerPlayer player, CaseEntry entry, Component title);


    <B, T extends B> RegistryEntry<T> register(Registry<B> registry, Identifier id, Supplier<T> factory);
}
