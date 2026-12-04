package net.ron.zam.common.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.ron.zam.util.casesystem.CaseMenuProvider;
import net.ron.zam.platform.Services;
import net.ron.zam.util.casesystem.CaseRewards;

import java.util.List;
import java.util.function.Consumer;

public class CaseItem extends Item {
    public CaseItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player instanceof ServerPlayer serverPlayer) {
            var caseId = BuiltInRegistries.ITEM.getKey(this);
            var entry = CaseRewards.getById(caseId).orElse(null);
            if (entry == null) return InteractionResultHolder.fail(stack);

            Services.PLATFORM.openCaseMenu(serverPlayer, new CaseMenuProvider(entry, Component.translatable(getDescriptionId())));
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        tooltip.add(Component.translatable(getDescriptionId() + ".collection")
                .withStyle(ChatFormatting.DARK_PURPLE, ChatFormatting.ITALIC));
        appendDropRates(tooltip::add);
    }

    protected void appendDropRates(Consumer<Component> consumer) {
        consumer.accept(Component.literal("Drop Rates:").withStyle(ChatFormatting.YELLOW));
        consumer.accept(Component.literal(" - Common: 75%").withStyle(ChatFormatting.GRAY));
        consumer.accept(Component.literal(" - Uncommon: 12%").withStyle(ChatFormatting.GREEN));
        consumer.accept(Component.literal(" - Rare: 8%").withStyle(ChatFormatting.BLUE));
        consumer.accept(Component.literal(" - Epic: 4%").withStyle(ChatFormatting.LIGHT_PURPLE));
        consumer.accept(Component.literal(" - Legendary: 1%").withStyle(ChatFormatting.GOLD));
    }
}
