package fossilsarcheology.server.block.entity;

import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.state.BlockState;

public class TileEntityBubbleBlower extends BlockEntity implements BlockEntityTicker {
    public TileEntityBubbleBlower(BlockPos pos, BlockState blockState) {
        super(FABlockEntityRegistry.getBlockEntityByClass(TileEntityBubbleBlower.class), pos, blockState);
    }

    @Override
    public void tick(Level level, BlockPos blockPos, BlockState blockState, BlockEntity blockEntity) {
        if (this.level.getBestNeighborSignal(blockPos) > 0) {
            float i = blockPos.getX() + 0.5F;
            float j = blockPos.getY() + 0.5F;
            float k = blockPos.getZ() + 0.5F;
            float d0 = 1.5F;
            for (EntityPrehistoric dino : level.getEntitiesOfClass(EntityPrehistoric.class, new AABB((double) i - d0, (double) j - d0, (double) k - d0, (double) i + d0, (double) j + d0, (double) k + d0))) {
                dino.doPlayBonus(15);
            }
        }

    }
}
