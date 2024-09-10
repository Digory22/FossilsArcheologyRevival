package fossilsarcheology.server.block;

import fossilsarcheology.server.block.entity.TileEntityVolute;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class VoluteVaseBlock extends VaseBlock {

    public static final AABB AABB = new AABB(0.1F, 0.0F, 0.1F, 0.9F, 0.9F, 0.9F);

    protected VoluteVaseBlock() {
        super("volute");
    }

    @Override
    public Class<? extends BlockEntity> getEntity() {
        return TileEntityVolute.class;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.create(AABB);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TileEntityVolute(pos, state);
    }
}
