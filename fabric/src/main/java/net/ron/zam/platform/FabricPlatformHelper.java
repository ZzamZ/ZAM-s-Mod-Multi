package net.ron.zam.platform;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.BiFunction;
import java.util.function.Supplier;

import net.ron.zam.util.casesystem.CaseEntry;
import net.ron.zam.util.casesystem.CaseMenuProvider;
import net.ron.zam.util.casesystem.CaseOpenData;
import net.ron.zam.common.gui.cases.CaseMenu;
import net.ron.zam.common.gui.record_rack.RecordRackMenu;
import net.minecraft.world.flag.FeatureFlags;
import net.ron.zam.platform.services.IPlatformHelper;
import net.ron.zam.ZAMMod;
import net.ron.zam.util.RegistryEntry;

public final class FabricPlatformHelper implements IPlatformHelper {
    public <B, T extends B> RegistryEntry<T> register(Registry<B> registry, net.minecraft.resources.Identifier id, Supplier<T> factory) {
        T value = Registry.register(registry, id, factory.get());
        return RegistryEntry.of(() -> value);
    }

    public String getPlatformName() {
        return "Fabric";
    }

    public boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }

    public void sendToServer(CustomPacketPayload payload) {
        ClientPlayNetworking.send(payload);
    }

    public void sendToPlayer(ServerPlayer player, CustomPacketPayload payload) {
        ServerPlayNetworking.send(player, payload);
    }

    public <T extends BlockEntity> BlockEntityType<T> createBlockEntityType(BiFunction<BlockPos, BlockState, T> factory, Block... blocks) {
        return FabricBlockEntityTypeBuilder.<T>create(factory::apply, blocks).build();
    }

    public MenuType<CaseMenu> createCaseMenuType() {
        return new ExtendedMenuType<>(CaseMenu::new, CaseOpenData.STREAM_CODEC);
    }

    public MenuType<RecordRackMenu> createRecordRackMenuType() {
        return new MenuType<>(RecordRackMenu::new, FeatureFlags.VANILLA_SET);
    }

    public void openCaseMenu(ServerPlayer player, CaseEntry entry, Component title) {
        player.openMenu(new CaseMenuProvider(entry, title));
    }

}
