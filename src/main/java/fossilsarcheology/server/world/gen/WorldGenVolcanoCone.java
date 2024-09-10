package fossilsarcheology.server.world.gen;

import fossilsarcheology.server.block.FABlockRegistry;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.Random;

public class WorldGenVolcanoCone extends Feature<NoneFeatureConfiguration> {
    public WorldGenVolcanoCone() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel worldIn = context.level();
        BlockPos position = context.origin();
        RandomSource rand = context.random();

        for (BlockState iblockstate = worldIn.getBlockState(position); (iblockstate.is(BlockTags.AIR) || iblockstate.is(BlockTags.LEAVES) && position.getY() > 0); iblockstate = worldIn.getBlockState(position)) {
            position = position.below();
        }
        int height = 10 + rand.nextInt(40);
        BlockPos center = position.above(height);
        int stopHeight = Math.max(position.getY() / 2, 0);
        int layer = 8;
        boolean first = true;
        while (center.getY() >= stopHeight) {
            layer++;
            for (float i = 0; i < layer * 0.5; i += 0.5) {
                for (float j = 0; j < 2 * Math.PI * i + rand.nextInt(2); j += 0.5) {
                    BlockPos stonePos = new BlockPos(Mth.floor(center.getX() + Math.sin(j) * i + rand.nextInt(2)), center.getY(), Mth.floor(center.getZ() + Math.cos(j) * i + rand.nextInt(2)));
                    if (worldIn.isEmptyBlock(stonePos)) {
                        worldIn.setBlock(stonePos, FABlockRegistry.VOLCANIC_ROCK.defaultBlockState(), 3);
                    }
                }
            }
            for (float i = 0; i < (first ? 0.45F : Math.max(layer * 0.2, 1)); i += 0.5) {
                float extra = i == 0 ? 3 : i;
                for (float j = 0; j < 2 * Math.PI * extra + rand.nextInt(2); j += 0.5) {

                    BlockPos lavaPos = new BlockPos(Mth.floor(center.getX() + Math.sin(j) * extra + rand.nextInt(2)), center.getY(), Mth.floor(center.getZ() + Math.cos(j) * extra + rand.nextInt(2)));
                    worldIn.setBlock(lavaPos, Blocks.LAVA.defaultBlockState(), 3);
                }
                first = false;
            }
            center = center.below();
        }
        layer++;
        return true;
    }

}
