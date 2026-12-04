package net.ron.zam.platform;

import net.ron.zam.platform.services.IPlatformHelper;
import net.fabricmc.fabric.api.client.model.loading.v1.FabricBakedModelManager;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.ron.zam.common.gui.record_rack.RecordRackMenu;

import java.util.function.BiFunction;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.ron.zam.common.gui.cases.CaseMenu;
import net.ron.zam.util.casesystem.CaseMenuProvider;
import net.ron.zam.util.casesystem.CaseOpenData;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;

import net.minecraft.core.Registry;
import net.ron.zam.util.RegistryEntry;
import java.util.function.Supplier;

public class FabricPlatformHelper implements IPlatformHelper {
    @Override
    public <B, T extends B> RegistryEntry<T> register(Registry<B> registry, ResourceLocation id, Supplier<T> factory) {
        T value = Registry.register(registry, id, factory.get());
        return RegistryEntry.of(() -> value);
    }

    @Override
    public BakedModel getStandaloneModel(ModelManager manager, ResourceLocation id) {
        return Client.getStandaloneModel(manager, id);
    }

    @Override
    public MenuType<CaseMenu> createCaseMenuType() {
        return new ExtendedScreenHandlerType<>(CaseMenu::new, CaseOpenData.STREAM_CODEC);
    }

    @Override
    public MenuType<RecordRackMenu> createRecordRackMenuType() {
        return new MenuType<>(RecordRackMenu::new, FeatureFlags.DEFAULT_FLAGS);
    }

    @Override
    public <T extends BlockEntity> BlockEntityType<T> createBlockEntityType(BiFunction<BlockPos, BlockState, T> factory, Block... blocks) {
        return FabricBlockEntityTypeBuilder.create(factory::apply, blocks).build();
    }

    @Override
    public void openCaseMenu(ServerPlayer player, CaseMenuProvider provider) {
        player.openMenu(new ExtendedScreenHandlerFactory<CaseOpenData>() {
            @Override
            public CaseOpenData getScreenOpeningData(ServerPlayer player) {
                return new CaseOpenData(provider.entry().id());
            }

            @Override
            public Component getDisplayName() {
                return provider.getDisplayName();
            }

            @Override
            public AbstractContainerMenu createMenu(int id, Inventory inventory, Player menuPlayer) {
                return provider.createMenu(id, inventory, menuPlayer);
            }
        });
    }

    @Override
    public void sendToServer(CustomPacketPayload payload) {
        Client.sendToServer(payload);
    }

    @Override
    public void sendToPlayer(ServerPlayer player, CustomPacketPayload payload) {
        ServerPlayNetworking.send(player, payload);
    }

    @Override
    public boolean isModLoaded(String modId) {

        return FabricLoader.getInstance().isModLoaded(modId);
    }

    private static final class Client {
        private static BakedModel getStandaloneModel(ModelManager manager, ResourceLocation id) {
            return manager.getModel(id);
        }

        private static void sendToServer(CustomPacketPayload payload) {
            ClientPlayNetworking.send(payload);
        }
    }
}
