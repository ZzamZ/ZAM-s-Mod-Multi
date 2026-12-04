package net.ron.zam.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.ron.zam.ZAMMod;
import net.ron.zam.util.casesystem.CaseRewards;
import net.ron.zam.util.casesystem.rarity.Rarity;
import net.ron.zam.util.casesystem.rarity.RarityItem;
import net.ron.zam.util.cosmetic.CosmeticPatterns;

import java.util.List;

public final class ZAMCaseRewards {
    public static final ResourceLocation CASTLE_CRASHERS_CASE = ZAMMod.id("castle_crashers_case");
    public static final ResourceLocation COD_ZOMBIES_CASE = ZAMMod.id("cod_zombies_case");
    public static final ResourceLocation COUNTER_STRIKE_CASE = ZAMMod.id("counter_strike_case");
    public static final ResourceLocation DRAGON_BALL_CASE = ZAMMod.id("dragon_ball_case");
    public static final ResourceLocation ENTERTAINMENT_CASE = ZAMMod.id("entertainment_case");
    public static final ResourceLocation GAMING_CASE = ZAMMod.id("gaming_case");
    public static final ResourceLocation HALO_CASE = ZAMMod.id("halo_case");
    public static final ResourceLocation HOLIDAY_CASE = ZAMMod.id("holiday_case");
    public static final ResourceLocation HXH_CASE = ZAMMod.id("hxh_case");
    public static final ResourceLocation MINECRAFT_CASE = ZAMMod.id("minecraft_case");
    public static final ResourceLocation SPONGEBOB_CASE = ZAMMod.id("spongebob_case");
    public static final ResourceLocation STARDEW_VALLEY_CASE = ZAMMod.id("stardew_valley_case");
    public static final ResourceLocation UNDERTALE_CASE = ZAMMod.id("undertale_case");

    public static void registerCaseRewards() {
        CaseRewards.registerDeferred(CASTLE_CRASHERS_CASE, () -> List.of(
                        new RarityItem(new ItemStack(ZAMItems.CASTLE_CRASHERS_FOUR_BRAVE_CHAMPS.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.CASTLE_CRASHERS_BARRACKS_SONG.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.CASTLE_CRASHERS_FLUTEY.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.CASTLE_CRASHERS_SPANISH_WALTZ.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.CASTLE_CRASHERS_RACE_AROUND_THE_WORLD.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.CASTLE_CRASHERS_PLEASE_DONT.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.CASTLE_CRASHERS_FLOODED_CASTLE.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.CASTLE_CRASHERS_WINTER_BLISS.get()), Rarity.COMMON),

                        new RarityItem(new ItemStack(ZAMItems.CASTLE_CRASHERS_THE_SHOW.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.CASTLE_CRASHERS_CHAOZ_JAPAN.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.CASTLE_CRASHERS_SIMPLE_SIGHT.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.CASTLE_CRASHERS_FINAL_CONFRONTATION.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.CASTLE_CRASHERS_ARCHETYPE.get()), Rarity.UNCOMMON),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.CASTLE_CRASHERS_JUMPER.get()),
                                new ItemStack(ZAMItems.CASTLE_CRASHERS_SPACE_PIRATES.get())), Rarity.RARE),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.CASTLE_CRASHERS_DARK_SKIES.get()),
                                new ItemStack(ZAMItems.CASTLE_CRASHERS_RAGE_CHAMPIONS.get())), Rarity.RARE),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.CASTLE_CRASHERS_THE_ABDUCTION.get()),
                                new ItemStack(ZAMItems.CASTLE_CRASHERS_BATTLEBLOCK.get())), Rarity.RARE),

                        RarityItem.mystery(new ItemStack(ZAMItems.RED_ICON.get()), List.of(
                                pattern(ZAMCosmetics.CASTLE_CRASHERS_RED_KNIGHT_HELMET.get()),
                                pattern(ZAMCosmetics.CASTLE_CRASHERS_BLUE_KNIGHT_HELMET.get()),
                                pattern(ZAMCosmetics.CASTLE_CRASHERS_GREEN_KNIGHT_HELMET.get()),
                                pattern(ZAMCosmetics.CASTLE_CRASHERS_ORANGE_KNIGHT_HELMET.get()),
                                pattern(ZAMCosmetics.CASTLE_CRASHERS_PURPLE_KNIGHT_HELMET.get())), Rarity.EPIC),

                        RarityItem.mystery(new ItemStack(ZAMItems.GOLD_ICON.get()), List.of(
                                pattern(ZAMCosmetics.CASTLE_CRASHERS_CHICKEN_SWORD.get()),
                                pattern(ZAMCosmetics.CASTLE_CRASHERS_DEMON_SWORD.get()),
                                pattern(ZAMCosmetics.CASTLE_CRASHERS_UNICORN_SWORD.get())), Rarity.LEGENDARY)),

                () -> new ItemStack(ZAMBlocks.CASTLE_CRASHERS_COMPLETION_BANNER.get()));

        CaseRewards.registerDeferred(COD_ZOMBIES_CASE, () -> List.of(
                        new RarityItem(new ItemStack(ZAMItems.COD_ZOMBIES_PHD.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.COD_ZOMBIES_DEADSHOT.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.COD_ZOMBIES_VULTURE_AID.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.COD_ZOMBIES_ELEMENTAL_POP.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.COD_ZOMBIES_DEATH_PERCEPTION.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.COD_ZOMBIES_MELEE_MACCHIATO.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.COD_ZOMBIES_WISP_TEA.get()), Rarity.COMMON),

                        new RarityItem(new ItemStack(ZAMItems.COD_ZOMBIES_STAMINUP.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.COD_ZOMBIES_MULE_KICK.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.COD_ZOMBIES_TOMBSTONE.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.COD_ZOMBIES_WHOS_WHO.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.COD_ZOMBIES_WIDOWS_WINE.get()), Rarity.UNCOMMON),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.COD_ZOMBIES_JUGGERNOG.get()),
                                new ItemStack(ZAMItems.COD_ZOMBIES_SOE_JUGGERNOG.get()),
                                new ItemStack(ZAMItems.COD_ZOMBIES_SNAKESKIN_BOOTS.get()),
                                new ItemStack(ZAMItems.COD_ZOMBIES_115.get())), Rarity.RARE),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.COD_ZOMBIES_SPEED_COLA.get()),
                                new ItemStack(ZAMItems.COD_ZOMBIES_SOE_SPEED_COLA.get()),
                                new ItemStack(ZAMItems.COD_ZOMBIES_FIRE_SALE.get()),
                                new ItemStack(ZAMItems.COD_ZOMBIES_PACK_A_PUNCH.get())), Rarity.RARE),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.COD_ZOMBIES_DOUBLE_TAP.get()),
                                new ItemStack(ZAMItems.COD_ZOMBIES_SOE_DOUBLE_TAP.get()),
                                new ItemStack(ZAMItems.COD_ZOMBIES_DAMNED.get()),
                                new ItemStack(ZAMItems.COD_ZOMBIES_SHEPHERD_OF_FIRE.get())), Rarity.RARE),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.COD_ZOMBIES_QUICK_REVIVE.get()),
                                new ItemStack(ZAMItems.COD_ZOMBIES_SOE_QUICK_REVIVE.get()),
                                new ItemStack(ZAMItems.COD_ZOMBIES_SOE_MULE_KICK.get()),
                                new ItemStack(ZAMItems.COD_ZOMBIES_RUSTY_CAGE.get())), Rarity.RARE),

                        RarityItem.mystery(new ItemStack(ZAMItems.RED_ICON.get()), List.of(
                                pattern(ZAMCosmetics.COD_ZOMBIES_MARGWA_MASK.get()),
                                pattern(ZAMCosmetics.COD_ZOMBIES_APOTHICAN_MASK.get()),
                                pattern(ZAMCosmetics.COD_ZOMBIES_FLAMING_SKULL.get())), Rarity.EPIC),

                        RarityItem.mystery(new ItemStack(ZAMItems.GOLD_ICON.get()), List.of(
                                pattern(ZAMCosmetics.COD_ZOMBIES_APOTHICAN_SWORD.get()),
                                pattern(ZAMCosmetics.COD_ZOMBIES_HELLS_RETRIEVER.get()),
                                pattern(ZAMCosmetics.COD_ZOMBIES_GOLDEN_SPORK.get()),
                                pattern(ZAMCosmetics.COD_ZOMBIES_ICE_STAFF.get()),
                                pattern(ZAMCosmetics.COD_ZOMBIES_WOLF_BOW.get())), Rarity.LEGENDARY)),

                () -> new ItemStack(ZAMBlocks.COD_ZOMBIES_COMPLETION_BANNER.get()));

        CaseRewards.registerDeferred(COUNTER_STRIKE_CASE, () -> List.of(
                        new RarityItem(new ItemStack(ZAMItems.COUNTER_STRIKE_GO_THEME.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.COUNTER_STRIKE_2_THEME.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.COUNTER_STRIKE_DASHSTAR.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.COUNTER_STRIKE_ULTIMATE.get()), Rarity.COMMON),

                        new RarityItem(new ItemStack(ZAMItems.COUNTER_STRIKE_EZ4ENCE.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.COUNTER_STRIKE_FLASHBANG_DANCE.get()), Rarity.UNCOMMON),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.COUNTER_STRIKE_GOLD_STEPS.get()),
                                new ItemStack(ZAMItems.COUNTER_STRIKE_CRAB_RAVE.get()),
                                new ItemStack(ZAMItems.COUNTER_STRIKE_DIE_FOR_YOU.get()),
                                new ItemStack(ZAMItems.COUNTER_STRIKE_CARAMEL_DANCING.get())), Rarity.RARE),

                        RarityItem.mystery(new ItemStack(ZAMItems.RED_ICON.get()), List.of(
                                pattern(ZAMCosmetics.COUNTER_STRIKE_TACTICAL_HEADGEAR.get()),
                                pattern(ZAMCosmetics.COUNTER_STRIKE_DUM_NOTE.get())), Rarity.EPIC),

                        RarityItem.mystery(new ItemStack(ZAMItems.GOLD_ICON.get()), List.of(
                                pattern(ZAMCosmetics.COUNTER_STRIKE_DOPPLER_KNIFE.get()),
                                pattern(ZAMCosmetics.COUNTER_STRIKE_NIGHTWISH.get()),
                                pattern(ZAMCosmetics.COUNTER_STRIKE_GLITCHPOP_DAGGER.get())), Rarity.LEGENDARY)),

                () -> new ItemStack(ZAMBlocks.COUNTER_STRIKE_COMPLETION_BANNER.get()));

        CaseRewards.registerDeferred(DRAGON_BALL_CASE, () -> List.of(
                        new RarityItem(new ItemStack(ZAMItems.DRAGON_BALL_GATEBREAKER.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.DRAGON_BALL_BROLY_VS_GOGETA.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.DRAGON_BALL_ULTIMATE_BATTLE.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.DRAGON_BALL_GT_RECAP.get()), Rarity.COMMON),

                        new RarityItem(new ItemStack(ZAMItems.DRAGON_BALL_DAN_DAN.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.DRAGON_BALL_ULTRA_INSTINCT.get()), Rarity.UNCOMMON),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.DRAGON_BALL_CHA_LA.get()),
                                new ItemStack(ZAMItems.DRAGON_BALL_THE_DRINK.get())), Rarity.RARE),

                        RarityItem.mystery(new ItemStack(ZAMItems.RED_ICON.get()), List.of(
                                pattern(ZAMCosmetics.DRAGON_BALL_SUPER_SAIYAN_HAIR.get())), Rarity.EPIC),

                        RarityItem.mystery(new ItemStack(ZAMItems.GOLD_ICON.get()), List.of(
                                pattern(ZAMCosmetics.DRAGON_BALL_POWER_POLL.get()),
                                pattern(ZAMCosmetics.DRAGON_BALL_SICKLE_OF_SORROW.get())), Rarity.LEGENDARY)),

                () -> new ItemStack(ZAMBlocks.DRAGON_BALL_COMPLETION_BANNER.get()));

        CaseRewards.registerDeferred(ENTERTAINMENT_CASE, () -> List.of(
                        new RarityItem(new ItemStack(ZAMItems.ENTERTAINMENT_GRAVITY_FALLS.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.ENTERTAINMENT_CARS.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.ENTERTAINMENT_INCREDIBLES.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.ENTERTAINMENT_MINION_MARCH.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.ENTERTAINMENT_HTTYD.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.ENTERTAINMENT_STRANGER_THINGS.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.ENTERTAINMENT_INDIANA_JONES.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.ENTERTAINMENT_HARRY_POTTER.get()), Rarity.COMMON),

                        new RarityItem(new ItemStack(ZAMItems.ENTERTAINMENT_LOTR.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.ENTERTAINMENT_POTC.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.ENTERTAINMENT_JURASSIC_PARK.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.ENTERTAINMENT_INTERSTELLAR.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.ENTERTAINMENT_AVENGERS.get()), Rarity.UNCOMMON),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.ENTERTAINMENT_STAR_WARS_DUEL_OF_THE_FATES.get()),
                                new ItemStack(ZAMItems.ENTERTAINMENT_STAR_WARS_CANTINA_BAND.get()),
                                new ItemStack(ZAMItems.ENTERTAINMENT_STAR_WARS_FORCE_MEDLEY.get())), Rarity.RARE),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.ENTERTAINMENT_AOT.get()),
                                new ItemStack(ZAMItems.ENTERTAINMENT_ONE_PIECE.get()),
                                new ItemStack(ZAMItems.ENTERTAINMENT_COWBOY_BEBOP.get())), Rarity.RARE),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.ENTERTAINMENT_JJK.get()),
                                new ItemStack(ZAMItems.ENTERTAINMENT_DEMON_SLAYER.get()),
                                new ItemStack(ZAMItems.ENTERTAINMENT_ARCANE.get())), Rarity.RARE),

                        RarityItem.mystery(new ItemStack(ZAMItems.RED_ICON.get()), List.of(
                                pattern(ZAMCosmetics.ENTERTAINMENT_DARTH_VADER_MASK.get()),
                                pattern(ZAMCosmetics.ENTERTAINMENT_AHOY_HAT.get()),
                                pattern(ZAMCosmetics.ENTERTAINMENT_DIPPER_HAT.get()),
                                pattern(ZAMCosmetics.ENTERTAINMENT_GRUNKLE_STAN_HAT.get()),
                                pattern(ZAMCosmetics.ENTERTAINMENT_ADAPTION_WHEEL.get())), Rarity.EPIC),

                        RarityItem.mystery(new ItemStack(ZAMItems.GOLD_ICON.get()), List.of(
                                pattern(ZAMCosmetics.ENTERTAINMENT_LIGHTSABER.get()),
                                pattern(ZAMCosmetics.ENTERTAINMENT_STORMBREAKER.get()),
                                pattern(ZAMCosmetics.ENTERTAINMENT_INVERTED_SPEAR_OF_HEAVEN.get())), Rarity.LEGENDARY)),

                () -> new ItemStack(ZAMBlocks.ENTERTAINMENT_COMPLETION_BANNER.get()));

        CaseRewards.registerDeferred(GAMING_CASE, () -> List.of(
                        new RarityItem(new ItemStack(ZAMItems.GAMING_WELCOME_TO_SNAXBURG.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.GAMING_TETRIS.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.GAMING_REPO.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.GAMING_FORTNITE.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.GAMING_CELESTE.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.GAMING_BLOONS.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.GAMING_DEADLOCK.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.GAMING_JETPACK_JOYRIDE.get()), Rarity.COMMON),

                        new RarityItem(new ItemStack(ZAMItems.GAMING_BALATRO.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.GAMING_BLOONS.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.GAMING_PVZ.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.GAMING_PIZZA_TIME.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.GAMING_RUNESCAPE.get()), Rarity.UNCOMMON),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.GAMING_RDR2_TRAIN_HEIST.get()),
                                new ItemStack(ZAMItems.GAMING_RDR2_A_QUIET_TIME.get()),
                                new ItemStack(ZAMItems.GAMING_RDR2_HOUSE_SONG.get())), Rarity.RARE),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.GAMING_FNAF.get()),
                                new ItemStack(ZAMItems.GAMING_THIS_IS_FNAF.get()),
                                new ItemStack(ZAMItems.GAMING_JERMA.get())), Rarity.RARE),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.GAMING_SKYRIM.get()),
                                new ItemStack(ZAMItems.GAMING_CASTLEVANIA.get()),
                                new ItemStack(ZAMItems.GAMING_SKYRIM.get())), Rarity.RARE),

                        RarityItem.mystery(new ItemStack(ZAMItems.RED_ICON.get()), List.of(
                                pattern(ZAMCosmetics.GAMING_FREDDY_MASK.get()),
                                pattern(ZAMCosmetics.GAMING_COWBOY_HAT.get()),
                                pattern(ZAMCosmetics.GAMING_PEKKA_MASK.get()),
                                pattern(ZAMCosmetics.GAMING_KINGS_CROWN.get())), Rarity.EPIC),

                        RarityItem.mystery(new ItemStack(ZAMItems.GOLD_ICON.get()), List.of(
                                pattern(ZAMCosmetics.GAMING_BUSTER_SWORD.get()),
                                pattern(ZAMCosmetics.GAMING_GEM_SHOVEL.get()),
                                pattern(ZAMCosmetics.GAMING_TETROMINO_PICKAXE.get()),
                                pattern(ZAMCosmetics.GAMING_GRANNY_CANE.get())), Rarity.LEGENDARY)),

                () -> new ItemStack(ZAMBlocks.GAMING_COMPLETION_BANNER.get()));

        CaseRewards.registerDeferred(HALO_CASE, () -> List.of(
                        new RarityItem(new ItemStack(ZAMItems.HALO_PERIL.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.HALO_FLOOD_THEME.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.HALO_COVENANT_DANCE.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.HALO_TO_GALAXY.get()), Rarity.COMMON),

                        new RarityItem(new ItemStack(ZAMItems.HALO_MAIN_THEME.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.HALO_ONE_FINAL_EFFORT.get()), Rarity.UNCOMMON),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.HALO_OVERTURE.get()),
                                new ItemStack(ZAMItems.HALO_WARTHOG_RUN.get())), Rarity.RARE),

                        RarityItem.mystery(new ItemStack(ZAMItems.RED_ICON.get()), List.of(
                                pattern(ZAMCosmetics.HALO_MASTER_CHIEF_HELMET.get())), Rarity.EPIC),

                        RarityItem.mystery(new ItemStack(ZAMItems.GOLD_ICON.get()), List.of(
                                pattern(ZAMCosmetics.HALO_ENERGY_SWORD.get()),
                                pattern(ZAMCosmetics.HALO_GRAVITY_HAMMER.get()),
                                pattern(ZAMCosmetics.HALO_NEEDLER.get())), Rarity.LEGENDARY)),

                () -> new ItemStack(ZAMBlocks.HALO_COMPLETION_BANNER.get()));

        CaseRewards.registerDeferred(HOLIDAY_CASE, () -> List.of(
                        new RarityItem(new ItemStack(ZAMItems.HOLIDAY_LAST_CHRISTMAS.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.HOLIDAY_WHITE_CHRISTMAS.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.HOLIDAY_JINGLE_BELL_ROCK.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.HOLIDAY_ROCKIN_AROUND_THE_CHRISTMAS_TREE.get()), Rarity.COMMON),

                        new RarityItem(new ItemStack(ZAMItems.HOLIDAY_MARIAH_CAREY.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.HOLIDAY_FELIZ_NAVIDAD.get()), Rarity.UNCOMMON),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.HOLIDAY_THE_CHRISTMAS_SONG.get()),
                                new ItemStack(ZAMItems.HOLIDAY_WONDERFUL_TIME_OF_THE_YEAR.get()),
                                new ItemStack(ZAMItems.HOLIDAY_HEAVY_METAL_CHRISTMAS.get())), Rarity.RARE),

                        RarityItem.mystery(new ItemStack(ZAMItems.RED_ICON.get()), List.of(
                                pattern(ZAMCosmetics.HOLIDAY_SANTA_HAT.get())), Rarity.EPIC),

                        RarityItem.mystery(new ItemStack(ZAMItems.GOLD_ICON.get()), List.of(
                                pattern(ZAMCosmetics.HOLIDAY_CANDY_CANE.get()),
                                pattern(ZAMCosmetics.HOLIDAY_CHRISTMAS_TREE.get()),
                                pattern(ZAMCosmetics.HOLIDAY_HOCKEY_STICK.get())), Rarity.LEGENDARY)),

                () -> new ItemStack(ZAMBlocks.HOLIDAY_COMPLETION_BANNER.get()));

        CaseRewards.registerDeferred(HXH_CASE, () -> List.of(
                        new RarityItem(new ItemStack(ZAMItems.HXH_DEPARTURE.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.HXH_WORLD_OF_ADVENTURES.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.HXH_BOYS_BE_COURAGEOUS.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.HXH_FROM_WHALE_ISLAND.get()), Rarity.COMMON),

                        new RarityItem(new ItemStack(ZAMItems.HXH_HISOKA_THEME.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.HXH_HYORI_ITTAI.get()), Rarity.UNCOMMON),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.HXH_ALL_I_NEED_IS_MONEY.get()),
                                new ItemStack(ZAMItems.HXH_HUNTING_FOR_YOUR_DREAM.get())), Rarity.RARE),

                        RarityItem.mystery(new ItemStack(ZAMItems.RED_ICON.get()), List.of(
                                pattern(ZAMCosmetics.HXH_GONS_HAIR.get())), Rarity.EPIC),

                        RarityItem.mystery(new ItemStack(ZAMItems.GOLD_ICON.get()), List.of(
                                pattern(ZAMCosmetics.HXH_GONS_FISHING_ROD.get()),
                                pattern(ZAMCosmetics.HXH_CRAZY_SLOTS_SCYTHE.get())), Rarity.LEGENDARY)),

                () -> new ItemStack(ZAMBlocks.HXH_COMPLETION_BANNER.get()));

        CaseRewards.registerDeferred(MINECRAFT_CASE, () -> List.of(
                new RarityItem(new ItemStack(ZAMItems.MINECRAFT_SUBWOOFER_LULLABY.get()), Rarity.COMMON),
                new RarityItem(new ItemStack(ZAMItems.MINECRAFT_HAGGSTROM.get()), Rarity.COMMON),
                new RarityItem(new ItemStack(ZAMItems.MINECRAFT_MINECRAFT.get()), Rarity.COMMON),
                new RarityItem(new ItemStack(ZAMItems.MINECRAFT_ARIA_MATH.get()), Rarity.COMMON),

                new RarityItem(new ItemStack(ZAMItems.MINECRAFT_SWEDEN.get()), Rarity.UNCOMMON),
                new RarityItem(new ItemStack(ZAMItems.MINECRAFT_MICE_ON_VENUS.get()), Rarity.UNCOMMON),

                RarityItem.choice(List.of(
                        new ItemStack(ZAMItems.MINECRAFT_HALLAND.get()),
                        new ItemStack(ZAMItems.MINECRAFT_DALARNA.get())), Rarity.RARE),

                        RarityItem.mystery(new ItemStack(ZAMItems.RED_ICON.get()), List.of(
                                pattern(ZAMCosmetics.MINECRAFT_WOLF_HELMET.get()),
                                pattern(ZAMCosmetics.MINECRAFT_BEE_HELMET.get())), Rarity.EPIC),

                        RarityItem.mystery(new ItemStack(ZAMItems.GOLD_ICON.get()), List.of(
                                pattern(ZAMCosmetics.MINECRAFT_PIRATE_CUTLASS.get()),
                                pattern(ZAMCosmetics.MINECRAFT_ANCHOR.get()),
                                pattern(ZAMCosmetics.MINECRAFT_ECHO_OF_THE_VALLEY.get())), Rarity.LEGENDARY)),

                () -> new ItemStack(ZAMBlocks.MINECRAFT_COMPLETION_BANNER.get()));

        CaseRewards.registerDeferred(SPONGEBOB_CASE, () -> List.of(
                        new RarityItem(new ItemStack(ZAMItems.SPONGEBOB_THEME_SONG.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.SPONGEBOB_KRUSTY_KRAB.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.SPONGEBOB_PUKA_A.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.SPONGEBOB_HAWAIIAN_TRAIN.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.SPONGEBOB_CHILL_OUT.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.SPONGEBOB_MAUI_BEACH.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.SPONGEBOB_SURF_BUGGY.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.SPONGEBOB_THE_LINEMAN.get()), Rarity.COMMON),

                        new RarityItem(new ItemStack(ZAMItems.SPONGEBOB_THE_RAKE.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.SPONGEBOB_ANDY_ANNORAK.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.SPONGEBOB_ME_FOR_YOU.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.SPONGEBOB_DRUNKEN_SAILOR.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.SPONGEBOB_CHRISTMAS.get()), Rarity.UNCOMMON),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.SPONGEBOB_GARYS_SONG.get()),
                                new ItemStack(ZAMItems.SPONGEBOB_SWEET_VICTORY.get())), Rarity.RARE),
                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.SPONGEBOB_AWARD_WINNERS_A.get()),
                                new ItemStack(ZAMItems.SPONGEBOB_CHA_CHA_NOVA.get())), Rarity.RARE),
                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.SPONGEBOB_JELLYFISH_JAM.get()),
                                new ItemStack(ZAMItems.SPONGEBOB_KELPY_G.get())), Rarity.RARE),

                        RarityItem.mystery(new ItemStack(ZAMItems.RED_ICON.get()), List.of(
                                pattern(ZAMCosmetics.SPONGEBOB_KRUSTY_KRAB_HAT.get())), Rarity.EPIC),

                        RarityItem.mystery(new ItemStack(ZAMItems.GOLD_ICON.get()), List.of(
                                pattern(ZAMCosmetics.SPONGEBOB_GOLDEN_SPATULA.get()),
                                pattern(ZAMCosmetics.SPONGEBOB_JELLYFISHING_NET.get()),
                                pattern(ZAMCosmetics.SPONGEBOB_MARLIN_LANCE.get())), Rarity.LEGENDARY)),

                () -> new ItemStack(ZAMBlocks.SPONGEBOB_COMPLETION_BANNER.get()));

        CaseRewards.registerDeferred(STARDEW_VALLEY_CASE, () -> List.of(
                        new RarityItem(new ItemStack(ZAMItems.STARDEW_VALLEY_OVERTURE.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.STARDEW_VALLEY_PELICAN_TOWN.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.STARDEW_VALLEY_ADVENTURE_GUILD.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.STARDEW_VALLEY_LIBRARY.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.STARDEW_VALLEY_FAIR.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.STARDEW_VALLEY_COUNTRY_SHOP.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.STARDEW_VALLEY_CALICO_DESERT.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.STARDEW_VALLEY_CRYSTAL_BELLS.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.STARDEW_VALLEY_FLICKER.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.STARDEW_VALLEY_NIGHT_MARKET.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.STARDEW_VALLEY_SUBMARINE.get()), Rarity.COMMON),

                        new RarityItem(new ItemStack(ZAMItems.STARDEW_VALLEY_PROFESSOR_SNAILS_RADIO.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.STARDEW_VALLEY_DISTANT_BANJO.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.STARDEW_VALLEY_STARDROP_SALOON.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.STARDEW_VALLEY_LUAU_FESTIVAL.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.STARDEW_VALLEY_MOONLIGHT_JELLYFISH.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.STARDEW_VALLEY_SPIRITS_EVE.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.STARDEW_VALLEY_WINTER_FESTIVAL.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.STARDEW_VALLEY_DEEP_WOODS.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.STARDEW_VALLEY_MOVIE_THEATER.get()), Rarity.UNCOMMON),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.STARDEW_VALLEY_SPRING.get()),
                                new ItemStack(ZAMItems.STARDEW_VALLEY_SPRING_2.get()),
                                new ItemStack(ZAMItems.STARDEW_VALLEY_SPRING_3.get())), Rarity.RARE),
                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.STARDEW_VALLEY_SUMMER.get()),
                                new ItemStack(ZAMItems.STARDEW_VALLEY_SUMMER_2.get()),
                                new ItemStack(ZAMItems.STARDEW_VALLEY_SUMMER_3.get())), Rarity.RARE),
                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.STARDEW_VALLEY_FALL.get()),
                                new ItemStack(ZAMItems.STARDEW_VALLEY_FALL_2.get()),
                                new ItemStack(ZAMItems.STARDEW_VALLEY_FALL_3.get())), Rarity.RARE),
                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.STARDEW_VALLEY_WINTER.get()),
                                new ItemStack(ZAMItems.STARDEW_VALLEY_WINTER_2.get()),
                                new ItemStack(ZAMItems.STARDEW_VALLEY_WINTER_3.get())), Rarity.RARE),
                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.STARDEW_VALLEY_GINGER_ISLAND.get()),
                                new ItemStack(ZAMItems.STARDEW_VALLEY_LEOS_SONG.get()),
                                new ItemStack(ZAMItems.STARDEW_VALLEY_SUMMIT_CELEBRATION.get())), Rarity.RARE),

                        RarityItem.mystery(new ItemStack(ZAMItems.RED_ICON.get()), List.of(
                                pattern(ZAMCosmetics.STARDEW_VALLEY_INFINITY_CROWN.get()),
                                pattern(ZAMCosmetics.STARDEW_VALLEY_STRAW_HAT.get())), Rarity.EPIC),

                        RarityItem.mystery(new ItemStack(ZAMItems.GOLD_ICON.get()), List.of(
                                pattern(ZAMCosmetics.STARDEW_VALLEY_DRAGONTOOTH_CUTLASS.get()),
                                pattern(ZAMCosmetics.STARDEW_VALLEY_IRIDIUM_HOE.get()),
                                pattern(ZAMCosmetics.STARDEW_VALLEY_IRIDIUM_FISHING_ROD.get())), Rarity.LEGENDARY)),

                () -> new ItemStack(ZAMBlocks.STARDEW_VALLEY_COMPLETION_BANNER.get()));

        CaseRewards.registerDeferred(UNDERTALE_CASE, () -> List.of(
                        new RarityItem(new ItemStack(ZAMItems.UNDERTALE_FALLEN_DOWN.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.UNDERTALE_RUINS.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.UNDERTALE_HOME.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.UNDERTALE_SNOWY.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.UNDERTALE_DOGSONG.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.UNDERTALE_SHOP.get()), Rarity.COMMON),
                        new RarityItem(new ItemStack(ZAMItems.UNDERTALE_ANOTHER_MEDIUM.get()), Rarity.COMMON),

                        new RarityItem(new ItemStack(ZAMItems.UNDERTALE_UNDERTALE.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.UNDERTALE_SANS.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.UNDERTALE_DUMMY.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.UNDERTALE_SPIDER_DANCE.get()), Rarity.UNCOMMON),
                        new RarityItem(new ItemStack(ZAMItems.UNDERTALE_ITS_RAINING_SOMEWHERE_ELSE.get()), Rarity.UNCOMMON),

                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.UNDERTALE_HEARTACHE.get()),
                                new ItemStack(ZAMItems.UNDERTALE_ASGORE.get())), Rarity.RARE),
                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.UNDERTALE_BONETROUSLE.get()),
                                new ItemStack(ZAMItems.UNDERTALE_MEGALOVANIA.get())), Rarity.RARE),
                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.UNDERTALE_SPEAR_OF_JUSTICE.get()),
                                new ItemStack(ZAMItems.UNDERTALE_DEATH_BY_GLAMOUR.get())), Rarity.RARE),
                        RarityItem.choice(List.of(
                                new ItemStack(ZAMItems.UNDERTALE_FINALE.get()),
                                new ItemStack(ZAMItems.UNDERTALE_HOPES_AND_DREAMS.get())), Rarity.RARE),

                        RarityItem.mystery(new ItemStack(ZAMItems.RED_ICON.get()), List.of(
                                pattern(ZAMCosmetics.UNDERTALE_LAMP_SHADE.get())), Rarity.EPIC),

                        RarityItem.mystery(new ItemStack(ZAMItems.GOLD_ICON.get()), List.of(
                                pattern(ZAMCosmetics.UNDERTALE_REAL_KNIFE.get()),
                                pattern(ZAMCosmetics.UNDERTALE_NICE_CREAM_SHOVEL.get()),
                                pattern(ZAMCosmetics.UNDERTALE_UNDYNES_SPEAR.get()),
                                pattern(ZAMCosmetics.UNDERTALE_GASTER_BLASTER.get())), Rarity.LEGENDARY)),

                () -> new ItemStack(ZAMBlocks.UNDERTALE_COMPLETION_BANNER.get()));

    }

    private static ItemStack pattern(Item cosmetic) {
        return CosmeticPatterns.stack(BuiltInRegistries.ITEM.getKey(cosmetic));
    }
}