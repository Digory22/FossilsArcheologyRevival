package fossilsarcheology.server.block;

import com.mojang.serialization.MapCodec;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.api.RevivalBlockEntity;
import fossilsarcheology.server.block.entity.TileEntityWorktable;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.Container;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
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
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class WorktableBlock extends BaseEntityBlock implements DefaultRenderedItem, RevivalBlockEntity {

    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    private static boolean keepInventory = false;

    private boolean isActive;

    public WorktableBlock(boolean isActive) {
        super(Properties.ofFullCopy(Blocks.CRAFTING_TABLE)
            .strength(2.5f)
            .sound(SoundType.WOOD)
        );
        this.isActive = isActive;

        if (!isActive)
            FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
        this.registerDefaultState(this.defaultBlockState().setValue(FACING, Direction.NORTH));

        FlammableBlockRegistry.getDefaultInstance().add(this, 40, 20);
    }

    public static void setState(boolean isActive, Level world, BlockPos pos) {
        BlockEntity tile = world.getBlockEntity(pos);
        keepInventory = true;
        Direction facing = Direction.NORTH;
        if (world.getBlockState(pos).getBlock() instanceof WorktableBlock) {
            facing = world.getBlockState(pos).getValue(WorktableBlock.FACING);
        }
        if (isActive) {
            world.setBlockAndUpdate(pos, FABlockRegistry.WORKTABLE_ACTIVE.defaultBlockState().setValue(WorktableBlock.FACING, facing));
        } else {
            world.setBlockAndUpdate(pos, FABlockRegistry.WORKTABLE_IDLE.defaultBlockState().setValue(WorktableBlock.FACING, facing));
        }
        keepInventory = false;
        if (tile != null) {
            tile.clearRemoved();
            world.setBlockEntity(tile);
        }
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        return List.of(new ItemStack(FABlockRegistry.WORKTABLE_IDLE));
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide) {
            player.openMenu((TileEntityWorktable) level.getBlockEntity(pos));
        }

        return super.useWithoutItem(state, level, pos, player, hitResult);
    }


    @Override
    public void setPlacedBy(Level world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        world.setBlock(pos, state.setValue(FACING, placer.getDirection().getOpposite()), 2);
    }

    @Override
    public void destroy(LevelAccessor world, BlockPos pos, BlockState state) {
        if (!keepInventory || !(world.getBlockState(pos).getBlock() instanceof WorktableBlock)) {
            BlockEntity entity = world.getBlockEntity(pos);
            if (entity == null) {
                return;
            }
            if (entity instanceof TileEntityWorktable) {
                TileEntityWorktable analyzer = (TileEntityWorktable) entity;
                for (int i = 0; i < analyzer.getContainerSize(); i++) {
                    ItemStack stack = analyzer.getItem(i);
                    if (!stack.isEmpty()) {
                        Containers.dropItemStack((Level) world, pos.getX(), pos.getY(), pos.getZ(), stack);
                    }
                }
            }
        }
        super.destroy(world, pos, state);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TileEntityWorktable(pos, state);
    }

    @Override
    protected boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    @Override
    protected int getAnalogOutputSignal(BlockState state, Level world, BlockPos pos) {
        return AbstractContainerMenu.getRedstoneSignalFromContainer((Container) world.getBlockState(pos));
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return new ItemStack(FABlockRegistry.WORKTABLE_IDLE);
    }

    @SuppressWarnings("deprecation")
    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @SuppressWarnings("deprecation")
    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return null;
    }

    @Override
    @SuppressWarnings("deprecation")
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public Class<? extends BlockEntity> getEntity() {
        return TileEntityWorktable.class;
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        return ($, pos, blockState, blockEntity) -> {
            if (blockEntity instanceof TileEntityWorktable ticking) {
                ticking.tick(level, pos, blockState, ticking);
            }
        };
    }
}
