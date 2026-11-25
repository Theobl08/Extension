package net.theobl.extension.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.Fluids;
import org.jspecify.annotations.NullMarked;

import java.util.Map;

@NullMarked
public class EnhancedIronBarsBlock extends IronBarsBlock {
    public static final BooleanProperty UP = PipeBlock.UP;
    public static final BooleanProperty DOWN = PipeBlock.DOWN;
    public static final BooleanProperty UP_NORTH = BooleanProperty.create("up_north");
    public static final BooleanProperty UP_EAST = BooleanProperty.create("up_east");
    public static final BooleanProperty UP_SOUTH = BooleanProperty.create("up_south");
    public static final BooleanProperty UP_WEST = BooleanProperty.create("up_west");
    public static final BooleanProperty DOWN_NORTH = BooleanProperty.create("down_north");
    public static final BooleanProperty DOWN_EAST = BooleanProperty.create("down_east");
    public static final BooleanProperty DOWN_SOUTH = BooleanProperty.create("down_south");
    public static final BooleanProperty DOWN_WEST = BooleanProperty.create("down_west");

    private static final Map<Direction, BooleanProperty> PROPERTY_BY_DIRECTION = PipeBlock.PROPERTY_BY_DIRECTION;

    public EnhancedIronBarsBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(
                this.defaultBlockState()
                        .setValue(UP, false)
                        .setValue(DOWN, false)
                        .setValue(UP_NORTH, false)
                        .setValue(UP_EAST, false)
                        .setValue(UP_SOUTH, false)
                        .setValue(UP_WEST, false)
                        .setValue(DOWN_NORTH, false)
                        .setValue(DOWN_EAST, false)
                        .setValue(DOWN_SOUTH, false)
                        .setValue(DOWN_WEST, false)
        );
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockGetter level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockPos up = pos.above();
        BlockPos down = pos.below();
        BlockState upState = level.getBlockState(up);
        BlockState downState = level.getBlockState(down);
        return super.getStateForPlacement(context)
                .setValue(UP, this.attachesTo(upState,
                        upState.isFaceSturdy(level, up, Direction.DOWN) && upState.getBlock() instanceof EnhancedIronBarsBlock,
                        Direction.DOWN))
                .setValue(DOWN, this.attachesTo(downState,
                        downState.isFaceSturdy(level, down, Direction.UP) && downState.getBlock() instanceof EnhancedIronBarsBlock,
                        Direction.UP))
                .setValue(UP_NORTH, upState.getBlock() instanceof EnhancedIronBarsBlock && upState.getValue(NORTH))
                .setValue(UP_EAST, upState.getBlock() instanceof EnhancedIronBarsBlock && upState.getValue(EAST))
                .setValue(UP_SOUTH, upState.getBlock() instanceof EnhancedIronBarsBlock && upState.getValue(SOUTH))
                .setValue(UP_WEST, upState.getBlock() instanceof EnhancedIronBarsBlock && upState.getValue(WEST))
                .setValue(DOWN_NORTH, downState.getBlock() instanceof EnhancedIronBarsBlock && downState.getValue(NORTH))
                .setValue(DOWN_EAST, downState.getBlock() instanceof EnhancedIronBarsBlock && downState.getValue(EAST))
                .setValue(DOWN_SOUTH, downState.getBlock() instanceof EnhancedIronBarsBlock && downState.getValue(SOUTH))
                .setValue(DOWN_WEST, downState.getBlock() instanceof EnhancedIronBarsBlock && downState.getValue(WEST));
    }

    @Override
    protected BlockState updateShape(
            BlockState state,
            LevelReader level,
            ScheduledTickAccess ticks,
            BlockPos pos,
            Direction directionToNeighbour,
            BlockPos neighbourPos,
            BlockState neighbourState,
            RandomSource random
    ) {
        if (state.getValue(WATERLOGGED)) {
            ticks.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }

//        return state.setValue(
//                PROPERTY_BY_DIRECTION.get(directionToNeighbour),
//                this.attachesTo(neighbourState, neighbourState.isFaceSturdy(level, neighbourPos, directionToNeighbour.getOpposite()), directionToNeighbour.getOpposite())
//        );
        if(neighbourState.getBlock() instanceof EnhancedIronBarsBlock){
            if(directionToNeighbour == Direction.DOWN){
                state = state.setValue(DOWN_NORTH, neighbourState.getValue(NORTH))
                        .setValue(DOWN_EAST, neighbourState.getValue(EAST))
                        .setValue(DOWN_SOUTH, neighbourState.getValue(SOUTH))
                        .setValue(DOWN_WEST, neighbourState.getValue(WEST));
            }
            else if(directionToNeighbour == Direction.UP){
                state = state.setValue(UP_NORTH, neighbourState.getValue(NORTH))
                        .setValue(UP_EAST, neighbourState.getValue(EAST))
                        .setValue(UP_SOUTH, neighbourState.getValue(SOUTH))
                        .setValue(UP_WEST, neighbourState.getValue(WEST));
            }
        }
        else if(neighbourState.getBlock() instanceof AirBlock) { //Block was removed
            if(directionToNeighbour == Direction.DOWN){
                state = state.setValue(DOWN_NORTH, false)
                        .setValue(DOWN_EAST, false)
                        .setValue(DOWN_SOUTH, false)
                        .setValue(DOWN_WEST, false);
            }
            else if(directionToNeighbour == Direction.UP) {
                state = state.setValue(UP_NORTH, false)
                        .setValue(UP_EAST, false)
                        .setValue(UP_SOUTH, false)
                        .setValue(UP_WEST, false);
            }
        }


        return directionToNeighbour.getAxis().isHorizontal()
                ? state.setValue(
                PROPERTY_BY_DIRECTION.get(directionToNeighbour),
                this.attachesTo(neighbourState, neighbourState.isFaceSturdy(level, neighbourPos, directionToNeighbour.getOpposite()), directionToNeighbour.getOpposite())
        )
                : state.setValue(
                PROPERTY_BY_DIRECTION.get(directionToNeighbour),
                this.attachesTo(neighbourState, neighbourState.isFaceSturdy(level, neighbourPos, directionToNeighbour.getOpposite()) && neighbourState.getBlock() instanceof EnhancedIronBarsBlock, directionToNeighbour.getOpposite())
        );
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(UP, DOWN, UP_NORTH, UP_EAST, UP_SOUTH, UP_WEST, DOWN_NORTH, DOWN_EAST, DOWN_SOUTH, DOWN_WEST);
    }
}
