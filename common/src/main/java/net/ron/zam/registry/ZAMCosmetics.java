package net.ron.zam.registry;

import net.ron.zam.platform.Services;
import net.ron.zam.util.RegistryEntry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.ron.zam.common.component.CosmeticPatternComponent;
import net.ron.zam.util.cosmetic.CosmeticPatterns;
import net.ron.zam.util.cosmetic.CosmeticSounds;
import net.ron.zam.util.cosmetic.CosmeticTarget;

import java.util.List;
import java.util.Optional;

public final class ZAMCosmetics {
    public static final RegistryEntry<Item> CASTLE_CRASHERS_UNICORN_SWORD = ZAMItems.registerItem("castle_crashers_unicorn_sword", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> CASTLE_CRASHERS_DEMON_SWORD = ZAMItems.registerItem("castle_crashers_demon_sword", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> CASTLE_CRASHERS_CHICKEN_SWORD = ZAMItems.registerItem("castle_crashers_chicken_sword", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> CASTLE_CRASHERS_RED_KNIGHT_HELMET = ZAMItems.registerItem("castle_crashers_red_knight_helmet", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> CASTLE_CRASHERS_ORANGE_KNIGHT_HELMET = ZAMItems.registerItem("castle_crashers_orange_knight_helmet", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> CASTLE_CRASHERS_GREEN_KNIGHT_HELMET = ZAMItems.registerItem("castle_crashers_green_knight_helmet", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> CASTLE_CRASHERS_BLUE_KNIGHT_HELMET = ZAMItems.registerItem("castle_crashers_blue_knight_helmet", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> CASTLE_CRASHERS_PURPLE_KNIGHT_HELMET = ZAMItems.registerItem("castle_crashers_purple_knight_helmet", properties -> new Item(properties.rarity(Rarity.EPIC)));

    public static final RegistryEntry<Item> COD_ZOMBIES_HELLS_RETRIEVER = ZAMItems.registerItem("cod_zombies_hells_retriever", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> COD_ZOMBIES_ICE_STAFF = ZAMItems.registerItem("cod_zombies_ice_staff", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> COD_ZOMBIES_WOLF_BOW = ZAMItems.registerItem("cod_zombies_wolf_bow", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> COD_ZOMBIES_APOTHICAN_SWORD = ZAMItems.registerItem("cod_zombies_apothican_sword", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> COD_ZOMBIES_GOLDEN_SPORK = ZAMItems.registerItem("cod_zombies_golden_spork", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> COD_ZOMBIES_MARGWA_MASK = ZAMItems.registerItem("cod_zombies_margwa_mask", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> COD_ZOMBIES_APOTHICAN_MASK = ZAMItems.registerItem("cod_zombies_apothican_mask", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> COD_ZOMBIES_FLAMING_SKULL = ZAMItems.registerItem("cod_zombies_flaming_skull", properties -> new Item(properties.rarity(Rarity.EPIC)));

    public static final RegistryEntry<Item> COUNTER_STRIKE_NIGHTWISH = ZAMItems.registerItem("counter_strike_nightwish", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> COUNTER_STRIKE_DOPPLER_KNIFE = ZAMItems.registerItem("counter_strike_doppler_knife", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> COUNTER_STRIKE_GLITCHPOP_DAGGER = ZAMItems.registerItem("counter_strike_glitchpop_dagger", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> COUNTER_STRIKE_TACTICAL_HEADGEAR = ZAMItems.registerItem("counter_strike_tactical_headgear", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> COUNTER_STRIKE_DUM_NOTE = ZAMItems.registerItem("counter_strike_dum_note", properties -> new Item(properties.rarity(Rarity.EPIC)));

    public static final RegistryEntry<Item> DRAGON_BALL_POWER_POLL = ZAMItems.registerItem("dragon_ball_power_poll", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> DRAGON_BALL_SICKLE_OF_SORROW = ZAMItems.registerItem("dragon_ball_sickle_of_sorrow", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> DRAGON_BALL_SUPER_SAIYAN_HAIR = ZAMItems.registerItem("dragon_ball_super_saiyan_hair", properties -> new Item(properties.rarity(Rarity.EPIC)));

    public static final RegistryEntry<Item> ENTERTAINMENT_LIGHTSABER = ZAMItems.registerItem("entertainment_lightsaber", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> ENTERTAINMENT_STORMBREAKER = ZAMItems.registerItem("entertainment_stormbreaker", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> ENTERTAINMENT_INVERTED_SPEAR_OF_HEAVEN = ZAMItems.registerItem("entertainment_inverted_spear_of_heaven", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> ENTERTAINMENT_GRUNKLE_STAN_HAT = ZAMItems.registerItem("entertainment_grunkle_stan_hat", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> ENTERTAINMENT_DIPPER_HAT = ZAMItems.registerItem("entertainment_dipper_hat", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> ENTERTAINMENT_DARTH_VADER_MASK = ZAMItems.registerItem("entertainment_darth_vader_mask", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> ENTERTAINMENT_AHOY_HAT = ZAMItems.registerItem("entertainment_ahoy_hat", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> ENTERTAINMENT_ADAPTION_WHEEL = ZAMItems.registerItem("entertainment_adaption_wheel", properties -> new Item(properties.rarity(Rarity.EPIC)));

    public static final RegistryEntry<Item> GAMING_BUSTER_SWORD = ZAMItems.registerItem("gaming_buster_sword", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> GAMING_GEM_SHOVEL = ZAMItems.registerItem("gaming_gem_shovel", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> GAMING_TETROMINO_PICKAXE = ZAMItems.registerItem("gaming_tetromino_pickaxe", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> GAMING_GRANNY_CANE = ZAMItems.registerItem("gaming_granny_cane", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> GAMING_PEKKA_MASK = ZAMItems.registerItem("gaming_pekka_mask", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> GAMING_FREDDY_MASK = ZAMItems.registerItem("gaming_freddy_mask", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> GAMING_COWBOY_HAT = ZAMItems.registerItem("gaming_cowboy_hat", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> GAMING_KINGS_CROWN = ZAMItems.registerItem("gaming_kings_crown", properties -> new Item(properties.rarity(Rarity.EPIC)));

    public static final RegistryEntry<Item> HALO_ENERGY_SWORD = ZAMItems.registerItem("halo_energy_sword", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> HALO_GRAVITY_HAMMER = ZAMItems.registerItem("halo_gravity_hammer", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> HALO_NEEDLER = ZAMItems.registerItem("halo_needler", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> HALO_MASTER_CHIEF_HELMET = ZAMItems.registerItem("halo_master_chief_helmet", properties -> new Item(properties.rarity(Rarity.EPIC)));

    public static final RegistryEntry<Item> HOLIDAY_CANDY_CANE = ZAMItems.registerItem("holiday_candy_cane", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> HOLIDAY_CHRISTMAS_TREE = ZAMItems.registerItem("holiday_christmas_tree", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> HOLIDAY_HOCKEY_STICK = ZAMItems.registerItem("holiday_hockey_stick", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> HOLIDAY_SANTA_HAT = ZAMItems.registerItem("holiday_santa_hat", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> HOLIDAY_ANGEL_HALO = ZAMItems.registerItem("holiday_angel_halo", properties -> new Item(properties.rarity(Rarity.EPIC)));

    public static final RegistryEntry<Item> HXH_GONS_FISHING_ROD = ZAMItems.registerItem("hxh_gons_fishing_rod", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> HXH_CRAZY_SLOTS_SCYTHE = ZAMItems.registerItem("hxh_crazy_slots_scythe", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> HXH_GONS_HAIR = ZAMItems.registerItem("hxh_gons_hair", properties -> new Item(properties.rarity(Rarity.EPIC)));

    public static final RegistryEntry<Item> MINECRAFT_PIRATE_CUTLASS = ZAMItems.registerItem("minecraft_pirate_cutlass", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> MINECRAFT_ECHO_OF_THE_VALLEY = ZAMItems.registerItem("minecraft_echo_of_the_valley", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> MINECRAFT_ANCHOR = ZAMItems.registerItem("minecraft_anchor", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> MINECRAFT_BEE_HELMET = ZAMItems.registerItem("minecraft_bee_helmet", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> MINECRAFT_WOLF_HELMET = ZAMItems.registerItem("minecraft_wolf_helmet", properties -> new Item(properties.rarity(Rarity.EPIC)));

    public static final RegistryEntry<Item> SPONGEBOB_GOLDEN_SPATULA = ZAMItems.registerItem("spongebob_golden_spatula", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> SPONGEBOB_JELLYFISHING_NET = ZAMItems.registerItem("spongebob_jellyfishing_net", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> SPONGEBOB_MARLIN_LANCE = ZAMItems.registerItem("spongebob_marlin_lance", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> SPONGEBOB_KRUSTY_KRAB_HAT = ZAMItems.registerItem("spongebob_krusty_krab_hat", properties -> new Item(properties.rarity(Rarity.EPIC)));

    public static final RegistryEntry<Item> STARDEW_VALLEY_DRAGONTOOTH_CUTLASS = ZAMItems.registerItem("stardew_valley_dragontooth_cutlass", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> STARDEW_VALLEY_IRIDIUM_HOE = ZAMItems.registerItem("stardew_valley_iridium_hoe", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> STARDEW_VALLEY_IRIDIUM_FISHING_ROD = ZAMItems.registerItem("stardew_valley_iridium_fishing_rod", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> STARDEW_VALLEY_NEPTUNES_GLAIVE = ZAMItems.registerItem("stardew_valley_neptunes_glaive", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> STARDEW_VALLEY_INFINITY_CROWN = ZAMItems.registerItem("stardew_valley_infinity_crown", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> STARDEW_VALLEY_STRAW_HAT = ZAMItems.registerItem("stardew_valley_straw_hat", properties -> new Item(properties.rarity(Rarity.EPIC)));

    public static final RegistryEntry<Item> UNDERTALE_REAL_KNIFE = ZAMItems.registerItem("undertale_real_knife", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> UNDERTALE_NICE_CREAM_SHOVEL = ZAMItems.registerItem("undertale_nice_cream_shovel", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> UNDERTALE_UNDYNES_SPEAR = ZAMItems.registerItem("undertale_undynes_spear", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> UNDERTALE_GASTER_BLASTER = ZAMItems.registerItem("undertale_gaster_blaster", properties -> new Item(properties.rarity(Rarity.EPIC)));
    public static final RegistryEntry<Item> UNDERTALE_LAMP_SHADE = ZAMItems.registerItem("undertale_lamp_shade", properties -> new Item(properties.rarity(Rarity.EPIC)));

    public static void registerItems() {
    }

    public static void registerCosmetics() {
        register(CASTLE_CRASHERS_UNICORN_SWORD.get(), "Unicorn Sword", "Castle Crashers", CosmeticTarget.SWORD, 0xFFB6C1, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.CASTLE_CRASHERS_COSMETIC_EQUIP.get())));
        register(CASTLE_CRASHERS_DEMON_SWORD.get(), "Demon Sword", "Castle Crashers", CosmeticTarget.SWORD, 0xFF2400, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.CASTLE_CRASHERS_COSMETIC_EQUIP.get())));
        register(CASTLE_CRASHERS_CHICKEN_SWORD.get(), "Chicken Sword", "Castle Crashers", CosmeticTarget.SWORD, 0xFFFFFF, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.CASTLE_CRASHERS_COSMETIC_EQUIP.get())));
        register(CASTLE_CRASHERS_RED_KNIGHT_HELMET.get(), "Red Knight Helmet", "Castle Crashers", CosmeticTarget.HELMET, 0xFF5555, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.CASTLE_CRASHERS_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.RED_KNIGHT_EQUIP.get())));
        register(CASTLE_CRASHERS_ORANGE_KNIGHT_HELMET.get(), "Orange Knight Helmet", "Castle Crashers", CosmeticTarget.HELMET, 0xFFAA00, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.CASTLE_CRASHERS_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.ORANGE_KNIGHT_EQUIP.get())));
        register(CASTLE_CRASHERS_GREEN_KNIGHT_HELMET.get(), "Green Knight Helmet", "Castle Crashers", CosmeticTarget.HELMET, 0x55FF55, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.CASTLE_CRASHERS_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.GREEN_KNIGHT_EQUIP.get())));
        register(CASTLE_CRASHERS_BLUE_KNIGHT_HELMET.get(), "Blue Knight Helmet", "Castle Crashers", CosmeticTarget.HELMET, 0x5555FF, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.CASTLE_CRASHERS_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.BLUE_KNIGHT_EQUIP.get())));
        register(CASTLE_CRASHERS_PURPLE_KNIGHT_HELMET.get(), "Purple Knight Helmet", "Castle Crashers", CosmeticTarget.HELMET, 0xAA00AA, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.CASTLE_CRASHERS_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.PURPLE_KNIGHT_EQUIP.get())));

        register(COD_ZOMBIES_HELLS_RETRIEVER.get(), "Hell's Retriever", "Call of Duty Zombies", CosmeticTarget.AXE, 0x8A0303, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.COD_ZOMBIES_HELLS_RETRIEVER_COSMETIC_EQUIP.get())));
        register(COD_ZOMBIES_ICE_STAFF.get(), "Ull’s Arrow", "Call of Duty Zombies", CosmeticTarget.SPEAR, 0xB8F3FF, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.COD_ZOMBIES_ICE_STAFF_COSMETIC_EQUIP.get())));
        register(COD_ZOMBIES_WOLF_BOW.get(), "Kreeholo lu Kreemasaleet", "Call of Duty Zombies", CosmeticTarget.BOW, 0x9BE8FF, CosmeticSounds.bow(ZAMSounds.getId(ZAMSounds.COD_ZOMBIES_WOLF_BOW_COSMETIC_EQUIP.get()), ZAMSounds.getId(ZAMSounds.COD_ZOMBIES_WOLF_BOW_SHOOT.get())));
        register(COD_ZOMBIES_APOTHICAN_SWORD.get(), "Maroth Zorguamat", "Call of Duty Zombies", CosmeticTarget.SWORD, 0x8A0303, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.COD_ZOMBIES_APOTHICAN_SWORD_COSMETIC_EQUIP.get())));
        register(COD_ZOMBIES_GOLDEN_SPORK.get(), "Golden Spork Knife", "Call of Duty Zombies", CosmeticTarget.KNIFE, CosmeticTarget.SHOVEL, 0xD4AF37, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.COD_ZOMBIES_GOLDEN_SPORK_COSMETIC_EQUIP.get())));
        register(COD_ZOMBIES_MARGWA_MASK.get(), "Margwa Mask", "Call of Duty Zombies", CosmeticTarget.HELMET, 0x526B38, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.COD_ZOMBIES_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.COD_ZOMBIES_MARGWA_EQUIP.get())));
        register(COD_ZOMBIES_APOTHICAN_MASK.get(), "Apothican Mask", "Call of Duty Zombies", CosmeticTarget.HELMET, 0x38264A, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.COD_ZOMBIES_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.COD_ZOMBIES_APOTHICAN_EQUIP.get())));
        register(COD_ZOMBIES_FLAMING_SKULL.get(), "Epic Flaming Skull", "Call of Duty Zombies", CosmeticTarget.HELMET, 0xFF3B0A, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.COD_ZOMBIES_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.COD_ZOMBIES_SKULL_EQUIP.get())));

        register(COUNTER_STRIKE_NIGHTWISH.get(), "Nightwish", "Counter Strike", CosmeticTarget.AXE, 0xE84B9B, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.COUNTER_STRIKE_NIGHTWISH_EQUIP.get())));
        register(COUNTER_STRIKE_DOPPLER_KNIFE.get(), "M9 Bayonet Doppler Sapphire", "Counter Strike", CosmeticTarget.KNIFE, CosmeticTarget.SWORD, 0x6633CC, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.COUNTER_STRIKE_DOPPLER_EQUIP.get())));
        register(COUNTER_STRIKE_GLITCHPOP_DAGGER.get(), "Glitchpop Dagger", "Counter Strike", CosmeticTarget.KNIFE, CosmeticTarget.SWORD, 0x38E6FF, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.COUNTER_STRIKE_GLITCHPOP_EQUIP.get())));
        register(COUNTER_STRIKE_DUM_NOTE.get(), "Sticky Note", "Counter Strike", CosmeticTarget.HELMET, 0xB89A62, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.COUNTER_STRIKE_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.COUNTER_STRIKE_SUS_EQUIP.get())));
        register(COUNTER_STRIKE_TACTICAL_HEADGEAR.get(), "\"Tactical\" Headgear", "Counter Strike", CosmeticTarget.HELMET, 0xB89A62, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.COUNTER_STRIKE_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.COUNTER_STRIKE_TACTICAL_EQUIP.get())));

        register(DRAGON_BALL_POWER_POLL.get(), "Power Poll", "Dragon Ball", CosmeticTarget.SPEAR, 0xCC2222, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.DRAGON_BALL_COSMETIC_EQUIP.get())));
        register(DRAGON_BALL_SICKLE_OF_SORROW.get(), "Sickle of Sorrow", "Dragon Ball", CosmeticTarget.HOE, 0xE040FB, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.DRAGON_BALL_COSMETIC_EQUIP.get())));
        register(DRAGON_BALL_SUPER_SAIYAN_HAIR.get(), "Super Saiyan Hair", "Dragon Ball", CosmeticTarget.HELMET, 0xFFD700, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.DRAGON_BALL_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.DRAGON_BALL_EQUIP.get())));

        register(ENTERTAINMENT_LIGHTSABER.get(), "Lightsaber", "Entertainment", CosmeticTarget.SWORD, 0x3084E3, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.LIGHTSABER_EQUIP.get())));
        register(ENTERTAINMENT_STORMBREAKER.get(), "Stormbreaker", "Entertainment", CosmeticTarget.AXE, 0x7E9EAB, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.STORMBREAKER_EQUIP.get())));
        register(ENTERTAINMENT_INVERTED_SPEAR_OF_HEAVEN.get(), "Inverted Spear of Heaven", "Entertainment", CosmeticTarget.KNIFE, CosmeticTarget.SWORD, 0x817E7E, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.ISOH_EQUIP.get())));
        register(ENTERTAINMENT_DIPPER_HAT.get(), "Pine Tree Hat", "Entertainment", CosmeticTarget.HELMET, 0x88A5E0, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.DIPPER_EQUIP.get())).withEquip(ZAMSounds.getId(SoundEvents.ARMOR_EQUIP_LEATHER.value())));
        register(ENTERTAINMENT_GRUNKLE_STAN_HAT.get(), "Grunkle Stan's Fez", "Entertainment", CosmeticTarget.HELMET, 0x7E3D51, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.STAN_EQUIP.get())).withEquip(ZAMSounds.getId(SoundEvents.ARMOR_EQUIP_LEATHER.value())));
        register(ENTERTAINMENT_ADAPTION_WHEEL.get(), "Adaption Wheel", "Entertainment", CosmeticTarget.HELMET, 0xA6975F, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.ADAPTION_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.ADAPTION_EQUIP.get())));
        register(ENTERTAINMENT_DARTH_VADER_MASK.get(), "Darth Vader Mask", "Entertainment", CosmeticTarget.HELMET, 0x292A2A, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.VADER_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.VADER_EQUIP.get())));
        register(ENTERTAINMENT_AHOY_HAT.get(), "Scoops Ahoy Hat", "Entertainment", CosmeticTarget.HELMET, 0xE9EDFC, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.AHOY_EQUIP.get())).withEquip(ZAMSounds.getId(SoundEvents.ARMOR_EQUIP_LEATHER.value())));

        register(GAMING_BUSTER_SWORD.get(), "Buster Sword", "Gaming", CosmeticTarget.SWORD, 0x817E76, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.GAMING_BUSTER_EQUIP.get())));
        register(GAMING_GEM_SHOVEL.get(), "Gem Shovel", "Gaming", CosmeticTarget.SHOVEL, 0x69D537, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.GAMING_GEM_EQUIP.get())));
        register(GAMING_GRANNY_CANE.get(), "Celia's Cane", "Gaming", CosmeticTarget.MACE, 0x68452F, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.GAMING_GRANNY_EQUIP.get())));
        register(GAMING_TETROMINO_PICKAXE.get(), "Tetromino Pickaxe", "Gaming", CosmeticTarget.PICKAXE, 0x087BB9, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.GAMING_TETRIS_EQUIP.get())));
        register(GAMING_PEKKA_MASK.get(), "P.E.K.K.A Mask", "Gaming", CosmeticTarget.HELMET, 0xDC6AEA, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.GAMING_PEKKA_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.GAMING_PEKKA_EQUIP.get())));
        register(GAMING_KINGS_CROWN.get(), "Kings Crown", "Gaming", CosmeticTarget.HELMET, 0xF8C549, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.GAMING_KING_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.GAMING_KING_EQUIP.get())));
        register(GAMING_FREDDY_MASK.get(), "Freddy Mask", "Gaming", CosmeticTarget.HELMET, 0x7C5332, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.GAMING_FREDDY_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.GAMING_FREDDY_EQUIP.get())));
        register(GAMING_COWBOY_HAT.get(), "Cowboy Hat", "Gaming", CosmeticTarget.HELMET, 0x432E23, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.GAMING_COWBOY_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.GAMING_COWBOY_EQUIP.get())));

        register(HALO_ENERGY_SWORD.get(), "Energy Sword", "Halo", CosmeticTarget.SWORD, 0x7DEBFF, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.HALO_ENERGY_SWORD_EQUIP.get())));
        register(HALO_GRAVITY_HAMMER.get(), "Gravity Hammer", "Halo", CosmeticTarget.MACE, 0x687580, CosmeticSounds.mace(ZAMSounds.getId(ZAMSounds.HALO_COSMETIC_EQUIP.get()), ZAMSounds.getId(ZAMSounds.HALO_MACE_HIT.get())));
        register(HALO_NEEDLER.get(), "Needler", "Halo", CosmeticTarget.BOW, 0xE75BD9, CosmeticSounds.bow(ZAMSounds.getId(ZAMSounds.HALO_NEEDLER_EQUIP.get()), ZAMSounds.getId(ZAMSounds.HALO_BOW_SHOOT.get())));
        register(HALO_MASTER_CHIEF_HELMET.get(), "Master Chief Helmet", "Halo", CosmeticTarget.HELMET, 0x78864A, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.HALO_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.HALO_EQUIP.get())));

        register(HOLIDAY_CANDY_CANE.get(), "Candy Cane", "Holiday", CosmeticTarget.HOE, 0xC62828, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.HOLIDAY_COSMETIC_EQUIP.get())));
        register(HOLIDAY_CHRISTMAS_TREE.get(), "Christmas Tree", "Holiday", CosmeticTarget.SPEAR, 0x2E7D32, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.HOLIDAY_COSMETIC_EQUIP.get())));
        register(HOLIDAY_HOCKEY_STICK.get(), "Hockey Stick", "Holiday", CosmeticTarget.HOE, 0x4B3621, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.HOLIDAY_COSMETIC_EQUIP.get())));
        register(HOLIDAY_SANTA_HAT.get(), "Santa Hat", "Holiday", CosmeticTarget.HELMET, 0xC62828, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.HOLIDAY_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.HOLIDAY_EQUIP.get())));
        register(HOLIDAY_ANGEL_HALO.get(), "Angel Halo", "Holiday", CosmeticTarget.HELMET, 0xFFE066, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.HOLIDAY_HALO_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.HOLIDAY_ANGEL_HALO_EQUIP.get())));

        register(HXH_GONS_FISHING_ROD.get(), "Gon's Fishing Rod", "Hunter X Hunter", CosmeticTarget.FISHING_ROD, 0x4A9B45, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.HXH_COSMETIC_EQUIP.get())));
        register(HXH_CRAZY_SLOTS_SCYTHE.get(), "Crazy Slots Scythe", "Hunter X Hunter", CosmeticTarget.HOE, 0xC0C0C0, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.HXH_COSMETIC_EQUIP.get())));
        register(HXH_GONS_HAIR.get(), "Gon's Hair", "Hunter X Hunter", CosmeticTarget.HELMET, 0x173D24, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.HXH_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.HXH_EQUIP.get())));

        register(MINECRAFT_PIRATE_CUTLASS.get(), "Pirate Cutlass", "Minecraft", CosmeticTarget.SWORD, 0xA3BEC9, CosmeticSounds.apply(ZAMSounds.getId(SoundEvents.ARMOR_EQUIP_GENERIC.value())));
        register(MINECRAFT_ANCHOR.get(), "Anchor", "Minecraft", CosmeticTarget.MACE, 0x647D87, CosmeticSounds.apply(ZAMSounds.getId(SoundEvents.ARMOR_EQUIP_GENERIC.value())));
        register(MINECRAFT_ECHO_OF_THE_VALLEY.get(), "Echo of the Valley", "Minecraft", CosmeticTarget.BOW, 0x5E8746, CosmeticSounds.apply(ZAMSounds.getId(SoundEvents.ARMOR_EQUIP_GENERIC.value())));
        register(MINECRAFT_BEE_HELMET.get(), "Bee Helmet", "Minecraft", CosmeticTarget.HELMET, 0xF2C94C, CosmeticSounds.apply(ZAMSounds.getId(SoundEvents.ARMOR_EQUIP_GENERIC.value())).withEquip(ZAMSounds.getId(ZAMSounds.MINECRAFT_BEE_EQUIP.get())));
        register(MINECRAFT_WOLF_HELMET.get(), "Wolf Helmet", "Minecraft", CosmeticTarget.HELMET, 0xB8B8B8, CosmeticSounds.apply(ZAMSounds.getId(SoundEvents.ARMOR_EQUIP_GENERIC.value())).withEquip(ZAMSounds.getId(ZAMSounds.MINECRAFT_WOLF_EQUIP.get())));

        register(SPONGEBOB_GOLDEN_SPATULA.get(), "Golden Spatula", "SpongeBob SquarePants", CosmeticTarget.SHOVEL, 0xFFD700, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.SPONGEBOB_COSMETIC_EQUIP.get())));
        register(SPONGEBOB_JELLYFISHING_NET.get(), "Jellyfishing Net", "SpongeBob SquarePants", CosmeticTarget.SHOVEL, 0x9B6A3C, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.SPONGEBOB_COSMETIC_EQUIP.get())));
        register(SPONGEBOB_MARLIN_LANCE.get(), "Marlin Lance", "SpongeBob SquarePants", CosmeticTarget.SPEAR, 0x287FA3, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.SPONGEBOB_COSMETIC_EQUIP.get())));
        register(SPONGEBOB_KRUSTY_KRAB_HAT.get(), "Krusty Krab Hat", "SpongeBob SquarePants", CosmeticTarget.HELMET, 0x4FA3D1, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.SPONGEBOB_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.SPONGEBOB_EQUIP.get())));

        register(STARDEW_VALLEY_DRAGONTOOTH_CUTLASS.get(), "Dragontooth Cutlass", "Stardew Valley", CosmeticTarget.SWORD, 0x9B5DE5, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.STARDEW_VALLEY_COSMETIC_EQUIP.get())));
        register(STARDEW_VALLEY_IRIDIUM_HOE.get(), "Iridium Hoe", "Stardew Valley", CosmeticTarget.HOE, 0x9B5DE5, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.STARDEW_VALLEY_COSMETIC_EQUIP.get())));
        register(STARDEW_VALLEY_IRIDIUM_FISHING_ROD.get(), "Iridium Fishing Rod", "Stardew Valley", CosmeticTarget.FISHING_ROD, 0x9B5DE5, CosmeticSounds.fishing(ZAMSounds.getId(ZAMSounds.STARDEW_VALLEY_COSMETIC_EQUIP.get()), ZAMSounds.getId(ZAMSounds.STARDEW_VALLEY_FISHING_CAST.get()), ZAMSounds.getId(ZAMSounds.STARDEW_VALLEY_FISHING_BITE.get()), ZAMSounds.getId(ZAMSounds.STARDEW_VALLEY_FISHING_PULL.get())));
        register(STARDEW_VALLEY_NEPTUNES_GLAIVE.get(), "Neptune's Glaive", "Stardew Valley", CosmeticTarget.SWORD, 0x59C9B5, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.STARDEW_VALLEY_COSMETIC_EQUIP.get())));
        register(STARDEW_VALLEY_INFINITY_CROWN.get(), "Infinity Crown", "Stardew Valley", CosmeticTarget.HELMET, 0xB11226, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.STARDEW_VALLEY_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.STARDEW_VALLEY_EQUIP_1.get())));
        register(STARDEW_VALLEY_STRAW_HAT.get(), "Straw Hat", "Stardew Valley", CosmeticTarget.HELMET, 0xD6A84B, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.STARDEW_VALLEY_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.STARDEW_VALLEY_EQUIP_2.get())));

        register(UNDERTALE_REAL_KNIFE.get(), "Real Knife", "Undertale", CosmeticTarget.KNIFE, CosmeticTarget.SWORD, 0xFF2400, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.UNDERTALE_COSMETIC_EQUIP.get())));
        register(UNDERTALE_NICE_CREAM_SHOVEL.get(), "Nice Cream Shovel", "Undertale", CosmeticTarget.SHOVEL, 0x40D6C8, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.UNDERTALE_COSMETIC_EQUIP.get())));
        register(UNDERTALE_UNDYNES_SPEAR.get(), "Undyne's Spear", "Undertale", CosmeticTarget.SPEAR, 0x00BFFF, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.UNDERTALE_COSMETIC_EQUIP.get())));
        register(UNDERTALE_GASTER_BLASTER.get(), "Gaster Blaster", "Undertale", CosmeticTarget.BOW, 0x00A2FF, CosmeticSounds.bow(ZAMSounds.getId(ZAMSounds.UNDERTALE_COSMETIC_EQUIP.get()), ZAMSounds.getId(ZAMSounds.UNDERTALE_BOW_SHOOT.get())));
        register(UNDERTALE_LAMP_SHADE.get(), "Lamp Shade", "Undertale", CosmeticTarget.HELMET, 0x8FCDD0, CosmeticSounds.apply(ZAMSounds.getId(ZAMSounds.UNDERTALE_COSMETIC_EQUIP.get())).withEquip(ZAMSounds.getId(ZAMSounds.UNDERTALE_EQUIP.get())));
    }

    private static void register(Item cosmetic, String name, String collection, CosmeticTarget target, int color, CosmeticSounds sounds) {
        register(cosmetic, name, collection, new CosmeticTarget[]{target}, color, sounds);
    }

    private static void register(Item cosmetic, String name, String collection, CosmeticTarget target, CosmeticTarget secondTarget, int color, CosmeticSounds sounds) {
        register(cosmetic, name, collection, new CosmeticTarget[]{target, secondTarget}, color, sounds);
    }

    private static void register(Item cosmetic, String name, String collection, CosmeticTarget[] targets, int color, CosmeticSounds sounds) {
        CosmeticTarget target = targets[0];
        List<CosmeticTarget> additionalTargets = List.of(targets).subList(1, targets.length);
        ResourceLocation skinId = BuiltInRegistries.ITEM.getKey(cosmetic);
        CosmeticPatternComponent definition = new CosmeticPatternComponent(skinId, skinId, name, collection, target, color, sounds.apply(), sounds.equip(), sounds.cast(), sounds.bite(), sounds.reel(),
                Optional.empty(), sounds.shoot(), sounds.attack(), additionalTargets);

        CosmeticPatterns.register(skinId, cosmeticTemplate(target), definition);
    }

    public static Item cosmeticTemplate(CosmeticTarget target) {
        return switch (target) {
            case SWORD -> ZAMItems.SWORD_COSMETIC_PATTERN.get();
            case PICKAXE -> ZAMItems.PICKAXE_COSMETIC_PATTERN.get();
            case SHOVEL -> ZAMItems.SHOVEL_COSMETIC_PATTERN.get();
            case AXE -> ZAMItems.AXE_COSMETIC_PATTERN.get();
            case HOE -> ZAMItems.HOE_COSMETIC_PATTERN.get();
            case KNIFE -> ZAMItems.KNIFE_COSMETIC_PATTERN.get();
            case SPEAR -> ZAMItems.SPEAR_COSMETIC_PATTERN.get();
            case MACE -> ZAMItems.MACE_COSMETIC_PATTERN.get();
            case FISHING_ROD -> ZAMItems.FISHING_ROD_COSMETIC_PATTERN.get();
            case HELMET -> ZAMItems.HELMET_COSMETIC_PATTERN.get();
            case SHEARS -> ZAMItems.SHEARS_COSMETIC_PATTERN.get();
            case BOW -> ZAMItems.BOW_COSMETIC_PATTERN.get();
        };
    }
}