package fossilsarcheology.server.block;

import com.mojang.serialization.MapCodec;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.api.RevivalBlockEntity;
import fossilsarcheology.server.block.entity.TileEntityAnalyzer;
import fossilsarcheology.server.container.AnalyzerContainer;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class AnalyzerBlock extends BaseEntityBlock implements DefaultRenderedItem, RevivalBlockEntity {
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;

    private static boolean keepInventory = false;

    public AnalyzerBlock(boolean isActive) {
        super(Properties.ofFullCopy(Blocks.IRON_BLOCK)
            .strength(3f)
            .sound(SoundType.METAL)
            .lightLevel(state -> {
                if (isActive)
                    return 14;
                else
                    return 0;
            })
        );
        if (!isActive) {
            FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
        }
        this.registerDefaultState(this.defaultBlockState().setValue(FACING, Direction.NORTH));
    }

    public static void setState(boolean isActive, Level world, BlockPos pos) {
        BlockEntity tile = world.getBlockEntity(pos);
        Direction facing = Direction.NORTH;
        if (world.getBlockState(pos).getBlock() instanceof AnalyzerBlock) {
            facing = world.getBlockState(pos).getValue(FACING);
        }
        keepInventory = true;
        if (isActive) {
            world.setBlockAndUpdate(pos, FABlockRegistry.ANALYZER_ACTIVE.defaultBlockState().setValue(FACING, facing));
        } else {
            world.setBlockAndUpdate(pos, FABlockRegistry.ANALYZER.defaultBlockState().setValue(FACING, facing));
        }
        keepInventory = false;
        if (tile != null) {
            world.setBlockEntity(tile);
        }
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return null;
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getPlayer().getDirection().getOpposite());
    }

    private void setDefaultFacing(Level world, BlockPos pos, BlockState state) {
        if (!world.isClientSide) {
            BlockState north = world.getBlockState(pos.north());
            BlockState south = world.getBlockState(pos.south());
            BlockState west = world.getBlockState(pos.west());
            BlockState east = world.getBlockState(pos.east());
            Direction facing = state.getValue(FACING);
            if (facing == Direction.NORTH && north.isCollisionShapeFullBlock(world, pos) && !south.isCollisionShapeFullBlock(world, pos)) {
                facing = Direction.SOUTH;
            } else if (facing == Direction.SOUTH && south.isCollisionShapeFullBlock(world, pos) && !north.isCollisionShapeFullBlock(world, pos)) {
                facing = Direction.NORTH;
            } else if (facing == Direction.WEST && west.isCollisionShapeFullBlock(world, pos) && !east.isCollisionShapeFullBlock(world, pos)) {
                facing = Direction.EAST;
            } else if (facing == Direction.EAST && east.isCollisionShapeFullBlock(world, pos) && !west.isCollisionShapeFullBlock(world, pos)) {
                facing = Direction.WEST;
            }
            world.setBlock(pos, state.setValue(FACING, facing), 2);
        }
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide()) {
            player.openMenu(new SimpleMenuProvider((i, inventory, player1) -> {
                return new AnalyzerContainer(i, inventory, (TileEntityAnalyzer) level.getBlockEntity(pos));
            }, Component.empty()));
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        level.setBlock(pos, state.setValue(FACING, placer.getDirection().getClockWise()), 2);
        if (stack.has(DataComponents.CUSTOM_NAME)) {
            BlockEntity tile = level.getBlockEntity(pos);
            if (tile instanceof TileEntityAnalyzer analyzer) {
                analyzer.setComponents(DataComponentMap.builder()
                        .set(DataComponents.CUSTOM_NAME, stack.get(DataComponents.CUSTOM_NAME))
                    .build());
            }
        }
    }

    @Override
    public void destroy(LevelAccessor level, BlockPos pos, BlockState state) {
        this.dropInventory(level, pos);
        super.destroy(level, pos, state);
    }

    private void dropInventory(LevelAccessor world, BlockPos pos) {
        if (!keepInventory || !(world.getBlockState(pos).getBlock() instanceof AnalyzerBlock)) {
            BlockEntity entity = world.getBlockEntity(pos);
            if (entity == null) {
                return;
            }
            if (entity instanceof TileEntityAnalyzer) {
                TileEntityAnalyzer analyzer = (TileEntityAnalyzer) entity;
                for (int i = 0; i < analyzer.getContainerSize(); i++) {
                    ItemStack stack = analyzer.getItem(i);
                    if (!stack.isEmpty()) {
                        var itemEntity = new ItemEntity((Level) world, pos.getX(), pos.getY(), pos.getZ(), stack);
                        world.addFreshEntity(itemEntity);
                    }
                }
            }
        }
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TileEntityAnalyzer(pos, state);
    }

    @Override
    protected boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    @Override
    protected int getAnalogOutputSignal(BlockState state, Level world, BlockPos pos) {
        return AbstractContainerMenu.getRedstoneSignalFromBlockEntity(world.getBlockEntity(pos));
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return new ItemStack(FABlockRegistry.ANALYZER);
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        return super.getTicker(level, state, blockEntityType);
    }

    @Override
    public Class<? extends BlockEntity> getEntity() {
        return TileEntityAnalyzer.class;
    }
}
