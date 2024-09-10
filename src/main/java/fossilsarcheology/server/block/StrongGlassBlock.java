package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.fabric.CustomRenderLayerBlock;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.TransparentBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

public class StrongGlassBlock extends TransparentBlock implements DefaultRenderedItem, IDinoUnbreakable, CustomRenderLayerBlock {

    public static final BooleanProperty UP = BooleanProperty.create("up");
    public static final BooleanProperty DOWN = BooleanProperty.create("down");
    public static final BooleanProperty NORTH = BooleanProperty.create("north");
    public static final BooleanProperty EAST = BooleanProperty.create("east");
    public static final BooleanProperty SOUTH = BooleanProperty.create("south");
    public static final BooleanProperty WEST = BooleanProperty.create("west");

    public StrongGlassBlock() {
        super(Properties.ofFullCopy(Blocks.GLASS)
            .strength(3, 25)
        );
        FAItemRegistry.setItemId(this, "strong_glass");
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

    private boolean canFenceConnectTo(LevelAccessor world, BlockPos pos, Direction facing) {
        BlockPos other = pos.relative(facing);
        Block block = world.getBlockState(other).getBlock();
        return block == this;
    }

    @Override
    public RenderType getRenderLayer() {
        return RenderType.translucent();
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
    protected boolean skipRendering(BlockState state, BlockState adjacentState, Direction direction) {
        Block block = adjacentState.getBlock();
        if (block == this) {
            return true;
        }
        if (state != adjacentState) {
            return false;
        }
        return super.skipRendering(state, adjacentState, direction);
    }

}
