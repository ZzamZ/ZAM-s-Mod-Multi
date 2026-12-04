package net.ron.zam.common.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Block;
import net.ron.zam.util.tooltip.CompletionBannerTooltip;

import java.util.List;
import java.util.Optional;

public class CompletionBannerItem extends BlockItem {
    private final String collection;

    public CompletionBannerItem(Block block, String collection, Properties properties) {
        super(block, properties);
        this.collection = collection;
    }

    @Override
    public Optional<TooltipComponent> getTooltipImage(ItemStack stack) {
        ResourceLocation id = BuiltInRegistries.BLOCK.getKey(getBlock());
        ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(id.getNamespace(), "textures/block/" + id.getPath() + ".png");
        return Optional.of(new CompletionBannerTooltip(texture));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);

        if (collection != null && !collection.isEmpty()) {
            tooltip.add(Component.literal(collection + " Collection")
                    .withStyle(ChatFormatting.DARK_PURPLE, ChatFormatting.ITALIC));
        }
    }
}
