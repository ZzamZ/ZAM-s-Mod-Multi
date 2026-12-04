package net.ron.zam.platform.services;

import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.ron.zam.common.gui.record_rack.RecordRackMenu;

import java.util.function.BiFunction;
import net.ron.zam.common.gui.cases.CaseMenu;
import net.ron.zam.util.casesystem.CaseMenuProvider;
import net.minecraft.server.level.ServerPlayer;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.ron.zam.util.RegistryEntry;
import java.util.function.Supplier;

public interface IPlatformHelper {

    <B, T extends B> RegistryEntry<T> register(Registry<B> registry, ResourceLocation id, Supplier<T> factory);

    BakedModel getStandaloneModel(ModelManager manager, ResourceLocation id);

    MenuType<CaseMenu> createCaseMenuType();

    MenuType<RecordRackMenu> createRecordRackMenuType();

    <T extends BlockEntity> BlockEntityType<T> createBlockEntityType(BiFunction<BlockPos, BlockState, T> factory, Block... blocks);

    void openCaseMenu(ServerPlayer player, CaseMenuProvider provider);

    void sendToServer(CustomPacketPayload payload);

    void sendToPlayer(ServerPlayer player, CustomPacketPayload payload);

    boolean isModLoaded(String modId);
}