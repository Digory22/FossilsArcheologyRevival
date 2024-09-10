package fossilsarcheology.server.block;

import fossilsarcheology.server.block.entity.TileEntityKylix;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class KylixVaseBlock extends VaseBlock {

    public static final AABB AABB = new AABB(0.25F, 0.0F, 0.25F, 0.75F, 0.5F, 0.75F);

    protected KylixVaseBlock() {
        super("kylix");
    }

    @Override
    public Class<? extends BlockEntity> getEntity() {
        return TileEntityKylix.class;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.create(AABB);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TileEntityKylix(pos, state);
    }
}
