package fossilsarcheology.server.util;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

public class BlockStateUtils {
    public static boolean isOpaqueCube(Level level, BlockPos pos) {
        return Block.isShapeFullBlock(level.getBlockState(pos).getShape(level, pos));
    }

    public static boolean isSideSolid(Level level, BlockPos pos, Direction side) {
        return !level.getBlockState(pos).getCollisionShape(level, pos).getFaceShape(side).isEmpty();
    }
}
