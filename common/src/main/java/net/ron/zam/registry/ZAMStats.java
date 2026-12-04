package net.ron.zam.registry;

import net.ron.zam.platform.Services;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.stats.StatFormatter;
import net.minecraft.stats.Stats;
import net.ron.zam.ZAMMod;

public final class ZAMStats {
    public static final Identifier CASES_OPENED = ZAMMod.id("cases_opened");

    public static void registerStats() {
        Services.PLATFORM.register(BuiltInRegistries.CUSTOM_STAT, CASES_OPENED, () -> CASES_OPENED);
        ZAMMod.LOGGER.info("Registering Stats for {}", ZAMMod.MOD_ID);
    }
}