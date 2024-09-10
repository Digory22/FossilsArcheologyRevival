package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TransparentBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

public class AncientGlassBlock extends TransparentBlock implements DefaultRenderedItem, IDinoUnbreakable {

    public static final BooleanProperty UP = BooleanProperty.create("up");
    public static final BooleanProperty DOWN = BooleanProperty.create("down");
    public static final BooleanProperty NORTH = BooleanProperty.create("north");
    public static final BooleanProperty EAST = BooleanProperty.create("east");
    public static final BooleanProperty SOUTH = BooleanProperty.create("south");
    public static final BooleanProperty WEST = BooleanProperty.create("west");

    @SuppressWarnings("deprecation")
    public AncientGlassBlock() {
        super(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)
            .sound(SoundType.GLASS)
            .strength(1f)
        );
        //this.setLightOpacity(0);
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
        this.registerDefaultState(this.defaultBlockState().setValue(UP, Boolean.valueOf(false))
                .setValue(DOWN, Boolean.valueOf(false))
                .setValue(NORTH, Boolean.valueOf(false))
                .setValue(EAST, Boolean.valueOf(false))
                .setValue(SOUTH, Boolean.valueOf(false))
                .setValue(WEST, Boolean.valueOf(false))
        );
    }

    @Override
    protected int getLightBlock(BlockState state, BlockGetter level, BlockPos pos) {
        return 0;
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor worldIn, BlockPos pos, BlockPos neighborPos) {
        return state.setValue(UP, canFenceConnectTo(worldIn, pos, Direction.UP))
            .setValue(DOWN, canFenceConnectTo(worldIn, pos, Direction.DOWN))
            .setValue(NORTH, canFenceConnectTo(worldIn, pos, Direction.NORTH))
            .setValue(SOUTH, canFenceConnectTo(worldIn, pos, Direction.SOUTH))
            .setValue(EAST, canFenceConnectTo(worldIn, pos, Direction.EAST))
            .setValue(WEST, canFenceConnectTo(worldIn, pos, Direction.WEST));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(UP, DOWN, NORTH, SOUTH, EAST, WEST);
    }

    public int getMetaFromState(BlockState state) {
        return 0;
    }

    private boolean canFenceConnectTo(LevelAccessor world, BlockPos pos, Direction facing) {
        BlockPos other = pos.relative(facing);
        Block block = world.getBlockState(other).getBlock();
        return block == this;
    }

    @Override
    protected boolean isOcclusionShapeFullBlock(BlockState state, BlockGetter level, BlockPos pos) {
        return false;
    }

    @Override
    protected boolean isCollisionShapeFullBlock(BlockState state, BlockGetter level, BlockPos pos) {
        return false;
    }

    @Override
    protected boolean skipRendering(BlockState blockState, BlockState iblockstate, Direction direction) {
        Block block = iblockstate.getBlock();
        if (block == this) {
            return true;
        }
        if (blockState != iblockstate) {
            return true;
        }
        return super.skipRendering(blockState, iblockstate, direction);
    }
}
