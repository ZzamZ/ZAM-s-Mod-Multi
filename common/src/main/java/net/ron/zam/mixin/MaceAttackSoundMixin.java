package net.ron.zam.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.level.Level;
import net.ron.zam.common.component.CosmeticPatternComponent;
import net.ron.zam.registry.ZAMComponents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Player.class)
public abstract class MaceAttackSoundMixin {
    @WrapOperation(method = "attack", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;playSound(Lnet/minecraft/world/entity/player/Player;DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V"))
    private void zam$replaceMaceAttackSound(Level level, Player source, double x, double y, double z, SoundEvent sound,
                                            SoundSource category, float volume, float pitch, Operation<Void> original,
                                            Entity target) {
        if (sound == SoundEvents.PLAYER_ATTACK_STRONG || sound == SoundEvents.PLAYER_ATTACK_WEAK ||
                sound == SoundEvents.PLAYER_ATTACK_CRIT) {
            Player player = (Player) (Object) this;
            var stack = player.getMainHandItem();
            var cosmetic = stack.get(ZAMComponents.APPLIED_COSMETIC.get());
            if (stack.getItem() instanceof MaceItem && cosmetic != null) {
                sound = cosmetic.patternDefinition().flatMap(CosmeticPatternComponent::attackSound)
                        .map(BuiltInRegistries.SOUND_EVENT::get).filter(java.util.Objects::nonNull).orElse(sound);
            }
        }

        original.call(level, source, x, y, z, sound, category, volume, pitch);
    }
}
