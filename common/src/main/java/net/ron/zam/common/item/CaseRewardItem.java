package net.ron.zam.common.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import java.util.List;

public class CaseRewardItem extends Item {
    private final String collection;

    public CaseRewardItem(String collection, Properties properties) {
        super(properties);
        this.collection = collection;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);

        if (collection != null && !collection.isEmpty()) {
            tooltip.add(Component.literal(collection + " Collection").withStyle(ChatFormatting.DARK_PURPLE,
                    ChatFormatting.ITALIC));
        }
    }
}
