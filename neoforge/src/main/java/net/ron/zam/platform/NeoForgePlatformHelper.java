package net.ron.zam.platform;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.BiFunction;

import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.extensions.IMenuProviderExtension;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.function.Supplier;

import net.ron.zam.util.casesystem.CaseEntry;
import net.ron.zam.util.casesystem.CaseOpenData;
import net.ron.zam.common.gui.cases.CaseMenu;
import net.ron.zam.common.gui.record_rack.RecordRackMenu;
import net.minecraft.world.flag.FeatureFlags;
import net.ron.zam.platform.services.IPlatformHelper;
import net.ron.zam.ZAMMod;
import net.ron.zam.util.RegistryEntry;

public final class NeoForgePlatformHelper implements IPlatformHelper {
    public <B, T extends B> RegistryEntry<T> register(Registry<B> registry, net.minecraft.resources.Identifier id, Supplier<T> factory) {
        if (modBus == null)
            throw new IllegalStateException("NeoForge platform initialized before the mod event bus");
        @SuppressWarnings("unchecked") DeferredRegister<B> deferred = (DeferredRegister<B>) deferredRegisters.computeIfAbsent(
                registry, key -> {
                    DeferredRegister<B> created = DeferredRegister.create(registry, ZAMMod.MOD_ID);
                    created.register(modBus);
                    return created;
                });
        return RegistryEntry.of(deferred.register(id.getPath(), factory));
    }

    private static IEventBus modBus;
    private final Map<Registry<?>, DeferredRegister<?>> deferredRegisters = new IdentityHashMap<>();

    public static void initialize(IEventBus bus) {
        modBus = bus;
    }

    public String getPlatformName() {
        return "NeoForge";
    }

    public boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }

    public void sendToServer(CustomPacketPayload payload) {
        ClientPacketDistributor.sendToServer(payload);
    }

    public void sendToPlayer(ServerPlayer player, CustomPacketPayload payload) {
        PacketDistributor.sendToPlayer(player, payload);
    }

    public <T extends BlockEntity> BlockEntityType<T> createBlockEntityType(BiFunction<BlockPos, BlockState, T> factory, Block... blocks) {
        return new BlockEntityType<>(factory::apply, blocks);
    }

    public MenuType<CaseMenu> createCaseMenuType() {
        return IMenuTypeExtension.create(
                (id, inventory, buffer) -> new CaseMenu(id, inventory, CaseOpenData.STREAM_CODEC.decode(buffer)));
    }

    public MenuType<RecordRackMenu> createRecordRackMenuType() {
        return new MenuType<>(RecordRackMenu::new, FeatureFlags.VANILLA_SET);
    }

    public void openCaseMenu(ServerPlayer player, CaseEntry entry, Component title) {
        class Provider implements MenuProvider, IMenuProviderExtension {
            @Override
            public Component getDisplayName() {
                return title;
            }

            @Override
            public AbstractContainerMenu createMenu(int id, Inventory inventory, Player ignored) {
                return new CaseMenu(id, inventory, player, entry);
            }

            @Override
            public void writeClientSideData(net.minecraft.world.inventory.AbstractContainerMenu menu,
                                            RegistryFriendlyByteBuf buffer) {
                CaseOpenData.STREAM_CODEC.encode(buffer, new CaseOpenData(entry.id()));
            }
        }
        player.openMenu(new Provider());
    }

}
