package net.ron.zam.common.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.datafix.DataFixTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.saveddata.SavedData;
import net.ron.zam.ZAMMod;
import net.ron.zam.common.component.CosmeticPatternComponent;
import net.ron.zam.registry.ZAMComponents;
import net.ron.zam.util.casesystem.CaseEntry;

import java.util.*;

public class ZAMSavedData extends SavedData {
    private static final Codec<Map<UUID, List<ResourceLocation>>> PROGRESS_CODEC =
            Codec.unboundedMap(Codec.STRING.xmap(UUID::fromString, UUID::toString),
                    ResourceLocation.CODEC.listOf());

    public static final Codec<ZAMSavedData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            PROGRESS_CODEC.optionalFieldOf("data", Map.of()).forGetter(data -> toLists(data.legacyItems)),
            PROGRESS_CODEC.optionalFieldOf("case_slots", Map.of()).forGetter(data -> toLists(data.caseSlots)),
            PROGRESS_CODEC.optionalFieldOf("completed_cases", Map.of()).forGetter(data -> toLists(data.completedCases)),
            PROGRESS_CODEC.optionalFieldOf("collected_rewards", Map.of()).forGetter(data -> toLists(data.collectedRewards))
    ).apply(instance, ZAMSavedData::new));

    public static final Factory<ZAMSavedData> TYPE = new Factory<>(
            ZAMSavedData::new, (tag, provider) -> CODEC.parse(NbtOps.INSTANCE, tag).getOrThrow(),
            DataFixTypes.SAVED_DATA_SCOREBOARD);

    private final Map<UUID, Set<ResourceLocation>> legacyItems;
    private final Map<UUID, Set<ResourceLocation>> caseSlots;
    private final Map<UUID, Set<ResourceLocation>> completedCases;
    private final Map<UUID, Set<ResourceLocation>> collectedRewards;

    public ZAMSavedData() {
        this(Map.of(), Map.of(), Map.of(), Map.of());
    }

    private ZAMSavedData(Map<UUID, List<ResourceLocation>> legacyItems, Map<UUID, List<ResourceLocation>> caseSlots, Map<UUID, List<ResourceLocation>> completedCases, Map<UUID, List<ResourceLocation>> collectedRewards) {
        this.legacyItems = toSets(legacyItems);
        this.caseSlots = toSets(caseSlots);
        this.completedCases = toSets(completedCases);
        this.collectedRewards = toSets(collectedRewards);
    }

    public static ZAMSavedData get(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(TYPE, ZAMMod.MOD_ID + "_collected_items");
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider provider) {
        return (CompoundTag) CODEC.encodeStart(NbtOps.INSTANCE, this).getOrThrow();
    }

    public void claimSlot(Player player, CaseEntry entry, int index) {
        claim(caseSlots, player, slotId(entry, index));
    }

    public boolean hasClaimedSlot(Player player, CaseEntry entry, int index) {
        UUID playerId = player.getUUID();
        if (caseSlots.getOrDefault(playerId, Set.of()).contains(slotId(entry, index))) return true;

        Set<ResourceLocation> oldItems = legacyItems.getOrDefault(playerId, Set.of());
        if (oldItems.isEmpty()) return false;

        return entry.possibleRewards().get(index).viewRewardPool().stream()
                .anyMatch(option -> oldItems.contains(rewardId(option)));
    }

    public boolean isCaseComplete(Player player, CaseEntry entry) {
        for (int index = 0; index < entry.possibleRewards().size(); index++) {
            if (!hasClaimedSlot(player, entry, index)) return false;
        }
        return true;
    }

    public static boolean isCaseCompleted(MinecraftServer server, Player player, ResourceLocation caseId) {
        return get(server).completedCases.getOrDefault(player.getUUID(), Set.of()).contains(caseId);
    }

    public static void completeCase(MinecraftServer server, Player player, ResourceLocation caseId) {
        ZAMSavedData data = get(server);
        data.claim(data.completedCases, player, caseId);
    }

    public static void revokeCase(MinecraftServer server, Player player, ResourceLocation caseId) {
        ZAMSavedData data = get(server);
        UUID playerId = player.getUUID();
        boolean changed = false;

        Set<ResourceLocation> completed = data.completedCases.get(playerId);
        if (completed != null) {
            changed |= completed.remove(caseId);
        }

        Set<ResourceLocation> slots = data.caseSlots.get(playerId);
        if (slots != null) {
            String prefix = caseId.getPath() + "/slot_";
            changed |= slots.removeIf(slot ->
                    slot.getNamespace().equals(caseId.getNamespace())
                            && slot.getPath().startsWith(prefix));
        }

        if (changed) {
            data.setDirty();
        }
    }

    public void collectReward(Player player, ItemStack reward) {
        claim(collectedRewards, player, rewardId(reward));
    }

    public boolean hasCollectedReward(Player player, ItemStack reward) {
        return hasCollectedReward(player, rewardId(reward));
    }

    public static void setCollected(MinecraftServer server, Player player, Item item) {
        ZAMSavedData data = get(server);
        data.claim(data.collectedRewards, player, BuiltInRegistries.ITEM.getKey(item));
    }

    public static boolean isCollected(MinecraftServer server, Player player, Item item) {
        return get(server).hasCollectedReward(player, BuiltInRegistries.ITEM.getKey(item));
    }

    private boolean hasCollectedReward(Player player, ResourceLocation id) {
        UUID playerId = player.getUUID();
        return collectedRewards.getOrDefault(playerId, Set.of()).contains(id)
                || legacyItems.getOrDefault(playerId, Set.of()).contains(id);
    }

    private void claim(Map<UUID, Set<ResourceLocation>> entries, Player player, ResourceLocation id) {
        if (entries.computeIfAbsent(player.getUUID(), key -> new HashSet<>()).add(id)) {
            setDirty();
        }
    }

    private static ResourceLocation rewardId(ItemStack stack) {
        CosmeticPatternComponent pattern = stack.get(ZAMComponents.COSMETIC_PATTERN.get());
        return pattern == null ? BuiltInRegistries.ITEM.getKey(stack.getItem()) : pattern.skinId();
    }

    private static ResourceLocation slotId(CaseEntry entry, int index) {
        return ResourceLocation.fromNamespaceAndPath(entry.id().getNamespace(), entry.id().getPath() + "/slot_" + index);
    }

    private static Map<UUID, Set<ResourceLocation>> toSets(Map<UUID, List<ResourceLocation>> source) {
        Map<UUID, Set<ResourceLocation>> result = new HashMap<>();
        source.forEach((player, ids) -> result.put(player, new HashSet<>(ids)));
        return result;
    }

    private static Map<UUID, List<ResourceLocation>> toLists(Map<UUID, Set<ResourceLocation>> source) {
        Map<UUID, List<ResourceLocation>> result = new HashMap<>();
        source.forEach((player, ids) -> result.put(player, List.copyOf(ids)));
        return result;
    }
}
