package fossilsarcheology.server.world.gen;

import com.mojang.serialization.Codec;
import fossilsarcheology.server.block.FABlockRegistry;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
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

public class WorldGenCalamites extends Feature<NoneFeatureConfiguration> {
    private static final BlockState LOG = FABlockRegistry.CALAMITES_LOG.defaultBlockState().setValue(RotatedPillarBlock.AXIS, Direction.Axis.Y);
    private static final BlockState LEAF = FABlockRegistry.CALAMITES_LEAVES.defaultBlockState().setValue(LeavesBlock.PERSISTENT, false);
    private boolean keepGenerating = true;

    public static boolean canGenTree(LevelReader world, BlockPos pos) {
        for (int y = 0; y <= 30; y++) {
            if (!isReplaceable(world, pos.above(y))) {
                return false;
            }
        }
        return true;
    }

    private static boolean isReplaceable(LevelReader world, BlockPos pos) {
        return world.isEmptyBlock(pos) || world.getBlockState(pos).canBeReplaced() || world.getBlockState(pos).getBlock() == FABlockRegistry.CALAMITES_SAPLING;
    }

    public WorldGenCalamites(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        Level world = context.level().getLevel();
        BlockPos pos = context.origin();
        RandomSource rand = context.random();

        Block j1 = world.getBlockState(pos.below()).getBlock();
        keepGenerating = true;
        if (j1 != Blocks.SHORT_GRASS && j1 != Blocks.DIRT || pos.getY() >= 128 - 12 - 1) {
            return false;
        }
        int treeHeight = 15 + rand.nextInt(15);
        BlockPos canopyCenter = pos.above(rand.nextInt(1) + 1);
        int minWidth = 2;
        int maxWidth = 4;
        float widthStep = (float) (maxWidth - minWidth) / treeHeight;
        while (canopyCenter.getY() < pos.above(treeHeight - 1).getY()) {
            int difference = pos.above(treeHeight).getY() - canopyCenter.getY();
            float canopyWidth = minWidth + (widthStep * difference);
            canopyCenter = canopyCenter.above(4);
            genCircle(world, canopyCenter, canopyWidth - 2, false);
            genCircle(world, canopyCenter.above(), canopyWidth - 1, false);
            if (difference > 4) {
                genCircle(world, canopyCenter.above(2), canopyWidth, true);
                genCircle(world, canopyCenter.above(3), canopyWidth + 1, true);
                setBlockAndUpdate(world, canopyCenter.north(), LOG.setValue(RotatedPillarBlock.AXIS, Direction.Axis.Z));
                setBlockAndUpdate(world, canopyCenter.west(), LOG.setValue(RotatedPillarBlock.AXIS, Direction.Axis.X));
                setBlockAndUpdate(world, canopyCenter.east(), LOG.setValue(RotatedPillarBlock.AXIS, Direction.Axis.X));
                setBlockAndUpdate(world, canopyCenter.south(), LOG.setValue(RotatedPillarBlock.AXIS, Direction.Axis.Z));
            } else {
                setBlockAndUpdate(world, canopyCenter, LOG);
                setBlockAndUpdate(world, canopyCenter.above(), LOG);
                setBlockAndUpdate(world, canopyCenter.below(), LOG);
            }
        }
        for (int y = (pos.getY() - 1) + 1; y <= pos.getY() + treeHeight; y++) {
            setBlockAndUpdate(world, new BlockPos(pos.getX(), y, pos.getZ()), LOG);
        }
        return true;
    }

    private void genCircle(Level world, BlockPos pos, float size, boolean spikes) {
        float f = size;
        for (BlockPos blockpos : BlockPos.betweenClosed(pos.offset((int) -size, 0, (int) -size), pos.offset((int) size, 0, (int) size))) {
            int distanceX = Math.abs(blockpos.getX() - pos.getX());
            int distanceZ = Math.abs(blockpos.getZ() - pos.getZ());
            boolean corner = blockpos.getX() == pos.getX() || blockpos.getZ() == pos.getZ() || distanceX == distanceZ;
            if (spikes) {
                if (corner && blockpos.distSqr(pos) > (double) (f - 1) * (f - 1) && blockpos.distSqr(pos) <= (double) (f * f)) {
                    setBlockAndUpdate(world, blockpos, LEAF);
                }
            } else {
                if (blockpos.distSqr(pos) <= (double) (f * f)) {
                    setBlockAndUpdate(world, blockpos, LEAF);
                }
            }

        }

    }

    public void setBlockAndUpdate(Level world, BlockPos pos, BlockState state) {
        world.setBlockAndUpdate(pos, state);
    }
}
