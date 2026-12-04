package net.ron.zam.util.cosmetic;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.ron.zam.common.component.CosmeticPatternComponent;
import net.ron.zam.registry.ZAMComponents;

import java.util.*;

public final class CosmeticPatterns {
    private static final Map<ResourceLocation, Pattern> BY_ID = new LinkedHashMap<>();
    private static final List<Pattern> PATTERNS = new ArrayList<>();

    private CosmeticPatterns() {}

    public static synchronized void register(ResourceLocation id, Item template, CosmeticPatternComponent definition) {
        if (!id.equals(definition.skinId())) {
            throw new IllegalArgumentException("Cosmetic pattern " + id + " must match its skin " + definition.skinId());
        }

        Pattern pattern = new Pattern(template, definition);
        if (BY_ID.putIfAbsent(id, pattern) != null) {
            throw new IllegalStateException("Cosmetic pattern already registered for " + id);
        }
        PATTERNS.add(pattern);
    }

    public static synchronized Optional<CosmeticPatternComponent> cosmeticDefinition(ResourceLocation skinId) {
        return Optional.ofNullable(BY_ID.get(skinId)).map(Pattern::definition);
    }

    public static synchronized ItemStack stack(ResourceLocation skinId) {
        Pattern pattern = BY_ID.get(skinId);
        if (pattern == null) {
            throw new IllegalArgumentException("Unknown cosmetic pattern " + skinId);
        }
        return pattern.createStack();
    }

    public static synchronized List<ResourceLocation> modelsForTarget(CosmeticTarget target) {
        return PATTERNS.stream()
                .map(Pattern::definition)
                .filter(definition -> definition.targets().contains(target))
                .map(CosmeticPatternComponent::model)
                .map(model -> model.withPath(path -> "item/" + path + "_3d"))
                .distinct()
                .toList();
    }

    public static synchronized List<ResourceLocation> modelsForHandTarget(CosmeticTarget target) {
        return PATTERNS.stream()
                .map(Pattern::definition)
                .filter(definition -> definition.targets().contains(target))
                .map(CosmeticPatternComponent::model)
                .map(model -> model.withPath(path -> "item/" + path + "_in_hand"))
                .filter(CosmeticPatterns::hasModelResource)
                .distinct()
                .toList();
    }

    private static boolean hasModelResource(ResourceLocation model) {
        String path = "assets/" + model.getNamespace() + "/models/" + model.getPath() + ".json";
        return CosmeticPatterns.class.getClassLoader().getResource(path) != null;
    }

    public static synchronized List<ItemStack> cosmeticPatterns(String namespace) {
        return PATTERNS.stream()
                .filter(pattern -> pattern.definition().skinId().getNamespace().equals(namespace))
                .map(Pattern::createStack)
                .toList();
    }

    private record Pattern(Item template, CosmeticPatternComponent definition) {
        private ItemStack createStack() {
            ItemStack stack = new ItemStack(template);
            stack.set(ZAMComponents.COSMETIC_PATTERN.get(), definition);
            return stack;
        }
    }
}
