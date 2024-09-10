package fossilsarcheology.server.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class TileEntityAmphora extends TileEntityVase {
    public TileEntityAmphora(BlockPos pos, BlockState blockState) {
        super(FABlockEntityRegistry.getBlockEntityByClass(TileEntityAmphora.class), pos, blockState);
    }
}
