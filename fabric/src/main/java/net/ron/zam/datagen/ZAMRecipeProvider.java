package net.ron.zam.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.ron.zam.ZAMMod;
import net.ron.zam.registry.ZAMBlocks;
import net.ron.zam.registry.ZAMItems;
import net.ron.zam.registry.ZAMTags;
import net.ron.zam.registry.ZAMTrimPatterns;

import java.util.concurrent.CompletableFuture;

public class ZAMRecipeProvider extends FabricRecipeProvider {
    public ZAMRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> recipeOutput) {
        return new RecipeProvider(recipes, recipeOutput) {
            @Override
            public void buildRecipes() {
                fairyLanternRecipes(output);

                trimSmithing(ZAMItems.CREST_ARMOR_TRIM_SMITHING_TEMPLATE.get(), ZAMTrimPatterns.CREST, ResourceKey.create(Registries.RECIPE, ZAMMod.id("crest_smithing_trim")));
                trimSmithing(ZAMItems.DWELLER_ARMOR_TRIM_SMITHING_TEMPLATE.get(), ZAMTrimPatterns.DWELLER, ResourceKey.create(Registries.RECIPE, ZAMMod.id("dweller_smithing_trim")));
                trimSmithing(ZAMItems.FROSTY_ARMOR_TRIM_SMITHING_TEMPLATE.get(), ZAMTrimPatterns.FROSTY, ResourceKey.create(Registries.RECIPE, ZAMMod.id("frosty_smithing_trim")));

                shapeless(RecipeCategory.MISC, ZAMItems.CASE_KEY.get())
                        .requires(Items.DIAMOND)
                        .requires(Items.GOLD_NUGGET)
                        .unlockedBy("has_case", has(ZAMTags.CASES)).save(output);

                shaped(RecipeCategory.MISC, ZAMBlocks.OAK_RECORD_RACK.get())
                        .group("zam:record_rack")
                        .pattern("SSS")
                        .pattern("WWW")
                        .define('S', Items.STICK)
                        .define('W', Blocks.OAK_PLANKS)
                        .unlockedBy("has_record_for_oak_record_rack", has(ConventionalItemTags.MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMBlocks.SPRUCE_RECORD_RACK.get())
                        .group("zam:record_rack")
                        .pattern("SSS")
                        .pattern("WWW")
                        .define('S', Items.STICK)
                        .define('W', Blocks.SPRUCE_PLANKS)
                        .unlockedBy("has_record_for_spruce_record_rack", has(ConventionalItemTags.MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMBlocks.BIRCH_RECORD_RACK.get())
                        .group("zam:record_rack")
                        .pattern("SSS")
                        .pattern("WWW")
                        .define('S', Items.STICK)
                        .define('W', Blocks.BIRCH_PLANKS)
                        .unlockedBy("has_record_for_birch_record_rack", has(ConventionalItemTags.MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMBlocks.JUNGLE_RECORD_RACK.get())
                        .group("zam:record_rack")
                        .pattern("SSS")
                        .pattern("WWW")
                        .define('S', Items.STICK)
                        .define('W', Blocks.JUNGLE_PLANKS)
                        .unlockedBy("has_record_for_jungle_record_rack", has(ConventionalItemTags.MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMBlocks.ACACIA_RECORD_RACK.get())
                        .group("zam:record_rack")
                        .pattern("SSS")
                        .pattern("WWW")
                        .define('S', Items.STICK)
                        .define('W', Blocks.ACACIA_PLANKS)
                        .unlockedBy("has_record_for_acacia_record_rack", has(ConventionalItemTags.MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMBlocks.DARK_OAK_RECORD_RACK.get())
                        .group("zam:record_rack")
                        .pattern("SSS")
                        .pattern("WWW")
                        .define('S', Items.STICK)
                        .define('W', Blocks.DARK_OAK_PLANKS)
                        .unlockedBy("has_record_for_dark_oak_record_rack", has(ConventionalItemTags.MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMBlocks.MANGROVE_RECORD_RACK.get())
                        .group("zam:record_rack")
                        .pattern("SSS")
                        .pattern("WWW")
                        .define('S', Items.STICK)
                        .define('W', Blocks.MANGROVE_PLANKS)
                        .unlockedBy("has_record_for_mangrove_record_rack", has(ConventionalItemTags.MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMBlocks.CHERRY_RECORD_RACK.get())
                        .group("zam:record_rack")
                        .pattern("SSS")
                        .pattern("WWW")
                        .define('S', Items.STICK)
                        .define('W', Blocks.CHERRY_PLANKS)
                        .unlockedBy("has_record_for_cherry_record_rack", has(ConventionalItemTags.MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMBlocks.PALE_OAK_RECORD_RACK.get())
                        .group("zam:record_rack")
                        .pattern("SSS")
                        .pattern("WWW")
                        .define('S', Items.STICK)
                        .define('W', Blocks.PALE_OAK_PLANKS)
                        .unlockedBy("has_record_for_pale_oak_record_rack", has(ConventionalItemTags.MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMBlocks.BAMBOO_RECORD_RACK.get())
                        .group("zam:record_rack")
                        .pattern("SSS")
                        .pattern("WWW")
                        .define('S', Items.STICK)
                        .define('W', Blocks.BAMBOO_PLANKS)
                        .unlockedBy("has_record_for_bamboo_record_rack", has(ConventionalItemTags.MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMBlocks.CRIMSON_RECORD_RACK.get())
                        .group("zam:record_rack")
                        .pattern("SSS")
                        .pattern("WWW")
                        .define('S', Items.STICK)
                        .define('W', Blocks.CRIMSON_PLANKS)
                        .unlockedBy("has_record_for_crimson_record_rack", has(ConventionalItemTags.MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMBlocks.WARPED_RECORD_RACK.get())
                        .group("zam:record_rack")
                        .pattern("SSS")
                        .pattern("WWW")
                        .define('S', Items.STICK)
                        .define('W', Blocks.WARPED_PLANKS)
                        .unlockedBy("has_record_for_warped_record_rack", has(ConventionalItemTags.MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMBlocks.POPLAR_RECORD_RACK.get())
                        .group("zam:record_rack")
                        .pattern("SSS")
                        .pattern("WWW")
                        .define('S', Items.STICK)
                        .define('W', Blocks.POPLAR_PLANKS)
                        .unlockedBy("has_record_for_poplar_record_rack", has(ConventionalItemTags.MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.RECORD_SLEEVE.get())
                        .pattern("PPP")
                        .pattern("PEP")
                        .pattern("PPP")
                        .define('P', Items.PAPER)
                        .define('E', Items.EMERALD)
                        .unlockedBy("has_record_for_record_sleeve", has(ConventionalItemTags.MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.MUSIC_BOX.get())
                        .pattern("  G")
                        .pattern("RDE")
                        .pattern("PPP")
                        .define('P', ItemTags.PLANKS)
                        .define('R', Items.REPEATER)
                        .define('D', Items.DIAMOND)
                        .define('E', Items.ECHO_SHARD)
                        .define('G', Items.GOLD_INGOT)
                        .unlockedBy("has_record_for_music_box", has(ConventionalItemTags.MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.CREST_ARMOR_TRIM_SMITHING_TEMPLATE.get(), 2)
                        .pattern("DCD")
                        .pattern("DPD")
                        .pattern("DDD")
                        .define('D', Items.DIAMOND)
                        .define('C', ZAMItems.CREST_ARMOR_TRIM_SMITHING_TEMPLATE.get())
                        .define('P', ZAMItems.SEA_JELLY.get())
                        .unlockedBy("has_crest_template", has(ZAMItems.CREST_ARMOR_TRIM_SMITHING_TEMPLATE.get())).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.DWELLER_ARMOR_TRIM_SMITHING_TEMPLATE.get(), 2)
                        .pattern("DdD")
                        .pattern("DSD")
                        .pattern("DDD")
                        .define('D', Items.DIAMOND)
                        .define('d', ZAMItems.DWELLER_ARMOR_TRIM_SMITHING_TEMPLATE.get())
                        .define('S', Items.STONE)
                        .unlockedBy("has_dweller_template", has(ZAMItems.DWELLER_ARMOR_TRIM_SMITHING_TEMPLATE.get())).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.FROSTY_ARMOR_TRIM_SMITHING_TEMPLATE.get(), 2)
                        .pattern("DFD")
                        .pattern("DSD")
                        .pattern("DDD")
                        .define('D', Items.DIAMOND)
                        .define('F', ZAMItems.FROSTY_ARMOR_TRIM_SMITHING_TEMPLATE.get())
                        .define('S', Items.SNOW_BLOCK)
                        .unlockedBy("has_frosty_template", has(ZAMItems.FROSTY_ARMOR_TRIM_SMITHING_TEMPLATE.get())).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.CASTLE_CRASHERS_CASE.get())
                        .pattern("SS ")
                        .pattern("SS ")
                        .define('S', ZAMTags.CASTLE_CRASHERS_MUSIC_DISCS)
                        .unlockedBy("has_record_for_castle_crashers_case", has(ZAMTags.CASTLE_CRASHERS_MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.COD_ZOMBIES_CASE.get())
                        .pattern("SS ")
                        .pattern("SS ")
                        .define('S', ZAMTags.COD_ZOMBIES_MUSIC_DISCS)
                        .unlockedBy("has_record_for_cod_zombies_case", has(ZAMTags.COD_ZOMBIES_MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.COUNTER_STRIKE_CASE.get())
                        .pattern("SS ")
                        .pattern("SS ")
                        .define('S', ZAMTags.COUNTER_STRIKE_MUSIC_DISCS)
                        .unlockedBy("has_record_for_counter_strike_case", has(ZAMTags.COUNTER_STRIKE_MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.DRAGON_BALL_CASE.get())
                        .pattern("SS ")
                        .pattern("SS ")
                        .define('S', ZAMTags.DRAGON_BALL_MUSIC_DISCS)
                        .unlockedBy("has_record_for_dragon_ball_case", has(ZAMTags.DRAGON_BALL_MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.ENTERTAINMENT_CASE.get())
                        .pattern("SS ")
                        .pattern("SS ")
                        .define('S', ZAMTags.ENTERTAINMENT_MUSIC_DISCS)
                        .unlockedBy("has_record_for_entertainment_case", has(ZAMTags.ENTERTAINMENT_MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.GAMING_CASE.get())
                        .pattern("SS ")
                        .pattern("SS ")
                        .define('S', ZAMTags.GAMING_MUSIC_DISCS)
                        .unlockedBy("has_record_for_gaming_case", has(ZAMTags.GAMING_MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.HALO_CASE.get())
                        .pattern("SS ")
                        .pattern("SS ")
                        .define('S', ZAMTags.HALO_MUSIC_DISCS)
                        .unlockedBy("has_record_for_halo_case", has(ZAMTags.HALO_MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.HOLIDAY_CASE.get())
                        .pattern("SS ")
                        .pattern("SS ")
                        .define('S', ZAMTags.HOLIDAY_MUSIC_DISCS)
                        .unlockedBy("has_record_for_holiday_case", has(ZAMTags.HOLIDAY_MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.HXH_CASE.get())
                        .pattern("SS ")
                        .pattern("SS ")
                        .define('S', ZAMTags.HXH_MUSIC_DISCS)
                        .unlockedBy("has_record_for_hxh_case", has(ZAMTags.HXH_MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.MINECRAFT_CASE.get())
                        .pattern("SS ")
                        .pattern("SS ")
                        .define('S', ZAMTags.MINECRAFT_MUSIC_DISCS)
                        .unlockedBy("has_record_for_minecraft_case", has(ZAMTags.MINECRAFT_MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.SPONGEBOB_CASE.get())
                        .pattern("SS ")
                        .pattern("SS ")
                        .define('S', ZAMTags.SPONGEBOB_MUSIC_DISCS)
                        .unlockedBy("has_record_for_spongebob_case", has(ZAMTags.SPONGEBOB_MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.STARDEW_VALLEY_CASE.get())
                        .pattern("SS ")
                        .pattern("SS ")
                        .define('S', ZAMTags.STARDEW_VALLEY_MUSIC_DISCS)
                        .unlockedBy("has_record_for_stardew_valley_case", has(ZAMTags.STARDEW_VALLEY_MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.UNDERTALE_CASE.get())
                        .pattern("SS ")
                        .pattern("SS ")
                        .define('S', ZAMTags.UNDERTALE_MUSIC_DISCS)
                        .unlockedBy("has_record_for_undertale_case", has(ZAMTags.UNDERTALE_MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ZAMBlocks.SEA_JELLY_BLOCK.get())
                        .pattern("JJJ")
                        .pattern("JJJ")
                        .pattern("JJJ")
                        .define('J', ZAMItems.SEA_JELLY.get())
                        .unlockedBy("has_sea_jelly", has(ZAMItems.SEA_JELLY.get()))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ZAMItems.SEA_JELLY.get(), 9)
                        .requires(ZAMBlocks.SEA_JELLY_BLOCK.get())
                        .unlockedBy("has_sea_jelly_block", has(ZAMBlocks.SEA_JELLY_BLOCK.get()))
                        .save(output);
            }

            private void fairyLanternRecipes(RecipeOutput output) {
                fairyLanternRecipe(output, Items.DYE.black(), ZAMBlocks.FAIRY_LANTERNS.black().get());
                fairyLanternRecipe(output, Items.DYE.blue(), ZAMBlocks.FAIRY_LANTERNS.blue().get());
                fairyLanternRecipe(output, Items.DYE.brown(), ZAMBlocks.FAIRY_LANTERNS.brown().get());
                fairyLanternRecipe(output, Items.DYE.cyan(), ZAMBlocks.FAIRY_LANTERNS.cyan().get());
                fairyLanternRecipe(output, Items.DYE.gray(), ZAMBlocks.FAIRY_LANTERNS.gray().get());
                fairyLanternRecipe(output, Items.DYE.green(), ZAMBlocks.FAIRY_LANTERNS.green().get());
                fairyLanternRecipe(output, Items.DYE.lightBlue(), ZAMBlocks.FAIRY_LANTERNS.lightBlue().get());
                fairyLanternRecipe(output, Items.DYE.lightGray(), ZAMBlocks.FAIRY_LANTERNS.lightGray().get());
                fairyLanternRecipe(output, Items.DYE.lime(), ZAMBlocks.FAIRY_LANTERNS.lime().get());
                fairyLanternRecipe(output, Items.DYE.magenta(), ZAMBlocks.FAIRY_LANTERNS.magenta().get());
                fairyLanternRecipe(output, Items.DYE.orange(), ZAMBlocks.FAIRY_LANTERNS.orange().get());
                fairyLanternRecipe(output, Items.DYE.pink(), ZAMBlocks.FAIRY_LANTERNS.pink().get());
                fairyLanternRecipe(output, Items.DYE.purple(), ZAMBlocks.FAIRY_LANTERNS.purple().get());
                fairyLanternRecipe(output, Items.DYE.red(), ZAMBlocks.FAIRY_LANTERNS.red().get());
                fairyLanternRecipe(output, Items.DYE.white(), ZAMBlocks.FAIRY_LANTERNS.white().get());
                fairyLanternRecipe(output, Items.DYE.yellow(), ZAMBlocks.FAIRY_LANTERNS.yellow().get());
            }

            private void fairyLanternRecipe(RecipeOutput output, ItemLike dye, ItemLike lantern) {
                shaped(RecipeCategory.DECORATIONS, lantern, 4)
                        .group("zam:fairy_lantern")
                        .pattern("LGL")
                        .pattern("LDL")
                        .pattern("LRL")
                        .define('L', Items.LEAF_LITTER)
                        .define('G', Items.GLOW_BERRIES)
                        .define('D', dye)
                        .define('R', Ingredient.of(Items.RESIN_CLUMP, Items.HONEYCOMB))
                        .unlockedBy("has_leaf_litter_for_fairy_lantern", has(Items.LEAF_LITTER))
                        .save(output);
            }
        };
    }

    @Override
    public String getName() {
        return "ZAM Recipes";
    }
}
