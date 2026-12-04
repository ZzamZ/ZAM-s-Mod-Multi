package net.ron.zam.common.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.ron.zam.util.cosmetic.CosmeticTarget;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public record CosmeticPatternComponent(ResourceLocation skinId, ResourceLocation model, String displayName, String collection, CosmeticTarget target, int tooltipColor, Optional<ResourceLocation> applySound, Optional<ResourceLocation> equipSound, Optional<ResourceLocation> castSound, Optional<ResourceLocation> biteSound, Optional<ResourceLocation> reelSound, Optional<CosmeticTarget> fallbackTarget, Optional<ResourceLocation> shootSound, Optional<ResourceLocation> attackSound, List<CosmeticTarget> additionalTargets) {
    private static final Codec<CosmeticTarget> TARGET_CODEC = Codec.STRING.comapFlatMap(
            name -> CosmeticTarget.fromSerializedName(name).map(DataResult::success).orElseGet(
                    () -> DataResult.error(() -> "Unknown cosmetic target: " + name)), CosmeticTarget::serializedName);

    private static final StreamCodec<ByteBuf, CosmeticTarget> TARGET_STREAM_CODEC =
            ByteBufCodecs.STRING_UTF8.map(CosmeticTarget::require, CosmeticTarget::serializedName);

    private static final StreamCodec<ByteBuf, List<CosmeticTarget>> TARGET_LIST_STREAM_CODEC =
            ByteBufCodecs.collection(ArrayList::new, TARGET_STREAM_CODEC);

    public static final Codec<CosmeticPatternComponent> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(ResourceLocation.CODEC.fieldOf("skin").forGetter(CosmeticPatternComponent::skinId),
                            ResourceLocation.CODEC.fieldOf("model").forGetter(CosmeticPatternComponent::model),
                            Codec.STRING.fieldOf("name").forGetter(CosmeticPatternComponent::displayName),
                            Codec.STRING.optionalFieldOf("collection", "").forGetter(CosmeticPatternComponent::collection),
                            TARGET_CODEC.fieldOf("target").forGetter(CosmeticPatternComponent::target),
                            Codec.INT.optionalFieldOf("tooltip_color", 0xFFD700).forGetter(CosmeticPatternComponent::tooltipColor),
                            ResourceLocation.CODEC.optionalFieldOf("apply_sound").forGetter(CosmeticPatternComponent::applySound),
                            ResourceLocation.CODEC.optionalFieldOf("equip_sound").forGetter(CosmeticPatternComponent::equipSound),
                            ResourceLocation.CODEC.optionalFieldOf("cast_sound").forGetter(CosmeticPatternComponent::castSound),
                            ResourceLocation.CODEC.optionalFieldOf("bite_sound").forGetter(CosmeticPatternComponent::biteSound),
                            ResourceLocation.CODEC.optionalFieldOf("reel_sound").forGetter(CosmeticPatternComponent::reelSound),
                            TARGET_CODEC.optionalFieldOf("fallback_target").forGetter(CosmeticPatternComponent::fallbackTarget),
                            ResourceLocation.CODEC.optionalFieldOf("shoot_sound").forGetter(CosmeticPatternComponent::shootSound),
                            ResourceLocation.CODEC.optionalFieldOf("attack_sound").forGetter(CosmeticPatternComponent::attackSound),
                            TARGET_CODEC.listOf().optionalFieldOf("additional_targets", List.of())
                                    .forGetter(CosmeticPatternComponent::additionalTargets))
                    .apply(instance, CosmeticPatternComponent::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, CosmeticPatternComponent> STREAM_CODEC =
            ByteBufCodecs.fromCodecWithRegistries(CODEC);

    public CosmeticPatternComponent(ResourceLocation skinId, ResourceLocation model, String displayName, String collection, CosmeticTarget target, int tooltipColor, Optional<ResourceLocation> applySound, Optional<ResourceLocation> equipSound, Optional<ResourceLocation> castSound, Optional<ResourceLocation> biteSound, Optional<ResourceLocation> reelSound, Optional<CosmeticTarget> fallbackTarget, Optional<ResourceLocation> shootSound, Optional<ResourceLocation> attackSound) {
        this(skinId, model, displayName, collection, target, tooltipColor, applySound, equipSound, castSound,
                biteSound, reelSound, fallbackTarget, shootSound, attackSound, List.of());
    }

    public CosmeticPatternComponent(ResourceLocation skinId, ResourceLocation model, String displayName, String collection, CosmeticTarget target, int tooltipColor, Optional<ResourceLocation> applySound, Optional<ResourceLocation> equipSound, Optional<ResourceLocation> castSound, Optional<ResourceLocation> biteSound, Optional<ResourceLocation> reelSound, Optional<CosmeticTarget> fallbackTarget) {
        this(skinId, model, displayName, collection, target, tooltipColor, applySound, equipSound, castSound,
                biteSound, reelSound, fallbackTarget, Optional.empty(), Optional.empty(), List.of());
    }

    public CosmeticPatternComponent(ResourceLocation skinId, ResourceLocation model, String displayName, String collection, CosmeticTarget target, int tooltipColor, Optional<ResourceLocation> applySound, Optional<ResourceLocation> equipSound, Optional<ResourceLocation> castSound, Optional<ResourceLocation> biteSound, Optional<ResourceLocation> reelSound) {
        this(skinId, model, displayName, collection, target, tooltipColor, applySound, equipSound, castSound,
                biteSound, reelSound, Optional.empty(), Optional.empty(), Optional.empty(), List.of());
    }

    public CosmeticPatternComponent {
        Objects.requireNonNull(skinId, "skinId");
        Objects.requireNonNull(model, "model");
        Objects.requireNonNull(displayName, "displayName");
        Objects.requireNonNull(collection, "collection");
        Objects.requireNonNull(target, "target");
        Objects.requireNonNull(fallbackTarget, "fallbackTarget");
        Objects.requireNonNull(applySound, "applySound");
        Objects.requireNonNull(equipSound, "equipSound");
        Objects.requireNonNull(castSound, "castSound");
        Objects.requireNonNull(biteSound, "biteSound");
        Objects.requireNonNull(reelSound, "reelSound");
        Objects.requireNonNull(shootSound, "shootSound");
        Objects.requireNonNull(attackSound, "attackSound");
        additionalTargets = List.copyOf(Objects.requireNonNull(additionalTargets, "additionalTargets"));
        if (displayName.isBlank())
            throw new IllegalArgumentException("Cosmetic name cannot be blank");
    }

    public List<CosmeticTarget> targets() {
        return java.util.stream.Stream.concat(java.util.stream.Stream.of(target), additionalTargets.stream())
                .map(CosmeticTarget::resolveAvailable).flatMap(Optional::stream).distinct().toList();
    }

    public String patternName() {
        String prefix = collection + " ";
        return !collection.isBlank() && displayName.regionMatches(true, 0, prefix, 0, prefix.length()) ?
                displayName.substring(prefix.length()) : displayName;
    }
}
