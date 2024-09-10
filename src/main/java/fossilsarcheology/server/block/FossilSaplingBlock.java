package fossilsarcheology.server.block;

import com.mojang.serialization.MapCodec;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import fossilsarcheology.server.world.gen.WorldGenCalamites;
import fossilsarcheology.server.world.gen.WorldGenCordaites;
import fossilsarcheology.server.world.gen.WorldGenPalm;
import fossilsarcheology.server.world.gen.WorldGenSigillaria;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Optional;

public class FossilSaplingBlock extends BushBlock implements DefaultRenderedItem, BonemealableBlock {
    public static final IntegerProperty STAGE = IntegerProperty.create("stage", 0, 1);
    protected static final AABB SAPLING_AABB = new AABB(0.09999999403953552D, 0.0D, 0.09999999403953552D, 0.8999999761581421D, 0.800000011920929D, 0.8999999761581421D);

    public FossilSaplingBlock(String name) {
        super(BlockBehaviour.Properties.of()
            .sound(SoundType.GRASS)
            .strength(0.2f, 1f)
        );
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
        FAItemRegistry.setItemId(this, name);
        this.registerDefaultState(this.defaultBlockState().setValue(STAGE, 0));

        FlammableBlockRegistry.getDefaultInstance().add(this, FlammableBlockRegistry.getDefaultInstance().get(Blocks.OAK_SAPLING));
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.create(SAPLING_AABB);
    }

    @Override
    protected void tick(BlockState state, ServerLevel world, BlockPos pos, RandomSource rand) {
        if (!world.isClientSide) {
            super.tick(state, world, pos, rand);
            if (world.getLightEmission(pos.above()) >= 9 && rand.nextInt(7) == 0) {
                this.grow(world, pos, state, rand);
            }
        }
    }

    public void grow(Level world, BlockPos pos, BlockState state, RandomSource rand) {
        if (state.getValue(STAGE) == 0) {
            world.setBlock(pos, state.cycle(STAGE), 4);
        } else {
            if (canGenerateTree(world, pos)) {
                this.generateTree(world, pos, rand);
            }
        }
    }

    public boolean canGenerateTree(Level world, BlockPos pos) {
        if (this == FABlockRegistry.PALM_SAPLING) {
            return WorldGenPalm.canGenTree(world, pos);
        }
        if (this == FABlockRegistry.CALAMITES_SAPLING) {
            return WorldGenCalamites.canGenTree(world, pos);
        }
        if (this == FABlockRegistry.SIGILLARIA_SAPLING) {
            return WorldGenSigillaria.canGenTree(world, pos);
        }
        if (this == FABlockRegistry.CORDAITES_SAPLING) {
            return WorldGenCordaites.canGenTree(world, pos);
        }
        return false;
    }

    public void generateTree(Level world, BlockPos pos, RandomSource rand) {
        if (this == FABlockRegistry.PALM_SAPLING) {
            var treeGen = new WorldGenPalm();
            world.removeBlock(pos, false);
            world.removeBlock(pos, false);
            treeGen.place(new FeaturePlaceContext<>(Optional.empty(), ((ServerLevel) world), ((ServerLevel) world).getChunkSource().getGenerator(), rand, pos, NoneFeatureConfiguration.NONE));
        }
        if (this == FABlockRegistry.CALAMITES_SAPLING) {
            WorldGenCalamites calamitesGen = new WorldGenCalamites(NoneFeatureConfiguration.CODEC);
            world.removeBlock(pos, false);
            calamitesGen.place(new FeaturePlaceContext<>(Optional.empty(), ((ServerLevel) world), ((ServerLevel) world).getChunkSource().getGenerator(), rand, pos, NoneFeatureConfiguration.NONE));
        }
        if (this == FABlockRegistry.SIGILLARIA_SAPLING) {
            WorldGenSigillaria sigillaria = new WorldGenSigillaria();
            world.removeBlock(pos, false);
            sigillaria.place(new FeaturePlaceContext<>(Optional.empty(), ((ServerLevel) world), ((ServerLevel) world).getChunkSource().getGenerator(), rand, pos, NoneFeatureConfiguration.NONE));
        }
        if (this == FABlockRegistry.CORDAITES_SAPLING) {
            WorldGenCordaites cordaites = new WorldGenCordaites(NoneFeatureConfiguration.CODEC);
            world.removeBlock(pos, false);
            cordaites.place(new FeaturePlaceContext<>(Optional.empty(), ((ServerLevel) world), ((ServerLevel) world).getChunkSource().getGenerator(), rand, pos, NoneFeatureConfiguration.NONE));
        }
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader world, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public boolean isBonemealSuccess(Level world, RandomSource rand, BlockPos pos, BlockState state) {
        return (double) world.random.nextFloat() < 0.45D;
    }

    @Override
    public void performBonemeal(ServerLevel world, RandomSource rand, BlockPos pos, BlockState state) {
        this.grow(world, pos, state, rand);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(STAGE);
    }

    @Override
    protected MapCodec<? extends BushBlock> codec() {
        return null;
    }
}
