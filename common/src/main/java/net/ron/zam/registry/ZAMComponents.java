package net.ron.zam.registry;

import net.ron.zam.platform.Services;
import net.ron.zam.util.RegistryEntry;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.ron.zam.ZAMMod;
import net.ron.zam.common.component.*;

import java.util.function.UnaryOperator;

public class ZAMComponents {
    public static final RegistryEntry<DataComponentType<Integer>> RECORD_SLEEVE_SELECTED_TRACK = register(
            "record_sleeve_selected_track", builder -> builder.persistent(com.mojang.serialization.Codec.INT)
                    .networkSynchronized(ByteBufCodecs.VAR_INT).cacheEncoding());

    public static final RegistryEntry<DataComponentType<AppliedCosmeticComponent>> APPLIED_COSMETIC = register(
            "cosmetic_skin", builder -> builder.persistent(AppliedCosmeticComponent.CODEC)
                    .networkSynchronized(AppliedCosmeticComponent.STREAM_CODEC).cacheEncoding());

    public static final RegistryEntry<DataComponentType<CosmeticPatternComponent>> COSMETIC_PATTERN = register(
            "cosmetic_pattern", builder -> builder.persistent(CosmeticPatternComponent.CODEC)
                    .networkSynchronized(CosmeticPatternComponent.STREAM_CODEC).cacheEncoding());

    public static final RegistryEntry<DataComponentType<CaseCollectionComponent>> CASE_COLLECTION = register(
            "case_collection", builder -> builder.persistent(CaseCollectionComponent.CODEC).networkSynchronized(
                    CaseCollectionComponent.STREAM_CODEC).cacheEncoding());

    public static final RegistryEntry<DataComponentType<PausedComponent>> PAUSED = register("paused",
            builder -> builder.persistent(PausedComponent.CODEC).networkSynchronized(
                    PausedComponent.STREAM_CODEC).cacheEncoding());

    public static final RegistryEntry<DataComponentType<PlayingRecordComponent>> PLAYING_RECORD = register(
            "playing_record", builder -> builder.persistent(PlayingRecordComponent.CODEC).networkSynchronized(
                    PlayingRecordComponent.STREAM_CODEC).cacheEncoding());

    public static final RegistryEntry<DataComponentType<LoopingComponent>> LOOPING = register("looping",
            builder -> builder.persistent(LoopingComponent.CODEC).networkSynchronized(
                    LoopingComponent.STREAM_CODEC).cacheEncoding());

    private static <T> RegistryEntry<DataComponentType<T>> register(String name, UnaryOperator<DataComponentType.Builder<T>> configure) {
        return Services.PLATFORM.register(BuiltInRegistries.DATA_COMPONENT_TYPE, ZAMMod.id(name),
                () -> configure.apply(DataComponentType.<T>builder()).build());
    }

    public static void registerDataComponents() {
        ZAMMod.LOGGER.info("Registering data components for {}", ZAMMod.MOD_ID);
    }
}
