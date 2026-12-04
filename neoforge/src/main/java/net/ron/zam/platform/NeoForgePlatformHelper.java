package net.ron.zam.platform;

import net.ron.zam.platform.services.IPlatformHelper;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.ron.zam.common.gui.record_rack.RecordRackMenu;

import java.util.function.BiFunction;
import net.minecraft.world.flag.FeatureFlags;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.ron.zam.common.gui.cases.CaseMenu;
import net.ron.zam.util.casesystem.CaseMenuProvider;
import net.ron.zam.util.casesystem.CaseOpenData;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLLoader;

import net.minecraft.core.Registry;
import net.ron.zam.util.RegistryEntry;
import java.util.function.Supplier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.IdentityHashMap;
import java.util.Map;

public class NeoForgePlatformHelper implements IPlatformHelper {
    private static IEventBus modBus;
    private final Map<Registry<?>, DeferredRegister<?>> deferredRegisters = new IdentityHashMap<>();

    public static void initialize(IEventBus bus) {
        modBus = bus;
    }

    @Override
    public <B, T extends B> RegistryEntry<T> register(Registry<B> registry, ResourceLocation id, Supplier<T> factory) {
        @SuppressWarnings("unchecked")
        DeferredRegister<B> deferred = (DeferredRegister<B>) deferredRegisters.computeIfAbsent(registry, key -> {
            DeferredRegister<B> created = DeferredRegister.create(registry, id.getNamespace());
            created.register(modBus);
            return created;
        });
        return RegistryEntry.of(deferred.register(id.getPath(), factory));
    }

    @Override
    public BakedModel getStandaloneModel(ModelManager manager, ResourceLocation id) {
        return manager.getModel(ModelResourceLocation.standalone(id));
    }

    @Override
    public MenuType<CaseMenu> createCaseMenuType() {
        return IMenuTypeExtension.create((id, inventory, buffer) ->
                new CaseMenu(id, inventory, CaseOpenData.STREAM_CODEC.decode(buffer)));
    }

    @Override
    public MenuType<RecordRackMenu> createRecordRackMenuType() {
        return new MenuType<>(RecordRackMenu::new, FeatureFlags.DEFAULT_FLAGS);
    }

    @Override
    public <T extends BlockEntity> BlockEntityType<T> createBlockEntityType(BiFunction<BlockPos, BlockState, T> factory, Block... blocks) {
        return BlockEntityType.Builder.of(factory::apply, blocks).build(null);
    }

    @Override
    public void openCaseMenu(ServerPlayer player, CaseMenuProvider provider) {
        player.openMenu(provider, buffer -> buffer.writeResourceLocation(provider.entry().id()));
    }

    @Override
    public void sendToServer(CustomPacketPayload payload) {
        PacketDistributor.sendToServer(payload);
    }

    @Override
    public void sendToPlayer(ServerPlayer player, CustomPacketPayload payload) {
        PacketDistributor.sendToPlayer(player, payload);
    }

    @Override
    public boolean isModLoaded(String modId) {

        return ModList.get().isLoaded(modId);
    }
}