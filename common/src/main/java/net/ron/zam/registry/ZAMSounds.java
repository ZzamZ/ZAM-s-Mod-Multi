package net.ron.zam.registry;

import net.ron.zam.platform.Services;
import net.ron.zam.util.RegistryEntry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.ron.zam.ZAMMod;

public class ZAMSounds {

    public static final RegistryEntry<SoundEvent> CASE_SPIN = registerSoundEvent("case.case_spin");
    public static final RegistryEntry<SoundEvent> CASE_REWARD = registerSoundEvent("case.case_reward");
    public static final RegistryEntry<SoundEvent> CASE_REWARD_EPIC = registerSoundEvent("case.case_reward_epic");
    public static final RegistryEntry<SoundEvent> CASE_REWARD_LEGENDARY = registerSoundEvent("case.case_reward_legendary");

    public static final RegistryEntry<SoundEvent> MUSIC_DISC_DOG = registerSoundEvent("music_disc_dog");

    //Castle Crashers
    public static final RegistryEntry<SoundEvent> CASTLE_CRASHERS_FOUR_BRAVE_CHAMPS = registerSoundEvent("castle_crashers.four_brave_champs");
    public static final RegistryEntry<SoundEvent> CASTLE_CRASHERS_FLUTEY = registerSoundEvent("castle_crashers.flutey");
    public static final RegistryEntry<SoundEvent> CASTLE_CRASHERS_SPANISH_WALTZ = registerSoundEvent("castle_crashers.spanish_waltz");
    public static final RegistryEntry<SoundEvent> CASTLE_CRASHERS_RACE_AROUND_THE_WORLD = registerSoundEvent("castle_crashers.race_around_the_world");
    public static final RegistryEntry<SoundEvent> CASTLE_CRASHERS_JUMPER = registerSoundEvent("castle_crashers.jumper");
    public static final RegistryEntry<SoundEvent> CASTLE_CRASHERS_SPACE_PIRATES = registerSoundEvent("castle_crashers.space_pirates");
    public static final RegistryEntry<SoundEvent> CASTLE_CRASHERS_THE_SHOW = registerSoundEvent("castle_crashers.the_show");
    public static final RegistryEntry<SoundEvent> CASTLE_CRASHERS_DARK_SKIES = registerSoundEvent("castle_crashers.dark_skies");
    public static final RegistryEntry<SoundEvent> CASTLE_CRASHERS_RAGE_CHAMPIONS = registerSoundEvent("castle_crashers.rage_champions");
    public static final RegistryEntry<SoundEvent> CASTLE_CRASHERS_PLEASE_DONT = registerSoundEvent("castle_crashers.please_dont");
    public static final RegistryEntry<SoundEvent> CASTLE_CRASHERS_THE_ABDUCTION = registerSoundEvent("castle_crashers.the_abduction");
    public static final RegistryEntry<SoundEvent> CASTLE_CRASHERS_WINTER_BLISS = registerSoundEvent("castle_crashers.winter_bliss");
    public static final RegistryEntry<SoundEvent> CASTLE_CRASHERS_SIMPLE_SIGHT = registerSoundEvent("castle_crashers.simple_sight");
    public static final RegistryEntry<SoundEvent> CASTLE_CRASHERS_FINAL_CONFRONTATION = registerSoundEvent("castle_crashers.final_confrontation");
    public static final RegistryEntry<SoundEvent> CASTLE_CRASHERS_ARCHETYPE = registerSoundEvent("castle_crashers.archetype");
    public static final RegistryEntry<SoundEvent> CASTLE_CRASHERS_BATTLEBLOCK = registerSoundEvent("castle_crashers.battleblock");
    public static final RegistryEntry<SoundEvent> CASTLE_CRASHERS_BARRACKS_SONG = registerSoundEvent("castle_crashers.barracks_song");
    public static final RegistryEntry<SoundEvent> CASTLE_CRASHERS_FLOODED_CASTLE = registerSoundEvent("castle_crashers.flooded_castle");
    public static final RegistryEntry<SoundEvent> CASTLE_CRASHERS_CHAOZ_JAPAN = registerSoundEvent("castle_crashers.chaoz_japan");

    public static final RegistryEntry<SoundEvent> RED_KNIGHT_EQUIP = registerSoundEvent("castle_crashers.red_knight_equip");
    public static final RegistryEntry<SoundEvent> BLUE_KNIGHT_EQUIP = registerSoundEvent("castle_crashers.blue_knight_equip");
    public static final RegistryEntry<SoundEvent> GREEN_KNIGHT_EQUIP = registerSoundEvent("castle_crashers.green_knight_equip");
    public static final RegistryEntry<SoundEvent> ORANGE_KNIGHT_EQUIP = registerSoundEvent("castle_crashers.orange_knight_equip");
    public static final RegistryEntry<SoundEvent> PURPLE_KNIGHT_EQUIP = registerSoundEvent("castle_crashers.purple_knight_equip");
    public static final RegistryEntry<SoundEvent> CASTLE_CRASHERS_COSMETIC_EQUIP = registerSoundEvent("castle_crashers.cosmetic_equip");

    //Call of Duty Zombies
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_JUGGERNOG = registerSoundEvent("cod_zombies.juggernog");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_SPEED_COLA = registerSoundEvent("cod_zombies.speed_cola");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_DOUBLE_TAP = registerSoundEvent("cod_zombies.double_tap");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_QUICK_REVIVE = registerSoundEvent("cod_zombies.quick_revive");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_PHD = registerSoundEvent("cod_zombies.phd");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_STAMINUP = registerSoundEvent("cod_zombies.staminup");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_DEADSHOT = registerSoundEvent("cod_zombies.deadshot");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_MULE_KICK = registerSoundEvent("cod_zombies.mule_kick");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_TOMBSTONE = registerSoundEvent("cod_zombies.tombstone");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_WHOS_WHO = registerSoundEvent("cod_zombies.whos_who");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_VULTURE_AID = registerSoundEvent("cod_zombies.vulture_aid");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_WIDOWS_WINE = registerSoundEvent("cod_zombies.widows_wine");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_ELEMENTAL_POP = registerSoundEvent("cod_zombies.elemental_pop");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_DEATH_PERCEPTION = registerSoundEvent("cod_zombies.death_perception");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_MELEE_MACCHIATO = registerSoundEvent("cod_zombies.melee_macchiato");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_WISP_TEA = registerSoundEvent("cod_zombies.wisp_tea");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_SOE_JUGGERNOG = registerSoundEvent("cod_zombies.soe_juggernog");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_SOE_SPEED_COLA = registerSoundEvent("cod_zombies.soe_speed_cola");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_SOE_DOUBLE_TAP = registerSoundEvent("cod_zombies.soe_double_tap");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_SOE_QUICK_REVIVE = registerSoundEvent("cod_zombies.soe_quick_revive");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_SOE_MULE_KICK = registerSoundEvent("cod_zombies.soe_mule_kick");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_PACK_A_PUNCH = registerSoundEvent("cod_zombies.pack_a_punch");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_FIRE_SALE = registerSoundEvent("cod_zombies.fire_sale");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_DAMNED = registerSoundEvent("cod_zombies.damned");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_RUSTY_CAGE = registerSoundEvent("cod_zombies.rusty_cage");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_SNAKESKIN_BOOTS = registerSoundEvent("cod_zombies.snakeskin_boots");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_115 = registerSoundEvent("cod_zombies.115");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_SHEPHERD_OF_FIRE = registerSoundEvent("cod_zombies.shepherd_of_fire");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_HELLS_RETRIEVER_COSMETIC_EQUIP = registerSoundEvent("cod_zombies.hells_retriever_cosmetic_equip");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_ICE_STAFF_COSMETIC_EQUIP = registerSoundEvent("cod_zombies.ice_staff_cosmetic_equip");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_WOLF_BOW_COSMETIC_EQUIP = registerSoundEvent("cod_zombies.wolf_bow_cosmetic_equip");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_WOLF_BOW_SHOOT = registerSoundEvent("cod_zombies.wolf_bow_shoot");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_APOTHICAN_SWORD_COSMETIC_EQUIP = registerSoundEvent("cod_zombies.apothican_sword_cosmetic_equip");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_GOLDEN_SPORK_COSMETIC_EQUIP = registerSoundEvent("cod_zombies.golden_spork_cosmetic_equip");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_MARGWA_EQUIP = registerSoundEvent("cod_zombies.margwa_equip");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_APOTHICAN_EQUIP = registerSoundEvent("cod_zombies.apothican_equip");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_SKULL_EQUIP = registerSoundEvent("cod_zombies.skull_equip");
    public static final RegistryEntry<SoundEvent> COD_ZOMBIES_COSMETIC_EQUIP = registerSoundEvent("cod_zombies.cosmetic_equip");

    //Minecraft
    public static final RegistryEntry<SoundEvent> COUNTER_STRIKE_GOLD_STEPS = registerSoundEvent("counter_strike.gold_steps");
    public static final RegistryEntry<SoundEvent> COUNTER_STRIKE_DASHSTAR = registerSoundEvent("counter_strike.dashstar");
    public static final RegistryEntry<SoundEvent> COUNTER_STRIKE_EZ4ENCE = registerSoundEvent("counter_strike.ez4ence");
    public static final RegistryEntry<SoundEvent> COUNTER_STRIKE_ULTIMATE = registerSoundEvent("counter_strike.ultimate");
    public static final RegistryEntry<SoundEvent> COUNTER_STRIKE_FLASHBANG_DANCE = registerSoundEvent("counter_strike.flashbang_dance");
    public static final RegistryEntry<SoundEvent> COUNTER_STRIKE_DIE_FOR_YOU = registerSoundEvent("counter_strike.die_for_you");
    public static final RegistryEntry<SoundEvent> COUNTER_STRIKE_GO_THEME = registerSoundEvent("counter_strike.go_theme");
    public static final RegistryEntry<SoundEvent> COUNTER_STRIKE_2_THEME = registerSoundEvent("counter_strike.2_theme");
    public static final RegistryEntry<SoundEvent> COUNTER_STRIKE_CARAMEL_DANCING = registerSoundEvent("counter_strike.caramel_dancing");
    public static final RegistryEntry<SoundEvent> COUNTER_STRIKE_CRAB_RAVE = registerSoundEvent("counter_strike.crab_rave");
    public static final RegistryEntry<SoundEvent> COUNTER_STRIKE_COSMETIC_EQUIP = registerSoundEvent("counter_strike.cosmetic_equip");
    public static final RegistryEntry<SoundEvent> COUNTER_STRIKE_GLITCHPOP_EQUIP = registerSoundEvent("counter_strike.glitchpop_equip");
    public static final RegistryEntry<SoundEvent> COUNTER_STRIKE_DOPPLER_EQUIP = registerSoundEvent("counter_strike.doppler_equip");
    public static final RegistryEntry<SoundEvent> COUNTER_STRIKE_NIGHTWISH_EQUIP = registerSoundEvent("counter_strike.nightwish_equip");
    public static final RegistryEntry<SoundEvent> COUNTER_STRIKE_SUS_EQUIP = registerSoundEvent("counter_strike.sus_equip");
    public static final RegistryEntry<SoundEvent> COUNTER_STRIKE_TACTICAL_EQUIP = registerSoundEvent("counter_strike.tactical_equip");

    //Dragon Ball
    public static final RegistryEntry<SoundEvent> DRAGON_BALL_GATEBREAKER = registerSoundEvent("dragon_ball.gatebreaker");
    public static final RegistryEntry<SoundEvent> DRAGON_BALL_DAN_DAN = registerSoundEvent("dragon_ball.dan_dan");
    public static final RegistryEntry<SoundEvent> DRAGON_BALL_CHA_LA = registerSoundEvent("dragon_ball.cha_la");
    public static final RegistryEntry<SoundEvent> DRAGON_BALL_ULTRA_INSTINCT = registerSoundEvent("dragon_ball.ultra_instinct");
    public static final RegistryEntry<SoundEvent> DRAGON_BALL_ULTIMATE_BATTLE = registerSoundEvent("dragon_ball.ultimate_battle");
    public static final RegistryEntry<SoundEvent> DRAGON_BALL_BROLY_VS_GOGETA = registerSoundEvent("dragon_ball.broly_vs_gogeta");
    public static final RegistryEntry<SoundEvent> DRAGON_BALL_GT_RECAP = registerSoundEvent("dragon_ball.gt_recap");
    public static final RegistryEntry<SoundEvent> DRAGON_BALL_THE_DRINK = registerSoundEvent("dragon_ball.the_drink");
    public static final RegistryEntry<SoundEvent> DRAGON_BALL_EQUIP = registerSoundEvent("dragon_ball.equip");
    public static final RegistryEntry<SoundEvent> DRAGON_BALL_COSMETIC_EQUIP = registerSoundEvent("dragon_ball.cosmetic_equip");

    //Entertainment
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_GRAVITY_FALLS = registerSoundEvent("entertainment.gravity_falls");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_CARS = registerSoundEvent("entertainment.cars");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_INCREDIBLES = registerSoundEvent("entertainment.incredibles");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_AVENGERS = registerSoundEvent("entertainment.avengers");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_LOTR = registerSoundEvent("entertainment.lotr");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_POTC = registerSoundEvent("entertainment.potc");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_STRANGER_THINGS = registerSoundEvent("entertainment.stranger_things");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_INDIANA_JONES = registerSoundEvent("entertainment.indiana_jones");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_AOT = registerSoundEvent("entertainment.aot");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_ONE_PIECE = registerSoundEvent("entertainment.one_piece");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_COWBOY_BEBOP = registerSoundEvent("entertainment.cowboy_bebop");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_MINION_MARCH = registerSoundEvent("entertainment.minion_march");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_STAR_WARS_DUEL_OF_THE_FATES = registerSoundEvent("entertainment.star_wars_duel_of_the_fates");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_STAR_WARS_CANTINA_BAND = registerSoundEvent("entertainment.star_wars_cantina_band");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_STAR_WARS_FORCE_MEDLEY = registerSoundEvent("entertainment.star_wars_force_medley");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_JURASSIC_PARK = registerSoundEvent("entertainment.jurassic_park");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_HARRY_POTTER = registerSoundEvent("entertainment.harry_potter");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_HTTYD = registerSoundEvent("entertainment.httyd");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_INTERSTELLAR = registerSoundEvent("entertainment.interstellar");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_JJK = registerSoundEvent("entertainment.jjk");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_DEMON_SLAYER = registerSoundEvent("entertainment.demon_slayer");
    public static final RegistryEntry<SoundEvent> ENTERTAINMENT_ARCANE = registerSoundEvent("entertainment.arcane");
    public static final RegistryEntry<SoundEvent> DIPPER_EQUIP = registerSoundEvent("entertainment.dipper_equip");
    public static final RegistryEntry<SoundEvent> STAN_EQUIP = registerSoundEvent("entertainment.stan_equip");
    public static final RegistryEntry<SoundEvent> AHOY_EQUIP = registerSoundEvent("entertainment.ahoy_equip");
    public static final RegistryEntry<SoundEvent> VADER_EQUIP = registerSoundEvent("entertainment.vader_equip");
    public static final RegistryEntry<SoundEvent> VADER_COSMETIC_EQUIP = registerSoundEvent("entertainment.vader_cosmetic_equip");
    public static final RegistryEntry<SoundEvent> ADAPTION_EQUIP = registerSoundEvent("entertainment.adaption_equip");
    public static final RegistryEntry<SoundEvent> ADAPTION_COSMETIC_EQUIP = registerSoundEvent("entertainment.adaption_cosmetic_equip");
    public static final RegistryEntry<SoundEvent> LIGHTSABER_EQUIP = registerSoundEvent("entertainment.lightsaber_equip");
    public static final RegistryEntry<SoundEvent> STORMBREAKER_EQUIP = registerSoundEvent("entertainment.stormbreaker_equip");
    public static final RegistryEntry<SoundEvent> ISOH_EQUIP = registerSoundEvent("entertainment.isoh_equip");

    //Gaming
    public static final RegistryEntry<SoundEvent> GAMING_WELCOME_TO_SNAXBURG = registerSoundEvent("gaming.welcome_to_snaxburg");
    public static final RegistryEntry<SoundEvent> GAMING_TETRIS = registerSoundEvent("gaming.tetris");
    public static final RegistryEntry<SoundEvent> GAMING_SKYRIM = registerSoundEvent("gaming.skyrim");
    public static final RegistryEntry<SoundEvent> GAMING_RUNESCAPE = registerSoundEvent("gaming.runescape");
    public static final RegistryEntry<SoundEvent> GAMING_REPO = registerSoundEvent("gaming.repo");
    public static final RegistryEntry<SoundEvent> GAMING_RDR2_TRAIN_HEIST = registerSoundEvent("gaming.rdr2_train_heist");
    public static final RegistryEntry<SoundEvent> GAMING_RDR2_HOUSE_SONG = registerSoundEvent("gaming.rdr2_house_song");
    public static final RegistryEntry<SoundEvent> GAMING_RDR2_A_QUIET_TIME = registerSoundEvent("gaming.rdr2_a_quiet_time");
    public static final RegistryEntry<SoundEvent> GAMING_DEADLOCK = registerSoundEvent("gaming.deadlock");
    public static final RegistryEntry<SoundEvent> GAMING_PVZ = registerSoundEvent("gaming.pvz");
    public static final RegistryEntry<SoundEvent> GAMING_PIZZA_TIME = registerSoundEvent("gaming.pizza_time");
    public static final RegistryEntry<SoundEvent> GAMING_FORTNITE = registerSoundEvent("gaming.fortnite");
    public static final RegistryEntry<SoundEvent> GAMING_DOOM = registerSoundEvent("gaming.doom");
    public static final RegistryEntry<SoundEvent> GAMING_CASTLEVANIA = registerSoundEvent("gaming.castlevania");
    public static final RegistryEntry<SoundEvent> GAMING_CELESTE = registerSoundEvent("gaming.celeste");
    public static final RegistryEntry<SoundEvent> GAMING_BLOONS = registerSoundEvent("gaming.bloons");
    public static final RegistryEntry<SoundEvent> GAMING_BALATRO = registerSoundEvent("gaming.balatro");
    public static final RegistryEntry<SoundEvent> GAMING_JERMA = registerSoundEvent("gaming.jerma");
    public static final RegistryEntry<SoundEvent> GAMING_CLASH = registerSoundEvent("gaming.clash");
    public static final RegistryEntry<SoundEvent> GAMING_FNAF = registerSoundEvent("gaming.fnaf");
    public static final RegistryEntry<SoundEvent> GAMING_JETPACK_JOYRIDE = registerSoundEvent("gaming.jetpack_joyride");
    public static final RegistryEntry<SoundEvent> GAMING_DESTINY = registerSoundEvent("gaming.destiny");
    public static final RegistryEntry<SoundEvent> GAMING_THIS_IS_FNAF = registerSoundEvent("gaming.this_is_fnaf");
    public static final RegistryEntry<SoundEvent> GAMING_FREDDY_EQUIP = registerSoundEvent("gaming.freddy_equip");
    public static final RegistryEntry<SoundEvent> GAMING_FREDDY_COSMETIC_EQUIP = registerSoundEvent("gaming.freddy_cosmetic_equip");
    public static final RegistryEntry<SoundEvent> GAMING_PEKKA_EQUIP = registerSoundEvent("gaming.pekka_equip");
    public static final RegistryEntry<SoundEvent> GAMING_PEKKA_COSMETIC_EQUIP = registerSoundEvent("gaming.pekka_cosmetic_equip");
    public static final RegistryEntry<SoundEvent> GAMING_COWBOY_EQUIP = registerSoundEvent("gaming.cowboy_equip");
    public static final RegistryEntry<SoundEvent> GAMING_COWBOY_COSMETIC_EQUIP = registerSoundEvent("gaming.cowboy_cosmetic_equip");
    public static final RegistryEntry<SoundEvent> GAMING_KING_EQUIP = registerSoundEvent("gaming.king_equip");
    public static final RegistryEntry<SoundEvent> GAMING_KING_COSMETIC_EQUIP = registerSoundEvent("gaming.king_cosmetic_equip");
    public static final RegistryEntry<SoundEvent> GAMING_GEM_EQUIP = registerSoundEvent("gaming.gem_equip");
    public static final RegistryEntry<SoundEvent> GAMING_BUSTER_EQUIP = registerSoundEvent("gaming.buster_equip");
    public static final RegistryEntry<SoundEvent> GAMING_GRANNY_EQUIP = registerSoundEvent("gaming.granny_equip");
    public static final RegistryEntry<SoundEvent> GAMING_TETRIS_EQUIP = registerSoundEvent("gaming.tetris_equip");

    //Halo
    public static final RegistryEntry<SoundEvent> HALO_OVERTURE = registerSoundEvent("halo.overture");
    public static final RegistryEntry<SoundEvent> HALO_MAIN_THEME = registerSoundEvent("halo.main_theme");
    public static final RegistryEntry<SoundEvent> HALO_ONE_FINAL_EFFORT = registerSoundEvent("halo.one_final_effort");
    public static final RegistryEntry<SoundEvent> HALO_WARTHOG_RUN = registerSoundEvent("halo.warthog_run");
    public static final RegistryEntry<SoundEvent> HALO_TO_GALAXY = registerSoundEvent("halo.to_galaxy");
    public static final RegistryEntry<SoundEvent> HALO_FLOOD_THEME = registerSoundEvent("halo.flood_theme");
    public static final RegistryEntry<SoundEvent> HALO_COVENANT_DANCE = registerSoundEvent("halo.covenant_dance");
    public static final RegistryEntry<SoundEvent> HALO_PERIL = registerSoundEvent("halo.peril");
    public static final RegistryEntry<SoundEvent> HALO_ENERGY_SWORD_EQUIP = registerSoundEvent("halo.energy_sword_equip");
    public static final RegistryEntry<SoundEvent> HALO_NEEDLER_EQUIP = registerSoundEvent("halo.needler_equip");
    public static final RegistryEntry<SoundEvent> HALO_COSMETIC_EQUIP = registerSoundEvent("halo.cosmetic_equip");
    public static final RegistryEntry<SoundEvent> HALO_EQUIP = registerSoundEvent("halo.equip");
    public static final RegistryEntry<SoundEvent> HALO_BOW_SHOOT = registerSoundEvent("halo.bow_shoot");
    public static final RegistryEntry<SoundEvent> HALO_MACE_HIT = registerSoundEvent("halo.mace_hit");

    //Holiday
    public static final RegistryEntry<SoundEvent> HOLIDAY_MARIAH_CAREY = registerSoundEvent("holiday.mariah_carey");
    public static final RegistryEntry<SoundEvent> HOLIDAY_LAST_CHRISTMAS = registerSoundEvent("holiday.last_christmas");
    public static final RegistryEntry<SoundEvent> HOLIDAY_FELIZ_NAVIDAD = registerSoundEvent("holiday.feliz_navidad");
    public static final RegistryEntry<SoundEvent> HOLIDAY_WHITE_CHRISTMAS = registerSoundEvent("holiday.white_christmas");
    public static final RegistryEntry<SoundEvent> HOLIDAY_JINGLE_BELL_ROCK = registerSoundEvent("holiday.jingle_bell_rock");
    public static final RegistryEntry<SoundEvent> HOLIDAY_ROCKIN_AROUND_THE_CHRISTMAS_TREE = registerSoundEvent("holiday.rockin_around_the_christmas_tree");
    public static final RegistryEntry<SoundEvent> HOLIDAY_THE_CHRISTMAS_SONG = registerSoundEvent("holiday.the_christmas_song");
    public static final RegistryEntry<SoundEvent> HOLIDAY_WONDERFUL_TIME_OF_THE_YEAR = registerSoundEvent("holiday.wonderful_time_of_the_year");
    public static final RegistryEntry<SoundEvent> HOLIDAY_HEAVY_METAL_CHRISTMAS = registerSoundEvent("holiday.heavy_metal_christmas");
    public static final RegistryEntry<SoundEvent> HOLIDAY_COSMETIC_EQUIP = registerSoundEvent("holiday.cosmetic_equip");
    public static final RegistryEntry<SoundEvent> HOLIDAY_EQUIP = registerSoundEvent("holiday.equip");
    public static final RegistryEntry<SoundEvent> HOLIDAY_HALO_EQUIP = registerSoundEvent("holiday.halo_equip");
    public static final RegistryEntry<SoundEvent> HOLIDAY_ANGEL_HALO_EQUIP = registerSoundEvent("holiday.angel_halo_equip");

    //Hunter X Hunter
    public static final RegistryEntry<SoundEvent> HXH_HUNTING_FOR_YOUR_DREAM = registerSoundEvent("hxh.hunting_for_your_dream");
    public static final RegistryEntry<SoundEvent> HXH_ALL_I_NEED_IS_MONEY = registerSoundEvent("hxh.all_i_need_is_money");
    public static final RegistryEntry<SoundEvent> HXH_DEPARTURE = registerSoundEvent("hxh.departure");
    public static final RegistryEntry<SoundEvent> HXH_HYORI_ITTAI = registerSoundEvent("hxh.hyori_ittai");
    public static final RegistryEntry<SoundEvent> HXH_FROM_WHALE_ISLAND = registerSoundEvent("hxh.from_whale_island");
    public static final RegistryEntry<SoundEvent> HXH_HISOKA_THEME = registerSoundEvent("hxh.hisoka_theme");
    public static final RegistryEntry<SoundEvent> HXH_WORLD_OF_ADVENTURES = registerSoundEvent("hxh.world_of_adventures");
    public static final RegistryEntry<SoundEvent> HXH_BOYS_BE_COURAGEOUS = registerSoundEvent("hxh.boys_be_courageous");
    public static final RegistryEntry<SoundEvent> HXH_EQUIP = registerSoundEvent("hxh.equip");
    public static final RegistryEntry<SoundEvent> HXH_COSMETIC_EQUIP = registerSoundEvent("hxh.cosmetic_equip");

    //Minecraft
    public static final RegistryEntry<SoundEvent> MINECRAFT_SUBWOOFER_LULLABY = registerSoundEvent("minecraft.subwoofer_lullaby");
    public static final RegistryEntry<SoundEvent> MINECRAFT_HAGGSTROM = registerSoundEvent("minecraft.haggstrom");
    public static final RegistryEntry<SoundEvent> MINECRAFT_MINECRAFT = registerSoundEvent("minecraft.minecraft");
    public static final RegistryEntry<SoundEvent> MINECRAFT_MICE_ON_VENUS = registerSoundEvent("minecraft.mice_on_venus");
    public static final RegistryEntry<SoundEvent> MINECRAFT_SWEDEN = registerSoundEvent("minecraft.sweden");
    public static final RegistryEntry<SoundEvent> MINECRAFT_ARIA_MATH = registerSoundEvent("minecraft.aria_math");
    public static final RegistryEntry<SoundEvent> MINECRAFT_HALLAND = registerSoundEvent("minecraft.halland");
    public static final RegistryEntry<SoundEvent> MINECRAFT_DALARNA = registerSoundEvent("minecraft.dalarna");
    public static final RegistryEntry<SoundEvent> MINECRAFT_BEE_EQUIP = registerSoundEvent("minecraft.bee_equip");
    public static final RegistryEntry<SoundEvent> MINECRAFT_WOLF_EQUIP = registerSoundEvent("minecraft.wolf_equip");

    //Spongebob
    public static final RegistryEntry<SoundEvent> SPONGEBOB_KRUSTY_KRAB = registerSoundEvent("spongebob.krusty_krab");
    public static final RegistryEntry<SoundEvent> SPONGEBOB_THE_LINEMAN = registerSoundEvent("spongebob.the_lineman");
    public static final RegistryEntry<SoundEvent> SPONGEBOB_PUKA_A = registerSoundEvent("spongebob.puka_a");
    public static final RegistryEntry<SoundEvent> SPONGEBOB_AWARD_WINNERS_A = registerSoundEvent("spongebob.award_winners_a");
    public static final RegistryEntry<SoundEvent> SPONGEBOB_ANDY_ANNORAK = registerSoundEvent("spongebob.andy_annorak");
    public static final RegistryEntry<SoundEvent> SPONGEBOB_SWEET_VICTORY = registerSoundEvent("spongebob.sweet_victory");
    public static final RegistryEntry<SoundEvent> SPONGEBOB_JELLYFISH_JAM = registerSoundEvent("spongebob.jellyfish_jam");
    public static final RegistryEntry<SoundEvent> SPONGEBOB_THE_RAKE = registerSoundEvent("spongebob.the_rake");
    public static final RegistryEntry<SoundEvent> SPONGEBOB_GARYS_SONG = registerSoundEvent("spongebob.garys_song");
    public static final RegistryEntry<SoundEvent> SPONGEBOB_HAWAIIAN_TRAIN = registerSoundEvent("spongebob.hawaiian_train");
    public static final RegistryEntry<SoundEvent> SPONGEBOB_CHILL_OUT = registerSoundEvent("spongebob.chill_out");
    public static final RegistryEntry<SoundEvent> SPONGEBOB_MAUI_BEACH = registerSoundEvent("spongebob.maui_beach");
    public static final RegistryEntry<SoundEvent> SPONGEBOB_ME_FOR_YOU = registerSoundEvent("spongebob.me_for_you");
    public static final RegistryEntry<SoundEvent> SPONGEBOB_SURF_BUGGY = registerSoundEvent("spongebob.surf_buggy");
    public static final RegistryEntry<SoundEvent> SPONGEBOB_DRUNKEN_SAILOR = registerSoundEvent("spongebob.drunken_sailor");
    public static final RegistryEntry<SoundEvent> SPONGEBOB_CHA_CHA_NOVA = registerSoundEvent("spongebob.cha_cha_nova");
    public static final RegistryEntry<SoundEvent> SPONGEBOB_KELPY_G = registerSoundEvent("spongebob.kelpy_g");
    public static final RegistryEntry<SoundEvent> SPONGEBOB_CHRISTMAS = registerSoundEvent("spongebob.christmas");
    public static final RegistryEntry<SoundEvent> SPONGEBOB_THEME_SONG = registerSoundEvent("spongebob.theme_song");
    public static final RegistryEntry<SoundEvent> SPONGEBOB_EQUIP = registerSoundEvent("spongebob.equip");
    public static final RegistryEntry<SoundEvent> SPONGEBOB_COSMETIC_EQUIP = registerSoundEvent("spongebob.cosmetic_equip");

    //Stardew Valley
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_OVERTURE = registerSoundEvent("stardew_valley.overture");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_SPRING = registerSoundEvent("stardew_valley.spring");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_SPRING_2 = registerSoundEvent("stardew_valley.spring_2");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_SPRING_3 = registerSoundEvent("stardew_valley.spring_3");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_PELICAN_TOWN = registerSoundEvent("stardew_valley.pelican_town");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_DISTANT_BANJO = registerSoundEvent("stardew_valley.distant_banjo");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_SUMMER = registerSoundEvent("stardew_valley.summer");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_SUMMER_2 = registerSoundEvent("stardew_valley.summer_2");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_SUMMER_3 = registerSoundEvent("stardew_valley.summer_3");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_ADVENTURE_GUILD = registerSoundEvent("stardew_valley.adventure_guild");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_STARDROP_SALOON = registerSoundEvent("stardew_valley.stardrop_saloon");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_LUAU_FESTIVAL = registerSoundEvent("stardew_valley.luau_festival");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_MOONLIGHT_JELLYFISH = registerSoundEvent("stardew_valley.moonlight_jellyfish");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_FALL = registerSoundEvent("stardew_valley.fall");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_FALL_2 = registerSoundEvent("stardew_valley.fall_2");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_FALL_3 = registerSoundEvent("stardew_valley.fall_3");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_LIBRARY = registerSoundEvent("stardew_valley.library");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_FAIR = registerSoundEvent("stardew_valley.fair");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_SPIRITS_EVE = registerSoundEvent("stardew_valley.spirits_eve");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_WINTER = registerSoundEvent("stardew_valley.winter");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_WINTER_2 = registerSoundEvent("stardew_valley.winter_2");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_WINTER_3 = registerSoundEvent("stardew_valley.winter_3");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_WINTER_FESTIVAL = registerSoundEvent("stardew_valley.winter_festival");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_COUNTRY_SHOP = registerSoundEvent("stardew_valley.country_shop");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_CALICO_DESERT = registerSoundEvent("stardew_valley.calico_desert");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_CRYSTAL_BELLS = registerSoundEvent("stardew_valley.crystal_bells");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_FLICKER = registerSoundEvent("stardew_valley.flicker");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_DEEP_WOODS = registerSoundEvent("stardew_valley.deep_woods");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_NIGHT_MARKET = registerSoundEvent("stardew_valley.night_market");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_SUBMARINE = registerSoundEvent("stardew_valley.submarine");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_MOVIE_THEATER = registerSoundEvent("stardew_valley.movie_theater");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_GINGER_ISLAND = registerSoundEvent("stardew_valley.ginger_island");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_LEOS_SONG = registerSoundEvent("stardew_valley.leos_song");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_SUMMIT_CELEBRATION = registerSoundEvent("stardew_valley.summit_celebration");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_PROFESSOR_SNAILS_RADIO = registerSoundEvent("stardew_valley.professor_snails_radio");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_EQUIP_1 = registerSoundEvent("stardew_valley.equip_1");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_EQUIP_2 = registerSoundEvent("stardew_valley.equip_2");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_FISHING_CAST = registerSoundEvent("stardew_valley.fishing_cast");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_FISHING_BITE = registerSoundEvent("stardew_valley.fishing_bite");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_FISHING_PULL = registerSoundEvent("stardew_valley.fishing_pull");
    public static final RegistryEntry<SoundEvent> STARDEW_VALLEY_COSMETIC_EQUIP = registerSoundEvent("stardew_valley.cosmetic_equip");

    //Undertale
    public static final RegistryEntry<SoundEvent> UNDERTALE_UNDERTALE = registerSoundEvent("undertale.undertale");
    public static final RegistryEntry<SoundEvent> UNDERTALE_FALLEN_DOWN = registerSoundEvent("undertale.fallen_down");
    public static final RegistryEntry<SoundEvent> UNDERTALE_RUINS = registerSoundEvent("undertale.ruins");
    public static final RegistryEntry<SoundEvent> UNDERTALE_HOME = registerSoundEvent("undertale.home");
    public static final RegistryEntry<SoundEvent> UNDERTALE_HEARTACHE = registerSoundEvent("undertale.heartache");
    public static final RegistryEntry<SoundEvent> UNDERTALE_SANS = registerSoundEvent("undertale.sans");
    public static final RegistryEntry<SoundEvent> UNDERTALE_SNOWY = registerSoundEvent("undertale.snowy");
    public static final RegistryEntry<SoundEvent> UNDERTALE_DOGSONG = registerSoundEvent("undertale.dogsong");
    public static final RegistryEntry<SoundEvent> UNDERTALE_SHOP = registerSoundEvent("undertale.shop");
    public static final RegistryEntry<SoundEvent> UNDERTALE_BONETROUSLE = registerSoundEvent("undertale.bonetrousle");
    public static final RegistryEntry<SoundEvent> UNDERTALE_DUMMY = registerSoundEvent("undertale.dummy");
    public static final RegistryEntry<SoundEvent> UNDERTALE_SPEAR_OF_JUSTICE = registerSoundEvent("undertale.spear_of_justice");
    public static final RegistryEntry<SoundEvent> UNDERTALE_ANOTHER_MEDIUM = registerSoundEvent("undertale.another_medium");
    public static final RegistryEntry<SoundEvent> UNDERTALE_SPIDER_DANCE = registerSoundEvent("undertale.spider_dance");
    public static final RegistryEntry<SoundEvent> UNDERTALE_ITS_RAINING_SOMEWHERE_ELSE = registerSoundEvent("undertale.its_raining_somewhere_else");
    public static final RegistryEntry<SoundEvent> UNDERTALE_DEATH_BY_GLAMOUR = registerSoundEvent("undertale.death_by_glamour");
    public static final RegistryEntry<SoundEvent> UNDERTALE_ASGORE = registerSoundEvent("undertale.asgore");
    public static final RegistryEntry<SoundEvent> UNDERTALE_FINALE = registerSoundEvent("undertale.finale");
    public static final RegistryEntry<SoundEvent> UNDERTALE_HOPES_AND_DREAMS = registerSoundEvent("undertale.hopes_and_dreams");
    public static final RegistryEntry<SoundEvent> UNDERTALE_MEGALOVANIA = registerSoundEvent("undertale.megalovania");
    public static final RegistryEntry<SoundEvent> UNDERTALE_EQUIP = registerSoundEvent("undertale.equip");
    public static final RegistryEntry<SoundEvent> UNDERTALE_COSMETIC_EQUIP = registerSoundEvent("undertale.cosmetic_equip");
    public static final RegistryEntry<SoundEvent> UNDERTALE_BOW_SHOOT = registerSoundEvent("undertale.bow_shoot");

    private static RegistryEntry<SoundEvent> registerSoundEvent(String name) {
        ResourceLocation id = ZAMMod.id(name);

        return Services.PLATFORM.register(BuiltInRegistries.SOUND_EVENT, id, () -> SoundEvent.createVariableRangeEvent(id));
    }

    public static ResourceLocation getId(SoundEvent soundEvent) {
        return BuiltInRegistries.SOUND_EVENT.getKey(soundEvent);
    }

    public static void registerSounds() {
        ZAMMod.LOGGER.info("Registering Sounds for {}", ZAMMod.MOD_ID);
    }
}
