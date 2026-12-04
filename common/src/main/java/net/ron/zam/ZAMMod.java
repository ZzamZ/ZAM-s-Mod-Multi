package net.ron.zam;

import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import net.minecraft.core.registries.BuiltInRegistries;
import net.ron.zam.platform.Services;
import net.ron.zam.registry.ZAMBlockEntities;
import net.ron.zam.registry.ZAMBlocks;
import net.ron.zam.registry.ZAMCaseRewards;
import net.ron.zam.registry.ZAMComponents;
import net.ron.zam.registry.ZAMCosmetics;
import net.ron.zam.registry.ZAMCriteriaTriggers;
import net.ron.zam.registry.ZAMItems;
import net.ron.zam.registry.ZAMMenuTypes;
import net.ron.zam.registry.ZAMSounds;
import net.ron.zam.registry.ZAMStats;
import net.ron.zam.util.loot.RandomItemFromTag;
import org.slf4j.LoggerFactory;

public class ZAMMod {
    public static final String MOD_ID = "zam";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void init() {
        ZAMComponents.registerDataComponents();
        ZAMBlocks.registerBlocks();
        ZAMItems.registerItems();
        ZAMBlockEntities.registerBlockEntities();
        ZAMMenuTypes.registerMenuTypes();
        ZAMCriteriaTriggers.registerCriteriaTriggers();
        ZAMSounds.registerSounds();
        ZAMStats.registerStats();
        ZAMCosmetics.registerItems();
        ZAMCaseRewards.registerCaseRewards();
        Services.PLATFORM.register(BuiltInRegistries.LOOT_FUNCTION_TYPE, id("random_item_from_tag"), () -> RandomItemFromTag.TYPE);
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}