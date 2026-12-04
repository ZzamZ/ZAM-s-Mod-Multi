package net.ron.zam.common.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.BundleItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.BundleContents;
import net.ron.zam.registry.ZAMComponents;
import net.ron.zam.util.tooltip.RecordSleeveTooltip;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RecordSleeveItem extends BundleItem {

    public static final int MAX_DISCS = 8;

    public RecordSleeveItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    private static BundleContents getContents(ItemStack sleeve) {
        return sleeve.getOrDefault(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY);
    }

    private static boolean isDisc(ItemStack stack) {
        return !stack.isEmpty() && stack.has(DataComponents.JUKEBOX_PLAYABLE);
    }

    private static int countDiscs(BundleContents contents) {
        return contents.size();
    }

    public static int selectedTrack(ItemStack sleeve) {
        int selected = sleeve.getOrDefault(ZAMComponents.RECORD_SLEEVE_SELECTED_TRACK.get(), -1);
        int count = getContents(sleeve).size();
        return selected >= 0 && selected < count ? selected : -1;
    }

    public static void selectTrack(ItemStack sleeve, int selected) {
        int count = getContents(sleeve).size();
        if (selected < 0 || selected >= count) {
            sleeve.remove(ZAMComponents.RECORD_SLEEVE_SELECTED_TRACK.get());
            return;
        }

        sleeve.set(ZAMComponents.RECORD_SLEEVE_SELECTED_TRACK.get(), selected);
    }

    private static void writeContents(ItemStack sleeve, List<ItemStack> items) {
        if (items.isEmpty()) {
            sleeve.remove(DataComponents.BUNDLE_CONTENTS);
        } else {
            sleeve.set(DataComponents.BUNDLE_CONTENTS, new BundleContents(List.copyOf(items)));
        }

        if (selectedTrack(sleeve) >= items.size()) {
            sleeve.remove(ZAMComponents.RECORD_SLEEVE_SELECTED_TRACK.get());
        }
    }

    private static void appendDisc(ItemStack sleeve, BundleContents contents, ItemStack disc) {
        List<ItemStack> items = new ArrayList<>(contents.itemCopyStream().toList());
        items.add(disc.copyWithCount(1));
        writeContents(sleeve, items);
    }

    private static int removalIndex(ItemStack sleeve, BundleContents contents) {
        if (contents.isEmpty())
            return -1;

        int selected = selectedTrack(sleeve);
        return selected >= 0 ? selected : 0;
    }

    private static void finishRemoval(ItemStack sleeve, BundleContents contents, int index, Player player) {
        List<ItemStack> items = new ArrayList<>(contents.itemCopyStream().toList());
        items.remove(index);
        writeContents(sleeve, items);
        player.playSound(SoundEvents.BUNDLE_REMOVE_ONE, 0.8F,
                0.8F + player.level().getRandom().nextFloat() * 0.4F);
    }

    @Override
    public boolean overrideStackedOnOther(ItemStack sleeve, Slot slot, ClickAction action, Player player) {
        if (sleeve.getCount() != 1) return false;

        BundleContents contents = getContents(sleeve);

        if (action == ClickAction.SECONDARY && slot.getItem().isEmpty() && !contents.isEmpty()) {
            int index = removalIndex(sleeve, contents);
            ItemStack disc = contents.getItemUnsafe(index).copy();
            if (!isDisc(disc)) return false;

            ItemStack leftover = slot.safeInsert(disc);
            if (leftover.isEmpty()) {
                finishRemoval(sleeve, contents, index, player);
            } else if (leftover.getCount() < contents.getItemUnsafe(index).getCount()) {
                List<ItemStack> items = new ArrayList<>(contents.itemCopyStream().toList());
                items.set(index, leftover.copy());
                writeContents(sleeve, items);
                player.playSound(SoundEvents.BUNDLE_REMOVE_ONE, 0.8F,
                        0.8F + player.level().getRandom().nextFloat() * 0.4F);
            }
            return true;
        }

        if (action == ClickAction.PRIMARY && isDisc(slot.getItem()) && countDiscs(contents) < MAX_DISCS) {
            ItemStack disc = slot.safeTake(1, 1, player);
            if (!disc.isEmpty()) {
                appendDisc(sleeve, contents, disc);
                player.playSound(SoundEvents.BUNDLE_INSERT, 0.8F,
                        0.8F + player.level().getRandom().nextFloat() * 0.4F);
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean overrideOtherStackedOnMe(ItemStack sleeve, ItemStack other, Slot slot, ClickAction action, Player player, SlotAccess access) {
        if (sleeve.getCount() != 1 || !slot.allowModification(player)) return false;

        BundleContents contents = getContents(sleeve);

        if (action == ClickAction.SECONDARY && other.isEmpty() && !contents.isEmpty()) {
            int index = removalIndex(sleeve, contents);
            ItemStack disc = contents.getItemUnsafe(index).copy();
            if (!isDisc(disc)) return false;

            if (access.set(disc)) {
                finishRemoval(sleeve, contents, index, player);
            }
            return true;
        }

        if (action == ClickAction.PRIMARY && isDisc(other) && countDiscs(contents) < MAX_DISCS) {
            appendDisc(sleeve, contents, other);
            other.shrink(1);
            player.playSound(SoundEvents.BUNDLE_INSERT, 0.8F,
                    0.8F + player.level().getRandom().nextFloat() * 0.4F);
            return true;
        }

        return false;
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return false;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return 0;
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return 0;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        int count = countDiscs(getContents(stack));
        if (count > 0) {
            tooltip.add(Component.literal(count + " / " + MAX_DISCS).withStyle(ChatFormatting.GRAY));
        }
    }

    @Override
    public Optional<TooltipComponent> getTooltipImage(ItemStack stack) {
        return Optional.of(new RecordSleeveTooltip(getContents(stack), selectedTrack(stack)));
    }

    @Override
    public void onDestroyed(ItemEntity entity) {
        ItemStack sleeve = entity.getItem();
        BundleContents contents = getContents(sleeve);
        if (contents.isEmpty()) return;

        sleeve.remove(DataComponents.BUNDLE_CONTENTS);
        contents.itemsCopy().forEach(disc -> entity.level().addFreshEntity(
                new ItemEntity(entity.level(), entity.getX(), entity.getY(), entity.getZ(), disc)));
    }
}
