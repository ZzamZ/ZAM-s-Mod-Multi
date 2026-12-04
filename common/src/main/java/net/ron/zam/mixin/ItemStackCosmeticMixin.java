package net.ron.zam.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.ron.zam.common.component.AppliedCosmeticComponent;
import net.ron.zam.registry.ZAMComponents;
import org.spongepowered.asm.mixin.Mixin;


@Mixin(ItemStack.class)
public abstract class ItemStackCosmeticMixin {
    @WrapMethod(method = "hurtAndBreak(ILnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/EquipmentSlot;)V")
    private void zam$returnCosmeticOnBreak(int damage, LivingEntity entity, EquipmentSlot slot, Operation<Void> original) {
        ItemStack stack = (ItemStack) (Object) this;
        AppliedCosmeticComponent cosmetic = stack.get(ZAMComponents.APPLIED_COSMETIC.get());
        Player player = entity instanceof Player holdingPlayer ? holdingPlayer : null;
        int previousCount = stack.getCount();
        boolean inventoryWasFull = player != null && player.getInventory().getFreeSlot() < 0;

        original.call(damage, entity, slot);

        if (player == null || player.level().isClientSide() || cosmetic == null || stack.getCount() >= previousCount)
            return;

        ItemStack returnedItem = cosmetic.createReturnedItem();
        if (returnedItem.isEmpty())
            return;

        if (!inventoryWasFull) {
            player.getInventory().add(returnedItem);
        }
        if (!returnedItem.isEmpty()) {
            player.drop(returnedItem, false, false);
        }
    }
}
