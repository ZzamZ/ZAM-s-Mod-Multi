package net.ron.zam.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.ron.zam.ZAMMod;

public class ZAMTags {
    public static final TagKey<Item> COSMETIC_HELMETS = cosmeticTarget("helmets");
    public static final TagKey<Item> COSMETIC_SWORDS = cosmeticTarget("swords");
    public static final TagKey<Item> COSMETIC_PICKAXES = cosmeticTarget("pickaxes");
    public static final TagKey<Item> COSMETIC_AXES = cosmeticTarget("axes");
    public static final TagKey<Item> COSMETIC_SHOVELS = cosmeticTarget("shovels");
    public static final TagKey<Item> COSMETIC_HOES = cosmeticTarget("hoes");
    public static final TagKey<Item> COSMETIC_BOWS = cosmeticTarget("bows");
    public static final TagKey<Item> COSMETIC_MACES = cosmeticTarget("maces");
    public static final TagKey<Item> COSMETIC_SPEARS = cosmeticTarget("spears");
    public static final TagKey<Item> COSMETIC_FISHING_RODS = cosmeticTarget("fishing_rods");
    public static final TagKey<Item> COSMETIC_SHEARS = cosmeticTarget("shears");
    public static final TagKey<Item> COSMETIC_KNIVES = cosmeticTarget("knives");

    public static final TagKey<Item> FAIRY_LANTERN_LEAVES = TagKey.create(Registries.ITEM, ZAMMod.id("fairy_lantern_leaves"));
    public static final TagKey<Item> FAIRY_LANTERN_RESIN = TagKey.create(Registries.ITEM, ZAMMod.id("fairy_lantern_resin"));
    public static final TagKey<Item> POPLAR_PLANKS = TagKey.create(Registries.ITEM, ZAMMod.id("poplar_planks"));
    public static final TagKey<Item> PALE_OAK_PLANKS = TagKey.create(Registries.ITEM, ZAMMod.id("pale_oak_planks"));

    public static final TagKey<Item> CASES = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ZAMMod.MOD_ID, "cases"));
    public static final TagKey<Item> CASTLE_CRASHERS_MUSIC_DISCS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ZAMMod.MOD_ID, "castle_crashers_music_discs"));
    public static final TagKey<Item> COD_ZOMBIES_MUSIC_DISCS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ZAMMod.MOD_ID, "cod_zombies_music_discs"));
    public static final TagKey<Item> COUNTER_STRIKE_MUSIC_DISCS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ZAMMod.MOD_ID, "counter_strike_music_discs"));
    public static final TagKey<Item> DRAGON_BALL_MUSIC_DISCS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ZAMMod.MOD_ID, "dragon_ball_music_discs"));
    public static final TagKey<Item> ENTERTAINMENT_MUSIC_DISCS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ZAMMod.MOD_ID, "entertainment_music_discs"));
    public static final TagKey<Item> GAMING_MUSIC_DISCS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ZAMMod.MOD_ID, "gaming_music_discs"));
    public static final TagKey<Item> HALO_MUSIC_DISCS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ZAMMod.MOD_ID, "halo_music_discs"));
    public static final TagKey<Item> HOLIDAY_MUSIC_DISCS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ZAMMod.MOD_ID, "holiday_music_discs"));
    public static final TagKey<Item> HXH_MUSIC_DISCS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ZAMMod.MOD_ID, "hxh_music_discs"));
    public static final TagKey<Item> MINECRAFT_MUSIC_DISCS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ZAMMod.MOD_ID, "minecraft_music_discs"));
    public static final TagKey<Item> SPONGEBOB_MUSIC_DISCS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ZAMMod.MOD_ID, "spongebob_music_discs"));
    public static final TagKey<Item> STARDEW_VALLEY_MUSIC_DISCS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ZAMMod.MOD_ID, "stardew_valley_music_discs"));
    public static final TagKey<Item> UNDERTALE_MUSIC_DISCS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ZAMMod.MOD_ID, "undertale_music_discs"));

    private static TagKey<Item> cosmeticTarget(String name) {
        return TagKey.create(Registries.ITEM, ZAMMod.id("cosmetic_targets/" + name));
    }
}
