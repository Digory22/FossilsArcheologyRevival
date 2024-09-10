package fossilsarcheology.server.world.gen;

import com.mojang.serialization.Codec;
import fossilsarcheology.server.block.FABlockRegistry;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.Random;

public class SpikesBlockWorldGen extends Feature<NoneFeatureConfiguration> {
    public SpikesBlockWorldGen() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        BlockPos position = context.origin();
        Level worldIn = context.level().getLevel();
        RandomSource rand = context.random();

        for (BlockState iblockstate = worldIn.getBlockState(position); (iblockstate.is(BlockTags.AIR) || iblockstate.is(BlockTags.LEAVES)) && position.getY() > 0; iblockstate = worldIn.getBlockState(position)) {
            position = position.below();
        }

        for (int i = 0; i < 4; ++i) {
            BlockPos blockpos = position.offset(rand.nextInt(8) - rand.nextInt(8), rand.nextInt(4) - rand.nextInt(4), rand.nextInt(8) - rand.nextInt(8));
            if (worldIn.isEmptyBlock(blockpos) && FABlockRegistry.OBSIDIAN_SPIKES.canBlockStay(worldIn, blockpos)) {
                worldIn.setBlock(blockpos, FABlockRegistry.OBSIDIAN_SPIKES.defaultBlockState(), 2);
            }
        }

        return true;
    }

}
