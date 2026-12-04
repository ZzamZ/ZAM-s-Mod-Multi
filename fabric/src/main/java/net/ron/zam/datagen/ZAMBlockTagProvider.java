package net.ron.zam.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BlockTags;
import net.ron.zam.registry.ZAMBlocks;

import java.util.concurrent.CompletableFuture;

public class ZAMBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ZAMBlockTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.OAK_RECORD_RACK.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.SPRUCE_RECORD_RACK.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.BIRCH_RECORD_RACK.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.JUNGLE_RECORD_RACK.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.ACACIA_RECORD_RACK.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.DARK_OAK_RECORD_RACK.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.MANGROVE_RECORD_RACK.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.CHERRY_RECORD_RACK.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.PALE_OAK_RECORD_RACK.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.BAMBOO_RECORD_RACK.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.CRIMSON_RECORD_RACK.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.WARPED_RECORD_RACK.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.POPLAR_RECORD_RACK.get()).orElseThrow())

                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.FAIRY_LANTERNS.white().get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.FAIRY_LANTERNS.lightGray().get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.FAIRY_LANTERNS.gray().get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.FAIRY_LANTERNS.black().get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.FAIRY_LANTERNS.brown().get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.FAIRY_LANTERNS.red().get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.FAIRY_LANTERNS.orange().get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.FAIRY_LANTERNS.yellow().get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.FAIRY_LANTERNS.lime().get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.FAIRY_LANTERNS.green().get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.FAIRY_LANTERNS.cyan().get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.FAIRY_LANTERNS.lightBlue().get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.FAIRY_LANTERNS.blue().get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.FAIRY_LANTERNS.purple().get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.FAIRY_LANTERNS.magenta().get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.FAIRY_LANTERNS.pink().get()).orElseThrow())

                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.CASTLE_CRASHERS_COMPLETION_BANNER.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.COD_ZOMBIES_COMPLETION_BANNER.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.COUNTER_STRIKE_COMPLETION_BANNER.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.DRAGON_BALL_COMPLETION_BANNER.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.ENTERTAINMENT_COMPLETION_BANNER.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.GAMING_COMPLETION_BANNER.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.HALO_COMPLETION_BANNER.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.HOLIDAY_COMPLETION_BANNER.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.HXH_COMPLETION_BANNER.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.MINECRAFT_COMPLETION_BANNER.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.SPONGEBOB_COMPLETION_BANNER.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.STARDEW_VALLEY_COMPLETION_BANNER.get()).orElseThrow())
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.UNDERTALE_COMPLETION_BANNER.get()).orElseThrow());

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.MARINERS_FORTUNE.get()).orElseThrow());

        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.SAND_PATH.get()).orElseThrow());

        tag(BlockTags.SAND)
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.SAND_PATH.get()).orElseThrow());

        tag(BlockTags.MINEABLE_WITH_HOE)
                .add(BuiltInRegistries.BLOCK.getResourceKey(ZAMBlocks.SEA_JELLY_BLOCK.get()).orElseThrow());
    }
}
