package net.ron.zam.common.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.ron.zam.registry.ZAMComponents;
import net.ron.zam.registry.ZAMCosmetics;
import net.ron.zam.util.cosmetic.CosmeticPatterns;

import java.util.Optional;
import java.util.function.Consumer;

public record AppliedCosmeticComponent(ResourceLocation skinId, ResourceLocation originalModel, ResourceLocation appliedModel, int tooltipColor, Optional<CosmeticPatternComponent> patternDefinition) {
    public static final Codec<AppliedCosmeticComponent> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(ResourceLocation.CODEC.fieldOf("skin").forGetter(AppliedCosmeticComponent::skinId),
                    ResourceLocation.CODEC.fieldOf("original_model").forGetter(AppliedCosmeticComponent::originalModel),
                    ResourceLocation.CODEC.fieldOf("applied_model").forGetter(AppliedCosmeticComponent::appliedModel),
                    Codec.INT.optionalFieldOf("tooltip_color", 0xFFD700).forGetter(AppliedCosmeticComponent::tooltipColor),
                    CosmeticPatternComponent.CODEC.optionalFieldOf("token_definition").forGetter(AppliedCosmeticComponent::patternDefinition)).apply(instance,
                    AppliedCosmeticComponent::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, AppliedCosmeticComponent> STREAM_CODEC =
            StreamCodec.composite(ResourceLocation.STREAM_CODEC, AppliedCosmeticComponent::skinId,
                    ResourceLocation.STREAM_CODEC, AppliedCosmeticComponent::originalModel,
                    ResourceLocation.STREAM_CODEC, AppliedCosmeticComponent::appliedModel, ByteBufCodecs.VAR_INT,
                    AppliedCosmeticComponent::tooltipColor,
                    ByteBufCodecs.optional(CosmeticPatternComponent.STREAM_CODEC),
                    AppliedCosmeticComponent::patternDefinition, AppliedCosmeticComponent::new);

    public void addToTooltip(Consumer<Component> consumer) {
        Component skinName = displayName();
        int currentColor = currentPatternDefinition().map(CosmeticPatternComponent::tooltipColor).orElse(tooltipColor);
        consumer.accept(Component.translatable("tooltip.zam.cosmetic.applied").withStyle(ChatFormatting.GRAY));
        consumer.accept(Component.literal(" ").append(skinName).withColor(currentColor));
    }

    public ItemStack createReturnedItem() {
        CosmeticPatternComponent definition = currentPatternDefinition().orElse(null);
        if (definition != null) {
            ItemStack token = new ItemStack(ZAMCosmetics.cosmeticTemplate(definition.target()));
            token.set(ZAMComponents.COSMETIC_PATTERN.get(), definition);
            return token;
        }

        return new ItemStack(BuiltInRegistries.ITEM.get(skinId));
    }

    public Component displayName() {
        return currentPatternDefinition().<Component>map(definition -> Component.literal(definition.patternName()))
                .orElseGet(() -> Component.translatable("item." + skinId.getNamespace() + "." + skinId.getPath()));
    }

    public Optional<CosmeticPatternComponent> currentPatternDefinition() {
        return CosmeticPatterns.cosmeticDefinition(skinId).or(() -> patternDefinition);
    }
}

