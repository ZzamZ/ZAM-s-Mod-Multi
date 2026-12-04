package net.ron.zam.registry;

import net.neoforged.neoforge.event.LootTableLoadEvent;
import net.ron.zam.mixin.LootPoolAccessor;
import net.ron.zam.mixin.LootTableAccessor;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.TagEntry;
import net.minecraft.world.level.storage.loot.functions.SetContainerLootTable;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.ron.zam.ZAMMod;

import java.util.Set;

public final class ZAMNeoForgeLoot {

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

    private ZAMNeoForgeLoot() {}

    public static void modifyLoot(LootTableLoadEvent event) {
        var key = event.getKey();
        var table = event.getTable();
        var registries = event.getRegistries();

        if (CASE_LOOT_TABLES.contains(key)) {
            addCaseLoot(table, registries);
        }

        if (IGLOO_CHEST.equals(key)) {
            table.addPool(LootPool.lootPool()
                    .when(LootItemRandomChanceCondition.randomChance(0.35F))
                    .add(LootItem.lootTableItem(ZAMItems.FROSTY_ARMOR_TRIM_SMITHING_TEMPLATE.get())).build());
        }

        if (SPAWNER.equals(key)) {
            table.addPool(LootPool.lootPool()
                    .when(LootItemRandomChanceCondition.randomChance(0.15F))
                    .add(LootItem.lootTableItem(ZAMItems.DWELLER_ARMOR_TRIM_SMITHING_TEMPLATE.get())).build());
        }

        if (BuiltInLootTables.FISHING_JUNK.equals(key)) {
            addToPools(table, LootItem.lootTableItem(ZAMItems.SEA_JELLY.get()));
        }

        if (BuiltInLootTables.FISHING_TREASURE.equals(key)) {
            var marinersFortuneTable = registries
                    .lookupOrThrow(Registries.LOOT_TABLE)
                    .getOrThrow(ZAMLoot.MARINERS_FORTUNE);

            addToPools(table,
                    LootItem.lootTableItem(ZAMBlocks.MARINERS_FORTUNE.get())
                            .apply(SetContainerLootTable.withLootTable(marinersFortuneTable))
            );
        }

        if (TRIAL_CHAMBER_POTS.equals(key)) {
            addToPools(table, LootItem.lootTableItem(ZAMItems.CASE_KEY.get()).setWeight(10));
        }
  
    }

    private static void addCaseLoot(LootTable table, net.minecraft.core.HolderGetter.Provider registries) {
        var cases = registries.lookupOrThrow(Registries.ITEM).getOrThrow(ZAMTags.CASES);

        table.addPool(LootPool.lootPool()
            .when(LootItemRandomChanceCondition.randomChance(0.60F))
            .add(TagEntry.expandTag(cases)).build());

        table.addPool(LootPool.lootPool()
            .when(LootItemRandomChanceCondition.randomChance(0.25F))
            .add(LootItem.lootTableItem(ZAMItems.CASE_KEY.get())).build());
    }

    private static void addToPools(LootTable table, LootPoolEntryContainer.Builder<?> entry) {
        for (LootPool pool : ((LootTableAccessor) (Object) table).zam$getPools()) {
            LootPoolAccessor accessor = (LootPoolAccessor) (Object) pool;
            var entries = new ArrayList<>(accessor.zam$getEntries());
            entries.add(entry.build());
            accessor.zam$setEntries(List.copyOf(entries));
        }
    }

    private static ResourceKey<LootTable> vanillaTable(String path) {
        return ResourceKey.create(Registries.LOOT_TABLE, Identifier.withDefaultNamespace(path));
    }
}