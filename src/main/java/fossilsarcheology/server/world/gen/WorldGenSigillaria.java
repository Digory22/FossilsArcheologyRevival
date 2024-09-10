package fossilsarcheology.server.world.gen;

import com.mojang.serialization.Codec;
import fossilsarcheology.server.block.FABlockRegistry;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.Random;

public class WorldGenSigillaria extends Feature<NoneFeatureConfiguration> {
    private static final BlockState LOG = FABlockRegistry.SIGILLARIA_LOG.defaultBlockState().setValue(RotatedPillarBlock.AXIS, Direction.Axis.Y);
    private static final BlockState LEAF = FABlockRegistry.SIGILLARIA_LEAVES.defaultBlockState();
    private boolean keepGenerating = true;

    public WorldGenSigillaria() {
        super(NoneFeatureConfiguration.CODEC);
    }

    public static boolean canGenTree(LevelReader world, BlockPos pos) {
        for (int y = 0; y <= 30; y++) {
            if (!isReplaceable(world, pos.above(y))) {
                return false;
            }
        }
        return true;
    }

    private static boolean isReplaceable(LevelReader world, BlockPos pos) {
        return world.isEmptyBlock(pos) || world.getBlockState(pos).canBeReplaced()
                || world.getBlockState(pos).getBlock() == FABlockRegistry.SIGILLARIA_SAPLING || world.getBlockState(pos).is(BlockTags.LEAVES);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel world = context.level();
        BlockPos pos = context.origin();
        RandomSource rand = context.random();

        Block j1 = world.getBlockState(pos.below()).getBlock();
        keepGenerating = true;
        boolean twins = rand.nextInt(4) != 0;
        int height = rand.nextInt(7) + 15;
        if (j1 != Blocks.GRASS_BLOCK && j1 != Blocks.DIRT || pos.getY() >= 128 - 12 - 1) {
            return false;
        }
        for (Direction facing : Direction.Plane.HORIZONTAL) {
            setBlockAndUpdate(world, pos.relative(facing, 2), LOG.setValue(RotatedPillarBlock.AXIS, facing.getAxis()));
        }
        for (int i = 0; i < height; i++) {
            setBlockAndUpdate(world, pos.above(i), LOG);
            for (Direction facing : Direction.Plane.HORIZONTAL) {
                if (i < (height - (twins ? -2 : 4)) * 0.65F) {
                    setBlockAndUpdate(world, pos.above(i).relative(facing), LOG);
                }
            }
        }
        BlockPos top = pos.above(height);
        if (twins) {
            Direction direction = Direction.from2DDataValue(rand.nextInt(4));
            float bushWidth = rand.nextInt(2) + 2F;
            int secondHeight = 3 + rand.nextInt(2) + (int) bushWidth;
            for (int i = 0; i <= secondHeight; i++) {
                BlockPos offsetLeft = top.relative(direction, i).above(i);
                BlockPos offsetRight = top.relative(direction.getOpposite(), i).above(i);
                setBlockAndUpdate(world, offsetLeft, LOG);
                setBlockAndUpdate(world, offsetRight, LOG);
                int bushHeight = rand.nextInt(2) + 6;
                if (i == secondHeight) {
                    genCone(world, offsetLeft.above(bushHeight / 2).relative(direction, -1), bushWidth, bushHeight, rand);
                    genCone(world, offsetRight.above(bushHeight / 2).relative(direction.getOpposite(), -1), bushWidth, bushHeight, rand);
                }
            }
        } else {
            genCone(world, top.below(2), rand.nextInt(2) + 2F, rand.nextInt(2) + 6, rand);
        }
        return true;
    }

    private void genCone(WorldGenLevel world, BlockPos pos, float size, float height, RandomSource random) {
        float f = (size + height + size) * 0.333F + 0.5F;
        for (BlockPos blockpos : BlockPos.betweenClosed(pos.offset((int) -size, (int) -height, (int) -size), pos.offset((int) size, (int) height, (int) size))) {
            int distanceX = Math.abs(blockpos.getX() - pos.getX());
            int distanceZ = Math.abs(blockpos.getZ() - pos.getZ());
            int distanceY = Math.abs(blockpos.getY() - pos.getY());
            if (blockpos.distSqr(pos) <= (double) (f * f)) {
                if (distanceX * distanceX + distanceZ * distanceZ < (f * f * (0.5F + random.nextFloat() * 0.5F)) * ((1 - distanceY % 2) + 0.25F)) {
                    setBlockAndUpdate(world, blockpos, LEAF);
                }
            }
        }
        for (BlockPos blockpos : BlockPos.betweenClosed(pos.below((int) height), pos.above((int) height - 4))) {
            if (blockpos.distSqr(pos) <= (double) (f * f)) {
                setBlockAndUpdate(world, blockpos, LOG);
            }
        }
    }

    public void setBlockAndUpdate(WorldGenLevel world, BlockPos pos, BlockState state) {
        if (isReplaceable(world, pos))
            world.setBlock(pos, state, Block.UPDATE_ALL);
    }
}
