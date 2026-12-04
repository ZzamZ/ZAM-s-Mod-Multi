package net.ron.zam.registry;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Util;
import net.minecraft.world.item.JukeboxSong;
import net.ron.zam.ZAMMod;

public class ZAMJukeboxSongs {

    public static final ResourceKey<JukeboxSong> DOG = create("minecraft_dog");

    //Castle Crashers
    public static final ResourceKey<JukeboxSong> CASTLE_CRASHERS_FOUR_BRAVE_CHAMPS = create("castle_crashers_four_brave_champs");
    public static final ResourceKey<JukeboxSong> CASTLE_CRASHERS_FLUTEY = create("castle_crashers_flutey");
    public static final ResourceKey<JukeboxSong> CASTLE_CRASHERS_SPANISH_WALTZ = create("castle_crashers_spanish_waltz");
    public static final ResourceKey<JukeboxSong> CASTLE_CRASHERS_RACE_AROUND_THE_WORLD = create("castle_crashers_race_around_the_world");
    public static final ResourceKey<JukeboxSong> CASTLE_CRASHERS_JUMPER = create("castle_crashers_jumper");
    public static final ResourceKey<JukeboxSong> CASTLE_CRASHERS_SPACE_PIRATES = create("castle_crashers_space_pirates");
    public static final ResourceKey<JukeboxSong> CASTLE_CRASHERS_THE_SHOW = create("castle_crashers_the_show");
    public static final ResourceKey<JukeboxSong> CASTLE_CRASHERS_DARK_SKIES = create("castle_crashers_dark_skies");
    public static final ResourceKey<JukeboxSong> CASTLE_CRASHERS_RAGE_CHAMPIONS = create("castle_crashers_rage_champions");
    public static final ResourceKey<JukeboxSong> CASTLE_CRASHERS_PLEASE_DONT = create("castle_crashers_please_dont");
    public static final ResourceKey<JukeboxSong> CASTLE_CRASHERS_THE_ABDUCTION = create("castle_crashers_the_abduction");
    public static final ResourceKey<JukeboxSong> CASTLE_CRASHERS_WINTER_BLISS = create("castle_crashers_winter_bliss");
    public static final ResourceKey<JukeboxSong> CASTLE_CRASHERS_SIMPLE_SIGHT = create("castle_crashers_simple_sight");
    public static final ResourceKey<JukeboxSong> CASTLE_CRASHERS_FINAL_CONFRONTATION = create("castle_crashers_final_confrontation");
    public static final ResourceKey<JukeboxSong> CASTLE_CRASHERS_ARCHETYPE = create("castle_crashers_archetype");
    public static final ResourceKey<JukeboxSong> CASTLE_CRASHERS_BATTLEBLOCK = create("castle_crashers_battleblock");
    public static final ResourceKey<JukeboxSong> CASTLE_CRASHERS_BARRACKS_SONG = create("castle_crashers_barracks_song");
    public static final ResourceKey<JukeboxSong> CASTLE_CRASHERS_CHAOZ_JAPAN = create("castle_crashers_chaoz_japan");
    public static final ResourceKey<JukeboxSong> CASTLE_CRASHERS_FLOODED_CASTLE = create("castle_crashers_flooded_castle");

    //Call of Duty Zombies
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_JUGGERNOG = create("cod_zombies_juggernog");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_SPEED_COLA = create("cod_zombies_speed_cola");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_DOUBLE_TAP = create("cod_zombies_double_tap");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_QUICK_REVIVE = create("cod_zombies_quick_revive");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_PHD = create("cod_zombies_phd");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_STAMINUP = create("cod_zombies_staminup");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_DEADSHOT = create("cod_zombies_deadshot");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_MULE_KICK = create("cod_zombies_mule_kick");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_TOMBSTONE = create("cod_zombies_tombstone");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_WHOS_WHO = create("cod_zombies_whos_who");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_VULTURE_AID = create("cod_zombies_vulture_aid");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_WIDOWS_WINE = create("cod_zombies_widows_wine");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_ELEMENTAL_POP = create("cod_zombies_elemental_pop");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_DEATH_PERCEPTION = create("cod_zombies_death_perception");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_MELEE_MACCHIATO = create("cod_zombies_melee_macchiato");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_WISP_TEA = create("cod_zombies_wisp_tea");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_SOE_JUGGERNOG = create("cod_zombies_soe_juggernog");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_SOE_SPEED_COLA = create("cod_zombies_soe_speed_cola");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_SOE_DOUBLE_TAP = create("cod_zombies_soe_double_tap");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_SOE_QUICK_REVIVE = create("cod_zombies_soe_quick_revive");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_SOE_MULE_KICK = create("cod_zombies_soe_mule_kick");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_PACK_A_PUNCH = create("cod_zombies_pack_a_punch");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_FIRE_SALE = create("cod_zombies_fire_sale");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_DAMNED = create("cod_zombies_damned");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_RUSTY_CAGE = create("cod_zombies_rusty_cage");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_SNAKESKIN_BOOTS = create("cod_zombies_snakeskin_boots");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_115 = create("cod_zombies_115");
    public static final ResourceKey<JukeboxSong> COD_ZOMBIES_SHEPHERD_OF_FIRE = create("cod_zombies_shepherd_of_fire");

    //Counter Strike
    public static final ResourceKey<JukeboxSong> COUNTER_STRIKE_GOLD_STEPS = create("counter_strike_gold_steps");
    public static final ResourceKey<JukeboxSong> COUNTER_STRIKE_DASHSTAR = create("counter_strike_dashstar");
    public static final ResourceKey<JukeboxSong> COUNTER_STRIKE_EZ4ENCE = create("counter_strike_ez4ence");
    public static final ResourceKey<JukeboxSong> COUNTER_STRIKE_ULTIMATE = create("counter_strike_ultimate");
    public static final ResourceKey<JukeboxSong> COUNTER_STRIKE_FLASHBANG_DANCE = create("counter_strike_flashbang_dance");
    public static final ResourceKey<JukeboxSong> COUNTER_STRIKE_DIE_FOR_YOU = create("counter_strike_die_for_you");
    public static final ResourceKey<JukeboxSong> COUNTER_STRIKE_GO_THEME = create("counter_strike_go_theme");
    public static final ResourceKey<JukeboxSong> COUNTER_STRIKE_2_THEME = create("counter_strike_2_theme");
    public static final ResourceKey<JukeboxSong> COUNTER_STRIKE_CARAMEL_DANCING = create("counter_strike_caramel_dancing");
    public static final ResourceKey<JukeboxSong> COUNTER_STRIKE_CRAB_RAVE = create("counter_strike_crab_rave");

    //Dragon Ball
    public static final ResourceKey<JukeboxSong> DRAGON_BALL_GATEBREAKER = create("dragon_ball_gatebreaker");
    public static final ResourceKey<JukeboxSong> DRAGON_BALL_DAN_DAN = create("dragon_ball_dan_dan");
    public static final ResourceKey<JukeboxSong> DRAGON_BALL_CHA_LA = create("dragon_ball_cha_la");
    public static final ResourceKey<JukeboxSong> DRAGON_BALL_ULTRA_INSTINCT = create("dragon_ball_ultra_instinct");
    public static final ResourceKey<JukeboxSong> DRAGON_BALL_ULTIMATE_BATTLE = create("dragon_ball_ultimate_battle");
    public static final ResourceKey<JukeboxSong> DRAGON_BALL_BROLY_VS_GOGETA = create("dragon_ball_broly_vs_gogeta");
    public static final ResourceKey<JukeboxSong> DRAGON_BALL_GT_RECAP = create("dragon_ball_gt_recap");
    public static final ResourceKey<JukeboxSong> DRAGON_BALL_THE_DRINK = create("dragon_ball_the_drink");

    //Entertainment
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_GRAVITY_FALLS = create("entertainment_gravity_falls");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_CARS = create("entertainment_cars");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_INCREDIBLES = create("entertainment_incredibles");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_AVENGERS = create("entertainment_avengers");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_LOTR = create("entertainment_lotr");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_POTC = create("entertainment_potc");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_STRANGER_THINGS = create("entertainment_stranger_things");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_INDIANA_JONES = create("entertainment_indiana_jones");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_AOT = create("entertainment_aot");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_ONE_PIECE = create("entertainment_one_piece");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_COWBOY_BEBOP = create("entertainment_cowboy_bebop");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_MINION_MARCH = create("entertainment_minion_march");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_STAR_WARS_DUEL_OF_THE_FATES = create("entertainment_star_wars_duel_of_the_fates");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_STAR_WARS_CANTINA_BAND = create("entertainment_star_wars_cantina_band");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_STAR_WARS_FORCE_MEDLEY = create("entertainment_star_wars_force_medley");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_JURASSIC_PARK = create("entertainment_jurassic_park");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_HARRY_POTTER = create("entertainment_harry_potter");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_HTTYD = create("entertainment_httyd");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_INTERSTELLAR = create("entertainment_interstellar");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_JJK = create("entertainment_jjk");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_DEMON_SLAYER = create("entertainment_demon_slayer");
    public static final ResourceKey<JukeboxSong> ENTERTAINMENT_ARCANE = create("entertainment_arcane");

    //Gaming
    public static final ResourceKey<JukeboxSong> GAMING_WELCOME_TO_SNAXBURG = create("gaming_welcome_to_snaxburg");
    public static final ResourceKey<JukeboxSong> GAMING_TETRIS = create("gaming_tetris");
    public static final ResourceKey<JukeboxSong> GAMING_SKYRIM = create("gaming_skyrim");
    public static final ResourceKey<JukeboxSong> GAMING_RUNESCAPE = create("gaming_runescape");
    public static final ResourceKey<JukeboxSong> GAMING_REPO = create("gaming_repo");
    public static final ResourceKey<JukeboxSong> GAMING_RDR2_TRAIN_HEIST = create("gaming_rdr2_train_heist");
    public static final ResourceKey<JukeboxSong> GAMING_RDR2_HOUSE_SONG = create("gaming_rdr2_house_song");
    public static final ResourceKey<JukeboxSong> GAMING_RDR2_A_QUIET_TIME = create("gaming_rdr2_a_quiet_time");
    public static final ResourceKey<JukeboxSong> GAMING_DEADLOCK = create("gaming_deadlock");
    public static final ResourceKey<JukeboxSong> GAMING_PVZ = create("gaming_pvz");
    public static final ResourceKey<JukeboxSong> GAMING_PIZZA_TIME = create("gaming_pizza_time");
    public static final ResourceKey<JukeboxSong> GAMING_FORTNITE = create("gaming_fortnite");
    public static final ResourceKey<JukeboxSong> GAMING_DOOM = create("gaming_doom");
    public static final ResourceKey<JukeboxSong> GAMING_CASTLEVANIA = create("gaming_castlevania");
    public static final ResourceKey<JukeboxSong> GAMING_CELESTE = create("gaming_celeste");
    public static final ResourceKey<JukeboxSong> GAMING_BLOONS = create("gaming_bloons");
    public static final ResourceKey<JukeboxSong> GAMING_BALATRO = create("gaming_balatro");
    public static final ResourceKey<JukeboxSong> GAMING_JERMA = create("gaming_jerma");
    public static final ResourceKey<JukeboxSong> GAMING_CLASH = create("gaming_clash");
    public static final ResourceKey<JukeboxSong> GAMING_FNAF = create("gaming_fnaf");
    public static final ResourceKey<JukeboxSong> GAMING_JETPACK_JOYRIDE = create("gaming_jetpack_joyride");
    public static final ResourceKey<JukeboxSong> GAMING_DESTINY = create("gaming_destiny");
    public static final ResourceKey<JukeboxSong> GAMING_THIS_IS_FNAF = create("gaming_this_is_fnaf");

    //Halo
    public static final ResourceKey<JukeboxSong> HALO_OVERTURE = create("halo_overture");
    public static final ResourceKey<JukeboxSong> HALO_MAIN_THEME = create("halo_main_theme");
    public static final ResourceKey<JukeboxSong> HALO_ONE_FINAL_EFFORT = create("halo_one_final_effort");
    public static final ResourceKey<JukeboxSong> HALO_WARTHOG_RUN = create("halo_warthog_run");
    public static final ResourceKey<JukeboxSong> HALO_TO_GALAXY = create("halo_to_galaxy");
    public static final ResourceKey<JukeboxSong> HALO_FLOOD_THEME = create("halo_flood_theme");
    public static final ResourceKey<JukeboxSong> HALO_COVENANT_DANCE = create("halo_covenant_dance");
    public static final ResourceKey<JukeboxSong> HALO_PERIL = create("halo_peril");

    //Holiday
    public static final ResourceKey<JukeboxSong> HOLIDAY_MARIAH_CAREY = create("holiday_mariah_carey");
    public static final ResourceKey<JukeboxSong> HOLIDAY_LAST_CHRISTMAS = create("holiday_last_christmas");
    public static final ResourceKey<JukeboxSong> HOLIDAY_FELIZ_NAVIDAD = create("holiday_feliz_navidad");
    public static final ResourceKey<JukeboxSong> HOLIDAY_WHITE_CHRISTMAS = create("holiday_white_christmas");
    public static final ResourceKey<JukeboxSong> HOLIDAY_JINGLE_BELL_ROCK = create("holiday_jingle_bell_rock");
    public static final ResourceKey<JukeboxSong> HOLIDAY_ROCKIN_AROUND_THE_CHRISTMAS_TREE = create("holiday_rockin_around_the_christmas_tree");
    public static final ResourceKey<JukeboxSong> HOLIDAY_THE_CHRISTMAS_SONG = create("holiday_the_christmas_song");
    public static final ResourceKey<JukeboxSong> HOLIDAY_WONDERFUL_TIME_OF_THE_YEAR = create("holiday_wonderful_time_of_the_year");
    public static final ResourceKey<JukeboxSong> HOLIDAY_HEAVY_METAL_CHRISTMAS = create("holiday_heavy_metal_christmas");

    //Hunter X Hunter
    public static final ResourceKey<JukeboxSong> HXH_HUNTING_FOR_YOUR_DREAM = create("hxh_hunting_for_your_dream");
    public static final ResourceKey<JukeboxSong> HXH_ALL_I_NEED_IS_MONEY = create("hxh_all_i_need_is_money");
    public static final ResourceKey<JukeboxSong> HXH_DEPARTURE = create("hxh_departure");
    public static final ResourceKey<JukeboxSong> HXH_HYORI_ITTAI = create("hxh_hyori_ittai");
    public static final ResourceKey<JukeboxSong> HXH_FROM_WHALE_ISLAND = create("hxh_from_whale_island");
    public static final ResourceKey<JukeboxSong> HXH_HISOKA_THEME = create("hxh_hisoka_theme");
    public static final ResourceKey<JukeboxSong> HXH_WORLD_OF_ADVENTURES = create("hxh_world_of_adventures");
    public static final ResourceKey<JukeboxSong> HXH_BOYS_BE_COURAGEOUS = create("hxh_boys_be_courageous");

    //Minecraft
    public static final ResourceKey<JukeboxSong> MINECRAFT_SUBWOOFER_LULLABY = create("minecraft_subwoofer_lullaby");
    public static final ResourceKey<JukeboxSong> MINECRAFT_HAGGSTROM = create("minecraft_haggstrom");
    public static final ResourceKey<JukeboxSong> MINECRAFT_MINECRAFT = create("minecraft_minecraft");
    public static final ResourceKey<JukeboxSong> MINECRAFT_MICE_ON_VENUS = create("minecraft_mice_on_venus");
    public static final ResourceKey<JukeboxSong> MINECRAFT_SWEDEN = create("minecraft_sweden");
    public static final ResourceKey<JukeboxSong> MINECRAFT_ARIA_MATH = create("minecraft_aria_math");
    public static final ResourceKey<JukeboxSong> MINECRAFT_HALLAND = create("minecraft_halland");
    public static final ResourceKey<JukeboxSong> MINECRAFT_DALARNA = create("minecraft_dalarna");

    //Spongebob
    public static final ResourceKey<JukeboxSong> SPONGEBOB_KRUSTY_KRAB = create("spongebob_krusty_krab");
    public static final ResourceKey<JukeboxSong> SPONGEBOB_THE_LINEMAN = create("spongebob_the_lineman");
    public static final ResourceKey<JukeboxSong> SPONGEBOB_PUKA_A = create("spongebob_puka_a");
    public static final ResourceKey<JukeboxSong> SPONGEBOB_AWARD_WINNERS_A = create("spongebob_award_winners_a");
    public static final ResourceKey<JukeboxSong> SPONGEBOB_ANDY_ANNORAK = create("spongebob_andy_annorak");
    public static final ResourceKey<JukeboxSong> SPONGEBOB_SWEET_VICTORY = create("spongebob_sweet_victory");
    public static final ResourceKey<JukeboxSong> SPONGEBOB_JELLYFISH_JAM = create("spongebob_jellyfish_jam");
    public static final ResourceKey<JukeboxSong> SPONGEBOB_THE_RAKE = create("spongebob_the_rake");
    public static final ResourceKey<JukeboxSong> SPONGEBOB_HAWAIIAN_TRAIN = create("spongebob_hawaiian_train");
    public static final ResourceKey<JukeboxSong> SPONGEBOB_GARYS_SONG = create("spongebob_garys_song");
    public static final ResourceKey<JukeboxSong> SPONGEBOB_CHILL_OUT = create("spongebob_chill_out");
    public static final ResourceKey<JukeboxSong> SPONGEBOB_MAUI_BEACH = create("spongebob_maui_beach");
    public static final ResourceKey<JukeboxSong> SPONGEBOB_ME_FOR_YOU = create("spongebob_me_for_you");
    public static final ResourceKey<JukeboxSong> SPONGEBOB_SURF_BUGGY = create("spongebob_surf_buggy");
    public static final ResourceKey<JukeboxSong> SPONGEBOB_DRUNKEN_SAILOR = create("spongebob_drunken_sailor");
    public static final ResourceKey<JukeboxSong> SPONGEBOB_CHA_CHA_NOVA = create("spongebob_cha_cha_nova");
    public static final ResourceKey<JukeboxSong> SPONGEBOB_KELPY_G = create("spongebob_kelpy_g");
    public static final ResourceKey<JukeboxSong> SPONGEBOB_THEME_SONG = create("spongebob_theme_song");
    public static final ResourceKey<JukeboxSong> SPONGEBOB_CHRISTMAS = create("spongebob_christmas");

    //Stardew Valley
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_OVERTURE = create("stardew_valley_overture");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_SPRING = create("stardew_valley_spring");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_SPRING_2 = create("stardew_valley_spring_2");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_SPRING_3 = create("stardew_valley_spring_3");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_PELICAN_TOWN = create("stardew_valley_pelican_town");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_DISTANT_BANJO = create("stardew_valley_distant_banjo");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_SUMMER = create("stardew_valley_summer");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_SUMMER_2 = create("stardew_valley_summer_2");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_SUMMER_3 = create("stardew_valley_summer_3");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_ADVENTURE_GUILD = create("stardew_valley_adventure_guild");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_STARDROP_SALOON = create("stardew_valley_stardrop_saloon");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_LUAU_FESTIVAL = create("stardew_valley_luau_festival");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_MOONLIGHT_JELLYFISH = create("stardew_valley_moonlight_jellyfish");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_FALL = create("stardew_valley_fall");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_FALL_2 = create("stardew_valley_fall_2");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_FALL_3 = create("stardew_valley_fall_3");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_LIBRARY = create("stardew_valley_library");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_FAIR = create("stardew_valley_fair");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_SPIRITS_EVE = create("stardew_valley_spirits_eve");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_WINTER = create("stardew_valley_winter");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_WINTER_2 = create("stardew_valley_winter_2");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_WINTER_3 = create("stardew_valley_winter_3");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_WINTER_FESTIVAL = create("stardew_valley_winter_festival");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_COUNTRY_SHOP = create("stardew_valley_country_shop");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_CALICO_DESERT = create("stardew_valley_calico_desert");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_CRYSTAL_BELLS = create("stardew_valley_crystal_bells");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_FLICKER = create("stardew_valley_flicker");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_DEEP_WOODS = create("stardew_valley_deep_woods");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_NIGHT_MARKET = create("stardew_valley_night_market");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_SUBMARINE = create("stardew_valley_submarine");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_MOVIE_THEATER = create("stardew_valley_movie_theater");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_GINGER_ISLAND = create("stardew_valley_ginger_island");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_LEOS_SONG = create("stardew_valley_leos_song");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_SUMMIT_CELEBRATION = create("stardew_valley_summit_celebration");
    public static final ResourceKey<JukeboxSong> STARDEW_VALLEY_PROFESSOR_SNAILS_RADIO = create("stardew_valley_professor_snails_radio");

    //Undertale
    public static final ResourceKey<JukeboxSong> UNDERTALE_UNDERTALE = create("undertale_undertale");
    public static final ResourceKey<JukeboxSong> UNDERTALE_FALLEN_DOWN = create("undertale_fallen_down");
    public static final ResourceKey<JukeboxSong> UNDERTALE_RUINS = create("undertale_ruins");
    public static final ResourceKey<JukeboxSong> UNDERTALE_HOME = create("undertale_home");
    public static final ResourceKey<JukeboxSong> UNDERTALE_HEARTACHE = create("undertale_heartache");
    public static final ResourceKey<JukeboxSong> UNDERTALE_SANS = create("undertale_sans");
    public static final ResourceKey<JukeboxSong> UNDERTALE_SNOWY = create("undertale_snowy");
    public static final ResourceKey<JukeboxSong> UNDERTALE_DOGSONG = create("undertale_dogsong");
    public static final ResourceKey<JukeboxSong> UNDERTALE_SHOP = create("undertale_shop");
    public static final ResourceKey<JukeboxSong> UNDERTALE_BONETROUSLE = create("undertale_bonetrousle");
    public static final ResourceKey<JukeboxSong> UNDERTALE_DUMMY = create("undertale_dummy");
    public static final ResourceKey<JukeboxSong> UNDERTALE_SPEAR_OF_JUSTICE = create("undertale_spear_of_justice");
    public static final ResourceKey<JukeboxSong> UNDERTALE_ANOTHER_MEDIUM = create("undertale_another_medium");
    public static final ResourceKey<JukeboxSong> UNDERTALE_SPIDER_DANCE = create("undertale_spider_dance");
    public static final ResourceKey<JukeboxSong> UNDERTALE_ITS_RAINING_SOMEWHERE_ELSE = create("undertale_its_raining_somewhere_else");
    public static final ResourceKey<JukeboxSong> UNDERTALE_DEATH_BY_GLAMOUR = create("undertale_death_by_glamour");
    public static final ResourceKey<JukeboxSong> UNDERTALE_ASGORE = create("undertale_asgore");
    public static final ResourceKey<JukeboxSong> UNDERTALE_FINALE = create("undertale_finale");
    public static final ResourceKey<JukeboxSong> UNDERTALE_HOPES_AND_DREAMS = create("undertale_hopes_and_dreams");
    public static final ResourceKey<JukeboxSong> UNDERTALE_MEGALOVANIA = create("undertale_megalovania");

    public static void bootstrap(BootstrapContext<JukeboxSong> context) {
        register(context, DOG, ZAMSounds.MUSIC_DISC_DOG.get(), 145, 6);

        //Castle Crashers
        register(context, CASTLE_CRASHERS_FOUR_BRAVE_CHAMPS, ZAMSounds.CASTLE_CRASHERS_FOUR_BRAVE_CHAMPS.get(), 170, 1);
        register(context, CASTLE_CRASHERS_FLUTEY, ZAMSounds.CASTLE_CRASHERS_FLUTEY.get(), 76, 1);
        register(context, CASTLE_CRASHERS_SPANISH_WALTZ, ZAMSounds.CASTLE_CRASHERS_SPANISH_WALTZ.get(), 91, 1);
        register(context, CASTLE_CRASHERS_RACE_AROUND_THE_WORLD, ZAMSounds.CASTLE_CRASHERS_RACE_AROUND_THE_WORLD.get(), 66, 1);
        register(context, CASTLE_CRASHERS_JUMPER, ZAMSounds.CASTLE_CRASHERS_JUMPER.get(), 100, 1);
        register(context, CASTLE_CRASHERS_SPACE_PIRATES, ZAMSounds.CASTLE_CRASHERS_SPACE_PIRATES.get(), 167, 1);
        register(context, CASTLE_CRASHERS_THE_SHOW, ZAMSounds.CASTLE_CRASHERS_THE_SHOW.get(), 171, 1);
        register(context, CASTLE_CRASHERS_DARK_SKIES, ZAMSounds.CASTLE_CRASHERS_DARK_SKIES.get(), 208, 1);
        register(context, CASTLE_CRASHERS_RAGE_CHAMPIONS, ZAMSounds.CASTLE_CRASHERS_RAGE_CHAMPIONS.get(), 151, 1);
        register(context, CASTLE_CRASHERS_PLEASE_DONT, ZAMSounds.CASTLE_CRASHERS_PLEASE_DONT.get(), 210, 1);
        register(context, CASTLE_CRASHERS_WINTER_BLISS, ZAMSounds.CASTLE_CRASHERS_WINTER_BLISS.get(), 185, 1);
        register(context, CASTLE_CRASHERS_SIMPLE_SIGHT, ZAMSounds.CASTLE_CRASHERS_SIMPLE_SIGHT.get(), 211, 1);
        register(context, CASTLE_CRASHERS_FINAL_CONFRONTATION, ZAMSounds.CASTLE_CRASHERS_FINAL_CONFRONTATION.get(), 134, 1);
        register(context, CASTLE_CRASHERS_ARCHETYPE, ZAMSounds.CASTLE_CRASHERS_ARCHETYPE.get(), 242, 1);
        register(context, CASTLE_CRASHERS_BATTLEBLOCK, ZAMSounds.CASTLE_CRASHERS_BATTLEBLOCK.get(), 240, 1);
        register(context, CASTLE_CRASHERS_THE_ABDUCTION, ZAMSounds.CASTLE_CRASHERS_THE_ABDUCTION.get(), 170, 1);
        register(context, CASTLE_CRASHERS_BARRACKS_SONG, ZAMSounds.CASTLE_CRASHERS_BARRACKS_SONG.get(), 139, 1);
        register(context, CASTLE_CRASHERS_CHAOZ_JAPAN, ZAMSounds.CASTLE_CRASHERS_CHAOZ_JAPAN.get(), 91, 1);
        register(context, CASTLE_CRASHERS_FLOODED_CASTLE, ZAMSounds.CASTLE_CRASHERS_FLOODED_CASTLE.get(), 117, 1);

        //Call of Duty Zombies
        register(context, COD_ZOMBIES_JUGGERNOG, ZAMSounds.COD_ZOMBIES_JUGGERNOG.get(), 29, 2);
        register(context, COD_ZOMBIES_SPEED_COLA, ZAMSounds.COD_ZOMBIES_SPEED_COLA.get(), 30, 2);
        register(context, COD_ZOMBIES_DOUBLE_TAP, ZAMSounds.COD_ZOMBIES_DOUBLE_TAP.get(), 35, 2);
        register(context, COD_ZOMBIES_QUICK_REVIVE, ZAMSounds.COD_ZOMBIES_QUICK_REVIVE.get(), 27, 2);
        register(context, COD_ZOMBIES_PHD, ZAMSounds.COD_ZOMBIES_PHD.get(), 69, 2);
        register(context, COD_ZOMBIES_STAMINUP, ZAMSounds.COD_ZOMBIES_STAMINUP.get(), 59, 2);
        register(context, COD_ZOMBIES_DEADSHOT, ZAMSounds.COD_ZOMBIES_DEADSHOT.get(), 62, 2);
        register(context, COD_ZOMBIES_MULE_KICK, ZAMSounds.COD_ZOMBIES_MULE_KICK.get(), 60, 2);
        register(context, COD_ZOMBIES_TOMBSTONE, ZAMSounds.COD_ZOMBIES_TOMBSTONE.get(), 68, 2);
        register(context, COD_ZOMBIES_WHOS_WHO, ZAMSounds.COD_ZOMBIES_WHOS_WHO.get(), 63, 2);
        register(context, COD_ZOMBIES_VULTURE_AID, ZAMSounds.COD_ZOMBIES_VULTURE_AID.get(), 68, 2);
        register(context, COD_ZOMBIES_WIDOWS_WINE, ZAMSounds.COD_ZOMBIES_WIDOWS_WINE.get(), 45, 2);
        register(context, COD_ZOMBIES_ELEMENTAL_POP, ZAMSounds.COD_ZOMBIES_ELEMENTAL_POP.get(), 85, 2);
        register(context, COD_ZOMBIES_DEATH_PERCEPTION, ZAMSounds.COD_ZOMBIES_DEATH_PERCEPTION.get(), 89, 2);
        register(context, COD_ZOMBIES_MELEE_MACCHIATO, ZAMSounds.COD_ZOMBIES_MELEE_MACCHIATO.get(), 107, 2);
        register(context, COD_ZOMBIES_WISP_TEA, ZAMSounds.COD_ZOMBIES_WISP_TEA.get(), 60, 2);
        register(context, COD_ZOMBIES_SOE_JUGGERNOG, ZAMSounds.COD_ZOMBIES_SOE_JUGGERNOG.get(), 21, 2);
        register(context, COD_ZOMBIES_SOE_SPEED_COLA, ZAMSounds.COD_ZOMBIES_SOE_SPEED_COLA.get(), 34, 2);
        register(context, COD_ZOMBIES_SOE_DOUBLE_TAP, ZAMSounds.COD_ZOMBIES_SOE_DOUBLE_TAP.get(), 51, 2);
        register(context, COD_ZOMBIES_SOE_QUICK_REVIVE, ZAMSounds.COD_ZOMBIES_SOE_QUICK_REVIVE.get(), 38, 2);
        register(context, COD_ZOMBIES_SOE_MULE_KICK, ZAMSounds.COD_ZOMBIES_SOE_MULE_KICK.get(), 37, 2);
        register(context, COD_ZOMBIES_PACK_A_PUNCH, ZAMSounds.COD_ZOMBIES_PACK_A_PUNCH.get(), 132, 2);
        register(context, COD_ZOMBIES_FIRE_SALE, ZAMSounds.COD_ZOMBIES_FIRE_SALE.get(), 76, 2);
        register(context, COD_ZOMBIES_DAMNED, ZAMSounds.COD_ZOMBIES_DAMNED.get(), 98, 2);
        register(context, COD_ZOMBIES_RUSTY_CAGE, ZAMSounds.COD_ZOMBIES_RUSTY_CAGE.get(), 174, 2);
        register(context, COD_ZOMBIES_SNAKESKIN_BOOTS, ZAMSounds.COD_ZOMBIES_SNAKESKIN_BOOTS.get(), 181, 2);
        register(context, COD_ZOMBIES_115, ZAMSounds.COD_ZOMBIES_115.get(), 228, 2);
        register(context, COD_ZOMBIES_SHEPHERD_OF_FIRE, ZAMSounds.COD_ZOMBIES_SHEPHERD_OF_FIRE.get(), 452, 2);

        //Counter Strike
        register(context, COUNTER_STRIKE_GOLD_STEPS, ZAMSounds.COUNTER_STRIKE_GOLD_STEPS.get(), 193, 3);
        register(context, COUNTER_STRIKE_DASHSTAR, ZAMSounds.COUNTER_STRIKE_DASHSTAR.get(), 197, 3);
        register(context, COUNTER_STRIKE_EZ4ENCE, ZAMSounds.COUNTER_STRIKE_EZ4ENCE.get(), 155, 3);
        register(context, COUNTER_STRIKE_ULTIMATE, ZAMSounds.COUNTER_STRIKE_ULTIMATE.get(), 190, 3);
        register(context, COUNTER_STRIKE_FLASHBANG_DANCE, ZAMSounds.COUNTER_STRIKE_FLASHBANG_DANCE.get(), 157, 3);
        register(context, COUNTER_STRIKE_DIE_FOR_YOU, ZAMSounds.COUNTER_STRIKE_DIE_FOR_YOU.get(), 218, 3);
        register(context, COUNTER_STRIKE_GO_THEME, ZAMSounds.COUNTER_STRIKE_GO_THEME.get(), 128, 3);
        register(context, COUNTER_STRIKE_2_THEME, ZAMSounds.COUNTER_STRIKE_2_THEME.get(), 209, 3);
        register(context, COUNTER_STRIKE_CARAMEL_DANCING, ZAMSounds.COUNTER_STRIKE_CARAMEL_DANCING.get(), 178, 3);
        register(context, COUNTER_STRIKE_CRAB_RAVE, ZAMSounds.COUNTER_STRIKE_CRAB_RAVE.get(), 165, 3);

        //Dragon Ball
        register(context, DRAGON_BALL_GATEBREAKER, ZAMSounds.DRAGON_BALL_GATEBREAKER.get(), 106, 5);
        register(context, DRAGON_BALL_DAN_DAN, ZAMSounds.DRAGON_BALL_DAN_DAN.get(), 214, 5);
        register(context, DRAGON_BALL_CHA_LA, ZAMSounds.DRAGON_BALL_CHA_LA.get(), 199, 5);
        register(context, DRAGON_BALL_ULTRA_INSTINCT, ZAMSounds.DRAGON_BALL_ULTRA_INSTINCT.get(), 167, 5);
        register(context, DRAGON_BALL_ULTIMATE_BATTLE, ZAMSounds.DRAGON_BALL_ULTIMATE_BATTLE.get(), 240, 5);
        register(context, DRAGON_BALL_BROLY_VS_GOGETA, ZAMSounds.DRAGON_BALL_BROLY_VS_GOGETA.get(), 238, 5);
        register(context, DRAGON_BALL_GT_RECAP, ZAMSounds.DRAGON_BALL_GT_RECAP.get(), 91, 5);
        register(context, DRAGON_BALL_THE_DRINK, ZAMSounds.DRAGON_BALL_THE_DRINK.get(), 134, 5);

        //Entertainment
        register(context, ENTERTAINMENT_GRAVITY_FALLS, ZAMSounds.ENTERTAINMENT_GRAVITY_FALLS.get(), 41, 1);
        register(context, ENTERTAINMENT_CARS, ZAMSounds.ENTERTAINMENT_CARS.get(), 275, 1);
        register(context, ENTERTAINMENT_INCREDIBLES, ZAMSounds.ENTERTAINMENT_INCREDIBLES.get(), 84, 1);
        register(context, ENTERTAINMENT_AVENGERS, ZAMSounds.ENTERTAINMENT_AVENGERS.get(), 120, 1);
        register(context, ENTERTAINMENT_LOTR, ZAMSounds.ENTERTAINMENT_LOTR.get(), 175, 1);
        register(context, ENTERTAINMENT_POTC, ZAMSounds.ENTERTAINMENT_POTC.get(), 90, 1);
        register(context, ENTERTAINMENT_STRANGER_THINGS, ZAMSounds.ENTERTAINMENT_STRANGER_THINGS.get(), 53, 1);
        register(context, ENTERTAINMENT_INDIANA_JONES, ZAMSounds.ENTERTAINMENT_INDIANA_JONES.get(), 305, 1);
        register(context, ENTERTAINMENT_AOT, ZAMSounds.ENTERTAINMENT_AOT.get(), 90, 1);
        register(context, ENTERTAINMENT_ONE_PIECE, ZAMSounds.ENTERTAINMENT_ONE_PIECE.get(), 116, 1);
        register(context, ENTERTAINMENT_COWBOY_BEBOP, ZAMSounds.ENTERTAINMENT_COWBOY_BEBOP.get(), 210, 1);
        register(context, ENTERTAINMENT_MINION_MARCH, ZAMSounds.ENTERTAINMENT_MINION_MARCH.get(), 81, 1);
        register(context, ENTERTAINMENT_STAR_WARS_DUEL_OF_THE_FATES, ZAMSounds.ENTERTAINMENT_STAR_WARS_DUEL_OF_THE_FATES.get(), 254, 1);
        register(context, ENTERTAINMENT_STAR_WARS_CANTINA_BAND, ZAMSounds.ENTERTAINMENT_STAR_WARS_CANTINA_BAND.get(), 164, 1);
        register(context, ENTERTAINMENT_STAR_WARS_FORCE_MEDLEY, ZAMSounds.ENTERTAINMENT_STAR_WARS_FORCE_MEDLEY.get(), 48, 1);
        register(context, ENTERTAINMENT_JURASSIC_PARK, ZAMSounds.ENTERTAINMENT_JURASSIC_PARK.get(), 207, 1);
        register(context, ENTERTAINMENT_HARRY_POTTER, ZAMSounds.ENTERTAINMENT_HARRY_POTTER.get(), 309, 1);
        register(context, ENTERTAINMENT_HTTYD, ZAMSounds.ENTERTAINMENT_HTTYD.get(), 156, 1);
        register(context, ENTERTAINMENT_INTERSTELLAR, ZAMSounds.ENTERTAINMENT_INTERSTELLAR.get(), 244, 1);
        register(context, ENTERTAINMENT_JJK, ZAMSounds.ENTERTAINMENT_JJK.get(), 90, 1);
        register(context, ENTERTAINMENT_DEMON_SLAYER, ZAMSounds.ENTERTAINMENT_DEMON_SLAYER.get(), 184, 1);
        register(context, ENTERTAINMENT_ARCANE, ZAMSounds.ENTERTAINMENT_ARCANE.get(), 148, 1);

        //Gaming
        register(context, GAMING_WELCOME_TO_SNAXBURG, ZAMSounds.GAMING_WELCOME_TO_SNAXBURG.get(), 139, 1);
        register(context, GAMING_TETRIS, ZAMSounds.GAMING_TETRIS.get(), 83, 1);
        register(context, GAMING_SKYRIM, ZAMSounds.GAMING_SKYRIM.get(), 103, 1);
        register(context, GAMING_RUNESCAPE, ZAMSounds.GAMING_RUNESCAPE.get(), 127, 1);
        register(context, GAMING_REPO, ZAMSounds.GAMING_REPO.get(), 41, 1);
        register(context, GAMING_RDR2_TRAIN_HEIST, ZAMSounds.GAMING_RDR2_TRAIN_HEIST.get(), 173, 1);
        register(context, GAMING_RDR2_HOUSE_SONG, ZAMSounds.GAMING_RDR2_HOUSE_SONG.get(), 191, 1);
        register(context, GAMING_RDR2_A_QUIET_TIME, ZAMSounds.GAMING_RDR2_A_QUIET_TIME.get(), 323, 1);
        register(context, GAMING_DEADLOCK, ZAMSounds.GAMING_DEADLOCK.get(), 224, 1);
        register(context, GAMING_PVZ, ZAMSounds.GAMING_PVZ.get(), 107, 1);
        register(context, GAMING_PIZZA_TIME, ZAMSounds.GAMING_PIZZA_TIME.get(), 232, 1);
        register(context, GAMING_FORTNITE, ZAMSounds.GAMING_FORTNITE.get(), 192, 1);
        register(context, GAMING_DOOM, ZAMSounds.GAMING_DOOM.get(), 210, 1);
        register(context, GAMING_CASTLEVANIA, ZAMSounds.GAMING_CASTLEVANIA.get(), 190, 1);
        register(context, GAMING_CELESTE, ZAMSounds.GAMING_CELESTE.get(), 578, 1);
        register(context, GAMING_BLOONS, ZAMSounds.GAMING_BLOONS.get(), 244, 1);
        register(context, GAMING_BALATRO, ZAMSounds.GAMING_BALATRO.get(), 241, 1);
        register(context, GAMING_JERMA, ZAMSounds.GAMING_JERMA.get(), 128, 1);
        register(context, GAMING_CLASH, ZAMSounds.GAMING_CLASH.get(), 319, 1);
        register(context, GAMING_FNAF, ZAMSounds.GAMING_FNAF.get(), 151, 1);
        register(context, GAMING_JETPACK_JOYRIDE, ZAMSounds.GAMING_JETPACK_JOYRIDE.get(), 137, 1);
        register(context, GAMING_DESTINY, ZAMSounds.GAMING_DESTINY.get(), 204, 1);
        register(context, GAMING_THIS_IS_FNAF, ZAMSounds.GAMING_THIS_IS_FNAF.get(), 204, 1);

        //Halo
        register(context, HALO_OVERTURE, ZAMSounds.HALO_OVERTURE.get(), 287, 8);
        register(context, HALO_MAIN_THEME, ZAMSounds.HALO_MAIN_THEME.get(), 181, 8);
        register(context, HALO_ONE_FINAL_EFFORT, ZAMSounds.HALO_ONE_FINAL_EFFORT.get(), 189, 8);
        register(context, HALO_WARTHOG_RUN, ZAMSounds.HALO_WARTHOG_RUN.get(), 500, 8);
        register(context, HALO_TO_GALAXY, ZAMSounds.HALO_TO_GALAXY.get(), 297, 8);
        register(context, HALO_FLOOD_THEME, ZAMSounds.HALO_FLOOD_THEME.get(), 88, 8);
        register(context, HALO_COVENANT_DANCE, ZAMSounds.HALO_COVENANT_DANCE.get(), 117, 8);
        register(context, HALO_PERIL, ZAMSounds.HALO_PERIL.get(), 166, 8);

        //Holiday
        register(context, HOLIDAY_MARIAH_CAREY, ZAMSounds.HOLIDAY_MARIAH_CAREY.get(), 241, 10);
        register(context, HOLIDAY_LAST_CHRISTMAS, ZAMSounds.HOLIDAY_LAST_CHRISTMAS.get(), 263, 10);
        register(context, HOLIDAY_FELIZ_NAVIDAD, ZAMSounds.HOLIDAY_FELIZ_NAVIDAD.get(), 181, 10);
        register(context, HOLIDAY_WHITE_CHRISTMAS, ZAMSounds.HOLIDAY_WHITE_CHRISTMAS.get(), 184, 10);
        register(context, HOLIDAY_JINGLE_BELL_ROCK, ZAMSounds.HOLIDAY_JINGLE_BELL_ROCK.get(), 130, 10);
        register(context, HOLIDAY_ROCKIN_AROUND_THE_CHRISTMAS_TREE, ZAMSounds.HOLIDAY_ROCKIN_AROUND_THE_CHRISTMAS_TREE.get(), 128, 10);
        register(context, HOLIDAY_THE_CHRISTMAS_SONG, ZAMSounds.HOLIDAY_THE_CHRISTMAS_SONG.get(), 195, 10);
        register(context, HOLIDAY_WONDERFUL_TIME_OF_THE_YEAR, ZAMSounds.HOLIDAY_WONDERFUL_TIME_OF_THE_YEAR.get(), 145, 10);
        register(context, HOLIDAY_HEAVY_METAL_CHRISTMAS, ZAMSounds.HOLIDAY_HEAVY_METAL_CHRISTMAS.get(), 314, 10);

        //Hunter X Hunter
        register(context, HXH_HUNTING_FOR_YOUR_DREAM, ZAMSounds.HXH_HUNTING_FOR_YOUR_DREAM.get(), 81, 12);
        register(context, HXH_ALL_I_NEED_IS_MONEY, ZAMSounds.HXH_ALL_I_NEED_IS_MONEY.get(), 91, 12);
        register(context, HXH_DEPARTURE, ZAMSounds.HXH_DEPARTURE.get(), 84, 2);
        register(context, HXH_HYORI_ITTAI, ZAMSounds.HXH_HYORI_ITTAI.get(), 91, 2);
        register(context, HXH_FROM_WHALE_ISLAND, ZAMSounds.HXH_FROM_WHALE_ISLAND.get(),121, 12);
        register(context, HXH_HISOKA_THEME, ZAMSounds.HXH_HISOKA_THEME.get(), 70, 2);
        register(context, HXH_WORLD_OF_ADVENTURES, ZAMSounds.HXH_WORLD_OF_ADVENTURES.get(), 161, 12);
        register(context, HXH_BOYS_BE_COURAGEOUS, ZAMSounds.HXH_BOYS_BE_COURAGEOUS.get(), 70, 12);

        //Minecraft
        register(context, MINECRAFT_SUBWOOFER_LULLABY, ZAMSounds.MINECRAFT_SUBWOOFER_LULLABY.get(), 209, 5);
        register(context, MINECRAFT_HAGGSTROM, ZAMSounds.MINECRAFT_HAGGSTROM.get(), 191, 2);
        register(context, MINECRAFT_MINECRAFT, ZAMSounds.MINECRAFT_MINECRAFT.get(), 260, 1);
        register(context, MINECRAFT_MICE_ON_VENUS, ZAMSounds.MINECRAFT_MICE_ON_VENUS.get(), 145, 6);
        register(context, MINECRAFT_SWEDEN, ZAMSounds.MINECRAFT_SWEDEN.get(), 229, 7);
        register(context, MINECRAFT_ARIA_MATH, ZAMSounds.MINECRAFT_ARIA_MATH.get(), 310, 8);
        register(context, MINECRAFT_HALLAND, ZAMSounds.MINECRAFT_HALLAND.get(), 296, 3);
        register(context, MINECRAFT_DALARNA, ZAMSounds.MINECRAFT_DALARNA.get(), 212, 4);

        //Spongebob
        register(context, SPONGEBOB_KRUSTY_KRAB, ZAMSounds.SPONGEBOB_KRUSTY_KRAB.get(), 147, 6);
        register(context, SPONGEBOB_THE_LINEMAN, ZAMSounds.SPONGEBOB_THE_LINEMAN.get(), 156, 6);
        register(context, SPONGEBOB_PUKA_A, ZAMSounds.SPONGEBOB_PUKA_A.get(), 71, 6);
        register(context, SPONGEBOB_AWARD_WINNERS_A, ZAMSounds.SPONGEBOB_AWARD_WINNERS_A.get(), 48, 6);
        register(context, SPONGEBOB_ANDY_ANNORAK, ZAMSounds.SPONGEBOB_ANDY_ANNORAK.get(), 154, 6);
        register(context, SPONGEBOB_SWEET_VICTORY, ZAMSounds.SPONGEBOB_SWEET_VICTORY.get(), 126, 6);
        register(context, SPONGEBOB_JELLYFISH_JAM, ZAMSounds.SPONGEBOB_JELLYFISH_JAM.get(), 67, 6);
        register(context, SPONGEBOB_THE_RAKE, ZAMSounds.SPONGEBOB_THE_RAKE.get(), 150, 6);
        register(context, SPONGEBOB_HAWAIIAN_TRAIN, ZAMSounds.SPONGEBOB_HAWAIIAN_TRAIN.get(), 75, 6);
        register(context, SPONGEBOB_GARYS_SONG, ZAMSounds.SPONGEBOB_GARYS_SONG.get(), 144, 6);
        register(context, SPONGEBOB_CHILL_OUT, ZAMSounds.SPONGEBOB_CHILL_OUT.get(), 194, 6);
        register(context, SPONGEBOB_MAUI_BEACH, ZAMSounds.SPONGEBOB_MAUI_BEACH.get(), 143, 6);
        register(context, SPONGEBOB_ME_FOR_YOU, ZAMSounds.SPONGEBOB_ME_FOR_YOU.get(), 170, 6);
        register(context, SPONGEBOB_SURF_BUGGY, ZAMSounds.SPONGEBOB_SURF_BUGGY.get(), 159, 6);
        register(context, SPONGEBOB_DRUNKEN_SAILOR, ZAMSounds.SPONGEBOB_DRUNKEN_SAILOR.get(), 162, 6);
        register(context, SPONGEBOB_CHA_CHA_NOVA, ZAMSounds.SPONGEBOB_CHA_CHA_NOVA.get(), 170, 6);
        register(context, SPONGEBOB_KELPY_G, ZAMSounds.SPONGEBOB_KELPY_G.get(), 61, 6);
        register(context, SPONGEBOB_CHRISTMAS, ZAMSounds.SPONGEBOB_CHRISTMAS.get(), 116, 6);
        register(context, SPONGEBOB_THEME_SONG, ZAMSounds.SPONGEBOB_THEME_SONG.get(), 44, 6);

        //Stardew Valley
        register(context, STARDEW_VALLEY_OVERTURE, ZAMSounds.STARDEW_VALLEY_OVERTURE.get(), 144, 1);
        register(context, STARDEW_VALLEY_SPRING, ZAMSounds.STARDEW_VALLEY_SPRING.get(), 242, 2);
        register(context, STARDEW_VALLEY_SPRING_2, ZAMSounds.STARDEW_VALLEY_SPRING_2.get(), 238, 2);
        register(context, STARDEW_VALLEY_SPRING_3, ZAMSounds.STARDEW_VALLEY_SPRING_3.get(), 262, 2);
        register(context, STARDEW_VALLEY_PELICAN_TOWN, ZAMSounds.STARDEW_VALLEY_PELICAN_TOWN.get(), 170, 2);
        register(context, STARDEW_VALLEY_DISTANT_BANJO, ZAMSounds.STARDEW_VALLEY_DISTANT_BANJO.get(), 114, 1);
        register(context, STARDEW_VALLEY_SUMMER, ZAMSounds.STARDEW_VALLEY_SUMMER.get(), 214, 2);
        register(context, STARDEW_VALLEY_SUMMER_2, ZAMSounds.STARDEW_VALLEY_SUMMER_2.get(), 210, 2);
        register(context, STARDEW_VALLEY_SUMMER_3, ZAMSounds.STARDEW_VALLEY_SUMMER_3.get(), 204, 2);
        register(context, STARDEW_VALLEY_ADVENTURE_GUILD, ZAMSounds.STARDEW_VALLEY_ADVENTURE_GUILD.get(), 51, 2);
        register(context, STARDEW_VALLEY_STARDROP_SALOON, ZAMSounds.STARDEW_VALLEY_STARDROP_SALOON.get(), 84, 2);
        register(context, STARDEW_VALLEY_LUAU_FESTIVAL, ZAMSounds.STARDEW_VALLEY_LUAU_FESTIVAL.get(), 91, 2);
        register(context, STARDEW_VALLEY_MOONLIGHT_JELLYFISH, ZAMSounds.STARDEW_VALLEY_MOONLIGHT_JELLYFISH.get(), 140, 1);
        register(context, STARDEW_VALLEY_FALL, ZAMSounds.STARDEW_VALLEY_FALL.get(), 215, 2);
        register(context, STARDEW_VALLEY_FALL_2, ZAMSounds.STARDEW_VALLEY_FALL_2.get(), 159, 2);
        register(context, STARDEW_VALLEY_FALL_3, ZAMSounds.STARDEW_VALLEY_FALL_3.get(), 172, 2);
        register(context, STARDEW_VALLEY_LIBRARY, ZAMSounds.STARDEW_VALLEY_LIBRARY.get(), 108, 1);
        register(context, STARDEW_VALLEY_FAIR, ZAMSounds.STARDEW_VALLEY_FAIR.get(), 111, 1);
        register(context, STARDEW_VALLEY_SPIRITS_EVE, ZAMSounds.STARDEW_VALLEY_SPIRITS_EVE.get(), 123, 2);
        register(context, STARDEW_VALLEY_WINTER, ZAMSounds.STARDEW_VALLEY_WINTER.get(), 197, 2);
        register(context, STARDEW_VALLEY_WINTER_2, ZAMSounds.STARDEW_VALLEY_WINTER_2.get(), 197, 2);
        register(context, STARDEW_VALLEY_WINTER_3, ZAMSounds.STARDEW_VALLEY_WINTER_3.get(), 187, 2);
        register(context, STARDEW_VALLEY_WINTER_FESTIVAL, ZAMSounds.STARDEW_VALLEY_WINTER_FESTIVAL.get(), 160, 2);
        register(context, STARDEW_VALLEY_COUNTRY_SHOP, ZAMSounds.STARDEW_VALLEY_COUNTRY_SHOP.get(), 140, 1);
        register(context, STARDEW_VALLEY_CALICO_DESERT, ZAMSounds.STARDEW_VALLEY_CALICO_DESERT.get(), 127, 2);
        register(context, STARDEW_VALLEY_CRYSTAL_BELLS, ZAMSounds.STARDEW_VALLEY_CRYSTAL_BELLS.get(), 171, 1);
        register(context, STARDEW_VALLEY_FLICKER, ZAMSounds.STARDEW_VALLEY_FLICKER.get(), 83, 1);
        register(context, STARDEW_VALLEY_DEEP_WOODS, ZAMSounds.STARDEW_VALLEY_DEEP_WOODS.get(), 127, 2);
        register(context, STARDEW_VALLEY_NIGHT_MARKET, ZAMSounds.STARDEW_VALLEY_NIGHT_MARKET.get(), 131, 2);
        register(context, STARDEW_VALLEY_SUBMARINE, ZAMSounds.STARDEW_VALLEY_SUBMARINE.get(), 123, 1);
        register(context, STARDEW_VALLEY_MOVIE_THEATER, ZAMSounds.STARDEW_VALLEY_MOVIE_THEATER.get(), 105, 2);
        register(context, STARDEW_VALLEY_GINGER_ISLAND, ZAMSounds.STARDEW_VALLEY_GINGER_ISLAND.get(), 158, 2);
        register(context, STARDEW_VALLEY_LEOS_SONG, ZAMSounds.STARDEW_VALLEY_LEOS_SONG.get(), 97, 1);
        register(context, STARDEW_VALLEY_SUMMIT_CELEBRATION, ZAMSounds.STARDEW_VALLEY_SUMMIT_CELEBRATION.get(), 180, 1);
        register(context, STARDEW_VALLEY_PROFESSOR_SNAILS_RADIO, ZAMSounds.STARDEW_VALLEY_PROFESSOR_SNAILS_RADIO.get(), 89, 1);

        //Undertale
        register(context, UNDERTALE_UNDERTALE, ZAMSounds.UNDERTALE_UNDERTALE.get(), 380, 1);
        register(context, UNDERTALE_FALLEN_DOWN, ZAMSounds.UNDERTALE_FALLEN_DOWN.get(), 57, 1);
        register(context, UNDERTALE_RUINS, ZAMSounds.UNDERTALE_RUINS.get(), 91, 1);
        register(context, UNDERTALE_HOME, ZAMSounds.UNDERTALE_HOME.get(), 123, 1);
        register(context, UNDERTALE_HEARTACHE, ZAMSounds.UNDERTALE_HEARTACHE.get(), 108, 1);
        register(context, UNDERTALE_SANS, ZAMSounds.UNDERTALE_SANS.get(), 50, 1);
        register(context, UNDERTALE_SNOWY, ZAMSounds.UNDERTALE_SNOWY.get(), 101, 1);
        register(context, UNDERTALE_DOGSONG, ZAMSounds.UNDERTALE_DOGSONG.get(), 37, 1);
        register(context, UNDERTALE_SHOP, ZAMSounds.UNDERTALE_SHOP.get(), 50, 1);
        register(context, UNDERTALE_BONETROUSLE, ZAMSounds.UNDERTALE_BONETROUSLE.get(), 57, 1);
        register(context, UNDERTALE_DUMMY, ZAMSounds.UNDERTALE_DUMMY.get(), 146, 1);
        register(context, UNDERTALE_SPEAR_OF_JUSTICE, ZAMSounds.UNDERTALE_SPEAR_OF_JUSTICE.get(), 115, 1);
        register(context, UNDERTALE_ANOTHER_MEDIUM, ZAMSounds.UNDERTALE_ANOTHER_MEDIUM.get(), 141, 1);
        register(context, UNDERTALE_SPIDER_DANCE, ZAMSounds.UNDERTALE_SPIDER_DANCE.get(), 106, 1);
        register(context, UNDERTALE_ITS_RAINING_SOMEWHERE_ELSE, ZAMSounds.UNDERTALE_ITS_RAINING_SOMEWHERE_ELSE.get(), 166, 1);
        register(context, UNDERTALE_DEATH_BY_GLAMOUR, ZAMSounds.UNDERTALE_DEATH_BY_GLAMOUR.get(), 13, 1);
        register(context, UNDERTALE_ASGORE, ZAMSounds.UNDERTALE_ASGORE.get(), 155, 1);
        register(context, UNDERTALE_FINALE, ZAMSounds.UNDERTALE_FINALE.get(), 112, 1);
        register(context, UNDERTALE_HOPES_AND_DREAMS, ZAMSounds.UNDERTALE_HOPES_AND_DREAMS.get(), 180, 1);
        register(context, UNDERTALE_MEGALOVANIA, ZAMSounds.UNDERTALE_MEGALOVANIA.get(), 156, 1);
    }

    private static void register(BootstrapContext<JukeboxSong> context, ResourceKey<JukeboxSong> key, SoundEvent soundEvent, int lengthInSeconds, int comparatorOutput) {
        context.register(key, new JukeboxSong(Holder.direct(soundEvent),
                Component.translatable(Util.makeDescriptionId("jukebox_song", key.identifier())),
                (float) lengthInSeconds, comparatorOutput));
    }

    private static ResourceKey<JukeboxSong> create(String name) {
        return ResourceKey.create(Registries.JUKEBOX_SONG, ZAMMod.id(name));
    }
}
