package net.ron.zam.common.gui.cases;

import net.ron.zam.platform.Services;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.ron.zam.ZAMMod;
import net.ron.zam.common.packet.ClaimRewardPacket;
import net.ron.zam.registry.ZAMSounds;
import net.ron.zam.util.casesystem.rarity.Rarity;
import net.ron.zam.util.casesystem.rarity.RarityItem;
import net.ron.zam.util.cosmetic.CosmeticPreview;

import java.util.ArrayList;
import java.util.List;

public class CaseSelectionScreen extends Screen {
    private static final ResourceLocation TEXTURE = ZAMMod.id("textures/gui/spin_gui.png");
    private static final int GUI_WIDTH = 176;
    private static final int GUI_HEIGHT = 78;
    private static final int BUTTON_SIZE = 22;
    private static final int BUTTON_GAP = 8;
    private static final int CLAIM_BUTTON_WIDTH = 100;
    private static final int CLAIM_BUTTON_HEIGHT = 20;
    private static final int ROW_GAP = 10;

    private final List<ItemStack> choiceItems;
    private final Rarity rarity;
    private final Player player;

    private int selectedIndex = -1;
    private Button claimButton;

    public CaseSelectionScreen(RarityItem mysteryItem, Player player) {
        super(Component.literal("Select Your Reward"));
        this.choiceItems = new ArrayList<>(mysteryItem.viewRewardPool());
        this.rarity = mysteryItem.getRarity();
        this.player = player;
    }

    @Override
    protected void init() {
        super.init();
        createChoiceButtons();
        createClaimButton();
        playSoundOnce();
    }

    private void playSoundOnce() {
        SoundEvent sfx = ZAMSounds.CASE_REWARD.get();
        if (rarity == Rarity.EPIC)
            sfx = ZAMSounds.CASE_REWARD_EPIC.get();
        else if (rarity == Rarity.LEGENDARY)
            sfx = ZAMSounds.CASE_REWARD_LEGENDARY.get();

        if (Minecraft.getInstance().level != null) {
            Minecraft.getInstance().level.playLocalSound(player.getX(), player.getY(), player.getZ(), sfx,
                    SoundSource.VOICE, 1.0f, 1.0f, false);
        }
    }

    private int getGuiX() {
        return (this.width - GUI_WIDTH) / 2;
    }

    private int getGuiY() {
        return (this.height - GUI_HEIGHT) / 2;
    }

    private int getItemsStartX() {
        int totalWidth = choiceItems.size() * BUTTON_SIZE + (choiceItems.size() - 1) * BUTTON_GAP;
        return getGuiX() + (GUI_WIDTH - totalWidth) / 2;
    }

    private int getContentTopY() {
        int totalContentHeight = BUTTON_SIZE + ROW_GAP + CLAIM_BUTTON_HEIGHT;
        return getGuiY() + (GUI_HEIGHT - totalContentHeight) / 2;
    }

    private int getItemsY() {
        return getContentTopY();
    }

    private int getClaimButtonY() {
        return getContentTopY() + BUTTON_SIZE + ROW_GAP;
    }

    private void createChoiceButtons() {
        int startX = getItemsStartX();
        int baseY = getItemsY();

        for (int i = 0; i < choiceItems.size(); i++) {
            int btnX = startX + i * (BUTTON_SIZE + BUTTON_GAP);
            int finalI = i;

            Button btn = new CaseButton(btnX, baseY, BUTTON_SIZE, BUTTON_SIZE, Component.empty(),
                    b -> selectItem(finalI));
            btn.setTooltip(Tooltip.create(choiceTitle(choiceItems.get(i))));

            this.addRenderableWidget(btn);
        }
    }

    private Component choiceTitle(ItemStack reward) {
        var playable = reward.get(DataComponents.JUKEBOX_PLAYABLE);
        Component title = CosmeticPreview.displayStack(reward).getHoverName();
        if (playable != null && this.minecraft.level != null) {
            title = playable.song().unwrap(this.minecraft.level.registryAccess())
                    .map(holder -> holder.value().description())
                    .orElse(title);
        }
        return title.copy().withStyle(reward.getRarity().color());
    }

    private void selectItem(int index) {
        this.selectedIndex = index;
        if (this.claimButton != null) {
            this.claimButton.active = true;
        }
    }

    private void createClaimButton() {
        int x = getGuiX() + (GUI_WIDTH - CLAIM_BUTTON_WIDTH) / 2;
        int y = getClaimButtonY();

        this.claimButton = new CaseButton(x, y, CLAIM_BUTTON_WIDTH, CLAIM_BUTTON_HEIGHT,
                Component.literal("Claim Reward"), b -> claimSelectedReward());

        this.claimButton.active = false;
        this.addRenderableWidget(this.claimButton);
    }

    private void claimSelectedReward() {
        if (selectedIndex < 0 || selectedIndex >= choiceItems.size()) return;

        Services.PLATFORM.sendToServer(new ClaimRewardPacket(selectedIndex));
        this.minecraft.setScreen(null);
    }

    public void renderBg(GuiGraphics gg, int mouseX, int mouseY, float partialTick) {
        int guiX = getGuiX();
        int guiY = getGuiY();

        gg.blit(TEXTURE, guiX, guiY, 0, 0, GUI_WIDTH, GUI_HEIGHT, 256, 256);
    }

    @Override
    public void renderBackground(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
    }
    @Override
    public void render(GuiGraphics gg, int mouseX, int mouseY, float partialTick) {
        this.renderTransparentBackground(gg);
        this.renderBg(gg, mouseX, mouseY, partialTick);
        super.render(gg, mouseX, mouseY, partialTick);

        renderItemsOverButtons(gg);

        if (selectedIndex >= 0) {
            renderSelectionHighlight(gg);
        }
    }

    private void renderItemsOverButtons(GuiGraphics gg) {
        int startX = getItemsStartX();
        int baseY = getItemsY();

        for (int i = 0; i < choiceItems.size(); i++) {
            int btnX = startX + i * (BUTTON_SIZE + BUTTON_GAP);
            ItemStack stack = CosmeticPreview.displayStack(choiceItems.get(i));

            int itemX = btnX + (BUTTON_SIZE - 16) / 2;
            int itemY = baseY + (BUTTON_SIZE - 16) / 2;

            gg.renderItem(stack, itemX, itemY);
            gg.renderItemDecorations(this.font, stack, itemX, itemY);
        }
    }

    private void renderSelectionHighlight(GuiGraphics gg) {
        int startX = getItemsStartX();
        int baseY = getItemsY();
        int btnX = startX + selectedIndex * (BUTTON_SIZE + BUTTON_GAP);

        gg.fill(btnX - 2, baseY - 2, btnX + BUTTON_SIZE + 2, baseY + BUTTON_SIZE + 2, 0x80FFFFFF);
    }

    @Override
    public void onClose() {
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
