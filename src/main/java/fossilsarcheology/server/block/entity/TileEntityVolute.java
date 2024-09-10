package fossilsarcheology.server.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class TileEntityVolute extends TileEntityVase {
    public TileEntityVolute(BlockPos pos, BlockState blockState) {
        super(FABlockEntityRegistry.getBlockEntityByClass(TileEntityVolute.class), pos, blockState);
    }
}
