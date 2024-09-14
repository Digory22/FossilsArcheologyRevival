package fossilsarcheology.server.block;

import com.mojang.serialization.MapCodec;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.api.RevivalBlockEntity;
import fossilsarcheology.server.block.entity.TileEntityTimeMachine;
import fossilsarcheology.server.fabric.CustomRenderLayerBlock;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class TimeMachineBlock extends BaseEntityBlock implements DefaultRenderedItem, RevivalBlockEntity, CustomRenderLayerBlock {
    public static final AABB QUARTER_BLOCK_AABB = new AABB(0.0D, 0.0D, 0.0D, 1.0D, 0.75D, 1.0D);

    public TimeMachineBlock() {
        super(Properties.ofFullCopy(Blocks.GLASS)
            .lightLevel(e -> 15)
            .strength(50f, 2000f)
            .sound(SoundType.GLASS)
        );
        FAItemRegistry.setItemId(this, "time_machine");
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
    }

    @Override
    protected int getLightBlock(BlockState state, BlockGetter level, BlockPos pos) {
        return 0;
    }

    @Override
    protected boolean isOcclusionShapeFullBlock(BlockState state, BlockGetter level, BlockPos pos) {
        return false;
    }

    @Override
    protected boolean isCollisionShapeFullBlock(BlockState state, BlockGetter level, BlockPos pos) {
        return false;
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
    @Environment(EnvType.CLIENT)
    public RenderType getRenderLayer() {
        return RenderType.cutoutMipped();
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.create(QUARTER_BLOCK_AABB);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!world.isClientSide) {
            player.openMenu((TileEntityTimeMachine) world.getBlockEntity(pos));
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void destroy(LevelAccessor level, BlockPos pos, BlockState state) {
        this.dropInventory(level, pos);
        super.destroy(level, pos, state);
    }

    private void dropInventory(LevelAccessor world, BlockPos pos) {
        BlockEntity entity = world.getBlockEntity(pos);
        if (entity == null) {
            return;
        }
        if (entity instanceof TileEntityTimeMachine) {
            ItemStack stack = ((TileEntityTimeMachine) entity).getItem(0);
            if (!stack.isEmpty()) {
                Containers.dropItemStack((Level) world, pos.getX(), pos.getY(), pos.getZ(), stack);
            }
        }


    }

    @Override
    public Class<? extends BlockEntity> getEntity() {
        return TileEntityTimeMachine.class;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TileEntityTimeMachine(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        return ($, pos, blockState, blockEntity) -> {
            if (blockEntity instanceof TileEntityTimeMachine ticking) {
                ticking.tick(level, pos, blockState, ticking);
            }
        };
    }
}
