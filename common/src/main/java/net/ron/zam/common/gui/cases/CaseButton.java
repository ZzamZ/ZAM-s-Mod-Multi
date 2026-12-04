package net.ron.zam.common.gui.cases;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

public class CaseButton extends Button {
    public CaseButton(int x, int y, int width, int height, Component message, OnPress onPress) {
        super(x, y, width, height, message, onPress, DEFAULT_NARRATION);
    }

    @Override
    public void renderString(GuiGraphics guiGraphics, Font font, int color) {
        Component message = this.getMessage();
        guiGraphics.drawString(font, message, this.getX() + (this.width - font.width(message)) / 2,
                this.getY() + (this.height - 8) / 2, color, false);
    }
}