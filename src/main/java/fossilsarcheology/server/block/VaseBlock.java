package fossilsarcheology.server.block;

import com.mojang.serialization.MapCodec;
import fossilsarcheology.server.api.RevivalBlockEntity;
import fossilsarcheology.server.api.IgnoreRenderProperty;
import fossilsarcheology.server.api.SubtypeRenderedItem;
import fossilsarcheology.server.block.entity.TileEntityVase;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.item.components.FAComponents;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public abstract class VaseBlock extends BaseEntityBlock implements RevivalBlockEntity, IBlockItem, SubtypeRenderedItem, IgnoreRenderProperty {
    public static final EnumProperty<VaseVariant> VARIANT = EnumProperty.create("variant", VaseVariant.class);
    private final String type;

    protected VaseBlock(String type) {
        super(
            BlockBehaviour.Properties.of()
                .strength(2)
        );
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
        this.type = type;
        this.registerDefaultState(this.defaultBlockState().setValue(VARIANT, VaseVariant.DAMAGED));
    }

    public ItemStack createStackFromMeta(int count, int meta) {
        var stack = new ItemStack(this, count);
        stack.set(FAComponents.VASE_VARIANT, VaseVariant.get(meta));
        return stack;
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return null;
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    public Property[] getIgnoredProperties() {
        return new Property[]{VARIANT};
    }

    @Override
    public void setPlacedBy(Level world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        Direction rotation = placer.getDirection().getClockWise();
        BlockEntity entity = world.getBlockEntity(pos);
        if (entity instanceof TileEntityVase) {
            TileEntityVase vase = (TileEntityVase) entity;
            vase.setVaseRotation(rotation);
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(VARIANT);
    }

    @Override
    protected boolean isCollisionShapeFullBlock(BlockState state, BlockGetter level, BlockPos pos) {
        return false;
    }

    @Override
    public BlockItem getBlockItem(Block block) {
        return new VaseBlockItem(block);
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }

    @Override
    protected boolean isOcclusionShapeFullBlock(BlockState state, BlockGetter level, BlockPos pos) {
        return false;
    }

    @Nullable
    @Override
    public abstract BlockEntity newBlockEntity(BlockPos pos, BlockState state);

    @Override
    public int[] getUsedSubtypes() {
        int[] usedSubtypes = new int[VaseVariant.values().length];
        for (int i = 0; i < usedSubtypes.length; i++) {
            usedSubtypes[i] = i;
        }
        return usedSubtypes;
    }

    @Override
    public String getResource(ResourceLocation name, int metadata) {
        return name.getPath() + "_" + metadata;
    }

    public class VaseBlockItem extends BlockItem {
        private VaseBlockItem(Block block) {
            super(block, new Properties());
            //this.setHasSubtypes(true);
        }

        /*
        @Override
        public String getTranslationKey(ItemStack stack) {
            return this.getTranslationKey() + "." + VaseVariant.get(stack.getItemDamage()).getName();
        }

        @Override
        public void getSubItems(CreativeTabs tab, NonNullList<ItemStack> items) {
            if (this.isInCreativeTab(tab)) {
                for (VaseVariant variant : VaseVariant.values()) {
                    items.add(new ItemStack(this, 1, variant.ordinal()));
                }
            }
        }

        @Override
        public int getMetadata(int damage) {
            return damage;
        }*/
    }
}
