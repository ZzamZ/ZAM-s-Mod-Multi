package net.ron.zam.util.cosmetic;

import net.minecraft.resources.ResourceLocation;

import java.util.Objects;
import java.util.Optional;

public record CosmeticSounds(Optional<ResourceLocation> apply, Optional<ResourceLocation> equip, Optional<ResourceLocation> cast, Optional<ResourceLocation> bite, Optional<ResourceLocation> reel, Optional<ResourceLocation> shoot, Optional<ResourceLocation> attack) {
    public static final CosmeticSounds NONE = new CosmeticSounds(Optional.empty(), Optional.empty(),
            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty());

    public static CosmeticSounds apply(ResourceLocation apply) {
        return new CosmeticSounds(Optional.of(apply), Optional.empty(), Optional.empty(), Optional.empty(),
                Optional.empty(), Optional.empty(), Optional.empty());
    }

    public static CosmeticSounds bow(ResourceLocation apply, ResourceLocation shoot) {
        return new CosmeticSounds(Optional.ofNullable(apply), Optional.empty(), Optional.empty(),
                Optional.empty(), Optional.empty(), Optional.ofNullable(shoot), Optional.empty());
    }
    public static CosmeticSounds mace(ResourceLocation apply, ResourceLocation attack) {
        return new CosmeticSounds(Optional.ofNullable(apply), Optional.empty(), Optional.empty(),
                Optional.empty(), Optional.empty(), Optional.empty(), Optional.ofNullable(attack));
    }
    public static CosmeticSounds fishing(ResourceLocation apply, ResourceLocation cast, ResourceLocation bite, ResourceLocation reel) {
        return new CosmeticSounds(Optional.ofNullable(apply), Optional.empty(), Optional.ofNullable(cast),
                Optional.ofNullable(bite), Optional.ofNullable(reel), Optional.empty(), Optional.empty());
    }

    public CosmeticSounds {
        Objects.requireNonNull(apply, "apply");
        Objects.requireNonNull(equip, "equip");
        Objects.requireNonNull(cast, "cast");
        Objects.requireNonNull(bite, "bite");
        Objects.requireNonNull(reel, "reel");
        Objects.requireNonNull(shoot, "shoot");
        Objects.requireNonNull(attack, "attack");
    }

    public CosmeticSounds withEquip(ResourceLocation sound) {
        return new CosmeticSounds(apply, Optional.of(sound), cast, bite, reel, shoot, attack);
    }

    public static CosmeticSounds equip(ResourceLocation sound) {
        return new CosmeticSounds(Optional.empty(), Optional.of(sound), Optional.empty(),
                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty());
    }
}
