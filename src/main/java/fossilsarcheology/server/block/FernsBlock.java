package fossilsarcheology.server.block;

import com.mojang.serialization.MapCodec;
import fossilsarcheology.Revival;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.fabric.CustomRenderLayerBlock;
import fossilsarcheology.server.item.FAItemRegistry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.List;

public class FernsBlock extends BushBlock implements DefaultRenderedItem, CustomRenderLayerBlock {

    public static final IntegerProperty GROWTH = IntegerProperty.create("growth", 0, 7);
    public static final IntegerProperty TYPE = IntegerProperty.create("type", 0, 1);
    protected static final AABB FERN_AABB = new AABB(0.0F, 0.0F, 0.0F, 1.0F, 0.25F, 1.0F);

    public FernsBlock() {
        super(Properties.ofFullCopy(Blocks.FERN)
            .randomTicks()
            .strength(0f)
            .sound(SoundType.GRASS)
        );
        FAItemRegistry.setItemId(this, "fern_block");
        FAItemRegistry.addItemToCreativeTab(this, null);
        this.registerDefaultState(this.defaultBlockState().setValue(TYPE, 0).setValue(GROWTH, 0));

        FlammableBlockRegistry.getDefaultInstance().add(this, 20, 20);
    }

    public static boolean checkUnderTree(LevelReader var0, BlockPos pos) {
        for (int i = 0; i <= 128; ++i) {
            if (var0.getBlockState(pos.above(i)).is(BlockTags.LEAVES)) {
                return true;
            }
        }
        return false;
    }

    public static boolean canGrowOn(BlockState state) {
        return state.getBlock() == Blocks.GRASS_BLOCK || state.getBlock() == Blocks.MOSS_BLOCK || state.getBlock() == Blocks.DIRT || state.getBlock().getDescriptionId().contains("dirt");
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.create(FERN_AABB);
    }

    @Override
    @Environment(EnvType.CLIENT)
    public RenderType getRenderLayer() {
        return RenderType.cutoutMipped();
    }

    @Override
    protected boolean isOcclusionShapeFullBlock(BlockState state, BlockGetter level, BlockPos pos) {
        return false;
    }

    public int tickRate(Level worldIn) {
        return 1;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource rand) {
        super.randomTick(state, world, pos, rand);
        BlockState currentState = world.getBlockState(pos);
        int var6 = getMetaFromState(currentState);
        if (checkUnderTree(world, pos) && this.canGrow(var6)) {
            if (rand.nextInt(Revival.CONFIG_OPTIONS.fernTickRate) == 0) {
                if (world.getBlockState(pos.below()).getBlock() != this || var6 < 2) {
                    ++var6;
                    if (this.getLv2(var6)) {
                        if (!world.isEmptyBlock(pos.above())) {
                            --var6;
                        } else {
                            world.setBlockAndUpdate(pos.above(), FABlockRegistry.FERNS.getStateFromMeta(this.checkSubType(var6) == 0 ? var6 + 2 : var6 + 1));
                        }
                    } else if (this.hasLv2(var6)) {
                        if (world.getBlockState(pos.above()).getBlock() == FABlockRegistry.FERNS) {
                            world.setBlockAndUpdate(pos.above(), FABlockRegistry.FERNS.getStateFromMeta(this.checkSubType(var6) == 0 ? var6 + 2 : var6 + 1));
                        } else {
                            var6 = this.checkSubType(var6) == 0 ? 3 : 10;
                        }
                    }
                    world.setBlockAndUpdate(pos, currentState.setValue(GROWTH, var6));
                }
            }
        }

        if (var6 % 7 >= 3) {
            for (int var8 = -1; var8 <= 1; ++var8) {
                for (int var9 = -1; var9 <= 1; ++var9) {
                    for (int var10 = -1; var10 <= 1; ++var10) {
                        if ((var8 != 0 || var10 != 0 || var9 != 0) && canPlaceBlockOn(world.getBlockState(pos.offset(var8, var9 - 1, var10)).getBlock()) && (world.isEmptyBlock(pos.offset(var8, var9, var10)) || world.getBlockState(pos.offset(var8, var9, var10)).getBlock() == Blocks.TALL_GRASS) && checkUnderTree(world, pos.offset(var8, var9, var10)) && (RandomSource.create()).nextInt(10) <= 9) {
                            world.setBlockAndUpdate(pos.offset(var8, var9, var10), FABlockRegistry.FERNS.defaultBlockState().setValue(GROWTH, 8).setValue(TYPE, this.checkSubType(var6)));
                        }
                    }
                }
            }
        }
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
        //BlockState currentState = world.getBlockState(pos);
        return (canGrowOn(world.getBlockState(pos.below())) || world.getBlockState(pos.below()).getBlock() == this) && checkUnderTree(world, pos.above());

    }

    public boolean checkLevel(int meta) {
        return (meta >= 6 && meta <= 7) || meta == 12;
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        if (RandomSource.create().nextInt(4) == 0) {
            return List.of(new ItemStack(FAItemRegistry.FERN_SEED));
        }
        return List.of();
    }

    public int checkSubType(int meta) {
        return meta > 7 ? 1 : 0;
    }

    protected boolean canPlaceBlockOn(Block block) {
        return block == Blocks.GRASS_BLOCK || block == Blocks.DIRT || block.getDescriptionId().contains("dirt") || block == Blocks.MOSS_BLOCK;
    }

    @Override
    protected MapCodec<? extends BushBlock> codec() {
        return null;
    }

    @Override
    public boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return canPlaceBlockOn(state.getBlock());
    }

    public boolean canGrow(int meta) {
        return (meta >= 0 && meta < 5) || (meta >= 8 && meta < 11);
    }

    public boolean hasLv2(int meta) {
        return (meta >= 4 && meta <= 5) || (meta >= 11 && meta <= 11);
    }

    public boolean getLv2(int meta) {
        return (meta == 4) || (meta == 11);
    }

    public BlockState getStateFromMeta(int meta) {
        return this.defaultBlockState().setValue(TYPE, meta / 8).setValue(GROWTH, (meta < 8 ? meta : meta - 8));
    }

    public int getMetaFromState(BlockState state) {
        return state.getValue(TYPE) == 0 ? state.getValue(GROWTH) : state.getValue(GROWTH) + 7;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(TYPE, GROWTH);
    }
}
