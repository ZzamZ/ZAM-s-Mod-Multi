package net.ron.zam.util.tooltip;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.tooltip.TooltipComponent;

public record CompletionBannerTooltip(ResourceLocation texture) implements TooltipComponent {}