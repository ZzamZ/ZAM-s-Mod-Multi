package net.ron.zam.common.item;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.ron.zam.ZAMMod;
import net.ron.zam.common.component.AppliedCosmeticComponent;
import net.ron.zam.common.component.CosmeticPatternComponent;
import net.ron.zam.registry.ZAMComponents;
import net.ron.zam.util.cosmetic.CosmeticPatterns;
import net.ron.zam.util.cosmetic.CosmeticPreview;
import net.ron.zam.util.cosmetic.CosmeticTarget;
import net.ron.zam.util.tooltip.CosmeticPatternTooltip;

import java.util.List;
import java.util.Optional;

public class CosmeticPatternItem extends Item {
    private final String collection;
    private final CosmeticTarget target;
    private final Optional<CosmeticTarget> fallbackTarget;
    private final ResourceLocation appliedModel;
    private final int tooltipColor;

    public CosmeticPatternItem(CosmeticTarget target, Properties properties) {
        this(null, target, null, 0xFFD700, properties);
    }

    public CosmeticPatternItem(String collection, CosmeticTarget target, ResourceLocation appliedModel, int tooltipColor, Properties properties) {
        this(collection, target, Optional.empty(), appliedModel, tooltipColor, properties);
    }

    public CosmeticPatternItem(String collection, CosmeticTarget target, Optional<CosmeticTarget> fallbackTarget, ResourceLocation appliedModel, int tooltipColor, Properties properties) {
        super(properties.stacksTo(1));
        this.fallbackTarget = fallbackTarget;
        this.collection = collection;
        this.target = target;
        this.appliedModel = appliedModel;
        this.tooltipColor = tooltipColor;
    }

    public CosmeticTarget target() {
        return target;
    }

    public Optional<CosmeticTarget> fallbackTarget() {
        return fallbackTarget;
    }

    public ResourceLocation appliedModel() {
        return appliedModel;
    }

    @Override
    public boolean overrideStackedOnOther(ItemStack pattern, Slot slot, ClickAction action, Player player) {
        if (action != ClickAction.PRIMARY)
            return false;

        CosmeticPatternComponent definition = currentDefinition(pattern);
        List<CosmeticTarget> targets = definition == null ? List.of(target.resolve(fallbackTarget)) : definition.targets();
        ResourceLocation effectiveModel = definition == null ? appliedModel : definition.model();
        int effectiveColor = definition == null ? tooltipColor : definition.tooltipColor();

        ItemStack tool = slot.getItem();
        if (effectiveModel == null || tool.isEmpty() || tool.has(ZAMComponents.APPLIED_COSMETIC.get()))
            return false;

        CosmeticTarget matchedTarget = targets.stream().filter(candidate -> tool.is(candidate.tag())).findFirst().orElse(null);
        if (matchedTarget == null)
            return false;

        ResourceLocation skinId = definition == null ? BuiltInRegistries.ITEM.getKey(this) : definition.skinId();
        ResourceLocation originalModel = BuiltInRegistries.ITEM.getKey(tool.getItem());
        tool.set(ZAMComponents.APPLIED_COSMETIC.get(), new AppliedCosmeticComponent(skinId, originalModel, effectiveModel,
                effectiveColor, Optional.ofNullable(definition)));

        if (definition != null) {
            net.minecraft.sounds.SoundEvent applySound =
                    definition.applySound().map(BuiltInRegistries.SOUND_EVENT::get).orElse(
                            SoundEvents.SMITHING_TABLE_USE);
            if (definition.applySound().isEmpty()) {
                ZAMMod.LOGGER.warn("Cosmetic pattern {} has no apply sound; using smithing-table fallback",
                        definition.skinId());
            }
            player.playSound(applySound, 1.0F, 1.0F);
        }
        pattern.shrink(1);

        slot.setChanged();
        return true;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        CosmeticPatternComponent definition = currentDefinition(stack);
        if (definition != null)
            return;

        CosmeticTarget effectiveTarget = target.resolve(fallbackTarget);
        tooltip.add(Component.translatable("tooltip.zam.cosmetic.applies_to").withColor(0xAAAAAA));
        tooltip.add(Component.translatable(effectiveTarget.nameTranslationKey()).withColor(0x0000AA));
        if (collection != null && !collection.isBlank()) {
            tooltip.add(Component.translatable("tooltip.zam.cosmetic.collection", collection).withColor(0xAA00AA));
        }
        tooltip.add(Component.translatable("tooltip.zam.cosmetic.click_to_apply").withColor(0x555555));
    }

    @Override
    public Optional<TooltipComponent> getTooltipImage(ItemStack stack) {
        CosmeticPatternComponent definition = currentDefinition(stack);
        if (definition == null)
            return Optional.empty();

        String displayName = definition.patternName();
        ItemStack preview = CosmeticPreview.displayStack(stack);
        return Optional.of(new CosmeticPatternTooltip(preview, targetNames(definition),
                definition.collection(), displayName, definition.tooltipColor()));
    }

    private static Component targetNames(CosmeticPatternComponent definition) {
        MutableComponent names = Component.empty();
        boolean first = true;

        for (CosmeticTarget target : definition.targets()) {
            if (!first)
                names.append(", ");
            names.append(Component.translatable(target.nameTranslationKey()));
            first = false;
        }

        return names;
    }

    private static CosmeticPatternComponent currentDefinition(ItemStack stack) {
        CosmeticPatternComponent saved = stack.get(ZAMComponents.COSMETIC_PATTERN.get());
        if (saved == null) return null;

        return CosmeticPatterns.cosmeticDefinition(saved.skinId()).orElse(saved);
    }
}
