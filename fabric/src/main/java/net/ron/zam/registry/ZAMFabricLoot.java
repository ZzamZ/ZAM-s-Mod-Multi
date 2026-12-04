package net.ron.zam.registry;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.TagEntry;
import net.minecraft.world.level.storage.loot.functions.SetContainerLootTable;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.ron.zam.ZAMMod;

import java.util.Set;

public final class ZAMFabricLoot {
    

    private static final ResourceKey<LootTable> IGLOO_CHEST = vanillaTable("chests/igloo_chest");
    private static final ResourceKey<LootTable> SPAWNER = vanillaTable("blocks/spawner");
    private static final ResourceKey<LootTable> TRIAL_CHAMBER_POTS = vanillaTable("pots/trial_chambers/corridor");

    private static final Set<ResourceKey<LootTable>> CASE_LOOT_TABLES = Set.of(
            vanillaTable("archaeology/trail_ruins_rare"),
            vanillaTable("chests/bastion_hoglin_stable"),
            vanillaTable("chests/jungle_temple"),
            vanillaTable("chests/igloo_chest"),
            vanillaTable("chests/woodland_mansion"),
            vanillaTable("chests/stronghold_library"),
            vanillaTable("chests/simple_dungeon"),
            vanillaTable("chests/nether_bridge"),
            vanillaTable("chests/trial_chambers/reward_ominous"),
            vanillaTable("chests/ancient_city"),
            vanillaTable("chests/end_city_treasure"),
            vanillaTable("chests/bastion_treasure"),
            vanillaTable("chests/buried_treasure"),
            vanillaTable("chests/desert_pyramid"),
            vanillaTable("chests/abandoned_camp_secret_chest"),
            vanillaTable("chests/shipwreck_treasure")
    );

    private ZAMFabricLoot() {}

    public static void registerLoot() {
        ZAMMod.LOGGER.info("Registering Loot for {}", ZAMMod.MOD_ID);

        LootTableEvents.MODIFY.register((key, table, source, registries) -> {
            if (!source.isBuiltin()) {
                return;
            }

            if (CASE_LOOT_TABLES.contains(key)) {
                addCaseLoot(table);
            }

            if (IGLOO_CHEST.equals(key)) {
                table.pool(LootPool.lootPool()
                        .when(LootItemRandomChanceCondition.randomChance(0.35F))
                        .add(LootItem.lootTableItem(ZAMItems.FROSTY_ARMOR_TRIM_SMITHING_TEMPLATE.get())).build());
            }

            if (SPAWNER.equals(key)) {
                table.pool(LootPool.lootPool()
                        .when(LootItemRandomChanceCondition.randomChance(0.15F))
                        .add(LootItem.lootTableItem(ZAMItems.DWELLER_ARMOR_TRIM_SMITHING_TEMPLATE.get())).build());
            }

            if (BuiltInLootTables.FISHING_JUNK.equals(key)) {
                table.modifyPools(pool -> pool.add(LootItem.lootTableItem(ZAMItems.SEA_JELLY.get())));
            }

            if (BuiltInLootTables.FISHING_TREASURE.equals(key)) {
                table.modifyPools(pool -> pool.add(
                        LootItem.lootTableItem(ZAMBlocks.MARINERS_FORTUNE.get())
                                .apply(SetContainerLootTable.withLootTable(ZAMBlockEntities.MARINERS_FORTUNE_CHEST.get(), ZAMLoot.MARINERS_FORTUNE))
                ));
            }

            if (TRIAL_CHAMBER_POTS.equals(key)) {
                table.modifyPools(pool -> pool.add(LootItem.lootTableItem(ZAMItems.CASE_KEY.get()).setWeight(10)));
            }
        });
    }

    private static void addCaseLoot(LootTable.Builder table) {
        table.pool(LootPool.lootPool().when(LootItemRandomChanceCondition.randomChance(0.60F))
                .add(TagEntry.expandTag(ZAMTags.CASES)).build());

        table.pool(LootPool.lootPool()
                .when(LootItemRandomChanceCondition.randomChance(0.25F))
                .add(LootItem.lootTableItem(ZAMItems.CASE_KEY.get())).build());
    }

    private static ResourceKey<LootTable> vanillaTable(String path) {
        return ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(path));
    }
}
