package net.ron.zam.common.gui.cases;

import net.ron.zam.platform.Services;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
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
import net.ron.zam.util.TextUtils;
import net.ron.zam.util.casesystem.CaseEntry;
import net.ron.zam.util.casesystem.rarity.Rarity;
import net.ron.zam.util.cosmetic.CosmeticPreview;

public class CaseRewardScreen extends Screen {
    private final ResourceLocation texture;

    private final ItemStack resolvedReward;
    private final Rarity rarity;

    private final Player player;
    private final Component title;
    private final int titleColor;
    private boolean rewardClaimed = false;

    public CaseRewardScreen(ItemStack resolvedReward, Rarity rarity, Player player, Component caseTitle, CaseEntry entry) {
        super(Component.literal("Reward"));
        this.texture = ZAMMod.id("textures/gui/spin_gui.png");
        this.resolvedReward = resolvedReward.copy();
        this.rarity = rarity;
        this.player = player;
        this.title = determineTitle(this.resolvedReward, player);
        this.titleColor = rarity.getColor();
    }

    private Component determineTitle(ItemStack stack, Player player) {
        var playable = stack.get(DataComponents.JUKEBOX_PLAYABLE);
        if (playable != null) {
            return playable.song().unwrap(player.level().registryAccess())
                    .map(holder -> holder.value().description()).orElse(stack.getHoverName());
        }
        return stack.getHoverName();
    }

    @Override
    protected void init() {
        super.init();

        SoundEvent sfx = ZAMSounds.CASE_REWARD.get();
        if (rarity == Rarity.EPIC)
            sfx = ZAMSounds.CASE_REWARD_EPIC.get();
        else if (rarity == Rarity.LEGENDARY)
            sfx = ZAMSounds.CASE_REWARD_LEGENDARY.get();

        if (this.minecraft.level != null) {
            this.minecraft.level.playLocalSound(this.player.getX(), this.player.getY(), this.player.getZ(), sfx,
                    SoundSource.VOICE, 1.0f, 1.0f, false);
        }

        int screenWidth = this.width;
        int screenHeight = this.height;
        int x = (screenWidth - 176) / 2;
        int y = (screenHeight - 78) / 2;
        int buttonX = x + 38;
        int buttonY = y + 46;

        Button claimButton = new CaseButton(buttonX, buttonY, 100, 20, Component.literal("Claim"), b -> {
            sendClaimRewardPacket();
            rewardClaimed = true;
        });

        this.addRenderableWidget(claimButton);
    }

    private void sendClaimRewardPacket() {
        Services.PLATFORM.sendToServer(new ClaimRewardPacket(0));
    }

    public void renderBg(GuiGraphics gg, int mouseX, int mouseY, float pt) {
        int x = (this.width - 176) / 2;
        int y = (this.height - 78) / 2;

        gg.blit(texture, x, y, 0, 0, 176, 78, 256, 256);
    }

    @Override
    public void renderBackground(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
    }
    @Override
    public void render(GuiGraphics gg, int mouseX, int mouseY, float pt) {
        this.renderTransparentBackground(gg);
        this.renderBg(gg, mouseX, mouseY, pt);
        super.render(gg, mouseX, mouseY, pt);

        int screenWidth = this.width;
        int screenHeight = this.height;
        int y = (screenHeight - 78) / 2;

        TextUtils.drawCenteredVerticallyWrappedString(gg, this.font, this.title.getString(), this.width / 2, y + 14, 170, titleColor);

        ItemStack itemStack = CosmeticPreview.displayStack(this.resolvedReward);
        int itemX = (screenWidth - 16) / 2;
        int itemY = y + 26;

        gg.renderItem(itemStack, itemX, itemY);
        gg.renderItemDecorations(this.font, itemStack, itemX, itemY);
    }

    @Override
    public void onClose() {
        if (!rewardClaimed)
            return;
        super.onClose();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
