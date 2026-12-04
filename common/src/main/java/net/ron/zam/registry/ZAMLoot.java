package net.ron.zam.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;
import net.ron.zam.ZAMMod;

public final class ZAMLoot {
    public static final ResourceKey<LootTable> MARINERS_FORTUNE =
            ResourceKey.create(Registries.LOOT_TABLE, ZAMMod.id("gameplay/fishing/mariners_fortune"));

    private ZAMLoot() {}
}
