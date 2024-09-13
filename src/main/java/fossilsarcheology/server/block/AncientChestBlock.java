package fossilsarcheology.server.block;

import com.mojang.serialization.MapCodec;
import fossilsarcheology.server.advancement.UseAncientKeyTrigger;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.api.RevivalBlockEntity;
import fossilsarcheology.server.block.entity.FABlockEntityRegistry;
import fossilsarcheology.server.block.entity.TileEntityAncientChest;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class AncientChestBlock extends AbstractChestBlock<TileEntityAncientChest> implements DefaultRenderedItem, RevivalBlockEntity {

    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    public static final UseAncientKeyTrigger ANCIENT_KEY_TRIGGER = CriteriaTriggers.register("fossil:ancient_key", new UseAncientKeyTrigger());
    protected static final AABB NORTH_CHEST_AABB = new AABB(0.0625D, 0.0D, 0.0D, 0.9375D, 0.875D, 0.9375D);
    protected static final AABB SOUTH_CHEST_AABB = new AABB(0.0625D, 0.0D, 0.0625D, 0.9375D, 0.875D, 1.0D);
    protected static final AABB WEST_CHEST_AABB = new AABB(0.0D, 0.0D, 0.0625D, 0.9375D, 0.875D, 0.9375D);
    protected static final AABB EAST_CHEST_AABB = new AABB(0.0625D, 0.0D, 0.0625D, 1.0D, 0.875D, 0.9375D);
    protected static final AABB NOT_CONNECTED_AABB = new AABB(0.0625D, 0.0D, 0.0625D, 0.9375D, 0.875D, 0.9375D);

    protected AncientChestBlock() {
        super(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)
            .strength(-1), () -> FABlockEntityRegistry.getBlockEntityByClass(TileEntityAncientChest.class)
        );
        this.registerDefaultState(this.defaultBlockState().setValue(FACING, Direction.NORTH));
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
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
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter source, BlockPos pos, CollisionContext context) {
        return Shapes.create(source.getBlockState(pos.north()).getBlock() == this ? NORTH_CHEST_AABB : (source.getBlockState(pos.south()).getBlock() == this ? SOUTH_CHEST_AABB : (source.getBlockState(pos.west()).getBlock() == this ? WEST_CHEST_AABB : (source.getBlockState(pos.east()).getBlock() == this ? EAST_CHEST_AABB : NOT_CONNECTED_AABB))));
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (world.getBlockEntity(pos) instanceof TileEntityAncientChest) {
            TileEntityAncientChest tile = (TileEntityAncientChest) world.getBlockEntity(pos);
            if (tile.chestState == 0) {
                if (!stack.isEmpty()) {
                    if (stack.getItem() == FAItemRegistry.ANCIENT_KEY) {
                        tile.chestState = 1;
                        if (!player.isCreative()) {
                            stack.shrink(1);
                        }
                        if (!world.isClientSide && player instanceof ServerPlayer) {
                            ANCIENT_KEY_TRIGGER.trigger((ServerPlayer) player);
                        }
                    }
                }
            } else if (tile.chestState == 1) {
                tile.chestState = 2;
                tile.chestLidCounter = 1;
                world.playSound(player, pos, SoundEvents.CHEST_OPEN, SoundSource.BLOCKS, 0.5F, world.random.nextFloat() * 0.1F + 0.9F);
            }
        }
        return ItemInteractionResult.SUCCESS;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (world.getBlockEntity(pos) instanceof TileEntityAncientChest) {
            TileEntityAncientChest tile = (TileEntityAncientChest) world.getBlockEntity(pos);
            if (tile.chestState == 1) {
                tile.chestState = 2;
                tile.chestLidCounter = 1;
                world.playSound(player, pos, SoundEvents.CHEST_OPEN, SoundSource.BLOCKS, 0.5F, world.random.nextFloat() * 0.1F + 0.9F);
            }
        }
        return InteractionResult.SUCCESS;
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
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TileEntityAncientChest(pos, state);
    }

    @Override
    public Class<? extends BlockEntity> getEntity() {
        return TileEntityAncientChest.class;
    }

    @Override
    protected MapCodec<? extends AbstractChestBlock<TileEntityAncientChest>> codec() {
        return null;
    }

    @Override
    public DoubleBlockCombiner.NeighborCombineResult<? extends ChestBlockEntity> combine(BlockState state, Level level, BlockPos pos, boolean override) {
        return new DoubleBlockCombiner.NeighborCombineResult.Single<>((TileEntityAncientChest) level.getBlockEntity(pos));
    }
}
