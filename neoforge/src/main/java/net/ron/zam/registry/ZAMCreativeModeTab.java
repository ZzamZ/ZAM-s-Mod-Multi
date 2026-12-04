package net.ron.zam.registry;

import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.ron.zam.ZAMMod;
import net.ron.zam.util.cosmetic.CosmeticPatterns;

public final class ZAMCreativeModeTab {

    public static void addCreativeItems(BuildCreativeModeTabContentsEvent output) {
        if (output.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            var cases = ZAMItems.collectionCases();
            if (!cases.isEmpty()) {
                addBefore(output, Items.MUSIC_DISC_13, cases.toArray(Item[]::new));
            }

            addAfter(output, Items.MUSIC_DISC_CAT, ZAMItems.MUSIC_DISC_DOG.get());
            ItemStack musicAnchor = new ItemStack(Items.MUSIC_DISC_CAT);
            for (ItemStack stack : output.getParentEntries()) {
                if (stack.is(Items.GOAT_HORN) && output.getSearchEntries().contains(stack)) {
                    musicAnchor = stack;
                }
            }
            addAfter(output, musicAnchor, java.util.List.of(
                    ZAMItems.MUSIC_BOX.get().getDefaultInstance(),
                    ZAMItems.RECORD_SLEEVE.get().getDefaultInstance()));

            var discs = ZAMItems.collectionDiscs();
            if (!discs.isEmpty()) {
                Item bounceDisc = optionalVanillaBackportItem("music_disc_bounce");
                addAfter(output, bounceDisc == Items.AIR ? Items.MUSIC_DISC_PIGSTEP : bounceDisc, discs.toArray(Item[]::new));
            }
        }

        if (output.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            addAfter(output, Items.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE, ZAMItems.CREST_ARMOR_TRIM_SMITHING_TEMPLATE.get());
            Item resinClump = optionalVanillaBackportItem("resin_clump");
            addAfter(output, resinClump == Items.AIR ? Items.HONEYCOMB : resinClump, ZAMItems.SEA_JELLY.get());
            addAfter(output, Items.HOST_ARMOR_TRIM_SMITHING_TEMPLATE, ZAMItems.DWELLER_ARMOR_TRIM_SMITHING_TEMPLATE.get());
            addAfter(output, Items.COAST_ARMOR_TRIM_SMITHING_TEMPLATE, ZAMItems.FROSTY_ARMOR_TRIM_SMITHING_TEMPLATE.get());
            addAfter(output, Items.OMINOUS_TRIAL_KEY, ZAMItems.CASE_KEY.get());
            addAfter(output, Items.GUSTER_BANNER_PATTERN.getDefaultInstance(), CosmeticPatterns.cosmeticPatterns(ZAMMod.MOD_ID));
        }

        if (output.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            addAfter(output, Items.LECTERN,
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
            addAfter(output, oxidizedCopperChest == Items.AIR ? Items.ENDER_CHEST : oxidizedCopperChest, ZAMBlocks.MARINERS_FORTUNE.get());

            ItemStack lastPainting = null;
            for (ItemStack stack : output.getParentEntries()) {
                if (stack.is(Items.PAINTING)) {
                    lastPainting = stack;
                }
            }
            if (lastPainting != null) {
                addAfter(output, lastPainting, ZAMBlocks.completionBanners().stream().map(ItemStack::new).toList());
            }
        }

        if (output.getTabKey() == CreativeModeTabs.COLORED_BLOCKS) {
            addAfter(output, Blocks.PINK_CANDLE,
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
        }

        if (output.getTabKey() == CreativeModeTabs.REDSTONE_BLOCKS) {
            addAfter(output, Blocks.JUKEBOX, ZAMBlocks.OAK_RECORD_RACK.get());
        }

        if (output.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            addAfter(output, Blocks.DEAD_HORN_CORAL_FAN, ZAMBlocks.SEA_JELLY_BLOCK.get());
            addAfter(output, Blocks.SAND, ZAMBlocks.SAND_PATH.get());
        }

    }

    private static void addAfter(BuildCreativeModeTabContentsEvent output, ItemLike anchor, ItemLike... items) {
        addAfter(output, new ItemStack(anchor), java.util.Arrays.stream(items).map(ItemStack::new).toList());
    }

    private static void addAfter(BuildCreativeModeTabContentsEvent output, ItemStack anchor, java.util.List<ItemStack> items) {
        var visibility = CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS;
        for (ItemStack item : items) {
            if (output.getParentEntries().contains(anchor) && output.getSearchEntries().contains(anchor)) {
                output.insertAfter(anchor, item, visibility);
            } else {
                output.accept(item, visibility);
            }
            anchor = item;
        }
    }

    private static void addBefore(BuildCreativeModeTabContentsEvent output, ItemLike anchorItem, ItemLike... items) {
        var visibility = CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS;
        ItemStack anchor = new ItemStack(anchorItem);
        for (ItemLike item : items) {
            ItemStack stack = new ItemStack(item);
            if (output.getParentEntries().contains(anchor) && output.getSearchEntries().contains(anchor)) {
                output.insertBefore(anchor, stack, visibility);
            } else {
                output.accept(stack, visibility);
            }
        }
    }

    private static Item optionalVanillaBackportItem(String path) {
        return BuiltInRegistries.ITEM.getOptional(ResourceLocation.withDefaultNamespace(path)).orElse(Items.AIR);
    }
}
