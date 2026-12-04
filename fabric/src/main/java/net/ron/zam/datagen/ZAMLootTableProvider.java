package net.ron.zam.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.functions.CopyComponentsFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.ron.zam.registry.ZAMBlocks;

import java.util.concurrent.CompletableFuture;

public class ZAMLootTableProvider extends FabricBlockLootTableProvider {
    public ZAMLootTableProvider(FabricDataOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(ZAMBlocks.OAK_RECORD_RACK.get());
        dropSelf(ZAMBlocks.SPRUCE_RECORD_RACK.get());
        dropSelf(ZAMBlocks.BIRCH_RECORD_RACK.get());
        dropSelf(ZAMBlocks.JUNGLE_RECORD_RACK.get());
        dropSelf(ZAMBlocks.ACACIA_RECORD_RACK.get());
        dropSelf(ZAMBlocks.DARK_OAK_RECORD_RACK.get());
        dropSelf(ZAMBlocks.MANGROVE_RECORD_RACK.get());
        dropSelf(ZAMBlocks.CHERRY_RECORD_RACK.get());
        dropSelf(ZAMBlocks.PALE_OAK_RECORD_RACK.get());
        dropSelf(ZAMBlocks.BAMBOO_RECORD_RACK.get());
        dropSelf(ZAMBlocks.CRIMSON_RECORD_RACK.get());
        dropSelf(ZAMBlocks.WARPED_RECORD_RACK.get());
        dropSelf(ZAMBlocks.POPLAR_RECORD_RACK.get());

        dropSelf(ZAMBlocks.MARINERS_FORTUNE.get());
        dropSelf(ZAMBlocks.SEA_JELLY_BLOCK.get());
        dropOther(ZAMBlocks.SAND_PATH.get(), Blocks.SAND);

        dropCompletionBanner(ZAMBlocks.CASTLE_CRASHERS_COMPLETION_BANNER.get());
        dropCompletionBanner(ZAMBlocks.COD_ZOMBIES_COMPLETION_BANNER.get());
        dropCompletionBanner(ZAMBlocks.COUNTER_STRIKE_COMPLETION_BANNER.get());
        dropCompletionBanner(ZAMBlocks.DRAGON_BALL_COMPLETION_BANNER.get());
        dropCompletionBanner(ZAMBlocks.ENTERTAINMENT_COMPLETION_BANNER.get());
        dropCompletionBanner(ZAMBlocks.GAMING_COMPLETION_BANNER.get());
        dropCompletionBanner(ZAMBlocks.HALO_COMPLETION_BANNER.get());
        dropCompletionBanner(ZAMBlocks.HOLIDAY_COMPLETION_BANNER.get());
        dropCompletionBanner(ZAMBlocks.HXH_COMPLETION_BANNER.get());
        dropCompletionBanner(ZAMBlocks.MINECRAFT_COMPLETION_BANNER.get());
        dropCompletionBanner(ZAMBlocks.SPONGEBOB_COMPLETION_BANNER.get());
        dropCompletionBanner(ZAMBlocks.STARDEW_VALLEY_COMPLETION_BANNER.get());
        dropCompletionBanner(ZAMBlocks.UNDERTALE_COMPLETION_BANNER.get());

        dropSelf(ZAMBlocks.FAIRY_LANTERNS.white().get());
        dropSelf(ZAMBlocks.FAIRY_LANTERNS.lightGray().get());
        dropSelf(ZAMBlocks.FAIRY_LANTERNS.gray().get());
        dropSelf(ZAMBlocks.FAIRY_LANTERNS.black().get());
        dropSelf(ZAMBlocks.FAIRY_LANTERNS.brown().get());
        dropSelf(ZAMBlocks.FAIRY_LANTERNS.red().get());
        dropSelf(ZAMBlocks.FAIRY_LANTERNS.orange().get());
        dropSelf(ZAMBlocks.FAIRY_LANTERNS.yellow().get());
        dropSelf(ZAMBlocks.FAIRY_LANTERNS.lime().get());
        dropSelf(ZAMBlocks.FAIRY_LANTERNS.green().get());
        dropSelf(ZAMBlocks.FAIRY_LANTERNS.cyan().get());
        dropSelf(ZAMBlocks.FAIRY_LANTERNS.lightBlue().get());
        dropSelf(ZAMBlocks.FAIRY_LANTERNS.blue().get());
        dropSelf(ZAMBlocks.FAIRY_LANTERNS.purple().get());
        dropSelf(ZAMBlocks.FAIRY_LANTERNS.magenta().get());
        dropSelf(ZAMBlocks.FAIRY_LANTERNS.pink().get());
    }

    private void dropCompletionBanner(Block block) {
        add(block, createSingleItemTable(block)
                .apply(CopyComponentsFunction.copyComponents(CopyComponentsFunction.Source.BLOCK_ENTITY)
                        .include(DataComponents.CUSTOM_DATA)
                        .include(DataComponents.LORE)));
    }
}

