package net.ron.zam.registry;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biome;

public class ZAMEntitySpawns {
    public static void addSpawns() {
        ResourceKey<Biome> dappledForest = ResourceKey.create(Registries.BIOME, ResourceLocation.withDefaultNamespace("dappled_forest"));
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(dappledForest), MobCategory.CREATURE, EntityType.WOLF, 5, 1, 3);
    }
}
