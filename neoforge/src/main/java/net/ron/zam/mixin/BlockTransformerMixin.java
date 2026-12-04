package net.ron.zam.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.core.Direction;
import net.minecraft.core.component.BlockTransformer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.ron.zam.registry.ZAMBlocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.ArrayList;
import java.util.List;

@Mixin(BlockTransformer.class)
public abstract class BlockTransformerMixin {
    @ModifyExpressionValue(method = "transformBlock", at = @At(value = "FIELD",
            target = "Lnet/minecraft/core/component/BlockTransformer;transforms:Ljava/util/List;"))
    private List<BlockTransformer.BlockTransformData> zam$addSandPath(
            List<BlockTransformer.BlockTransformData> transforms, UseOnContext context) {
        if (!context.getItemInHand().is(ItemTags.SHOVELS)
                || !context.getLevel().getBlockState(context.getClickedPos()).is(Blocks.SAND)) {
            return transforms;
        }
        var extended = new ArrayList<>(transforms);
        extended.add(BlockTransformer.BlockTransformData.builder(
                        BlockPredicate.allOf(BlockPredicate.matchesBlocks(Blocks.SAND),
                                BlockPredicate.matchesTag(Direction.UP, BlockTags.AIR)),
                        ZAMBlocks.SAND_PATH.get())
                .sound(SoundEvents.SHOVEL_FLATTEN)
                .disallowedFaces(List.of(Direction.DOWN))
                .build());
        return extended;
    }
}
