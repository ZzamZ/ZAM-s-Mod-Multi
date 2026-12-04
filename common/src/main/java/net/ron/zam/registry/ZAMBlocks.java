package net.ron.zam.registry;

import net.ron.zam.platform.Services;
import net.ron.zam.util.RegistryEntry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.ron.zam.ZAMMod;
import net.ron.zam.common.block.FairyLanternBlock;
import net.ron.zam.common.block.SandPathBlock;
import net.ron.zam.common.block.SeaJellyBlock;
import net.ron.zam.common.block.banner.CompletionBannerBlock;
import net.ron.zam.common.block.fortune.MarinersFortuneChestBlock;
import net.ron.zam.common.block.record_rack.RecordRackBlock;
import net.ron.zam.common.item.CompletionBannerItem;
import net.ron.zam.common.item.MarinersFortuneBlockItem;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;

public final class ZAMBlocks {
    private static final List<RegistryEntry<CompletionBannerBlock>> COMPLETION_BANNERS = new ArrayList<>();

    public static final RegistryEntry<CompletionBannerBlock> CASTLE_CRASHERS_COMPLETION_BANNER = completionBanner("castle_crashers_completion_banner", "Castle Crashers");
    public static final RegistryEntry<CompletionBannerBlock> COD_ZOMBIES_COMPLETION_BANNER = completionBanner("cod_zombies_completion_banner", "Call of Duty Zombies");
    public static final RegistryEntry<CompletionBannerBlock> COUNTER_STRIKE_COMPLETION_BANNER = completionBanner("counter_strike_completion_banner", "Counter Strike");
    public static final RegistryEntry<CompletionBannerBlock> DRAGON_BALL_COMPLETION_BANNER = completionBanner("dragon_ball_completion_banner", "Dragon Ball");
    public static final RegistryEntry<CompletionBannerBlock> ENTERTAINMENT_COMPLETION_BANNER = completionBanner("entertainment_completion_banner", "Entertainment");
    public static final RegistryEntry<CompletionBannerBlock> GAMING_COMPLETION_BANNER = completionBanner("gaming_completion_banner", "Gaming");
    public static final RegistryEntry<CompletionBannerBlock> HALO_COMPLETION_BANNER = completionBanner("halo_completion_banner", "Halo");
    public static final RegistryEntry<CompletionBannerBlock> HOLIDAY_COMPLETION_BANNER = completionBanner("holiday_completion_banner", "Holiday");
    public static final RegistryEntry<CompletionBannerBlock> HXH_COMPLETION_BANNER = completionBanner("hxh_completion_banner", "Hunter X Hunter");
    public static final RegistryEntry<CompletionBannerBlock> MINECRAFT_COMPLETION_BANNER = completionBanner("minecraft_completion_banner", "Minecraft");
    public static final RegistryEntry<CompletionBannerBlock> SPONGEBOB_COMPLETION_BANNER = completionBanner("spongebob_completion_banner", "SpongeBob SquarePants");
    public static final RegistryEntry<CompletionBannerBlock> STARDEW_VALLEY_COMPLETION_BANNER = completionBanner("stardew_valley_completion_banner", "Stardew Valley");
    public static final RegistryEntry<CompletionBannerBlock> UNDERTALE_COMPLETION_BANNER = completionBanner("undertale_completion_banner", "Undertale");

    public static final RegistryEntry<Block> SEA_JELLY_BLOCK = registerBlock("sea_jelly_block", properties -> new SeaJellyBlock(properties.mapColor(MapColor.COLOR_LIGHT_BLUE).strength(0.3F).lightLevel(state -> 15).sound(SoundType.FROGLIGHT)));
    public static final RegistryEntry<Block> MARINERS_FORTUNE = registerBlock("mariners_fortune", properties -> new MarinersFortuneChestBlock(() -> ZAMBlockEntities.MARINERS_FORTUNE_CHEST.get(), properties.mapColor(MapColor.METAL).strength(3.0F, 6.0F).sound(SoundType.METAL)), (block, properties) -> new MarinersFortuneBlockItem(block, properties.rarity(Rarity.RARE)));
    public static final RegistryEntry<Block> SAND_PATH = registerBlock("sand_path", properties -> new SandPathBlock(properties.mapColor(MapColor.SAND).strength(0.25F).sound(SoundType.SAND).instrument(NoteBlockInstrument.SNARE).pushReaction(PushReaction.DESTROY)));

    public static final RegistryEntry<Block> OAK_RECORD_RACK = recordRack("oak_record_rack", SoundType.WOOD);
    public static final RegistryEntry<Block> SPRUCE_RECORD_RACK = recordRack("spruce_record_rack", SoundType.WOOD);
    public static final RegistryEntry<Block> BIRCH_RECORD_RACK = recordRack("birch_record_rack", SoundType.WOOD);
    public static final RegistryEntry<Block> DARK_OAK_RECORD_RACK = recordRack("dark_oak_record_rack", SoundType.WOOD);
    public static final RegistryEntry<Block> MANGROVE_RECORD_RACK = recordRack("mangrove_record_rack", SoundType.WOOD);
    public static final RegistryEntry<Block> CHERRY_RECORD_RACK = recordRack("cherry_record_rack", SoundType.CHERRY_WOOD);
    public static final RegistryEntry<Block> JUNGLE_RECORD_RACK = recordRack("jungle_record_rack", SoundType.WOOD);
    public static final RegistryEntry<Block> ACACIA_RECORD_RACK = recordRack("acacia_record_rack", SoundType.WOOD);
    public static final RegistryEntry<Block> CRIMSON_RECORD_RACK = recordRack("crimson_record_rack", SoundType.NETHER_WOOD);
    public static final RegistryEntry<Block> BAMBOO_RECORD_RACK = recordRack("bamboo_record_rack", SoundType.BAMBOO_WOOD);
    public static final RegistryEntry<Block> WARPED_RECORD_RACK = recordRack("warped_record_rack", SoundType.NETHER_WOOD);
    public static final RegistryEntry<Block> PALE_OAK_RECORD_RACK = recordRack("pale_oak_record_rack", SoundType.WOOD);
    public static final RegistryEntry<Block> POPLAR_RECORD_RACK = recordRack("poplar_record_rack", SoundType.WOOD);

    public static final FairyLanterns FAIRY_LANTERNS = new FairyLanterns(
            fairyLantern(DyeColor.WHITE), fairyLantern(DyeColor.ORANGE), fairyLantern(DyeColor.MAGENTA), fairyLantern(DyeColor.LIGHT_BLUE),
            fairyLantern(DyeColor.YELLOW), fairyLantern(DyeColor.LIME), fairyLantern(DyeColor.PINK), fairyLantern(DyeColor.GRAY),
            fairyLantern(DyeColor.LIGHT_GRAY), fairyLantern(DyeColor.CYAN), fairyLantern(DyeColor.PURPLE), fairyLantern(DyeColor.BLUE),
            fairyLantern(DyeColor.BROWN), fairyLantern(DyeColor.GREEN), fairyLantern(DyeColor.RED), fairyLantern(DyeColor.BLACK));

    public static List<CompletionBannerBlock> completionBanners() {
        return COMPLETION_BANNERS.stream().map(RegistryEntry::get).toList();
    }

    private static RegistryEntry<CompletionBannerBlock> completionBanner(String name, String collection) {
        RegistryEntry<CompletionBannerBlock> banner = registerBlock(name, properties -> new CompletionBannerBlock(properties.mapColor(MapColor.WOOL).strength(1.0F).sound(SoundType.WOOD).noOcclusion().pushReaction(PushReaction.DESTROY)),
                (block, properties) -> new CompletionBannerItem(block, collection, properties.rarity(Rarity.EPIC)));
        COMPLETION_BANNERS.add(banner);
        return banner;
    }

    private static RegistryEntry<FairyLanternBlock> fairyLantern(DyeColor color) {
        return fairyLantern(color.getSerializedName() + "_fairy_lantern", color == DyeColor.WHITE ? MapColor.TERRACOTTA_BROWN : color.getMapColor());
    }

    public record FairyLanterns(RegistryEntry<FairyLanternBlock> white, RegistryEntry<FairyLanternBlock> orange, RegistryEntry<FairyLanternBlock> magenta, RegistryEntry<FairyLanternBlock> lightBlue, RegistryEntry<FairyLanternBlock> yellow, RegistryEntry<FairyLanternBlock> lime,
                                RegistryEntry<FairyLanternBlock> pink, RegistryEntry<FairyLanternBlock> gray, RegistryEntry<FairyLanternBlock> lightGray, RegistryEntry<FairyLanternBlock> cyan, RegistryEntry<FairyLanternBlock> purple, RegistryEntry<FairyLanternBlock> blue,
                                RegistryEntry<FairyLanternBlock> brown, RegistryEntry<FairyLanternBlock> green, RegistryEntry<FairyLanternBlock> red, RegistryEntry<FairyLanternBlock> black) {
    }

    private static RegistryEntry<Block> recordRack(String name, SoundType sound) {
        return registerBlock(name, properties -> new RecordRackBlock(properties.strength(1.0F).sound(sound)));
    }

    private static RegistryEntry<FairyLanternBlock> fairyLantern(String name, MapColor color) {
        return registerBlock(name, properties -> new FairyLanternBlock(properties.mapColor(color).strength(2.0F, 3.0F)
                .sound(ZAMSoundTypes.FAIRY_LANTERN).lightLevel(state -> 15)));
    }

    private static <T extends Block> RegistryEntry<T> registerBlockWithoutBlockItem(String name, Function<BlockBehaviour.Properties, T> factory) {
        var id = ZAMMod.id(name);
        return Services.PLATFORM.register(BuiltInRegistries.BLOCK, id,
                () -> factory.apply(BlockBehaviour.Properties.of()));
    }

    private static <T extends Block> RegistryEntry<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> factory) {
        return registerBlock(name, factory, BlockItem::new);
    }

    private static <T extends Block> RegistryEntry<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> factory, BiFunction<T, Item.Properties, BlockItem> itemFactory) {
        RegistryEntry<T> block = registerBlockWithoutBlockItem(name, factory);
        registerBlockItem(name, block, itemFactory);
        return block;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryEntry<T> block, BiFunction<T, Item.Properties, BlockItem> itemFactory) {
        ZAMItems.registerItem(name, properties -> itemFactory.apply(block.get(), properties));
    }

    public static void registerBlocks() {
        ZAMMod.LOGGER.info("Registering Blocks for {}", ZAMMod.MOD_ID);
    }
}
