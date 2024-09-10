package fossilsarcheology.server.world.gen;

import com.mojang.serialization.Codec;
import fossilsarcheology.server.block.FABlockRegistry;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.Random;

public class WorldGenCordaites extends Feature<NoneFeatureConfiguration> {
    private static final BlockState LOG = FABlockRegistry.CORDAITES_LOG.defaultBlockState().setValue(RotatedPillarBlock.AXIS, Direction.Axis.Y);
    private static final BlockState LEAF = FABlockRegistry.CORDAITES_LEAVES.defaultBlockState().setValue(LeavesBlock.PERSISTENT, false);
    private boolean keepGenerating = true;

    public static boolean canGenTree(LevelReader world, BlockPos pos) {
        for (int y = 0; y <= 20; y++) {
            if (!isReplaceable(world, pos.above(y))) {
                return false;
            }
        }
        return true;
    }

    private static boolean isReplaceable(LevelReader world, BlockPos pos) {
        return world.isEmptyBlock(pos) || world.getBlockState(pos).canBeReplaced()
                || world.getBlockState(pos).getBlock() == FABlockRegistry.CORDAITES_SAPLING || world.getBlockState(pos).is(BlockTags.LEAVES);
    }

    public WorldGenCordaites(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        Level world = context.level().getLevel();
        BlockPos pos = context.origin();
        RandomSource rand = context.random();

        Block j1 = world.getBlockState(pos.below()).getBlock();
        keepGenerating = true;
        boolean twins = rand.nextInt(4) != 0;
        int height = rand.nextInt(8) + 10;
        if (j1 != Blocks.SHORT_GRASS && j1 != Blocks.DIRT || pos.getY() >= 128 - 12 - 1) {
            return false;
        }
        for (Direction facing : Direction.Plane.HORIZONTAL) {
            setBlockAndUpdate(world, pos.relative(facing), LOG.setValue(RotatedPillarBlock.AXIS, facing.getAxis()));
        }
        for (int i = 0; i < height; i++) {
            setBlockAndUpdate(world, pos.above(i), LOG);
            for (Direction facing : Direction.Plane.HORIZONTAL) {
                if (i > height * 0.6F && rand.nextInt(1) == 0 && isReplaceable(world, pos.above(i - 1).relative(facing))) {
                    int heightMinus = (int) (i - height * 0.6F);
                    genBranch(world, pos.above(i), Math.max(1, 2 + rand.nextInt(2) - heightMinus), facing, rand);
                }
            }
        }
        setBlockAndUpdate(world, pos.above(height), LEAF);
        setBlockAndUpdate(world, pos.above(height + 1), LEAF);
        for (Direction facing : Direction.Plane.HORIZONTAL) {
            setBlockAndUpdate(world, pos.above(height).relative(facing), LEAF);
        }
        return true;
    }

    private void genBranch(Level world, BlockPos pos, int length, Direction direction, RandomSource random) {
        int yOffset = 0;
        for (int i = 1; i <= length; i++) {
            setBlockAndUpdate(world, pos.relative(direction, i).above(yOffset), LOG.setValue(RotatedPillarBlock.AXIS, direction.getAxis()));
            if (i == length) {
                setBlockAndUpdate(world, pos.relative(direction, i + 1).above(yOffset), LEAF);
                setBlockAndUpdate(world, pos.relative(direction, i).above(yOffset).relative(direction.getCounterClockWise()), LEAF);
                setBlockAndUpdate(world, pos.relative(direction, i).above(yOffset).relative(direction.getClockWise()), LEAF);
                setBlockAndUpdate(world, pos.relative(direction, i + 1).above(yOffset).relative(direction.getCounterClockWise(), 1), LEAF);
                setBlockAndUpdate(world, pos.relative(direction, i + 1).above(yOffset).relative(direction.getClockWise(), 1), LEAF);
                setBlockAndUpdate(world, pos.relative(direction, i + 2).above(yOffset + 1), LEAF);
            }
            if (i > 2 && random.nextBoolean()) {
                yOffset++;
            }
        }
    }

    public void setBlockAndUpdate(Level world, BlockPos pos, BlockState state) {
        if (isReplaceable(world, pos))
            world.setBlockAndUpdate(pos, state);
    }
}
