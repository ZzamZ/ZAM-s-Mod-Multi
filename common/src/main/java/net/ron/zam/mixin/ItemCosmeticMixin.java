package net.ron.zam.mixin;

import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.ron.zam.common.component.AppliedCosmeticComponent;
import net.ron.zam.common.item.CosmeticPatternItem;
import net.ron.zam.registry.ZAMComponents;
import net.ron.zam.util.tooltip.CosmeticPatternTooltip;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(Item.class)
public abstract class ItemCosmeticMixin {
    @Inject(method = "getTooltipImage", at = @At("HEAD"), cancellable = true)
    private void zam$showAppliedCosmeticIcon(ItemStack itemStack, CallbackInfoReturnable<Optional<TooltipComponent>> cir) {
        AppliedCosmeticComponent cosmetic = itemStack.get(ZAMComponents.APPLIED_COSMETIC.get());
        if (cosmetic == null || cosmetic.patternDefinition().isEmpty())
            return;

        ItemStack patternToken = cosmetic.createReturnedItem();
        if (patternToken.getItem() instanceof CosmeticPatternItem pattern) {
            Optional<TooltipComponent> tooltip = pattern.getTooltipImage(patternToken);
            if (tooltip.orElse(null) instanceof CosmeticPatternTooltip data) {
                cir.setReturnValue(Optional.of(new CosmeticPatternTooltip(
                        data.preview(), data.target(), data.collection(), data.name(), data.color(), true
                )));
            }
        }
    }

    @Inject(method = "overrideOtherStackedOnMe", at = @At("HEAD"), cancellable = true)
    private void zam$removeCosmetic(ItemStack equipment, ItemStack cursor, Slot slot, ClickAction action, Player player, SlotAccess cursorAccess, CallbackInfoReturnable<Boolean> cir) {
        if (action != ClickAction.SECONDARY || !cursor.isEmpty() || !slot.allowModification(player))
            return;

        AppliedCosmeticComponent cosmetic = equipment.get(ZAMComponents.APPLIED_COSMETIC.get());
        if (cosmetic == null)
            return;

        ItemStack returnedToken = cosmetic.createReturnedItem();
        if (!cursorAccess.set(returnedToken))
            return;

        equipment.remove(ZAMComponents.APPLIED_COSMETIC.get());
        slot.setChanged();
        cir.setReturnValue(true);
    }
}
