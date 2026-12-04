package net.ron.zam.registry;

import net.ron.zam.platform.Services;
import net.ron.zam.util.RegistryEntry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.ron.zam.ZAMMod;
import net.ron.zam.common.block.banner.CompletionBannerBlockEntity;
import net.ron.zam.common.block.fortune.MarinersFortuneChestBlockEntity;
import net.ron.zam.common.block.record_rack.RecordRackBlockEntity;

public final class ZAMBlockEntities {
    public static final RegistryEntry<BlockEntityType<MarinersFortuneChestBlockEntity>> MARINERS_FORTUNE_CHEST =
            register( "mariners_bounty_chest", () -> Services.PLATFORM.createBlockEntityType(MarinersFortuneChestBlockEntity::new,
                    ZAMBlocks.MARINERS_FORTUNE.get()));

    public static final RegistryEntry<BlockEntityType<CompletionBannerBlockEntity>> COMPLETION_BANNER =
            register("completion_banner", () -> Services.PLATFORM.createBlockEntityType(CompletionBannerBlockEntity::new,
                    ZAMBlocks.CASTLE_CRASHERS_COMPLETION_BANNER.get(),
                    ZAMBlocks.COD_ZOMBIES_COMPLETION_BANNER.get(),
                    ZAMBlocks.COUNTER_STRIKE_COMPLETION_BANNER.get(),
                    ZAMBlocks.DRAGON_BALL_COMPLETION_BANNER.get(),
                    ZAMBlocks.ENTERTAINMENT_COMPLETION_BANNER.get(),
                    ZAMBlocks.GAMING_COMPLETION_BANNER.get(),
                    ZAMBlocks.HALO_COMPLETION_BANNER.get(),
                    ZAMBlocks.HOLIDAY_COMPLETION_BANNER.get(),
                    ZAMBlocks.HXH_COMPLETION_BANNER.get(),
                    ZAMBlocks.MINECRAFT_COMPLETION_BANNER.get(),
                    ZAMBlocks.SPONGEBOB_COMPLETION_BANNER.get(),
                    ZAMBlocks.STARDEW_VALLEY_COMPLETION_BANNER.get(),
                    ZAMBlocks.UNDERTALE_COMPLETION_BANNER.get()));

    public static final RegistryEntry<BlockEntityType<RecordRackBlockEntity>> RECORD_RACK =
            register("record_rack", () -> Services.PLATFORM.createBlockEntityType(RecordRackBlockEntity::new,
                    ZAMBlocks.OAK_RECORD_RACK.get(), ZAMBlocks.SPRUCE_RECORD_RACK.get(), ZAMBlocks.BIRCH_RECORD_RACK.get(),
                    ZAMBlocks.JUNGLE_RECORD_RACK.get(), ZAMBlocks.ACACIA_RECORD_RACK.get(), ZAMBlocks.DARK_OAK_RECORD_RACK.get(),
                    ZAMBlocks.MANGROVE_RECORD_RACK.get(), ZAMBlocks.CHERRY_RECORD_RACK.get(), ZAMBlocks.CRIMSON_RECORD_RACK.get(),
                    ZAMBlocks.WARPED_RECORD_RACK.get(), ZAMBlocks.BAMBOO_RECORD_RACK.get(), ZAMBlocks.PALE_OAK_RECORD_RACK.get(),
                    ZAMBlocks.POPLAR_RECORD_RACK.get()));

    private static <T extends BlockEntity> RegistryEntry<BlockEntityType<T>> register(
            String name, java.util.function.Supplier<BlockEntityType<T>> factory) {
        return Services.PLATFORM.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, ZAMMod.id(name), factory);
    }

    public static void registerBlockEntities() {
        ZAMMod.LOGGER.info("Registering Block Entities for {}", ZAMMod.MOD_ID);
    }
}