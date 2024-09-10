package fossilsarcheology.server.block;

import com.mojang.serialization.MapCodec;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.StateDefinition;
import org.jetbrains.annotations.Nullable;

public class SkullBlock extends HorizontalDirectionalBlock implements DefaultRenderedItem {

    public SkullBlock(boolean isActive) {
        super(Properties.ofFullCopy(Blocks.STONE)
            .randomTicks()
            .strength(4f, 15f)
            .lightLevel(value -> isActive ? 15 : 0)
        );
        this.registerDefaultState(this.defaultBlockState().setValue(FACING, Direction.NORTH));
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
        FAItemRegistry.setItemId(this, isActive ? "skull_lantern" : "skull_block");
        //this.setRegistryName(isActive ? "skull_lantern" : "skull_block");
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return null;
    }

    @SuppressWarnings("deprecation")
    @Override
    public BlockState rotate(BlockState state, Rotation rot) {
        return state.setValue(FACING, rot.rotate(state.getValue(FACING)));
    }

    @SuppressWarnings("deprecation")
    @Override
    public BlockState mirror(BlockState state, Mirror mirrorIn) {
        return state.rotate(mirrorIn.getRotation(state.getValue(FACING)));
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

}
