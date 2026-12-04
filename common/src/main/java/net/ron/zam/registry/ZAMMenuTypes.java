package net.ron.zam.registry;

import net.ron.zam.platform.Services;
import net.ron.zam.util.RegistryEntry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.ron.zam.ZAMMod;
import net.ron.zam.common.gui.cases.CaseMenu;
import net.ron.zam.common.gui.record_rack.RecordRackMenu;
import net.ron.zam.util.casesystem.CaseOpenData;

public final class ZAMMenuTypes {
    public static final RegistryEntry<MenuType<CaseMenu>> CASE = Services.PLATFORM.register(BuiltInRegistries.MENU, ZAMMod.id("case_menu"), Services.PLATFORM::createCaseMenuType);
    public static final RegistryEntry<MenuType<RecordRackMenu>> RECORD_RACK = Services.PLATFORM.register(BuiltInRegistries.MENU, ZAMMod.id("record_rack_menu"), Services.PLATFORM::createRecordRackMenuType);

    public static void registerMenuTypes() {
        ZAMMod.LOGGER.info("Registering Menu Types for {}", ZAMMod.MOD_ID);
    }
}