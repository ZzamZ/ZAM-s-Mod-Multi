package net.ron.zam.common.gui.record_rack;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.ron.zam.ZAMMod;

public class RecordRackScreen extends AbstractContainerScreen<RecordRackMenu> {

    private static final ResourceLocation TEX = ZAMMod.id("textures/gui/record_rack.png");

    public RecordRackScreen(RecordRackMenu menu, Inventory inv, Component title) {
        super(menu, inv, title);
        this.imageWidth = 176;
        this.imageHeight = 132;
        this.inventoryLabelY = 40;
    }

    @Override
    public void render(GuiGraphics gui, int mouseX, int mouseY, float partialTick) {
        super.render(gui, mouseX, mouseY, partialTick);
        this.renderTooltip(gui, mouseX, mouseY);
    }

    @Override
    public void renderBg(GuiGraphics gui, float partialTick, int mouseX, int mouseY) {
        gui.blit(TEX, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight,
                256, 256);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
