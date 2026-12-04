package net.ron.zam.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.ron.zam.ZAMMod;
import net.ron.zam.registry.ZAMItems;
import net.ron.zam.registry.ZAMTags;

import java.util.concurrent.CompletableFuture;

public class ZAMItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ZAMItemTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    private static final ResourceKey<Item> SEA_JELLY_ITEM_KEY = ResourceKey.create(Registries.ITEM, ZAMMod.id("sea_jelly_block"));

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(ZAMTags.COSMETIC_SWORDS).addOptionalTag(ItemTags.SWORDS.location());
        tag(ZAMTags.COSMETIC_PICKAXES).addOptionalTag(ItemTags.PICKAXES.location());
        tag(ZAMTags.COSMETIC_AXES).addOptionalTag(ItemTags.AXES.location());
        tag(ZAMTags.COSMETIC_SHOVELS).addOptionalTag(ItemTags.SHOVELS.location());
        tag(ZAMTags.COSMETIC_HOES).addOptionalTag(ItemTags.HOES.location());
        tag(ZAMTags.COSMETIC_SPEARS).addOptionalTag(ResourceLocation.fromNamespaceAndPath("minecraft", "spears"));
        tag(ZAMTags.COSMETIC_BOWS).addOptionalTag(ItemTags.BOW_ENCHANTABLE.location());
        tag(ZAMTags.COSMETIC_MACES).addOptionalTag(ItemTags.MACE_ENCHANTABLE.location());
        tag(ZAMTags.COSMETIC_FISHING_RODS).addOptionalTag(ItemTags.FISHING_ENCHANTABLE.location());
        tag(ZAMTags.COSMETIC_SHEARS).add(BuiltInRegistries.ITEM.getResourceKey(Items.SHEARS).orElseThrow());
        tag(ZAMTags.COSMETIC_HELMETS).addOptionalTag(ItemTags.HEAD_ARMOR.location());

        tag(ZAMTags.COSMETIC_KNIVES).addOptionalTag(
                ResourceLocation.fromNamespaceAndPath("c", "tools/knife")).addOptionalTag(
                ResourceLocation.fromNamespaceAndPath("farmersdelight", "tools/knives"));

        tag(ZAMTags.CASTLE_CRASHERS_MUSIC_DISCS)
                .add(ZAMItems.getRK(ZAMItems.CASTLE_CRASHERS_FOUR_BRAVE_CHAMPS.get()))
                .add(ZAMItems.getRK(ZAMItems.CASTLE_CRASHERS_FLUTEY.get()))
                .add(ZAMItems.getRK(ZAMItems.CASTLE_CRASHERS_SPANISH_WALTZ.get()))
                .add(ZAMItems.getRK(ZAMItems.CASTLE_CRASHERS_RACE_AROUND_THE_WORLD.get()))
                .add(ZAMItems.getRK(ZAMItems.CASTLE_CRASHERS_JUMPER.get()))
                .add(ZAMItems.getRK(ZAMItems.CASTLE_CRASHERS_SPACE_PIRATES.get()))
                .add(ZAMItems.getRK(ZAMItems.CASTLE_CRASHERS_THE_SHOW.get()))
                .add(ZAMItems.getRK(ZAMItems.CASTLE_CRASHERS_SIMPLE_SIGHT.get()))
                .add(ZAMItems.getRK(ZAMItems.CASTLE_CRASHERS_FINAL_CONFRONTATION.get()))
                .add(ZAMItems.getRK(ZAMItems.CASTLE_CRASHERS_ARCHETYPE.get()))
                .add(ZAMItems.getRK(ZAMItems.CASTLE_CRASHERS_DARK_SKIES.get()))
                .add(ZAMItems.getRK(ZAMItems.CASTLE_CRASHERS_RAGE_CHAMPIONS.get()))
                .add(ZAMItems.getRK(ZAMItems.CASTLE_CRASHERS_BATTLEBLOCK.get()))
                .add(ZAMItems.getRK(ZAMItems.CASTLE_CRASHERS_PLEASE_DONT.get()))
                .add(ZAMItems.getRK(ZAMItems.CASTLE_CRASHERS_THE_ABDUCTION.get()))
                .add(ZAMItems.getRK(ZAMItems.CASTLE_CRASHERS_WINTER_BLISS.get()))
                .add(ZAMItems.getRK(ZAMItems.CASTLE_CRASHERS_BARRACKS_SONG.get()))
                .add(ZAMItems.getRK(ZAMItems.CASTLE_CRASHERS_FLOODED_CASTLE.get()))
                .add(ZAMItems.getRK(ZAMItems.CASTLE_CRASHERS_CHAOZ_JAPAN.get()));

        tag(ZAMTags.COD_ZOMBIES_MUSIC_DISCS)
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_JUGGERNOG.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_SPEED_COLA.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_DOUBLE_TAP.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_QUICK_REVIVE.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_PHD.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_STAMINUP.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_DEADSHOT.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_MULE_KICK.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_TOMBSTONE.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_WHOS_WHO.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_VULTURE_AID.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_WIDOWS_WINE.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_ELEMENTAL_POP.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_DEATH_PERCEPTION.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_MELEE_MACCHIATO.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_WISP_TEA.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_SOE_JUGGERNOG.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_SOE_SPEED_COLA.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_SOE_DOUBLE_TAP.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_SOE_QUICK_REVIVE.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_SOE_MULE_KICK.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_PACK_A_PUNCH.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_FIRE_SALE.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_DAMNED.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_RUSTY_CAGE.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_SNAKESKIN_BOOTS.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_115.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_SHEPHERD_OF_FIRE.get()));

        tag(ZAMTags.COUNTER_STRIKE_MUSIC_DISCS)
                .add(ZAMItems.getRK(ZAMItems.COUNTER_STRIKE_DASHSTAR.get()))
                .add(ZAMItems.getRK(ZAMItems.COUNTER_STRIKE_CARAMEL_DANCING.get()))
                .add(ZAMItems.getRK(ZAMItems.COUNTER_STRIKE_EZ4ENCE.get()))
                .add(ZAMItems.getRK(ZAMItems.COUNTER_STRIKE_FLASHBANG_DANCE.get()))
                .add(ZAMItems.getRK(ZAMItems.COUNTER_STRIKE_ULTIMATE.get()))
                .add(ZAMItems.getRK(ZAMItems.COUNTER_STRIKE_CRAB_RAVE.get()))
                .add(ZAMItems.getRK(ZAMItems.COUNTER_STRIKE_GOLD_STEPS.get()))
                .add(ZAMItems.getRK(ZAMItems.COUNTER_STRIKE_DIE_FOR_YOU.get()))
                .add(ZAMItems.getRK(ZAMItems.COUNTER_STRIKE_GO_THEME.get()))
                .add(ZAMItems.getRK(ZAMItems.COUNTER_STRIKE_2_THEME.get()));

        tag(ZAMTags.DRAGON_BALL_MUSIC_DISCS)
                .add(ZAMItems.getRK(ZAMItems.DRAGON_BALL_GT_RECAP.get()))
                .add(ZAMItems.getRK(ZAMItems.DRAGON_BALL_THE_DRINK.get()))
                .add(ZAMItems.getRK(ZAMItems.DRAGON_BALL_ULTIMATE_BATTLE.get()))
                .add(ZAMItems.getRK(ZAMItems.DRAGON_BALL_ULTRA_INSTINCT.get()))
                .add(ZAMItems.getRK(ZAMItems.DRAGON_BALL_GATEBREAKER.get()))
                .add(ZAMItems.getRK(ZAMItems.DRAGON_BALL_DAN_DAN.get()))
                .add(ZAMItems.getRK(ZAMItems.DRAGON_BALL_CHA_LA.get()))
                .add(ZAMItems.getRK(ZAMItems.DRAGON_BALL_BROLY_VS_GOGETA.get()));

        tag(ZAMTags.ENTERTAINMENT_MUSIC_DISCS)
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_GRAVITY_FALLS.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_CARS.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_INCREDIBLES.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_AVENGERS.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_LOTR.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_POTC.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_STRANGER_THINGS.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_INDIANA_JONES.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_AOT.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_ONE_PIECE.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_COWBOY_BEBOP.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_MINION_MARCH.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_STAR_WARS_DUEL_OF_THE_FATES.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_STAR_WARS_CANTINA_BAND.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_STAR_WARS_FORCE_MEDLEY.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_JURASSIC_PARK.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_HARRY_POTTER.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_HTTYD.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_INTERSTELLAR.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_JJK.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_DEMON_SLAYER.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_ARCANE.get()));

        tag(ZAMTags.GAMING_MUSIC_DISCS)
                .add(ZAMItems.getRK(ZAMItems.GAMING_WELCOME_TO_SNAXBURG.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_TETRIS.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_SKYRIM.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_RUNESCAPE.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_REPO.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_RDR2_TRAIN_HEIST.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_RDR2_HOUSE_SONG.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_RDR2_A_QUIET_TIME.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_DEADLOCK.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_PVZ.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_PIZZA_TIME.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_FORTNITE.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_DOOM.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_CASTLEVANIA.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_CELESTE.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_BLOONS.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_BALATRO.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_JERMA.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_CLASH.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_FNAF.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_JETPACK_JOYRIDE.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_DESTINY.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_THIS_IS_FNAF.get()));

        tag(ZAMTags.HALO_MUSIC_DISCS)
                .add(ZAMItems.getRK(ZAMItems.HALO_OVERTURE.get()))
                .add(ZAMItems.getRK(ZAMItems.HALO_MAIN_THEME.get()))
                .add(ZAMItems.getRK(ZAMItems.HALO_ONE_FINAL_EFFORT.get()))
                .add(ZAMItems.getRK(ZAMItems.HALO_WARTHOG_RUN.get()))
                .add(ZAMItems.getRK(ZAMItems.HALO_TO_GALAXY.get()))
                .add(ZAMItems.getRK(ZAMItems.HALO_FLOOD_THEME.get()))
                .add(ZAMItems.getRK(ZAMItems.HALO_COVENANT_DANCE.get()))
                .add(ZAMItems.getRK(ZAMItems.HALO_PERIL.get()));

        tag(ZAMTags.HXH_MUSIC_DISCS)
                .add(ZAMItems.getRK(ZAMItems.HXH_HUNTING_FOR_YOUR_DREAM.get()))
                .add(ZAMItems.getRK(ZAMItems.HXH_ALL_I_NEED_IS_MONEY.get()))
                .add(ZAMItems.getRK(ZAMItems.HXH_HYORI_ITTAI.get()))
                .add(ZAMItems.getRK(ZAMItems.HXH_HISOKA_THEME.get()))
                .add(ZAMItems.getRK(ZAMItems.HXH_FROM_WHALE_ISLAND.get()))
                .add(ZAMItems.getRK(ZAMItems.HXH_BOYS_BE_COURAGEOUS.get()))
                .add(ZAMItems.getRK(ZAMItems.HXH_WORLD_OF_ADVENTURES.get()))
                .add(ZAMItems.getRK(ZAMItems.HXH_DEPARTURE.get()));

        tag(ZAMTags.HOLIDAY_MUSIC_DISCS)
                .add(ZAMItems.getRK(ZAMItems.HOLIDAY_WONDERFUL_TIME_OF_THE_YEAR.get()))
                .add(ZAMItems.getRK(ZAMItems.HOLIDAY_THE_CHRISTMAS_SONG.get()))
                .add(ZAMItems.getRK(ZAMItems.HOLIDAY_FELIZ_NAVIDAD.get()))
                .add(ZAMItems.getRK(ZAMItems.HOLIDAY_MARIAH_CAREY.get()))
                .add(ZAMItems.getRK(ZAMItems.HOLIDAY_ROCKIN_AROUND_THE_CHRISTMAS_TREE.get()))
                .add(ZAMItems.getRK(ZAMItems.HOLIDAY_JINGLE_BELL_ROCK.get()))
                .add(ZAMItems.getRK(ZAMItems.HOLIDAY_WHITE_CHRISTMAS.get()))
                .add(ZAMItems.getRK(ZAMItems.HOLIDAY_HEAVY_METAL_CHRISTMAS.get()))
                .add(ZAMItems.getRK(ZAMItems.HOLIDAY_LAST_CHRISTMAS.get()));

        tag(ZAMTags.MINECRAFT_MUSIC_DISCS)
                .add(ZAMItems.getRK(ZAMItems.MINECRAFT_MINECRAFT.get()))
                .add(ZAMItems.getRK(ZAMItems.MINECRAFT_SWEDEN.get()))
                .add(ZAMItems.getRK(ZAMItems.MINECRAFT_ARIA_MATH.get()))
                .add(ZAMItems.getRK(ZAMItems.MINECRAFT_HALLAND.get()))
                .add(ZAMItems.getRK(ZAMItems.MINECRAFT_DALARNA.get()))
                .add(ZAMItems.getRK(ZAMItems.MINECRAFT_SUBWOOFER_LULLABY.get()))
                .add(ZAMItems.getRK(ZAMItems.MINECRAFT_MICE_ON_VENUS.get()))
                .add(ZAMItems.getRK(ZAMItems.MINECRAFT_HAGGSTROM.get()));

        tag(ZAMTags.SPONGEBOB_MUSIC_DISCS)
               .add(ZAMItems.getRK(ZAMItems.SPONGEBOB_KRUSTY_KRAB.get()))
               .add(ZAMItems.getRK(ZAMItems.SPONGEBOB_THE_LINEMAN.get()))
               .add(ZAMItems.getRK(ZAMItems.SPONGEBOB_PUKA_A.get()))
               .add(ZAMItems.getRK(ZAMItems.SPONGEBOB_AWARD_WINNERS_A.get()))
               .add(ZAMItems.getRK(ZAMItems.SPONGEBOB_ANDY_ANNORAK.get()))
               .add(ZAMItems.getRK(ZAMItems.SPONGEBOB_SWEET_VICTORY.get()))
               .add(ZAMItems.getRK(ZAMItems.SPONGEBOB_JELLYFISH_JAM.get()))
               .add(ZAMItems.getRK(ZAMItems.SPONGEBOB_THE_RAKE.get()))
               .add(ZAMItems.getRK(ZAMItems.SPONGEBOB_HAWAIIAN_TRAIN.get()))
               .add(ZAMItems.getRK(ZAMItems.SPONGEBOB_GARYS_SONG.get()))
               .add(ZAMItems.getRK(ZAMItems.SPONGEBOB_CHILL_OUT.get()))
               .add(ZAMItems.getRK(ZAMItems.SPONGEBOB_MAUI_BEACH.get()))
               .add(ZAMItems.getRK(ZAMItems.SPONGEBOB_ME_FOR_YOU.get()))
               .add(ZAMItems.getRK(ZAMItems.SPONGEBOB_SURF_BUGGY.get()))
               .add(ZAMItems.getRK(ZAMItems.SPONGEBOB_DRUNKEN_SAILOR.get()))
               .add(ZAMItems.getRK(ZAMItems.SPONGEBOB_CHA_CHA_NOVA.get()))
               .add(ZAMItems.getRK(ZAMItems.SPONGEBOB_KELPY_G.get()))
               .add(ZAMItems.getRK(ZAMItems.SPONGEBOB_CHRISTMAS.get()))
               .add(ZAMItems.getRK(ZAMItems.SPONGEBOB_THEME_SONG.get()));

        tag(ZAMTags.STARDEW_VALLEY_MUSIC_DISCS)
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_OVERTURE.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_SPRING.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_SPRING_2.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_SPRING_3.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_PELICAN_TOWN.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_DISTANT_BANJO.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_SUMMER.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_SUMMER_2.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_SUMMER_3.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_ADVENTURE_GUILD.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_STARDROP_SALOON.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_LUAU_FESTIVAL.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_MOONLIGHT_JELLYFISH.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_FALL.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_FALL_2.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_FALL_3.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_LIBRARY.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_FAIR.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_SPIRITS_EVE.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_WINTER.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_WINTER_2.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_WINTER_3.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_WINTER_FESTIVAL.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_COUNTRY_SHOP.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_CALICO_DESERT.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_CRYSTAL_BELLS.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_FLICKER.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_DEEP_WOODS.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_NIGHT_MARKET.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_SUBMARINE.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_MOVIE_THEATER.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_GINGER_ISLAND.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_LEOS_SONG.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_PROFESSOR_SNAILS_RADIO.get()))
               .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_SUMMIT_CELEBRATION.get()));

        tag(ZAMTags.UNDERTALE_MUSIC_DISCS)
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_UNDERTALE.get()))
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_FALLEN_DOWN.get()))
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_RUINS.get()))
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_HOME.get()))
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_HEARTACHE.get()))
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_SANS.get()))
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_SNOWY.get()))
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_DOGSONG.get()))
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_SHOP.get()))
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_BONETROUSLE.get()))
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_DUMMY.get()))
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_SPEAR_OF_JUSTICE.get()))
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_ANOTHER_MEDIUM.get()))
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_SPIDER_DANCE.get()))
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_ITS_RAINING_SOMEWHERE_ELSE.get()))
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_DEATH_BY_GLAMOUR.get()))
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_ASGORE.get()))
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_FINALE.get()))
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_HOPES_AND_DREAMS.get()))
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_MEGALOVANIA.get()));

        tag(ZAMTags.CASES)
                .add(ZAMItems.getRK(ZAMItems.CASTLE_CRASHERS_CASE.get()))
                .add(ZAMItems.getRK(ZAMItems.COD_ZOMBIES_CASE.get()))
                .add(ZAMItems.getRK(ZAMItems.COUNTER_STRIKE_CASE.get()))
                .add(ZAMItems.getRK(ZAMItems.DRAGON_BALL_CASE.get()))
                .add(ZAMItems.getRK(ZAMItems.ENTERTAINMENT_CASE.get()))
                .add(ZAMItems.getRK(ZAMItems.GAMING_CASE.get()))
                .add(ZAMItems.getRK(ZAMItems.HALO_CASE.get()))
                .add(ZAMItems.getRK(ZAMItems.HOLIDAY_CASE.get()))
                .add(ZAMItems.getRK(ZAMItems.HXH_CASE.get()))
                .add(ZAMItems.getRK(ZAMItems.MINECRAFT_CASE.get()))
                .add(ZAMItems.getRK(ZAMItems.SPONGEBOB_CASE.get()))
                .add(ZAMItems.getRK(ZAMItems.STARDEW_VALLEY_CASE.get()))
                .add(ZAMItems.getRK(ZAMItems.UNDERTALE_CASE.get()));

        tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("minecraft", "sulfur_cube_swallowable")))
                .add(SEA_JELLY_ITEM_KEY);

        tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("minecraft", "sulfur_cube_archetype_fast_flat")))
                .add(SEA_JELLY_ITEM_KEY);

        tag(ConventionalItemTags.MUSIC_DISCS)
                .addTag(ZAMTags.CASTLE_CRASHERS_MUSIC_DISCS)
                .addTag(ZAMTags.COD_ZOMBIES_MUSIC_DISCS)
                .addTag(ZAMTags.COUNTER_STRIKE_MUSIC_DISCS)
                .addTag(ZAMTags.DRAGON_BALL_MUSIC_DISCS)
                .addTag(ZAMTags.ENTERTAINMENT_MUSIC_DISCS)
                .addTag(ZAMTags.GAMING_MUSIC_DISCS)
                .addTag(ZAMTags.HALO_MUSIC_DISCS)
                .addTag(ZAMTags.HOLIDAY_MUSIC_DISCS)
                .addTag(ZAMTags.HXH_MUSIC_DISCS)
                .addTag(ZAMTags.MINECRAFT_MUSIC_DISCS)
                .addTag(ZAMTags.SPONGEBOB_MUSIC_DISCS)
                .addTag(ZAMTags.STARDEW_VALLEY_MUSIC_DISCS)
                .addTag(ZAMTags.UNDERTALE_MUSIC_DISCS);
    }
}
