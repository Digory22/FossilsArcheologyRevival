package fossilsarcheology.server.block;

import com.mojang.serialization.MapCodec;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.api.RevivalBlockEntity;
import fossilsarcheology.server.block.entity.TileEntitySifter;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.Container;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class SifterBlock extends BaseEntityBlock implements DefaultRenderedItem, RevivalBlockEntity {
    private static boolean keepInventory = false;

    public SifterBlock(boolean isActive) {
        super(Properties.ofFullCopy(Blocks.CRAFTING_TABLE)
            .strength(2.5f)
            .sound(SoundType.METAL)
        );
        if (!isActive)
            FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);

        FlammableBlockRegistry.getDefaultInstance().add(this, 40, 20);
    }

    public static void setState(boolean isActive, Level world, BlockPos pos) {
        BlockEntity tile = world.getBlockEntity(pos);
        keepInventory = true;
        if (isActive) {
            world.setBlockAndUpdate(pos, FABlockRegistry.SIFTER_ACTIVE.defaultBlockState());
        } else {
            world.setBlockAndUpdate(pos, FABlockRegistry.SIFTER_IDLE.defaultBlockState());
        }
        keepInventory = false;
        if (tile != null) {
            tile.clearRemoved();
            world.setBlockEntity(tile);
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
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        return List.of(new ItemStack(FABlockRegistry.SIFTER_IDLE));
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!world.isClientSide) {
            player.openMenu((TileEntitySifter) world.getBlockEntity(pos));
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    public void destroy(LevelAccessor world, BlockPos pos, BlockState state) {
        if (!keepInventory || !(world.getBlockState(pos).getBlock() instanceof SifterBlock)) {
            BlockEntity entity = world.getBlockEntity(pos);
            if (entity == null) {
                return;
            }
            if (entity instanceof TileEntitySifter) {
                TileEntitySifter analyzer = (TileEntitySifter) entity;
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
        return new TileEntitySifter(pos, state);
    }

    @Override
    protected boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    @Override
    protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos) {
        return AbstractContainerMenu.getRedstoneSignalFromContainer((Container) level.getBlockEntity(pos));
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return new ItemStack(FABlockRegistry.SIFTER_IDLE);
    }

    @Override
    public Class<? extends BlockEntity> getEntity() {
        return TileEntitySifter.class;
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        return ($, pos, blockState, blockEntity) -> {
            if (blockEntity instanceof TileEntitySifter ticking) {
                ticking.tick(level, pos, blockState, ticking);
            }
        };
    }
}
