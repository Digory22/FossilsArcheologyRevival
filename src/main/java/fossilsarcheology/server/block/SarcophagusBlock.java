package fossilsarcheology.server.block;

import com.mojang.serialization.MapCodec;
import fossilsarcheology.server.advancement.UseScarabTrigger;
import fossilsarcheology.server.api.RevivalBlockEntity;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.block.entity.TileEntitySarcophagus;
import fossilsarcheology.server.fabric.CustomRenderLayerBlock;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class SarcophagusBlock extends BaseEntityBlock implements DefaultRenderedItem, RevivalBlockEntity, CustomRenderLayerBlock {
    public static final DirectionProperty FACING = DirectionProperty.create("facing", Direction.Plane.HORIZONTAL);
    public static final UseScarabTrigger SCARAB_TRIGGER = CriteriaTriggers.register("fossil:use_scarab", new UseScarabTrigger());

    public SarcophagusBlock() {
        super(Properties.ofFullCopy(Blocks.STONE)
            .randomTicks()
            .strength(-1, 60000000.0F)
        );
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
        FAItemRegistry.setItemId(this, "sarcophagus");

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
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        TileEntitySarcophagus tile = (TileEntitySarcophagus) world.getBlockEntity(pos);
        if (tile.chestState == 0) {
            if (player.getItemInHand(hand).getItem() == FAItemRegistry.SCARAB_GEM) {
                tile.chestState = 1;
                if (!player.isCreative()) {
                    player.getItemInHand(hand).shrink(1);
                }
                if (!world.isClientSide && player instanceof ServerPlayer) {
                    SCARAB_TRIGGER.trigger((ServerPlayer) player);
                }
            }
        } else if (tile.chestState == 1) {
            tile.chestState = 2;
            tile.chestLidCounter = 1;
            world.playSound(player, pos, SoundEvents.CHEST_OPEN, SoundSource.BLOCKS, 0.5F, world.random.nextFloat() * 0.1F + 0.9F);

        }
        return ItemInteractionResult.SUCCESS;
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return super.getStateForPlacement(context).setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    public RenderType getRenderLayer() {
        return RenderType.translucent();
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return null;
    }

    @Override
    @SuppressWarnings("deprecation")
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.create(0F, 0.0F, 0F, 1F, 1.9F, 1);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TileEntitySarcophagus(pos, state);
    }

    @Override
    public Class<? extends BlockEntity> getEntity() {
        return TileEntitySarcophagus.class;
    }
}
