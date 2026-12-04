package net.ron.zam.registry;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.ron.zam.ZAMMod;
import net.ron.zam.util.cosmetic.CosmeticPatterns;

public final class ZAMCreativeModeTab {

    public static void registerCreativeModeTab() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
            var cases = ZAMItems.collectionCases();
            if (!cases.isEmpty()) {
                output.addBefore(Items.MUSIC_DISC_13, cases.toArray(Item[]::new));
            }

            output.addAfter(Items.MUSIC_DISC_CAT, ZAMItems.MUSIC_DISC_DOG.get());
            output.addAfter(Items.GOAT_HORN, ZAMItems.MUSIC_BOX.get());
            output.addAfter(ZAMItems.MUSIC_BOX.get(), ZAMItems.RECORD_SLEEVE.get());

            var discs = ZAMItems.collectionDiscs();
            if (!discs.isEmpty()) {
                Item bounceDisc = optionalVanillaBackportItem("music_disc_bounce");
                output.addAfter(bounceDisc == Items.AIR ? Items.MUSIC_DISC_PIGSTEP : bounceDisc, discs.toArray(Item[]::new));
            }
        });

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.addAfter(Items.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE, ZAMItems.CREST_ARMOR_TRIM_SMITHING_TEMPLATE.get());
            Item resinClump = optionalVanillaBackportItem("resin_clump");
            output.addAfter(resinClump == Items.AIR ? Items.HONEYCOMB : resinClump, ZAMItems.SEA_JELLY.get());
            output.addAfter(Items.HOST_ARMOR_TRIM_SMITHING_TEMPLATE, ZAMItems.DWELLER_ARMOR_TRIM_SMITHING_TEMPLATE.get());
            output.addAfter(Items.COAST_ARMOR_TRIM_SMITHING_TEMPLATE, ZAMItems.FROSTY_ARMOR_TRIM_SMITHING_TEMPLATE.get());
            output.addAfter(Items.OMINOUS_TRIAL_KEY, ZAMItems.CASE_KEY.get());
            output.addAfter(Items.GUSTER_BANNER_PATTERN, CosmeticPatterns.cosmeticPatterns(ZAMMod.MOD_ID));
        });

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(output -> {
            output.addAfter(Items.LECTERN,
                    ZAMBlocks.OAK_RECORD_RACK.get(),
                    ZAMBlocks.SPRUCE_RECORD_RACK.get(),
                    ZAMBlocks.BIRCH_RECORD_RACK.get(),
                    ZAMBlocks.JUNGLE_RECORD_RACK.get(),
                    ZAMBlocks.ACACIA_RECORD_RACK.get(),
                    ZAMBlocks.DARK_OAK_RECORD_RACK.get(),
                    ZAMBlocks.MANGROVE_RECORD_RACK.get(),
                    ZAMBlocks.CHERRY_RECORD_RACK.get(),
                    ZAMBlocks.PALE_OAK_RECORD_RACK.get(),
                    ZAMBlocks.POPLAR_RECORD_RACK.get(),
                    ZAMBlocks.BAMBOO_RECORD_RACK.get(),
                    ZAMBlocks.CRIMSON_RECORD_RACK.get(),
                    ZAMBlocks.WARPED_RECORD_RACK.get());

            Item oxidizedCopperChest = optionalVanillaBackportItem("waxed_oxidized_copper_chest");
            output.addAfter(oxidizedCopperChest == Items.AIR ? Items.ENDER_CHEST : oxidizedCopperChest, ZAMBlocks.MARINERS_FORTUNE.get());

            var banners = ZAMBlocks.completionBanners();
            if (banners.isEmpty()) return;

            var stacks = output.getDisplayStacks();
            for (int i = stacks.size() - 1; i >= 0; i--) {
                ItemStack stack = stacks.get(i);
                if (stack.is(Items.PAINTING)) {
                    output.addAfter(stack, banners.toArray(Block[]::new));
                    break;
                }
            }
        });

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COLORED_BLOCKS).register(output -> {
            output.addAfter(Blocks.PINK_CANDLE,
                    ZAMBlocks.FAIRY_LANTERNS.white().get(),
                    ZAMBlocks.FAIRY_LANTERNS.lightGray().get(),
                    ZAMBlocks.FAIRY_LANTERNS.gray().get(),
                    ZAMBlocks.FAIRY_LANTERNS.black().get(),
                    ZAMBlocks.FAIRY_LANTERNS.brown().get(),
                    ZAMBlocks.FAIRY_LANTERNS.red().get(),
                    ZAMBlocks.FAIRY_LANTERNS.orange().get(),
                    ZAMBlocks.FAIRY_LANTERNS.yellow().get(),
                    ZAMBlocks.FAIRY_LANTERNS.lime().get(),
                    ZAMBlocks.FAIRY_LANTERNS.green().get(),
                    ZAMBlocks.FAIRY_LANTERNS.cyan().get(),
                    ZAMBlocks.FAIRY_LANTERNS.lightBlue().get(),
                    ZAMBlocks.FAIRY_LANTERNS.blue().get(),
                    ZAMBlocks.FAIRY_LANTERNS.purple().get(),
                    ZAMBlocks.FAIRY_LANTERNS.magenta().get(),
                    ZAMBlocks.FAIRY_LANTERNS.pink().get());
        });

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.REDSTONE_BLOCKS).register(output -> {
            output.addAfter(Blocks.JUKEBOX, ZAMBlocks.OAK_RECORD_RACK.get());
        });

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.NATURAL_BLOCKS).register(output -> {
            output.addAfter(Blocks.DEAD_HORN_CORAL_FAN, ZAMBlocks.SEA_JELLY_BLOCK.get());
            output.addAfter(Blocks.SAND, ZAMBlocks.SAND_PATH.get());
        });

        ZAMMod.LOGGER.info("Registering Creative Mode Items for {}", ZAMMod.MOD_ID);
    }

    private static Item optionalVanillaBackportItem(String path) {
        return BuiltInRegistries.ITEM.getOptional(ResourceLocation.withDefaultNamespace(path)).orElse(Items.AIR);
    }
}
