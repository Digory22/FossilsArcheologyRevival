package fossilsarcheology.server.block;

import com.mojang.serialization.MapCodec;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.api.RevivalBlockEntity;
import fossilsarcheology.server.block.entity.TileEntityCultivate;
import fossilsarcheology.server.container.CultivateContainer;
import fossilsarcheology.server.entity.monster.EntityFailuresaurus;
import fossilsarcheology.server.fabric.CustomRenderLayerBlock;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.SlottedStorage;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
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
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Random;

public class CultivateBlock extends BaseEntityBlock implements DefaultRenderedItem, RevivalBlockEntity, CustomRenderLayerBlock {

    private static boolean keepInventory = false;

    public CultivateBlock(boolean isActive) {
        super(Properties.ofFullCopy(Blocks.IRON_BLOCK)
            .strength(0.3f)
            .sound(SoundType.GLASS)
            .lightLevel(state -> isActive ? 15 : 0)
        );
        if (isActive) {
            FAItemRegistry.setItemId(this, "cultivate_active");
        } else {
            FAItemRegistry.setItemId(this, "cultivate");
            FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
        }
    }

    public static void setState(boolean isActive, Level world, BlockPos pos) {
        BlockEntity tile = world.getBlockEntity(pos);
        keepInventory = true;
        if (isActive) {
            world.setBlockAndUpdate(pos, FABlockRegistry.CULTIVATE_ACTIVEE.defaultBlockState());
        } else {
            world.setBlockAndUpdate(pos, FABlockRegistry.CULTIVATE_IDLE.defaultBlockState());
        }
        keepInventory = false;
        if (tile != null) {
            tile.clearRemoved();
            world.setBlockEntity(tile);
        }
    }

    public void onBlockRemovalLost(Level world, BlockPos pos, boolean isActive) {
        keepInventory = false;

        List<Player> nearby = world.getEntitiesOfClass(Player.class, new AABB(pos.getX() - 50.0, pos.getY() - 50.0, pos.getZ() - 50.0, pos.getX() + 50.0, pos.getY() + 50.0, pos.getZ() + 50.0));
        for (Player player : nearby) {
            player.displayClientMessage(Component.translatable("cultivate.outBreak"), false);
        }

        this.returnIron(world, pos);
        this.dropInventory(world, pos);

        if (!world.isClientSide) {
            if (isActive) {
                TileEntityCultivate entity = (TileEntityCultivate) world.getBlockEntity(pos);
                if (entity != null) {
                    world.destroyBlock(pos, false);
                    if (entity.isPlant) {
                        world.playLocalSound(pos.getX(), pos.getY(), pos.getZ(), SoundEvents.GLASS_BREAK, SoundSource.BLOCKS, 1, 1, false);
                        world.setBlockAndUpdate(pos.above(), FABlockRegistry.MUTANT_FLOWER.defaultBlockState().setValue(TallFlowerBlock.HALF, DoubleBlockHalf.LOWER));
                        if (world.getBlockState(pos).canBeReplaced()) {
                            world.setBlockAndUpdate(pos.above(2), FABlockRegistry.MUTANT_FLOWER.defaultBlockState().setValue(TallFlowerBlock.HALF, DoubleBlockHalf.UPPER));
                        }
                    } else {
                        Mob creature;
                        world.playLocalSound(pos.getX(), pos.getY(), pos.getZ(), SoundEvents.GLASS_BREAK, SoundSource.BLOCKS, 1, 1, false);
                        if(!world.dimensionType().ultraWarm()){
                            world.setBlockAndUpdate(pos, Blocks.WATER.defaultBlockState());
                            world.sendBlockUpdated(pos, Blocks.WATER.defaultBlockState(), Blocks.WATER.defaultBlockState(), 3);
                        }else{
                            world.playLocalSound(pos.getX(), pos.getY(), pos.getZ(), SoundEvents.LAVA_EXTINGUISH, SoundSource.BLOCKS, 1, 1, false);
                        }
                        int rand = world.random.nextInt(100);

                        if (rand <= 5) {
                            creature = EntityType.CREEPER.create(world);
                        } else if (rand < 10) {
                            creature = EntityType.ZOMBIFIED_PIGLIN.create(world);
                        } else if (rand > 10 && rand < 15) {
                            creature = EntityType.ZOMBIE_HORSE.create(world);
                        } else if (rand > 15 && rand < 20) {
                            creature = EntityType.MOOSHROOM.create(world);
                        } else {
                            creature = new EntityFailuresaurus(world);
                            ((EntityFailuresaurus) creature).setSkin(new Random().nextInt(3));
                        }

                        creature.absMoveTo((double) pos.getX() + 0.5, (double) pos.getY() + 0.5, (double) pos.getZ() + 0.5, world.random.nextFloat() * 360.0F, 0.0F);
                        world.addFreshEntity(creature);
                    }
                    world.removeBlockEntity(pos);
                }
            }
        }
    }

    private void returnIron(Level world, BlockPos pos) {
        RandomSource rand = RandomSource.create();
        ItemStack stack = new ItemStack(Items.IRON_INGOT, 1 + world.random.nextInt(2));
        float offsetX = rand.nextFloat() * 0.8F + 0.1F;
        float offsetY = rand.nextFloat() * 0.8F + 0.1F;
        float offsetZ = rand.nextFloat() * 0.8F + 0.1F;
        ItemEntity item = new ItemEntity(world, (float) pos.getX() + offsetX, (float) pos.getY() + offsetY, (float) pos.getZ() + offsetZ, stack);
        float motionMutlipler = 0.05F;
        item.setDeltaMovement((float) rand.nextGaussian() * motionMutlipler, (float) rand.nextGaussian() * motionMutlipler + 0.2F, (float) rand.nextGaussian() * motionMutlipler);
        world.addFreshEntity(item);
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

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        return ($, pos, blockState, entity) -> {
            if (entity instanceof TileEntityCultivate cultivate) {
                cultivate.tick(level, pos, state, cultivate);
            }
        };
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!level.isClientSide()) {
            var blockEntity = level.getBlockEntity(pos);

            if (!(blockEntity instanceof TileEntityCultivate cultivate))
                return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;

            player.openMenu(new SimpleMenuProvider((id, inventory, $) -> new CultivateContainer(id, inventory, cultivate), Component.empty()));
        }

        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!world.isClientSide) {
            var blockEntity = world.getBlockEntity(pos);

            if (!(blockEntity instanceof TileEntityCultivate cultivate))
                return InteractionResult.PASS;

            player.openMenu(new SimpleMenuProvider((id, inventory, $) -> new CultivateContainer(id, inventory, cultivate), Component.empty()));
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void setPlacedBy(Level world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        if (stack.has(DataComponents.CUSTOM_NAME)) {
            BlockEntity tile = world.getBlockEntity(pos);
            if (tile instanceof TileEntityCultivate) {
                ((TileEntityCultivate) tile).setCustomName(stack.getDisplayName());
            }
        }
    }

    @Override
    public void destroy(LevelAccessor world, BlockPos pos, BlockState state) {
        if (world instanceof Level level)
            this.dropInventory(level, pos);

        super.destroy(world, pos, state);
    }

    private void dropInventory(Level world, BlockPos pos) {
        if (!keepInventory) {
            BlockEntity entity = world.getBlockEntity(pos);
            if (entity == null) {
                return;
            }

            var storage = ItemStorage.SIDED.find(world, pos, null);
            if (storage == null) {
                return;
            }

            if (!(storage instanceof SlottedStorage<ItemVariant> inventory)) {
                return;
            }

            for (int i = 0; i < inventory.getSlotCount(); i++) {
                var variant = inventory.getSlot(i);
                ItemStack stack = variant.getResource().toStack((int) variant.getAmount());
                if (!stack.isEmpty()) {
                    var itemEntity = new ItemEntity(world, pos.getX(), pos.getY(), pos.getZ(), stack);
                    world.addFreshEntity(itemEntity);
                }
            }
        }
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TileEntityCultivate(pos, state);
    }

    @Override
    protected boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    @Override
    protected int getAnalogOutputSignal(BlockState state, Level world, BlockPos pos) {
        int i = 0;
        float f = 0.0F;
        if (world.getBlockEntity(pos) != null && world.getBlockEntity(pos) instanceof TileEntityCultivate) {
            TileEntityCultivate te = (TileEntityCultivate) world.getBlockEntity(pos);
            for (int j = 0; j < 3; ++j) {
                var variant = te.globalInventory.getSlot(j);
                ItemStack itemstack = variant.getResource().toStack((int) variant.getAmount());
                if (!itemstack.isEmpty()) {
                    f += (float) itemstack.getCount() / (float) Math.min(64, itemstack.getMaxStackSize());
                    ++i;
                }
            }

            f = f / (float) 3;
            return Mth.floor(f * 14.0F) + (i > 0 ? 1 : 0);
        } else {
            return 0;
        }
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return new ItemStack(FABlockRegistry.CULTIVATE_IDLE);
    }

    @Override
    public RenderType getRenderLayer() {
        return RenderType.translucent();
    }

    @Override
    protected boolean isOcclusionShapeFullBlock(BlockState state, BlockGetter level, BlockPos pos) {
        return false;
    }

    @Override
    public Class<? extends BlockEntity> getEntity() {
        return TileEntityCultivate.class;
    }

    @Override
    protected boolean skipRendering(BlockState state, BlockState adjacentState, Direction direction) {
        return false;
    }
}
