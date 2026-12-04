package net.ron.zam.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DirtPathBlock;
import net.minecraft.world.level.block.state.BlockState;

public class SandPathBlock extends DirtPathBlock {
    public SandPathBlock(Properties properties) {
        super(properties);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState path = defaultBlockState();

        if (!path.canSurvive(context.getLevel(), context.getClickedPos())) {
            return Block.pushEntitiesUp(path, Blocks.SAND.defaultBlockState(), context.getLevel(), context.getClickedPos());
        }

        return super.getStateForPlacement(context);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState,
                                     LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (direction == Direction.UP && !state.canSurvive(level, pos)) {
            return Block.pushEntitiesUp(state, Blocks.SAND.defaultBlockState(), level, pos);
        }

        return super.updateShape(state, direction, neighborState, level, pos, neighborPos);
    }
}
