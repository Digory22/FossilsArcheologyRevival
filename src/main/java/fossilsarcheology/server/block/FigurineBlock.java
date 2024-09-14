package fossilsarcheology.server.block;

import com.mojang.serialization.MapCodec;
import fossilsarcheology.server.api.IgnoreRenderProperty;
import fossilsarcheology.server.api.RevivalBlockEntity;
import fossilsarcheology.server.block.entity.TileEntityFigurine;
import fossilsarcheology.server.fabric.CustomRenderLayerBlock;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.item.components.FAComponents;
import fossilsarcheology.server.tab.FATabRegistry;
import io.github.fabricators_of_create.porting_lib.block.ConnectableRedstoneBlock;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.Util;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class FigurineBlock extends BaseEntityBlock implements IBlockItem, RevivalBlockEntity, IgnoreRenderProperty, CustomRenderLayerBlock, ConnectableRedstoneBlock {
    public static final EnumProperty<FigurineBlock.EnumType> VARIANT = EnumProperty.create("variant", FigurineBlock.EnumType.class);
    public static final AABB AABB = new AABB(0.25f, 0f, 0.25f, 0.75f, 0.5f, 0.75f);

    protected FigurineBlock() {
        super(BlockBehaviour.Properties.ofFullCopy(Blocks.REPEATER)
            .sound(SoundType.STONE)
            .isRedstoneConductor((blockState, blockGetter, blockPos) -> true)
        );

        FAItemRegistry.setItemId(this, "figurine");
        this.registerDefaultState(this.defaultBlockState().setValue(VARIANT, EnumType.FIGURINE_STEVE_PRISTINE));

        for (EnumType variant : EnumType.values()) {
            FAItemRegistry.addItemToCreativeTab(() ->
                Util.make(new ItemStack(this), stack -> {
                    stack.set(DataComponents.BLOCK_STATE,
                        BlockItemStateProperties
                            .EMPTY
                            .with(VARIANT, variant)
                    );
                }),
                FATabRegistry.BLOCKS
            );
        }
    }

    public ItemStack createStackFromMeta(int count, int meta) {
        var stack = new ItemStack(this, count);
        stack.set(FAComponents.FIGURINE_TYPE, EnumType.byMetadata(meta));
        return stack;
    }

    public BlockState rotate(BlockState state, Rotation rot) {
        return state;
    }

    public BlockState mirror(BlockState state, Mirror mirrorIn) {
        return state;
    }

    @Override
    protected VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        return Shapes.empty();
    }

    public Item getItemDropped(BlockState state, RandomSource rand, int fortune) {
        return Item.byBlock(FABlockRegistry.FIGURINE);
    }


    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.create(AABB);
    }

    @Override
    protected boolean isCollisionShapeFullBlock(BlockState state, BlockGetter level, BlockPos pos) {
        return false;
    }

    @Override
    public void setPlacedBy(Level worldIn, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        int l = Mth.floor((double) (placer.getYRot() * 4.0F / 360.0F) + 1.5D) & 3;

        var storedState = stack.get(DataComponents.BLOCK_STATE);
        EnumType variant = EnumType.FIGURINE_STEVE_PRISTINE;

        if (storedState != null) {
            variant = storedState.get(VARIANT);
            worldIn.setBlockAndUpdate(pos, storedState.apply(state));
        }

        BlockEntity tileentity = worldIn.getBlockEntity(pos);
        if (stack.has(DataComponents.BLOCK_STATE)) {
            if (variant != null) {
                ((TileEntityFigurine) tileentity).setFigurineType(variant.meta);
            }
        }
        ((TileEntityFigurine) tileentity).setFigurineRotation(l);
        super.setPlacedBy(worldIn, pos, state, placer, stack);
    }

    @Override
    @Environment(EnvType.CLIENT)
    public RenderType getRenderLayer() {
        return RenderType.cutoutMipped();
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return null;
    }

    @SuppressWarnings("deprecation")
    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        if (!context.getItemInHand().isEmpty() && context.getItemInHand().has(DataComponents.BLOCK_STATE)) {
            return context.getItemInHand().get(DataComponents.BLOCK_STATE).apply(this.defaultBlockState());
        }

        return super.getStateForPlacement(context);
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        var stack = super.getCloneItemStack(level, pos, state);
        stack.set(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY
            .with(VARIANT, state)
        );

        return stack;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(VARIANT);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TileEntityFigurine(pos, state);
    }

    @Override
    public BlockItem getBlockItem(Block block) {
        return new FigurineBlockItem(block);
    }

    @Override
    public Property<?>[] getIgnoredProperties() {
        return new Property[0];
    }

    @Override
    public Class<? extends BlockEntity> getEntity() {
        return TileEntityFigurine.class;
    }

    @Override
    public boolean canConnectRedstone(BlockState state, BlockGetter level, BlockPos pos, @Nullable Direction direction) {
        return true;
    }

    public enum EnumType implements StringRepresentable {
        FIGURINE_STEVE_PRISTINE(0, "figurine_steve_pristine"),
        FIGURINE_SKELETON_PRISTINE(1, "figurine_skeleton_pristine"),
        FIGURINE_ZOMBIE_PRISTINE(2, "figurine_zombie_pristine"),
        FIGURINE_PIGZOMBIE_PRISTINE(3, "figurine_pigzombie_pristine"),
        FIGURINE_ENDERMAN_PRISTINE(4, "figurine_enderman_pristine"),

        FIGURINE_STEVE_DAMAGED(5, "figurine_steve_damaged"),
        FIGURINE_SKELETON_DAMAGED(6, "figurine_skeleton_damaged"),
        FIGURINE_ZOMBIE_DAMAGED(7, "figurine_zombie_damaged"),
        FIGURINE_PIGZOMBIE_DAMAGED(8, "figurine_pigzombie_damaged"),
        FIGURINE_ENDERMAN_DAMAGED(9, "figurine_enderman_damaged"),

        FIGURINE_STEVE_BROKEN(10, "figurine_steve_broken"),
        FIGURINE_SKELETON_BROKEN(11, "figurine_skeleton_broken"),
        FIGURINE_ZOMBIE_BROKEN(12, "figurine_zombie_broken"),
        FIGURINE_PIGZOMBIE_BROKEN(13, "figurine_pigzombie_broken"),
        FIGURINE_ENDERMAN_BROKEN(14, "figurine_enderman_broken"),

        FIGURINE_MYSTERIOUS(15, "figurine_mysterious");

        private static final FigurineBlock.EnumType[] META_LOOKUP = new FigurineBlock.EnumType[values().length];

        static {
            for (FigurineBlock.EnumType type : values()) {
                META_LOOKUP[type.getMetadata()] = type;
            }
        }

        private final int meta;
        private final String name;
        private final String unlocalizedName;

        EnumType(int metaIn, String nameIn) {
            this(metaIn, nameIn, nameIn);
        }

        EnumType(int metaIn, String nameIn, String unlocalizedNameIn) {
            this.meta = metaIn;
            this.name = nameIn;
            this.unlocalizedName = unlocalizedNameIn;
        }

        public static FigurineBlock.EnumType byMetadata(int meta) {
            if (meta < 0 || meta >= META_LOOKUP.length) {
                meta = 0;
            }

            return META_LOOKUP[meta];
        }

        public int getMetadata() {
            return this.meta;
        }

        public String toString() {
            return this.name;
        }

        @Override
        public String getSerializedName() {
            return this.name;
        }

        public String getTranslationKey() {
            return this.unlocalizedName;
        }
    }

    class FigurineBlockItem extends BlockItem {
        public FigurineBlockItem(Block block) {
            super(block, new Properties());
        }

        @Override
        public String getDescriptionId(ItemStack stack) {
            if (stack.has(DataComponents.BLOCK_STATE)) {
                var state = stack.get(DataComponents.BLOCK_STATE);
                var variant = state.get(VARIANT);

                if (variant != null) {
                    return getDescriptionId() + "." + variant.getSerializedName();
                }
            }

            return getDescriptionId();
        }
    }
}
