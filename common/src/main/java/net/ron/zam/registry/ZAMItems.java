package net.ron.zam.registry;

import net.ron.zam.platform.Services;
import net.ron.zam.util.RegistryEntry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SmithingTemplateItem;
import net.ron.zam.ZAMMod;
import net.ron.zam.common.item.*;
import net.ron.zam.util.cosmetic.CosmeticTarget;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class ZAMItems {
    private static final List<RegistryEntry<Item>> COLLECTION_DISCS = new ArrayList<>();
    private static final List<RegistryEntry<Item>> COLLECTION_CASES = new ArrayList<>();

    public static final RegistryEntry<Item> GOLD_ICON = registerItem("gold_icon", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> RED_ICON = registerItem("red_icon", properties -> new Item(properties.rarity(Rarity.RARE)));

    public static final RegistryEntry<Item> CASE_KEY = registerItem("case_key", properties -> new Item(properties.rarity(Rarity.UNCOMMON)));
    public static final RegistryEntry<Item> MUSIC_BOX = registerItem("music_box", MusicBoxItem::new);
    public static final RegistryEntry<Item> RECORD_SLEEVE = registerItem("record_sleeve", RecordSleeveItem::new);

    public static final RegistryEntry<Item> MUSIC_DISC_DOG = registerItem("music_disc_dog", properties -> new Item(properties.stacksTo(1).jukeboxPlayable(ZAMJukeboxSongs.DOG).rarity(Rarity.RARE)));

    public static final RegistryEntry<Item> CREST_ARMOR_TRIM_SMITHING_TEMPLATE = registerItem("crest_armor_trim_smithing_template", properties -> SmithingTemplateItem.createArmorTrimTemplate(ZAMTrimPatterns.CREST.location()));
    public static final RegistryEntry<Item> DWELLER_ARMOR_TRIM_SMITHING_TEMPLATE = registerItem("dweller_armor_trim_smithing_template", properties -> SmithingTemplateItem.createArmorTrimTemplate(ZAMTrimPatterns.DWELLER.location()));
    public static final RegistryEntry<Item> FROSTY_ARMOR_TRIM_SMITHING_TEMPLATE = registerItem("frosty_armor_trim_smithing_template", properties -> SmithingTemplateItem.createArmorTrimTemplate(ZAMTrimPatterns.FROSTY.location()));

    public static final RegistryEntry<Item> SEA_JELLY = registerItem("sea_jelly", properties -> new SeaJellyItem(properties.food(new FoodProperties.Builder().nutrition(1).saturationModifier(0.1F).alwaysEdible().build())));

    public static final RegistryEntry<Item> SWORD_COSMETIC_PATTERN = registerItem("sword_cosmetic_pattern", properties -> new CosmeticPatternItem(CosmeticTarget.SWORD, properties.rarity(Rarity.RARE)));
    public static final RegistryEntry<Item> PICKAXE_COSMETIC_PATTERN = registerItem("pickaxe_cosmetic_pattern", properties -> new CosmeticPatternItem(CosmeticTarget.PICKAXE, properties.rarity(Rarity.RARE)));
    public static final RegistryEntry<Item> SHOVEL_COSMETIC_PATTERN = registerItem("shovel_cosmetic_pattern", properties -> new CosmeticPatternItem(CosmeticTarget.SHOVEL, properties.rarity(Rarity.RARE)));
    public static final RegistryEntry<Item> AXE_COSMETIC_PATTERN = registerItem("axe_cosmetic_pattern", properties -> new CosmeticPatternItem(CosmeticTarget.AXE, properties.rarity(Rarity.RARE)));
    public static final RegistryEntry<Item> HOE_COSMETIC_PATTERN = registerItem("hoe_cosmetic_pattern", properties -> new CosmeticPatternItem(CosmeticTarget.HOE, properties.rarity(Rarity.RARE)));
    public static final RegistryEntry<Item> KNIFE_COSMETIC_PATTERN = registerItem("knife_cosmetic_pattern", properties -> new CosmeticPatternItem(CosmeticTarget.KNIFE, properties.rarity(Rarity.RARE)));
    public static final RegistryEntry<Item> SPEAR_COSMETIC_PATTERN = registerItem("spear_cosmetic_pattern", properties -> new CosmeticPatternItem(CosmeticTarget.SPEAR, properties.rarity(Rarity.RARE)));
    public static final RegistryEntry<Item> MACE_COSMETIC_PATTERN = registerItem("mace_cosmetic_pattern", properties -> new CosmeticPatternItem(CosmeticTarget.MACE, properties.rarity(Rarity.RARE)));
    public static final RegistryEntry<Item> FISHING_ROD_COSMETIC_PATTERN = registerItem("fishing_rod_cosmetic_pattern", properties -> new CosmeticPatternItem(CosmeticTarget.FISHING_ROD, properties.rarity(Rarity.RARE)));
    public static final RegistryEntry<Item> HELMET_COSMETIC_PATTERN = registerItem("helmet_cosmetic_pattern", properties -> new CosmeticPatternItem(CosmeticTarget.HELMET, properties.rarity(Rarity.RARE)));
    public static final RegistryEntry<Item> SHEARS_COSMETIC_PATTERN = registerItem("shears_cosmetic_pattern", properties -> new CosmeticPatternItem(CosmeticTarget.SHEARS, properties.rarity(Rarity.RARE)));
    public static final RegistryEntry<Item> BOW_COSMETIC_PATTERN = registerItem("bow_cosmetic_pattern", properties -> new CosmeticPatternItem(CosmeticTarget.BOW, properties.rarity(Rarity.RARE)));

    //Castle Crashers (18)
    public static final RegistryEntry<Item> CASTLE_CRASHERS_CASE = collectionCase("castle_crashers_case");
    public static final RegistryEntry<Item> CASTLE_CRASHERS_FOUR_BRAVE_CHAMPS = collectionDisc("castle_crashers_four_brave_champs", "Castle Crashers", ZAMJukeboxSongs.CASTLE_CRASHERS_FOUR_BRAVE_CHAMPS, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> CASTLE_CRASHERS_FLUTEY = collectionDisc("castle_crashers_flutey", "Castle Crashers", ZAMJukeboxSongs.CASTLE_CRASHERS_FLUTEY, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> CASTLE_CRASHERS_SPANISH_WALTZ = collectionDisc("castle_crashers_spanish_waltz", "Castle Crashers", ZAMJukeboxSongs.CASTLE_CRASHERS_SPANISH_WALTZ, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> CASTLE_CRASHERS_RACE_AROUND_THE_WORLD = collectionDisc("castle_crashers_race_around_the_world", "Castle Crashers", ZAMJukeboxSongs.CASTLE_CRASHERS_RACE_AROUND_THE_WORLD, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> CASTLE_CRASHERS_JUMPER = collectionDisc("castle_crashers_jumper", "Castle Crashers", ZAMJukeboxSongs.CASTLE_CRASHERS_JUMPER, Rarity.EPIC);
    public static final RegistryEntry<Item> CASTLE_CRASHERS_SPACE_PIRATES = collectionDisc("castle_crashers_space_pirates", "Castle Crashers", ZAMJukeboxSongs.CASTLE_CRASHERS_SPACE_PIRATES, Rarity.EPIC);
    public static final RegistryEntry<Item> CASTLE_CRASHERS_THE_SHOW = collectionDisc("castle_crashers_the_show", "Castle Crashers", ZAMJukeboxSongs.CASTLE_CRASHERS_THE_SHOW, Rarity.RARE);
    public static final RegistryEntry<Item> CASTLE_CRASHERS_SIMPLE_SIGHT = collectionDisc("castle_crashers_simple_sight", "Castle Crashers", ZAMJukeboxSongs.CASTLE_CRASHERS_SIMPLE_SIGHT, Rarity.RARE);
    public static final RegistryEntry<Item> CASTLE_CRASHERS_FINAL_CONFRONTATION = collectionDisc("castle_crashers_final_confrontation", "Castle Crashers", ZAMJukeboxSongs.CASTLE_CRASHERS_FINAL_CONFRONTATION, Rarity.RARE);
    public static final RegistryEntry<Item> CASTLE_CRASHERS_ARCHETYPE = collectionDisc("castle_crashers_archetype", "Castle Crashers", ZAMJukeboxSongs.CASTLE_CRASHERS_ARCHETYPE, Rarity.RARE);
    public static final RegistryEntry<Item> CASTLE_CRASHERS_DARK_SKIES = collectionDisc("castle_crashers_dark_skies", "Castle Crashers", ZAMJukeboxSongs.CASTLE_CRASHERS_DARK_SKIES, Rarity.EPIC);
    public static final RegistryEntry<Item> CASTLE_CRASHERS_RAGE_CHAMPIONS = collectionDisc("castle_crashers_rage_champions", "Castle Crashers", ZAMJukeboxSongs.CASTLE_CRASHERS_RAGE_CHAMPIONS, Rarity.EPIC);
    public static final RegistryEntry<Item> CASTLE_CRASHERS_BATTLEBLOCK = collectionDisc("castle_crashers_battleblock", "Castle Crashers", ZAMJukeboxSongs.CASTLE_CRASHERS_BATTLEBLOCK, Rarity.EPIC);
    public static final RegistryEntry<Item> CASTLE_CRASHERS_PLEASE_DONT = collectionDisc("castle_crashers_please_dont", "Castle Crashers", ZAMJukeboxSongs.CASTLE_CRASHERS_PLEASE_DONT, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> CASTLE_CRASHERS_THE_ABDUCTION = collectionDisc("castle_crashers_the_abduction", "Castle Crashers", ZAMJukeboxSongs.CASTLE_CRASHERS_THE_ABDUCTION, Rarity.EPIC);
    public static final RegistryEntry<Item> CASTLE_CRASHERS_WINTER_BLISS = collectionDisc("castle_crashers_winter_bliss", "Castle Crashers", ZAMJukeboxSongs.CASTLE_CRASHERS_WINTER_BLISS, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> CASTLE_CRASHERS_BARRACKS_SONG = collectionDisc("castle_crashers_barracks_song", "Castle Crashers", ZAMJukeboxSongs.CASTLE_CRASHERS_BARRACKS_SONG, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> CASTLE_CRASHERS_FLOODED_CASTLE = collectionDisc("castle_crashers_flooded_castle", "Castle Crashers", ZAMJukeboxSongs.CASTLE_CRASHERS_FLOODED_CASTLE, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> CASTLE_CRASHERS_CHAOZ_JAPAN = collectionDisc("castle_crashers_chaoz_japan", "Castle Crashers", ZAMJukeboxSongs.CASTLE_CRASHERS_CHAOZ_JAPAN, Rarity.RARE);

    //Call of Duty Zombies (18)
    public static final RegistryEntry<Item> COD_ZOMBIES_CASE = collectionCase("cod_zombies_case");
    public static final RegistryEntry<Item> COD_ZOMBIES_JUGGERNOG = collectionDisc("cod_zombies_juggernog", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_JUGGERNOG, Rarity.EPIC);
    public static final RegistryEntry<Item> COD_ZOMBIES_SPEED_COLA = collectionDisc("cod_zombies_speed_cola", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_SPEED_COLA, Rarity.EPIC);
    public static final RegistryEntry<Item> COD_ZOMBIES_DOUBLE_TAP = collectionDisc("cod_zombies_double_tap", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_DOUBLE_TAP, Rarity.EPIC);
    public static final RegistryEntry<Item> COD_ZOMBIES_QUICK_REVIVE = collectionDisc("cod_zombies_quick_revive", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_QUICK_REVIVE, Rarity.EPIC);
    public static final RegistryEntry<Item> COD_ZOMBIES_PHD = collectionDisc("cod_zombies_phd", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_PHD, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> COD_ZOMBIES_STAMINUP = collectionDisc("cod_zombies_staminup", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_STAMINUP, Rarity.RARE);
    public static final RegistryEntry<Item> COD_ZOMBIES_DEADSHOT = collectionDisc("cod_zombies_deadshot", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_DEADSHOT, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> COD_ZOMBIES_MULE_KICK = collectionDisc("cod_zombies_mule_kick", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_MULE_KICK, Rarity.RARE);
    public static final RegistryEntry<Item> COD_ZOMBIES_TOMBSTONE = collectionDisc("cod_zombies_tombstone", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_TOMBSTONE, Rarity.RARE);
    public static final RegistryEntry<Item> COD_ZOMBIES_WHOS_WHO = collectionDisc("cod_zombies_whos_who", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_WHOS_WHO, Rarity.RARE);
    public static final RegistryEntry<Item> COD_ZOMBIES_VULTURE_AID = collectionDisc("cod_zombies_vulture_aid", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_VULTURE_AID, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> COD_ZOMBIES_WIDOWS_WINE = collectionDisc("cod_zombies_widows_wine", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_WIDOWS_WINE, Rarity.RARE);
    public static final RegistryEntry<Item> COD_ZOMBIES_ELEMENTAL_POP = collectionDisc("cod_zombies_elemental_pop", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_ELEMENTAL_POP, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> COD_ZOMBIES_DEATH_PERCEPTION = collectionDisc("cod_zombies_death_perception", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_DEATH_PERCEPTION, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> COD_ZOMBIES_MELEE_MACCHIATO = collectionDisc("cod_zombies_melee_macchiato", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_MELEE_MACCHIATO, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> COD_ZOMBIES_WISP_TEA = collectionDisc("cod_zombies_wisp_tea", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_WISP_TEA, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> COD_ZOMBIES_SOE_JUGGERNOG = collectionDisc("cod_zombies_soe_juggernog", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_SOE_JUGGERNOG, Rarity.EPIC);
    public static final RegistryEntry<Item> COD_ZOMBIES_SOE_SPEED_COLA = collectionDisc("cod_zombies_soe_speed_cola", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_SOE_SPEED_COLA, Rarity.EPIC);
    public static final RegistryEntry<Item> COD_ZOMBIES_SOE_DOUBLE_TAP = collectionDisc("cod_zombies_soe_double_tap", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_SOE_DOUBLE_TAP, Rarity.EPIC);
    public static final RegistryEntry<Item> COD_ZOMBIES_SOE_QUICK_REVIVE = collectionDisc("cod_zombies_soe_quick_revive", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_SOE_QUICK_REVIVE, Rarity.EPIC);
    public static final RegistryEntry<Item> COD_ZOMBIES_SOE_MULE_KICK = collectionDisc("cod_zombies_soe_mule_kick", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_SOE_MULE_KICK, Rarity.EPIC);
    public static final RegistryEntry<Item> COD_ZOMBIES_PACK_A_PUNCH = collectionDisc("cod_zombies_pack_a_punch", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_PACK_A_PUNCH, Rarity.EPIC);
    public static final RegistryEntry<Item> COD_ZOMBIES_FIRE_SALE = collectionDisc("cod_zombies_fire_sale", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_FIRE_SALE, Rarity.EPIC);
    public static final RegistryEntry<Item> COD_ZOMBIES_DAMNED = collectionDisc("cod_zombies_damned", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_DAMNED, Rarity.EPIC);
    public static final RegistryEntry<Item> COD_ZOMBIES_RUSTY_CAGE = collectionDisc("cod_zombies_rusty_cage", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_RUSTY_CAGE, Rarity.EPIC);
    public static final RegistryEntry<Item> COD_ZOMBIES_SNAKESKIN_BOOTS = collectionDisc("cod_zombies_snakeskin_boots", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_SNAKESKIN_BOOTS, Rarity.EPIC);
    public static final RegistryEntry<Item> COD_ZOMBIES_115 = collectionDisc("cod_zombies_115", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_115, Rarity.EPIC);
    public static final RegistryEntry<Item> COD_ZOMBIES_SHEPHERD_OF_FIRE = collectionDisc("cod_zombies_shepherd_of_fire", "Call of Duty Zombies", ZAMJukeboxSongs.COD_ZOMBIES_SHEPHERD_OF_FIRE, Rarity.EPIC);

    //Counter Strike (9)
    public static final RegistryEntry<Item> COUNTER_STRIKE_CASE = collectionCase("counter_strike_case");
    public static final RegistryEntry<Item> COUNTER_STRIKE_GOLD_STEPS = collectionDisc("counter_strike_gold_steps", "Counter Strike", ZAMJukeboxSongs.COUNTER_STRIKE_GOLD_STEPS, Rarity.EPIC);
    public static final RegistryEntry<Item> COUNTER_STRIKE_DASHSTAR = collectionDisc("counter_strike_dashstar", "Counter Strike", ZAMJukeboxSongs.COUNTER_STRIKE_DASHSTAR, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> COUNTER_STRIKE_EZ4ENCE = collectionDisc("counter_strike_ez4ence", "Counter Strike", ZAMJukeboxSongs.COUNTER_STRIKE_EZ4ENCE, Rarity.RARE);
    public static final RegistryEntry<Item> COUNTER_STRIKE_ULTIMATE = collectionDisc("counter_strike_ultimate", "Counter Strike", ZAMJukeboxSongs.COUNTER_STRIKE_ULTIMATE, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> COUNTER_STRIKE_FLASHBANG_DANCE = collectionDisc("counter_strike_flashbang_dance", "Counter Strike", ZAMJukeboxSongs.COUNTER_STRIKE_FLASHBANG_DANCE, Rarity.RARE);
    public static final RegistryEntry<Item> COUNTER_STRIKE_DIE_FOR_YOU = collectionDisc("counter_strike_die_for_you", "Counter Strike", ZAMJukeboxSongs.COUNTER_STRIKE_DIE_FOR_YOU, Rarity.EPIC);
    public static final RegistryEntry<Item> COUNTER_STRIKE_GO_THEME = collectionDisc("counter_strike_go_theme", "Counter Strike", ZAMJukeboxSongs.COUNTER_STRIKE_GO_THEME, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> COUNTER_STRIKE_2_THEME = collectionDisc("counter_strike_2_theme", "Counter Strike", ZAMJukeboxSongs.COUNTER_STRIKE_2_THEME, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> COUNTER_STRIKE_CARAMEL_DANCING = collectionDisc("counter_strike_caramel_dancing", "Counter Strike", ZAMJukeboxSongs.COUNTER_STRIKE_CARAMEL_DANCING, Rarity.EPIC);
    public static final RegistryEntry<Item> COUNTER_STRIKE_CRAB_RAVE = collectionDisc("counter_strike_crab_rave", "Counter Strike", ZAMJukeboxSongs.COUNTER_STRIKE_CRAB_RAVE, Rarity.EPIC);

    //Dragon Ball (9)
    public static final RegistryEntry<Item> DRAGON_BALL_CASE = collectionCase("dragon_ball_case");
    public static final RegistryEntry<Item> DRAGON_BALL_DAN_DAN = collectionDisc("dragon_ball_dan_dan", "Dragon Ball", ZAMJukeboxSongs.DRAGON_BALL_DAN_DAN, Rarity.RARE);
    public static final RegistryEntry<Item> DRAGON_BALL_GATEBREAKER = collectionDisc("dragon_ball_gatebreaker", "Dragon Ball", ZAMJukeboxSongs.DRAGON_BALL_GATEBREAKER, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> DRAGON_BALL_BROLY_VS_GOGETA = collectionDisc("dragon_ball_broly_vs_gogeta", "Dragon Ball", ZAMJukeboxSongs.DRAGON_BALL_BROLY_VS_GOGETA, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> DRAGON_BALL_CHA_LA = collectionDisc("dragon_ball_cha_la", "Dragon Ball", ZAMJukeboxSongs.DRAGON_BALL_CHA_LA, Rarity.EPIC);
    public static final RegistryEntry<Item> DRAGON_BALL_ULTIMATE_BATTLE = collectionDisc("dragon_ball_ultimate_battle", "Dragon Ball", ZAMJukeboxSongs.DRAGON_BALL_ULTIMATE_BATTLE, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> DRAGON_BALL_ULTRA_INSTINCT = collectionDisc("dragon_ball_ultra_instinct", "Dragon Ball", ZAMJukeboxSongs.DRAGON_BALL_ULTRA_INSTINCT, Rarity.RARE);
    public static final RegistryEntry<Item> DRAGON_BALL_GT_RECAP = collectionDisc("dragon_ball_gt_recap", "Dragon Ball", ZAMJukeboxSongs.DRAGON_BALL_GT_RECAP, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> DRAGON_BALL_THE_DRINK = collectionDisc("dragon_ball_the_drink", "Dragon Ball", ZAMJukeboxSongs.DRAGON_BALL_THE_DRINK, Rarity.RARE);

    //Entertainment
    public static final RegistryEntry<Item> ENTERTAINMENT_CASE = collectionCase("entertainment_case");
    public static final RegistryEntry<Item> ENTERTAINMENT_GRAVITY_FALLS = collectionDisc("entertainment_gravity_falls", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_GRAVITY_FALLS, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> ENTERTAINMENT_CARS = collectionDisc("entertainment_cars", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_CARS, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> ENTERTAINMENT_INCREDIBLES = collectionDisc("entertainment_incredibles", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_INCREDIBLES, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> ENTERTAINMENT_AVENGERS = collectionDisc("entertainment_avengers", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_AVENGERS, Rarity.RARE);
    public static final RegistryEntry<Item> ENTERTAINMENT_LOTR = collectionDisc("entertainment_lotr", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_LOTR, Rarity.RARE);
    public static final RegistryEntry<Item> ENTERTAINMENT_POTC = collectionDisc("entertainment_potc", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_POTC, Rarity.RARE);
    public static final RegistryEntry<Item> ENTERTAINMENT_STRANGER_THINGS = collectionDisc("entertainment_stranger_things", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_STRANGER_THINGS, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> ENTERTAINMENT_INDIANA_JONES = collectionDisc("entertainment_indiana_jones", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_INDIANA_JONES, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> ENTERTAINMENT_AOT = collectionDisc("entertainment_aot", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_AOT, Rarity.RARE);
    public static final RegistryEntry<Item> ENTERTAINMENT_ONE_PIECE = collectionDisc("entertainment_one_piece", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_ONE_PIECE, Rarity.RARE);
    public static final RegistryEntry<Item> ENTERTAINMENT_COWBOY_BEBOP = collectionDisc("entertainment_cowboy_bebop", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_COWBOY_BEBOP, Rarity.RARE);
    public static final RegistryEntry<Item> ENTERTAINMENT_MINION_MARCH = collectionDisc("entertainment_minion_march", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_MINION_MARCH, Rarity.RARE);
    public static final RegistryEntry<Item> ENTERTAINMENT_STAR_WARS_DUEL_OF_THE_FATES = collectionDisc("entertainment_star_wars_duel_of_the_fates", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_STAR_WARS_DUEL_OF_THE_FATES, Rarity.RARE);
    public static final RegistryEntry<Item> ENTERTAINMENT_STAR_WARS_CANTINA_BAND = collectionDisc("entertainment_star_wars_cantina_band", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_STAR_WARS_CANTINA_BAND, Rarity.RARE);
    public static final RegistryEntry<Item> ENTERTAINMENT_STAR_WARS_FORCE_MEDLEY = collectionDisc("entertainment_star_wars_force_medley", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_STAR_WARS_FORCE_MEDLEY, Rarity.RARE);
    public static final RegistryEntry<Item> ENTERTAINMENT_JURASSIC_PARK = collectionDisc("entertainment_jurassic_park", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_JURASSIC_PARK, Rarity.RARE);
    public static final RegistryEntry<Item> ENTERTAINMENT_HARRY_POTTER = collectionDisc("entertainment_harry_potter", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_HARRY_POTTER, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> ENTERTAINMENT_HTTYD = collectionDisc("entertainment_httyd", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_HTTYD, Rarity.RARE);
    public static final RegistryEntry<Item> ENTERTAINMENT_INTERSTELLAR = collectionDisc("entertainment_interstellar", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_INTERSTELLAR, Rarity.RARE);
    public static final RegistryEntry<Item> ENTERTAINMENT_JJK = collectionDisc("entertainment_jjk", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_JJK, Rarity.RARE);
    public static final RegistryEntry<Item> ENTERTAINMENT_DEMON_SLAYER = collectionDisc("entertainment_demon_slayer", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_DEMON_SLAYER, Rarity.RARE);
    public static final RegistryEntry<Item> ENTERTAINMENT_ARCANE = collectionDisc("entertainment_arcane", "Entertainment", ZAMJukeboxSongs.ENTERTAINMENT_ARCANE, Rarity.RARE);

    //Gaming
    public static final RegistryEntry<Item> GAMING_CASE = collectionCase("gaming_case");
    public static final RegistryEntry<Item> GAMING_WELCOME_TO_SNAXBURG = collectionDisc("gaming_welcome_to_snaxburg", "Gaming", ZAMJukeboxSongs.GAMING_WELCOME_TO_SNAXBURG, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_TETRIS = collectionDisc("gaming_tetris", "Gaming", ZAMJukeboxSongs.GAMING_TETRIS, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_SKYRIM = collectionDisc("gaming_skyrim", "Gaming", ZAMJukeboxSongs.GAMING_SKYRIM, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_RUNESCAPE = collectionDisc("gaming_runescape", "Gaming", ZAMJukeboxSongs.GAMING_RUNESCAPE, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_REPO = collectionDisc("gaming_repo", "Gaming", ZAMJukeboxSongs.GAMING_REPO, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_RDR2_TRAIN_HEIST = collectionDisc("gaming_rdr2_train_heist", "Gaming", ZAMJukeboxSongs.GAMING_RDR2_TRAIN_HEIST, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_RDR2_HOUSE_SONG = collectionDisc("gaming_rdr2_house_song", "Gaming", ZAMJukeboxSongs.GAMING_RDR2_HOUSE_SONG, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_RDR2_A_QUIET_TIME = collectionDisc("gaming_rdr2_a_quiet_time", "Gaming", ZAMJukeboxSongs.GAMING_RDR2_A_QUIET_TIME, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_DEADLOCK = collectionDisc("gaming_deadlock", "Gaming", ZAMJukeboxSongs.GAMING_DEADLOCK, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_PVZ = collectionDisc("gaming_pvz", "Gaming", ZAMJukeboxSongs.GAMING_PVZ, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_PIZZA_TIME = collectionDisc("gaming_pizza_time", "Gaming", ZAMJukeboxSongs.GAMING_PIZZA_TIME, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_FORTNITE = collectionDisc("gaming_fortnite", "Gaming", ZAMJukeboxSongs.GAMING_FORTNITE, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_DOOM = collectionDisc("gaming_doom", "Gaming", ZAMJukeboxSongs.GAMING_DOOM, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_CASTLEVANIA = collectionDisc("gaming_castlevania", "Gaming", ZAMJukeboxSongs.GAMING_CASTLEVANIA, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_CELESTE = collectionDisc("gaming_celeste", "Gaming", ZAMJukeboxSongs.GAMING_CELESTE, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_BLOONS = collectionDisc("gaming_bloons", "Gaming", ZAMJukeboxSongs.GAMING_BLOONS, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_BALATRO = collectionDisc("gaming_balatro", "Gaming", ZAMJukeboxSongs.GAMING_BALATRO, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_JERMA = collectionDisc("gaming_jerma", "Gaming", ZAMJukeboxSongs.GAMING_JERMA, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_CLASH = collectionDisc("gaming_clash", "Gaming", ZAMJukeboxSongs.GAMING_CLASH, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_JETPACK_JOYRIDE = collectionDisc("gaming_jetpack_joyride", "Gaming", ZAMJukeboxSongs.GAMING_JETPACK_JOYRIDE, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_DESTINY = collectionDisc("gaming_destiny", "Gaming", ZAMJukeboxSongs.GAMING_DESTINY, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_FNAF = collectionDisc("gaming_fnaf", "Gaming", ZAMJukeboxSongs.GAMING_FNAF, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> GAMING_THIS_IS_FNAF = collectionDisc("gaming_this_is_fnaf", "Gaming", ZAMJukeboxSongs.GAMING_THIS_IS_FNAF, Rarity.UNCOMMON);

    //Halo
    public static final RegistryEntry<Item> HALO_CASE = collectionCase("halo_case");
    public static final RegistryEntry<Item> HALO_OVERTURE = collectionDisc("halo_overture", "Halo", ZAMJukeboxSongs.HALO_OVERTURE, Rarity.EPIC);
    public static final RegistryEntry<Item> HALO_MAIN_THEME = collectionDisc("halo_main_theme", "Halo", ZAMJukeboxSongs.HALO_MAIN_THEME, Rarity.RARE);
    public static final RegistryEntry<Item> HALO_ONE_FINAL_EFFORT = collectionDisc("halo_one_final_effort", "Halo", ZAMJukeboxSongs.HALO_ONE_FINAL_EFFORT, Rarity.RARE);
    public static final RegistryEntry<Item> HALO_WARTHOG_RUN = collectionDisc("halo_warthog_run", "Halo", ZAMJukeboxSongs.HALO_WARTHOG_RUN, Rarity.EPIC);
    public static final RegistryEntry<Item> HALO_TO_GALAXY = collectionDisc("halo_to_galaxy", "Halo", ZAMJukeboxSongs.HALO_TO_GALAXY, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> HALO_FLOOD_THEME = collectionDisc("halo_flood_theme", "Halo", ZAMJukeboxSongs.HALO_FLOOD_THEME, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> HALO_COVENANT_DANCE = collectionDisc("halo_covenant_dance", "Halo", ZAMJukeboxSongs.HALO_COVENANT_DANCE, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> HALO_PERIL = collectionDisc("halo_peril", "Halo", ZAMJukeboxSongs.HALO_PERIL, Rarity.UNCOMMON);

    //Holiday
    public static final RegistryEntry<Item> HOLIDAY_CASE = collectionCase("holiday_case");
    public static final RegistryEntry<Item> HOLIDAY_MARIAH_CAREY = collectionDisc("holiday_mariah_carey", "Holiday", ZAMJukeboxSongs.HOLIDAY_MARIAH_CAREY, Rarity.RARE);
    public static final RegistryEntry<Item> HOLIDAY_LAST_CHRISTMAS = collectionDisc("holiday_last_christmas", "Holiday", ZAMJukeboxSongs.HOLIDAY_LAST_CHRISTMAS, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> HOLIDAY_FELIZ_NAVIDAD = collectionDisc("holiday_feliz_navidad", "Holiday", ZAMJukeboxSongs.HOLIDAY_FELIZ_NAVIDAD, Rarity.RARE);
    public static final RegistryEntry<Item> HOLIDAY_WHITE_CHRISTMAS = collectionDisc("holiday_white_christmas", "Holiday", ZAMJukeboxSongs.HOLIDAY_WHITE_CHRISTMAS, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> HOLIDAY_JINGLE_BELL_ROCK = collectionDisc("holiday_jingle_bell_rock", "Holiday", ZAMJukeboxSongs.HOLIDAY_JINGLE_BELL_ROCK, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> HOLIDAY_ROCKIN_AROUND_THE_CHRISTMAS_TREE = collectionDisc("holiday_rockin_around_the_christmas_tree", "Holiday", ZAMJukeboxSongs.HOLIDAY_ROCKIN_AROUND_THE_CHRISTMAS_TREE, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> HOLIDAY_THE_CHRISTMAS_SONG = collectionDisc("holiday_the_christmas_song", "Holiday", ZAMJukeboxSongs.HOLIDAY_THE_CHRISTMAS_SONG, Rarity.EPIC);
    public static final RegistryEntry<Item> HOLIDAY_WONDERFUL_TIME_OF_THE_YEAR = collectionDisc("holiday_wonderful_time_of_the_year", "Holiday", ZAMJukeboxSongs.HOLIDAY_WONDERFUL_TIME_OF_THE_YEAR, Rarity.EPIC);
    public static final RegistryEntry<Item> HOLIDAY_HEAVY_METAL_CHRISTMAS = collectionDisc("holiday_heavy_metal_christmas", "Holiday", ZAMJukeboxSongs.HOLIDAY_HEAVY_METAL_CHRISTMAS, Rarity.EPIC);

    //Hunter X Hunter (9)
    public static final RegistryEntry<Item> HXH_CASE = collectionCase("hxh_case");
    public static final RegistryEntry<Item> HXH_HUNTING_FOR_YOUR_DREAM = collectionDisc("hxh_hunting_for_your_dream", "Hunter X Hunter", ZAMJukeboxSongs.HXH_HUNTING_FOR_YOUR_DREAM, Rarity.RARE);
    public static final RegistryEntry<Item> HXH_ALL_I_NEED_IS_MONEY = collectionDisc("hxh_all_i_need_is_money", "Hunter X Hunter", ZAMJukeboxSongs.HXH_ALL_I_NEED_IS_MONEY, Rarity.EPIC);
    public static final RegistryEntry<Item> HXH_DEPARTURE = collectionDisc("hxh_departure", "Hunter X Hunter", ZAMJukeboxSongs.HXH_DEPARTURE, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> HXH_HYORI_ITTAI = collectionDisc("hxh_hyori_ittai", "Hunter X Hunter", ZAMJukeboxSongs.HXH_HYORI_ITTAI, Rarity.RARE);
    public static final RegistryEntry<Item> HXH_FROM_WHALE_ISLAND = collectionDisc("hxh_from_whale_island", "Hunter X Hunter", ZAMJukeboxSongs.HXH_FROM_WHALE_ISLAND, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> HXH_HISOKA_THEME = collectionDisc("hxh_hisoka_theme", "Hunter X Hunter", ZAMJukeboxSongs.HXH_HISOKA_THEME, Rarity.RARE);
    public static final RegistryEntry<Item> HXH_WORLD_OF_ADVENTURES = collectionDisc("hxh_world_of_adventures", "Hunter X Hunter", ZAMJukeboxSongs.HXH_WORLD_OF_ADVENTURES, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> HXH_BOYS_BE_COURAGEOUS = collectionDisc("hxh_boys_be_courageous", "Hunter X Hunter", ZAMJukeboxSongs.HXH_BOYS_BE_COURAGEOUS, Rarity.UNCOMMON);

    // Minecraft (9)
    public static final RegistryEntry<Item> MINECRAFT_CASE = collectionCase("minecraft_case");
    public static final RegistryEntry<Item> MINECRAFT_SUBWOOFER_LULLABY = collectionDisc("minecraft_subwoofer_lullaby", "Minecraft", ZAMJukeboxSongs.MINECRAFT_SUBWOOFER_LULLABY, Rarity.RARE);
    public static final RegistryEntry<Item> MINECRAFT_HAGGSTROM = collectionDisc("minecraft_haggstrom", "Minecraft", ZAMJukeboxSongs.MINECRAFT_HAGGSTROM, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> MINECRAFT_MINECRAFT = collectionDisc("minecraft_minecraft", "Minecraft", ZAMJukeboxSongs.MINECRAFT_MINECRAFT, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> MINECRAFT_SWEDEN = collectionDisc("minecraft_sweden", "Minecraft", ZAMJukeboxSongs.MINECRAFT_SWEDEN, Rarity.EPIC);
    public static final RegistryEntry<Item> MINECRAFT_MICE_ON_VENUS = collectionDisc("minecraft_mice_on_venus", "Minecraft", ZAMJukeboxSongs.MINECRAFT_MICE_ON_VENUS, Rarity.RARE);
    public static final RegistryEntry<Item> MINECRAFT_ARIA_MATH = collectionDisc("minecraft_aria_math", "Minecraft", ZAMJukeboxSongs.MINECRAFT_ARIA_MATH, Rarity.EPIC);
    public static final RegistryEntry<Item> MINECRAFT_HALLAND = collectionDisc("minecraft_halland", "Minecraft", ZAMJukeboxSongs.MINECRAFT_HALLAND, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> MINECRAFT_DALARNA = collectionDisc("minecraft_dalarna", "Minecraft", ZAMJukeboxSongs.MINECRAFT_DALARNA, Rarity.UNCOMMON);

    //Spongebob (18)
    public static final RegistryEntry<Item> SPONGEBOB_CASE = collectionCase("spongebob_case");
    public static final RegistryEntry<Item> SPONGEBOB_KRUSTY_KRAB = collectionDisc("spongebob_krusty_krab", "SpongeBob SquarePants", ZAMJukeboxSongs.SPONGEBOB_KRUSTY_KRAB, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> SPONGEBOB_THE_LINEMAN = collectionDisc("spongebob_the_lineman", "SpongeBob SquarePants", ZAMJukeboxSongs.SPONGEBOB_THE_LINEMAN, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> SPONGEBOB_PUKA_A = collectionDisc("spongebob_puka_a", "SpongeBob SquarePants", ZAMJukeboxSongs.SPONGEBOB_PUKA_A, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> SPONGEBOB_AWARD_WINNERS_A = collectionDisc("spongebob_award_winners_a", "SpongeBob SquarePants", ZAMJukeboxSongs.SPONGEBOB_AWARD_WINNERS_A, Rarity.EPIC);
    public static final RegistryEntry<Item> SPONGEBOB_ANDY_ANNORAK = collectionDisc("spongebob_andy_annorak", "SpongeBob SquarePants", ZAMJukeboxSongs.SPONGEBOB_ANDY_ANNORAK, Rarity.RARE);
    public static final RegistryEntry<Item> SPONGEBOB_SWEET_VICTORY = collectionDisc("spongebob_sweet_victory", "SpongeBob SquarePants", ZAMJukeboxSongs.SPONGEBOB_SWEET_VICTORY, Rarity.EPIC);
    public static final RegistryEntry<Item> SPONGEBOB_JELLYFISH_JAM = collectionDisc("spongebob_jellyfish_jam", "SpongeBob SquarePants", ZAMJukeboxSongs.SPONGEBOB_JELLYFISH_JAM, Rarity.EPIC);
    public static final RegistryEntry<Item> SPONGEBOB_THE_RAKE = collectionDisc("spongebob_the_rake", "SpongeBob SquarePants", ZAMJukeboxSongs.SPONGEBOB_THE_RAKE, Rarity.RARE);
    public static final RegistryEntry<Item> SPONGEBOB_HAWAIIAN_TRAIN = collectionDisc("spongebob_hawaiian_train", "SpongeBob SquarePants", ZAMJukeboxSongs.SPONGEBOB_HAWAIIAN_TRAIN, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> SPONGEBOB_GARYS_SONG = collectionDisc("spongebob_garys_song", "SpongeBob SquarePants", ZAMJukeboxSongs.SPONGEBOB_GARYS_SONG, Rarity.EPIC);
    public static final RegistryEntry<Item> SPONGEBOB_CHILL_OUT = collectionDisc("spongebob_chill_out", "SpongeBob SquarePants", ZAMJukeboxSongs.SPONGEBOB_CHILL_OUT, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> SPONGEBOB_MAUI_BEACH = collectionDisc("spongebob_maui_beach", "SpongeBob SquarePants", ZAMJukeboxSongs.SPONGEBOB_MAUI_BEACH, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> SPONGEBOB_ME_FOR_YOU = collectionDisc("spongebob_me_for_you", "SpongeBob SquarePants", ZAMJukeboxSongs.SPONGEBOB_ME_FOR_YOU, Rarity.RARE);
    public static final RegistryEntry<Item> SPONGEBOB_SURF_BUGGY = collectionDisc("spongebob_surf_buggy", "SpongeBob SquarePants", ZAMJukeboxSongs.SPONGEBOB_SURF_BUGGY, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> SPONGEBOB_DRUNKEN_SAILOR = collectionDisc("spongebob_drunken_sailor", "SpongeBob SquarePants", ZAMJukeboxSongs.SPONGEBOB_DRUNKEN_SAILOR, Rarity.RARE);
    public static final RegistryEntry<Item> SPONGEBOB_CHA_CHA_NOVA = collectionDisc("spongebob_cha_cha_nova", "SpongeBob SquarePants", ZAMJukeboxSongs.SPONGEBOB_CHA_CHA_NOVA, Rarity.EPIC);
    public static final RegistryEntry<Item> SPONGEBOB_KELPY_G = collectionDisc("spongebob_kelpy_g", "SpongeBob SquarePants", ZAMJukeboxSongs.SPONGEBOB_KELPY_G, Rarity.EPIC);
    public static final RegistryEntry<Item> SPONGEBOB_CHRISTMAS = collectionDisc("spongebob_christmas", "SpongeBob SquarePants", ZAMJukeboxSongs.SPONGEBOB_CHRISTMAS, Rarity.RARE);
    public static final RegistryEntry<Item> SPONGEBOB_THEME_SONG = collectionDisc("spongebob_theme_song", "SpongeBob SquarePants", ZAMJukeboxSongs.SPONGEBOB_THEME_SONG, Rarity.UNCOMMON);

    //Stardew Valley (27)
    public static final RegistryEntry<Item> STARDEW_VALLEY_CASE = collectionCase("stardew_valley_case");
    public static final RegistryEntry<Item> STARDEW_VALLEY_OVERTURE = collectionDisc("stardew_valley_overture", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_OVERTURE, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> STARDEW_VALLEY_SPRING = collectionDisc("stardew_valley_spring", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_SPRING, Rarity.EPIC);
    public static final RegistryEntry<Item> STARDEW_VALLEY_SPRING_2 = collectionDisc("stardew_valley_spring_2", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_SPRING_2, Rarity.EPIC);
    public static final RegistryEntry<Item> STARDEW_VALLEY_SPRING_3 = collectionDisc("stardew_valley_spring_3", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_SPRING_3, Rarity.EPIC);
    public static final RegistryEntry<Item> STARDEW_VALLEY_PELICAN_TOWN = collectionDisc("stardew_valley_pelican_town", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_PELICAN_TOWN, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> STARDEW_VALLEY_DISTANT_BANJO = collectionDisc("stardew_valley_distant_banjo", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_DISTANT_BANJO, Rarity.RARE);
    public static final RegistryEntry<Item> STARDEW_VALLEY_SUMMER = collectionDisc("stardew_valley_summer", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_SUMMER, Rarity.EPIC);
    public static final RegistryEntry<Item> STARDEW_VALLEY_SUMMER_2 = collectionDisc("stardew_valley_summer_2", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_SUMMER_2, Rarity.EPIC);
    public static final RegistryEntry<Item> STARDEW_VALLEY_SUMMER_3 = collectionDisc("stardew_valley_summer_3", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_SUMMER_3, Rarity.EPIC);
    public static final RegistryEntry<Item> STARDEW_VALLEY_ADVENTURE_GUILD = collectionDisc("stardew_valley_adventure_guild", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_ADVENTURE_GUILD, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> STARDEW_VALLEY_STARDROP_SALOON = collectionDisc("stardew_valley_stardrop_saloon", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_STARDROP_SALOON, Rarity.RARE);
    public static final RegistryEntry<Item> STARDEW_VALLEY_LUAU_FESTIVAL = collectionDisc("stardew_valley_luau_festival", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_LUAU_FESTIVAL, Rarity.RARE);
    public static final RegistryEntry<Item> STARDEW_VALLEY_MOONLIGHT_JELLYFISH = collectionDisc("stardew_valley_moonlight_jellyfish", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_MOONLIGHT_JELLYFISH, Rarity.RARE);
    public static final RegistryEntry<Item> STARDEW_VALLEY_FALL = collectionDisc("stardew_valley_fall", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_FALL, Rarity.EPIC);
    public static final RegistryEntry<Item> STARDEW_VALLEY_FALL_2 = collectionDisc("stardew_valley_fall_2", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_FALL_2, Rarity.EPIC);
    public static final RegistryEntry<Item> STARDEW_VALLEY_FALL_3 = collectionDisc("stardew_valley_fall_3", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_FALL_3, Rarity.EPIC);
    public static final RegistryEntry<Item> STARDEW_VALLEY_LIBRARY = collectionDisc("stardew_valley_library", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_LIBRARY, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> STARDEW_VALLEY_FAIR = collectionDisc("stardew_valley_fair", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_FAIR, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> STARDEW_VALLEY_SPIRITS_EVE = collectionDisc("stardew_valley_spirits_eve", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_SPIRITS_EVE, Rarity.RARE);
    public static final RegistryEntry<Item> STARDEW_VALLEY_WINTER = collectionDisc("stardew_valley_winter", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_WINTER, Rarity.EPIC);
    public static final RegistryEntry<Item> STARDEW_VALLEY_WINTER_2 = collectionDisc("stardew_valley_winter_2", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_WINTER_2, Rarity.EPIC);
    public static final RegistryEntry<Item> STARDEW_VALLEY_WINTER_3 = collectionDisc("stardew_valley_winter_3", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_WINTER_3, Rarity.EPIC);
    public static final RegistryEntry<Item> STARDEW_VALLEY_WINTER_FESTIVAL = collectionDisc("stardew_valley_winter_festival", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_WINTER_FESTIVAL, Rarity.RARE);
    public static final RegistryEntry<Item> STARDEW_VALLEY_COUNTRY_SHOP = collectionDisc("stardew_valley_country_shop", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_COUNTRY_SHOP, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> STARDEW_VALLEY_CALICO_DESERT = collectionDisc("stardew_valley_calico_desert", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_CALICO_DESERT, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> STARDEW_VALLEY_CRYSTAL_BELLS = collectionDisc("stardew_valley_crystal_bells", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_CRYSTAL_BELLS, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> STARDEW_VALLEY_FLICKER = collectionDisc("stardew_valley_flicker", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_FLICKER, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> STARDEW_VALLEY_DEEP_WOODS = collectionDisc("stardew_valley_deep_woods", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_DEEP_WOODS, Rarity.RARE);
    public static final RegistryEntry<Item> STARDEW_VALLEY_NIGHT_MARKET = collectionDisc("stardew_valley_night_market", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_NIGHT_MARKET, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> STARDEW_VALLEY_SUBMARINE = collectionDisc("stardew_valley_submarine", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_SUBMARINE, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> STARDEW_VALLEY_MOVIE_THEATER = collectionDisc("stardew_valley_movie_theater", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_MOVIE_THEATER, Rarity.RARE);
    public static final RegistryEntry<Item> STARDEW_VALLEY_GINGER_ISLAND = collectionDisc("stardew_valley_ginger_island", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_GINGER_ISLAND, Rarity.EPIC);
    public static final RegistryEntry<Item> STARDEW_VALLEY_LEOS_SONG = collectionDisc("stardew_valley_leos_song", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_LEOS_SONG, Rarity.EPIC);
    public static final RegistryEntry<Item> STARDEW_VALLEY_PROFESSOR_SNAILS_RADIO = collectionDisc("stardew_valley_professor_snails_radio", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_PROFESSOR_SNAILS_RADIO, Rarity.RARE);
    public static final RegistryEntry<Item> STARDEW_VALLEY_SUMMIT_CELEBRATION = collectionDisc("stardew_valley_summit_celebration", "Stardew Valley", ZAMJukeboxSongs.STARDEW_VALLEY_SUMMIT_CELEBRATION, Rarity.EPIC);

    //Undertale (18)
    public static final RegistryEntry<Item> UNDERTALE_CASE = collectionCase("undertale_case");
    public static final RegistryEntry<Item> UNDERTALE_UNDERTALE = collectionDisc("undertale_undertale", "Undertale", ZAMJukeboxSongs.UNDERTALE_UNDERTALE, Rarity.RARE);
    public static final RegistryEntry<Item> UNDERTALE_FALLEN_DOWN = collectionDisc("undertale_fallen_down", "Undertale", ZAMJukeboxSongs.UNDERTALE_FALLEN_DOWN, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> UNDERTALE_RUINS = collectionDisc("undertale_ruins", "Undertale", ZAMJukeboxSongs.UNDERTALE_RUINS, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> UNDERTALE_HOME = collectionDisc("undertale_home", "Undertale", ZAMJukeboxSongs.UNDERTALE_HOME, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> UNDERTALE_HEARTACHE = collectionDisc("undertale_heartache", "Undertale", ZAMJukeboxSongs.UNDERTALE_HEARTACHE, Rarity.EPIC);
    public static final RegistryEntry<Item> UNDERTALE_SANS = collectionDisc("undertale_sans", "Undertale", ZAMJukeboxSongs.UNDERTALE_SANS, Rarity.RARE);
    public static final RegistryEntry<Item> UNDERTALE_SNOWY = collectionDisc("undertale_snowy", "Undertale", ZAMJukeboxSongs.UNDERTALE_SNOWY, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> UNDERTALE_DOGSONG = collectionDisc("undertale_dogsong", "Undertale", ZAMJukeboxSongs.UNDERTALE_DOGSONG, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> UNDERTALE_SHOP = collectionDisc("undertale_shop", "Undertale", ZAMJukeboxSongs.UNDERTALE_SHOP, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> UNDERTALE_BONETROUSLE = collectionDisc("undertale_bonetrousle", "Undertale", ZAMJukeboxSongs.UNDERTALE_BONETROUSLE, Rarity.EPIC);
    public static final RegistryEntry<Item> UNDERTALE_DUMMY = collectionDisc("undertale_dummy", "Undertale", ZAMJukeboxSongs.UNDERTALE_DUMMY, Rarity.RARE);
    public static final RegistryEntry<Item> UNDERTALE_SPEAR_OF_JUSTICE = collectionDisc("undertale_spear_of_justice", "Undertale", ZAMJukeboxSongs.UNDERTALE_SPEAR_OF_JUSTICE, Rarity.EPIC);
    public static final RegistryEntry<Item> UNDERTALE_ANOTHER_MEDIUM = collectionDisc("undertale_another_medium", "Undertale", ZAMJukeboxSongs.UNDERTALE_ANOTHER_MEDIUM, Rarity.UNCOMMON);
    public static final RegistryEntry<Item> UNDERTALE_SPIDER_DANCE = collectionDisc("undertale_spider_dance", "Undertale", ZAMJukeboxSongs.UNDERTALE_SPIDER_DANCE, Rarity.RARE);
    public static final RegistryEntry<Item> UNDERTALE_ITS_RAINING_SOMEWHERE_ELSE = collectionDisc("undertale_its_raining_somewhere_else", "Undertale", ZAMJukeboxSongs.UNDERTALE_ITS_RAINING_SOMEWHERE_ELSE, Rarity.RARE);
    public static final RegistryEntry<Item> UNDERTALE_DEATH_BY_GLAMOUR = collectionDisc("undertale_death_by_glamour", "Undertale", ZAMJukeboxSongs.UNDERTALE_DEATH_BY_GLAMOUR, Rarity.EPIC);
    public static final RegistryEntry<Item> UNDERTALE_ASGORE = collectionDisc("undertale_asgore", "Undertale", ZAMJukeboxSongs.UNDERTALE_ASGORE, Rarity.EPIC);
    public static final RegistryEntry<Item> UNDERTALE_FINALE = collectionDisc("undertale_finale", "Undertale", ZAMJukeboxSongs.UNDERTALE_FINALE, Rarity.EPIC);
    public static final RegistryEntry<Item> UNDERTALE_HOPES_AND_DREAMS = collectionDisc("undertale_hopes_and_dreams", "Undertale", ZAMJukeboxSongs.UNDERTALE_HOPES_AND_DREAMS, Rarity.EPIC);
    public static final RegistryEntry<Item> UNDERTALE_MEGALOVANIA = collectionDisc("undertale_megalovania", "Undertale", ZAMJukeboxSongs.UNDERTALE_MEGALOVANIA, Rarity.EPIC);

    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    public static RegistryEntry<Item> registerItem(String name, Function<Item.Properties, Item> factory) {
        ResourceLocation id = ZAMMod.id(name);
        return Services.PLATFORM.register(BuiltInRegistries.ITEM, id, () -> factory.apply(new Item.Properties()));
    }

    private static RegistryEntry<Item> collectionDisc(String name, String setName, ResourceKey<JukeboxSong> song, Rarity rarity) {
        RegistryEntry<Item> disc = registerItem(name, properties -> new CaseRewardItem(setName, properties.stacksTo(1).jukeboxPlayable(song).rarity(rarity)));
        COLLECTION_DISCS.add(disc);
        return disc;
    }

    public static List<Item> collectionDiscs() {
        return COLLECTION_DISCS.stream().map(RegistryEntry::get).toList();
    }

    private static RegistryEntry<Item> collectionCase(String name) {
        RegistryEntry<Item> caseItem = registerItem(name, properties -> new CaseItem(properties.rarity(Rarity.UNCOMMON)));
        COLLECTION_CASES.add(caseItem);
        return caseItem;
    }

    public static List<Item> collectionCases() {
        return COLLECTION_CASES.stream().map(RegistryEntry::get).toList();
    }

    public static void registerItems() {
        ZAMMod.LOGGER.info("Registering Items for {}", ZAMMod.MOD_ID);
    }
}
