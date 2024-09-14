package fossilsarcheology.server.block;

import com.mojang.serialization.MapCodec;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.block.entity.TileEntityFeeder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class FeederBlock extends BaseEntityBlock implements DefaultRenderedItem, IDinoUnbreakable {
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    public static final BooleanProperty HERB = BooleanProperty.create("herb");
    public static final BooleanProperty CARN = BooleanProperty.create("carn");

    protected FeederBlock() {
        //super(Material.IRON);
        super(
            BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
                .strength(3)
        );
        this.registerDefaultState(
            this.defaultBlockState()
                .setValue(FACING, Direction.NORTH)
                .setValue(HERB, false)
                .setValue(CARN, false)
        );
    }

    public static void updateFeederBlockState(boolean herb, boolean carn, Level world, BlockPos pos) {
        BlockState state = world.getBlockState(pos);
        if (state.getValue(HERB) != herb || state.getValue(CARN) != carn) {
            BlockEntity entity = world.getBlockEntity(pos);
            world.setBlockAndUpdate(pos, state.setValue(HERB, herb).setValue(CARN, carn));
            world.setBlockEntity(entity);
        }
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return null;
    }

    @SuppressWarnings("deprecation")
    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!world.isClientSide) {
            player.openMenu((TileEntityFeeder) world.getBlockEntity(pos));
        }
        return InteractionResult.SUCCESS;
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        return ($, pos, blockState, blockEntity) -> {
            if (blockEntity instanceof TileEntityFeeder feeder) {
                feeder.tick(level, pos, blockState, feeder);
            }
        };
    }

    /*private void setDefaultFacing(Level world, BlockPos pos, BlockState state) {
        if (!world.isClientSide) {
            BlockState northState = world.getBlockState(pos.north());
            BlockState southState = world.getBlockState(pos.south());
            BlockState westState = world.getBlockState(pos.west());
            BlockState eastState = world.getBlockState(pos.east());
            Direction facing = state.getValue(FACING);

            if (facing == Direction.NORTH && northState.isFullBlock() && !southState.isFullBlock()) {
                facing = Direction.SOUTH;
            } else if (facing == Direction.SOUTH && southState.isFullBlock() && !northState.isFullBlock()) {
                facing = Direction.NORTH;
            } else if (facing == Direction.WEST && westState.isFullBlock() && !eastState.isFullBlock()) {
                facing = Direction.EAST;
            } else if (facing == Direction.EAST && eastState.isFullBlock() && !westState.isFullBlock()) {
                facing = Direction.WEST;
            }

            world.setBlockAndUpdate(pos, state.setValue(FACING, facing), 2);
        }
    }*/

    @Override
    public void setPlacedBy(Level worldIn, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        worldIn.setBlock(pos, state.setValue(FACING, placer.getDirection().getOpposite()), 2);
    }

    @SuppressWarnings("deprecation")
    /*@Override
    public BlockState getStateFromMeta(int meta) {
        Direction facing = Direction.byHorizontalIndex(meta & 3);
        if (facing.getAxis() == Direction.Axis.Y) {
            facing = Direction.NORTH;
        }
        boolean herb = (meta >> 2 & 1) != 0;
        boolean carn = (meta >> 3 & 1) != 0;
        return this.defaultBlockState().setValue(FACING, facing).setValue(HERB, herb).setValue(CARN, carn);
    }

    @Override
    public int getMetaFromState(BlockState state) {
        return state.getValue(FACING).getHorizontalIndex()
                | (state.getValue(HERB) ? 1 : 0) << 2
                | (state.getValue(CARN) ? 1 : 0) << 3;
    }*/

    @Override
    public BlockState rotate(BlockState state, Rotation rot) {
        return state.setValue(FACING, rot.rotate(state.getValue(FACING)));
    }

    @SuppressWarnings("deprecation")
    @Override
    public BlockState mirror(BlockState state, Mirror mirrorIn) {
        return state.rotate(mirrorIn.getRotation(state.getValue(FACING)));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, HERB, CARN);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TileEntityFeeder(pos, state);
    }
}
