package net.ron.zam.common.client;

import net.ron.zam.platform.Services;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BundleContents;
import net.ron.zam.common.item.RecordSleeveItem;
import net.ron.zam.common.packet.SelectRecordSleeveTrackPacket;
import net.ron.zam.mixin.AbstractContainerScreenAccessor;
import net.ron.zam.registry.ZAMComponents;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

public final class RecordSleeveScrollHandler {
    private static final Set<Screen> INITIALIZED_SCREENS = Collections.newSetFromMap(new WeakHashMap<>());
    private static final Map<Screen, Integer> ACTIVE_SLOTS = new WeakHashMap<>();

    private RecordSleeveScrollHandler() {
    }

    public static void register() {
        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (!(screen instanceof AbstractContainerScreen<?> containerScreen))
                return;

            if (INITIALIZED_SCREENS.add(screen))
                clearTrackSelections(containerScreen);

            ScreenMouseEvents.allowMouseScroll(screen).register(RecordSleeveScrollHandler::onMouseScrolled);
            ScreenEvents.beforeRender(screen).register((currentScreen, graphics, mouseX, mouseY, tickDelta) -> {
                Integer activeSlot = ACTIVE_SLOTS.get(currentScreen);
                if (activeSlot == null)
                    return;

                if (hoveredSlotIndex(containerScreen, mouseX, mouseY) != activeSlot) {
                    clearTrackSelections(containerScreen);
                    ACTIVE_SLOTS.remove(currentScreen);
                }
            });
        });
    }

    private static void clearTrackSelections(AbstractContainerScreen<?> screen) {
        for (int slotIndex = 0; slotIndex < screen.getMenu().slots.size(); slotIndex++) {
            ItemStack sleeve = screen.getMenu().slots.get(slotIndex).getItem();
            if (!(sleeve.getItem() instanceof RecordSleeveItem) ||
                    !sleeve.has(ZAMComponents.RECORD_SLEEVE_SELECTED_TRACK.get()))
                continue;

            RecordSleeveItem.selectTrack(sleeve, -1);
            Services.PLATFORM.sendToServer(new SelectRecordSleeveTrackPacket(
                    screen.getMenu().containerId, slotIndex, -1));
        }
    }

    private static boolean onMouseScrolled(Screen screen, double mouseX, double mouseY, double scrollX, double scrollY) {
        if (!(screen instanceof AbstractContainerScreen<?> containerScreen))
            return true;

        int slotIndex = hoveredSlotIndex(containerScreen, mouseX, mouseY);
        if (slotIndex < 0)
            return true;

        ItemStack sleeve = containerScreen.getMenu().slots.get(slotIndex).getItem();
        if (!(sleeve.getItem() instanceof RecordSleeveItem))
            return true;

        if (scrollX == 0.0 && scrollY == 0.0)
            return true;

        BundleContents contents = sleeve.getOrDefault(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY);
        int total = contents.size();
        if (total == 0)
            return true;

        Integer previousSlot = ACTIVE_SLOTS.get(screen);
        if (previousSlot != null && previousSlot != slotIndex)
            clearTrackSelections(containerScreen);

        int current = RecordSleeveItem.selectedTrack(sleeve);
        if (current < 0) {
            current = total - 1;
        } else {
            int direction = scrollY == 0.0 ? (scrollX > 0.0 ? -1 : 1) : (scrollY > 0.0 ? 1 : -1);
            current = Math.floorMod(current + direction, total);
        }

        RecordSleeveItem.selectTrack(sleeve, current);
        Services.PLATFORM.sendToServer(new SelectRecordSleeveTrackPacket(
                containerScreen.getMenu().containerId, slotIndex, current));
        ACTIVE_SLOTS.put(screen, slotIndex);
        return false;
    }

    private static int hoveredSlotIndex(AbstractContainerScreen<?> screen, double mouseX, double mouseY) {
        AbstractContainerScreenAccessor accessor = (AbstractContainerScreenAccessor) screen;
        int leftPos = accessor.zam$getLeftPos();
        int topPos = accessor.zam$getTopPos();
        for (int slotIndex = 0; slotIndex < screen.getMenu().slots.size(); slotIndex++) {
            var slot = screen.getMenu().slots.get(slotIndex);
            if (mouseX >= leftPos + slot.x && mouseX < leftPos + slot.x + 16 &&
                    mouseY >= topPos + slot.y && mouseY < topPos + slot.y + 16) {
                return slotIndex;
            }
        }

        return -1;
    }
}
