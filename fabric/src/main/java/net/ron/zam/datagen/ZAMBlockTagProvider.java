package net.ron.zam.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.SulfurCubeArchetypes;
import net.ron.zam.registry.ZAMBlocks;

import java.util.concurrent.CompletableFuture;

public class ZAMBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public ZAMBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ZAMBlocks.OAK_RECORD_RACK.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.SPRUCE_RECORD_RACK.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.BIRCH_RECORD_RACK.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.JUNGLE_RECORD_RACK.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.ACACIA_RECORD_RACK.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.DARK_OAK_RECORD_RACK.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.MANGROVE_RECORD_RACK.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.CHERRY_RECORD_RACK.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.PALE_OAK_RECORD_RACK.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.BAMBOO_RECORD_RACK.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.CRIMSON_RECORD_RACK.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.WARPED_RECORD_RACK.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.POPLAR_RECORD_RACK.get().properties().blockIdOrThrow())

                .add(ZAMBlocks.FAIRY_LANTERNS.white().get().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.lightGray().get().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.gray().get().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.black().get().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.brown().get().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.red().get().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.orange().get().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.yellow().get().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.lime().get().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.green().get().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.cyan().get().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.lightBlue().get().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.blue().get().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.purple().get().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.magenta().get().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.pink().get().properties().blockIdOrThrow())

                .add(ZAMBlocks.CASTLE_CRASHERS_COMPLETION_BANNER.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.COD_ZOMBIES_COMPLETION_BANNER.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.COUNTER_STRIKE_COMPLETION_BANNER.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.DRAGON_BALL_COMPLETION_BANNER.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.ENTERTAINMENT_COMPLETION_BANNER.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.GAMING_COMPLETION_BANNER.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.HALO_COMPLETION_BANNER.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.HOLIDAY_COMPLETION_BANNER.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.HXH_COMPLETION_BANNER.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.MINECRAFT_COMPLETION_BANNER.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.SPONGEBOB_COMPLETION_BANNER.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.STARDEW_VALLEY_COMPLETION_BANNER.get().properties().blockIdOrThrow())
                .add(ZAMBlocks.UNDERTALE_COMPLETION_BANNER.get().properties().blockIdOrThrow());

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ZAMBlocks.MARINERS_FORTUNE.get().properties().blockIdOrThrow());

        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(ZAMBlocks.SAND_PATH.get().properties().blockIdOrThrow());

        tag(BlockTags.SAND)
                .add(ZAMBlocks.SAND_PATH.get().properties().blockIdOrThrow());

        tag(BlockTags.MINEABLE_WITH_HOE)
                .add(ZAMBlocks.SEA_JELLY_BLOCK.get().properties().blockIdOrThrow());
    }
}
