package fossilsarcheology.server.block;

import fossilsarcheology.server.block.entity.TileEntityAmphora;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class AmphoraVaseBlock extends VaseBlock {

    public static final AABB AABB = new AABB(0.15F, 0.0F, 0.15F, 0.85F, 1.3F, 0.85F);

    protected AmphoraVaseBlock() {
        super("amphora");
    }

    @Override
    public Class<? extends BlockEntity> getEntity() {
        return TileEntityAmphora.class;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.create(AABB);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TileEntityAmphora(pos, state);
    }
}
