package fossilsarcheology.server.world.gen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fossilsarcheology.server.block.FABlockRegistry;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

import java.util.Random;

public class WorldGenAshPath extends Feature<WorldGenAshPath.AshPathConfiguration> {
    public record AshPathConfiguration(
        int basePathWidth, boolean magma
    ) implements FeatureConfiguration {
        public static final Codec<AshPathConfiguration> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                Codec.INT
                    .fieldOf("basePathWidth")
                    .forGetter(AshPathConfiguration::basePathWidth),
                Codec.BOOL
                    .fieldOf("magma")
                    .forGetter(AshPathConfiguration::magma)
            )
                .apply(instance, AshPathConfiguration::new)
        );
    }

    private final Block block = FABlockRegistry.VOLCANIC_ASH;

    public WorldGenAshPath(Codec<AshPathConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<AshPathConfiguration> context) {
        Level worldIn = context.level().getLevel();
        BlockPos position = context.origin();
        AshPathConfiguration config = context.config();
        RandomSource rand = context.random();

        int basePathWidth = config.basePathWidth();
        boolean magma = config.magma();

        while (worldIn.isEmptyBlock(position) && position.getY() > 2) {
            position = position.below();
        }

        if (worldIn.getBlockState(position).getBlock() != FABlockRegistry.VOLCANIC_ROCK) {
            return false;
        } else {
            int i = rand.nextInt(basePathWidth) + 2;
            int j = 1;

            for (int k = position.getX() - i - (int) (rand.nextFloat() * i); k <= position.getX() + i + (int) (rand.nextFloat() * i); ++k) {
                for (int l = position.getZ() - i - (int) (rand.nextFloat() * i); l <= position.getZ() + i + (int) (rand.nextFloat() * i); ++l) {
                    int i1 = k - position.getX();
                    int j1 = l - position.getZ();

                    if (i1 * i1 + j1 * j1 <= i * i) {
                        for (int k1 = position.getY() - 1; k1 <= position.getY() + 1; ++k1) {
                            BlockPos blockpos = new BlockPos(k, k1, l);
                            Block block = worldIn.getBlockState(blockpos).getBlock();
                            if (block == Blocks.DIRT || block == FABlockRegistry.VOLCANIC_ROCK || block == Blocks.OBSIDIAN) {
                                float chance = rand.nextFloat();
                                if (magma) {
                                    worldIn.setBlock(blockpos, Blocks.MAGMA_BLOCK.defaultBlockState(), 2);
                                } else {
                                    if (chance < 0.8F) {
                                        worldIn.setBlock(blockpos, this.block.defaultBlockState(), 2);
                                    } else if (chance < 0.85F) {
                                        worldIn.setBlock(blockpos, FABlockRegistry.FOSSIL.defaultBlockState(), 2);
                                    } else {
                                        worldIn.setBlock(blockpos, Blocks.STONE.defaultBlockState(), 2);
                                    }
                                }

                            }
                        }
                    }
                }
            }

            return true;
        }
    }
}