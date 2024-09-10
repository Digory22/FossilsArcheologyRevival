package fossilsarcheology.server.world.gen;

import com.mojang.serialization.Codec;
import fossilsarcheology.server.block.FABlockRegistry;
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

public class WorldGenPalm extends Feature<NoneFeatureConfiguration> {
    private static final BlockState LOG = FABlockRegistry.PALM_LOG.defaultBlockState().setValue(RotatedPillarBlock.AXIS, Direction.Axis.Y);
    private static final BlockState LEAF = FABlockRegistry.PALM_LEAVES.defaultBlockState().setValue(LeavesBlock.PERSISTENT, false);
    private boolean keepGenerating = true;

    public WorldGenPalm() {
        super(NoneFeatureConfiguration.CODEC);
    }

    public static boolean canGenTree(LevelReader world, BlockPos pos) {
        for (int y = 0; y <= 10; y++) {
            if (!isReplaceable(world, pos.above(y))) {
                return false;
            }
        }
        return true;
    }

    private static boolean isReplaceable(LevelReader world, BlockPos pos) {
        return world.isEmptyBlock(pos) || world.getBlockState(pos).canBeReplaced() || world.getBlockState(pos).getBlock() == FABlockRegistry.PALM_SAPLING;
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        Level world = context.level().getLevel();
        BlockPos pos = context.origin();
        RandomSource rand = context.random();

        if (rand.nextInt(500) != 0)
            return false;

        Block j1 = world.getBlockState(pos.below()).getBlock();
        keepGenerating = true;
        if (j1 != Blocks.SHORT_GRASS && j1 != Blocks.DIRT || pos.getY() >= 128 - 12 - 1) {
            return false;
        }

        // int deltaY = 5;
        int deltaY = rand.nextInt(10);

        for (int y = (pos.getY() - 1) + 1; y <= pos.getY() + 10 + deltaY; y++) {
            setBlockAndUpdate(world, new BlockPos(pos.getX(), y, pos.getZ()), LOG);
        }

        int var4 = pos.getY() - 5 + deltaY;
        setBlockAndUpdate(world, new BlockPos(pos.getX(), var4 + 16, pos.getZ()), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() + 1, var4 + 15, pos.getZ()), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() + 2, var4 + 15, pos.getZ()), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() + 3, var4 + 15, pos.getZ()), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() + 4, var4 + 15, pos.getZ()), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() + 5, var4 + 14, pos.getZ()), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX(), var4 + 15, pos.getZ() + 1), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX(), var4 + 15, pos.getZ() + 2), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX(), var4 + 15, pos.getZ() + 3), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX(), var4 + 15, pos.getZ() + 4), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX(), var4 + 14, pos.getZ() + 5), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() - 1, var4 + 15, pos.getZ()), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() - 2, var4 + 15, pos.getZ()), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() - 3, var4 + 15, pos.getZ()), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() - 4, var4 + 15, pos.getZ()), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() - 5, var4 + 14, pos.getZ()), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX(), var4 + 15, pos.getZ() - 1), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX(), var4 + 15, pos.getZ() - 2), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX(), var4 + 15, pos.getZ() - 3), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX(), var4 + 15, pos.getZ() - 4), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX(), var4 + 14, pos.getZ() - 5), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() + 1, var4 + 15, pos.getZ() + 1), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() + 1, var4 + 15, pos.getZ() - 1), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() - 1, var4 + 15, pos.getZ() + 1), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() - 1, var4 + 15, pos.getZ() - 1), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() + 2, var4 + 15, pos.getZ() + 2), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() + 2, var4 + 15, pos.getZ() - 2), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() - 2, var4 + 15, pos.getZ() + 2), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() - 2, var4 + 15, pos.getZ() - 2), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() + 3, var4 + 14, pos.getZ() + 3), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() + 3, var4 + 14, pos.getZ() - 3), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() - 3, var4 + 14, pos.getZ() + 3), LEAF);
        setBlockAndUpdate(world, new BlockPos(pos.getX() - 3, var4 + 14, pos.getZ() - 3), LEAF);
        return true;
    }

    public void setBlockAndUpdate(Level world, BlockPos pos, BlockState state) {
        world.setBlockAndUpdate(pos, state);
    }
}
