package net.ron.zam.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.ron.zam.common.component.CosmeticPatternComponent;
import net.ron.zam.common.item.MusicBoxItem;
import net.ron.zam.registry.ZAMComponents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @ModifyExpressionValue(method = "onEquipItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/Equipable;getEquipSound()Lnet/minecraft/core/Holder;"))
    private Holder<SoundEvent> zam$useCosmeticHelmetEquipSound(Holder<SoundEvent> sound, EquipmentSlot slot,
                                                               ItemStack oldStack, ItemStack stack) {
        if (slot != EquipmentSlot.HEAD)
            return sound;

        var cosmetic = stack.get(ZAMComponents.APPLIED_COSMETIC.get());
        if (cosmetic == null)
            return sound;

        CosmeticPatternComponent definition = cosmetic.currentPatternDefinition().orElse(null);
        if (definition == null || definition.equipSound().isEmpty())
            return sound;

        return BuiltInRegistries.SOUND_EVENT.getHolder(definition.equipSound().get())
                .<Holder<SoundEvent>>map(holder -> holder).orElse(sound);
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void zam$onTick(CallbackInfo ci) {
        LivingEntity entity = (LivingEntity) (Object) this;
        if (entity.level().isClientSide()) {
            MusicBoxItem.onLivingEntityUpdateClient(entity);
        } else {
            MusicBoxItem.onLivingEntityUpdateServer(entity);
        }
    }
}