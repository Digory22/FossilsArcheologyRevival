package fossilsarcheology.server.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class TileEntityKylix extends TileEntityVase {
    public TileEntityKylix(BlockPos pos, BlockState blockState) {
        super(FABlockEntityRegistry.getBlockEntityByClass(TileEntityKylix.class), pos, blockState);
    }
}
