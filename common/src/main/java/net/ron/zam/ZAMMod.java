package net.ron.zam;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.ron.zam.platform.Services;
import net.ron.zam.registry.*;
import net.ron.zam.util.loot.RandomItemFromTag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ZAMMod {
    public static final String MOD_ID = "zam";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void init() {
        ZAMComponents.registerDataComponents();
        ZAMBlocks.registerBlocks();
        ZAMItems.registerItems();
        ZAMBlockEntities.registerBlockEntities();
        ZAMMenuTypes.registerMenuTypes();
        ZAMSounds.registerSounds();
        ZAMCriteriaTriggers.registerCriteriaTriggers();
        ZAMStats.registerStats();
        ZAMCosmetics.registerItems();
        ZAMCaseRewards.registerCaseRewards();
        Services.PLATFORM.register(BuiltInRegistries.LOOT_FUNCTION_TYPE, id("random_item_from_tag"), () -> RandomItemFromTag.CODEC);
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
