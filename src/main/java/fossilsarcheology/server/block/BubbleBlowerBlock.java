package fossilsarcheology.server.block;

import com.mojang.serialization.MapCodec;
import fossilsarcheology.Revival;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.block.entity.TileEntityBubbleBlower;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import org.jetbrains.annotations.Nullable;

public class BubbleBlowerBlock extends BaseEntityBlock implements IDinoUnbreakable, DefaultRenderedItem {
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;

    public BubbleBlowerBlock() {
        super(Properties.ofFullCopy(Blocks.IRON_BLOCK)
            .strength(3f)
            .sound(SoundType.METAL)
        );
        this.registerDefaultState(this.defaultBlockState().setValue(FACING, Direction.NORTH));
        FAItemRegistry.setItemId(this, "bubble_blower");
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
    }

    @SuppressWarnings("deprecation")
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    private void setDefaultFacing(Level world, BlockPos pos, BlockState state) {
        if (!world.isClientSide) {
            BlockState northState = world.getBlockState(pos.north());
            BlockState southState = world.getBlockState(pos.south());
            BlockState westState = world.getBlockState(pos.west());
            BlockState eastState = world.getBlockState(pos.east());
            Direction facing = state.getValue(FACING);

            if (facing == Direction.NORTH && northState.isCollisionShapeFullBlock(world, pos) && !southState.isCollisionShapeFullBlock(world, pos)) {
                facing = Direction.SOUTH;
            } else if (facing == Direction.SOUTH && southState.isCollisionShapeFullBlock(world, pos) && !northState.isCollisionShapeFullBlock(world, pos)) {
                facing = Direction.NORTH;
            } else if (facing == Direction.WEST && westState.isCollisionShapeFullBlock(world, pos) && !eastState.isCollisionShapeFullBlock(world, pos)) {
                facing = Direction.EAST;
            } else if (facing == Direction.EAST && eastState.isCollisionShapeFullBlock(world, pos) && !westState.isCollisionShapeFullBlock(world, pos)) {
                facing = Direction.WEST;
            }

            world.setBlock(pos, state.setValue(FACING, facing), 2);
        }
    }

    @Override
    public void setPlacedBy(Level worldIn, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        worldIn.setBlock(pos, state.setValue(FACING, placer.getDirection().getOpposite()), 2);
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

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    @Environment(EnvType.CLIENT)
    public void animateTick(BlockState stateIn, Level world, BlockPos pos, RandomSource rand) {

        super.animateTick(stateIn, world, pos, rand);
        int x = pos.getX();
        int y = pos.getY();
        int z = pos.getZ();
        if (world.getBestNeighborSignal(pos) > 0) {
            world.playLocalSound(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, SoundEvents.ITEM_PICKUP, SoundSource.NEUTRAL, 0.5F, rand.nextFloat() * 0.7F + 0.4F, false);
            Direction enumfacing = stateIn.getValue(FACING);

            switch (enumfacing) {
                case NORTH:
                    Revival.PROXY.spawnBubbleParticles(world, x + rand.nextFloat(), y + rand.nextFloat(), z, 0, 0.1, 0);
                    Revival.PROXY.spawnBubbleParticles(world, x + rand.nextFloat(), y + rand.nextFloat(), z, 0, 0.1, 0);
                    Revival.PROXY.spawnBubbleParticles(world, x + rand.nextFloat(), y + rand.nextFloat(), z, 0, 0.1, 0);
                    Revival.PROXY.spawnBubbleParticles(world, x + rand.nextFloat(), y + rand.nextFloat(), z, 0, 0.1, 0);
                    break;
                case EAST:
                    Revival.PROXY.spawnBubbleParticles(world, x + 1.1F, y + rand.nextFloat(), z + rand.nextFloat(), 0, 0.1, 0);
                    Revival.PROXY.spawnBubbleParticles(world, x + 1.1F, y + rand.nextFloat(), z + rand.nextFloat(), 0, 0.1, 0);
                    Revival.PROXY.spawnBubbleParticles(world, x + 1.1F, y + rand.nextFloat(), z + rand.nextFloat(), 0, 0.1, 0);
                    Revival.PROXY.spawnBubbleParticles(world, x + 1.1F, y + rand.nextFloat(), z + rand.nextFloat(), 0, 0.1, 0);
                    break;
                case SOUTH:
                    Revival.PROXY.spawnBubbleParticles(world, x + rand.nextFloat(), y + rand.nextFloat(), z + 1.1F, 0, 0.1, 0);
                    Revival.PROXY.spawnBubbleParticles(world, x + rand.nextFloat(), y + rand.nextFloat(), z + 1.1F, 0, 0.1, 0);
                    Revival.PROXY.spawnBubbleParticles(world, x + rand.nextFloat(), y + rand.nextFloat(), z + 1.1F, 0, 0.1, 0);
                    Revival.PROXY.spawnBubbleParticles(world, x + rand.nextFloat(), y + rand.nextFloat(), z + 1.1F, 0, 0.1, 0);
                    break;
                case WEST:
                    Revival.PROXY.spawnBubbleParticles(world, x, y + rand.nextFloat(), z + rand.nextFloat(), 0, 0.1, 0);
                    Revival.PROXY.spawnBubbleParticles(world, x, y + rand.nextFloat(), z + rand.nextFloat(), 0, 0.1, 0);
                    Revival.PROXY.spawnBubbleParticles(world, x, y + rand.nextFloat(), z + rand.nextFloat(), 0, 0.1, 0);
                    Revival.PROXY.spawnBubbleParticles(world, x, y + rand.nextFloat(), z + rand.nextFloat(), 0, 0.1, 0);

                    break;
            }
        }
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return null;
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TileEntityBubbleBlower(pos, state);
    }
}
