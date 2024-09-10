package fossilsarcheology.server.world.gen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fossilsarcheology.server.block.FABlockRegistry;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

import java.util.Random;

public class WorldGenTarPit extends Feature<WorldGenTarPit.TarPitFeatureConfiguration> {
    public static record TarPitFeatureConfiguration(
        Block block
    ) implements FeatureConfiguration {
        public static final Codec<TarPitFeatureConfiguration> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                BuiltInRegistries.BLOCK.byNameCodec()
                    .fieldOf("block")
                    .forGetter(TarPitFeatureConfiguration::block)
            )
                .apply(instance, TarPitFeatureConfiguration::new)
        );
    }

    public WorldGenTarPit() {
        super(TarPitFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<TarPitFeatureConfiguration> context) {
        WorldGenLevel worldIn = context.level();
        BlockPos position = context.origin();
        RandomSource rand = context.random();
        Block block = context.config().block();

        for (position = position.offset(-8, 0, -8); position.getY() > 5 && worldIn.isEmptyBlock(position); position = position.below()) {
        }

        if (position.getY() <= 4) {
            return false;
        } else {
            position = position.below(4);
            boolean[] aboolean = new boolean[2048];
            int i = rand.nextInt(4) + 4;

            for (int j = 0; j < i; ++j) {
                double d0 = rand.nextDouble() * 6.0D + 3.0D;
                double d1 = rand.nextDouble() * 4.0D + 2.0D;
                double d2 = rand.nextDouble() * 6.0D + 3.0D;
                double d3 = rand.nextDouble() * (16.0D - d0 - 2.0D) + 1.0D + d0 / 2.0D;
                double d4 = rand.nextDouble() * (8.0D - d1 - 4.0D) + 2.0D + d1 / 2.0D;
                double d5 = rand.nextDouble() * (16.0D - d2 - 2.0D) + 1.0D + d2 / 2.0D;

                for (int l = 1; l < 15; ++l) {
                    for (int i1 = 1; i1 < 15; ++i1) {
                        for (int j1 = 1; j1 < 7; ++j1) {
                            double d6 = ((double) l - d3) / (d0 / 2.0D);
                            double d7 = ((double) j1 - d4) / (d1 / 2.0D);
                            double d8 = ((double) i1 - d5) / (d2 / 2.0D);
                            double d9 = d6 * d6 + d7 * d7 + d8 * d8;

                            if (d9 < 1.0D) {
                                aboolean[(l * 16 + i1) * 8 + j1] = true;
                            }
                        }
                    }
                }
            }

            for (int k1 = 0; k1 < 16; ++k1) {
                for (int l2 = 0; l2 < 16; ++l2) {
                    for (int k = 0; k < 8; ++k) {
                        boolean flag = !aboolean[(k1 * 16 + l2) * 8 + k] && (k1 < 15 && aboolean[((k1 + 1) * 16 + l2) * 8 + k] || k1 > 0 && aboolean[((k1 - 1) * 16 + l2) * 8 + k] || l2 < 15 && aboolean[(k1 * 16 + l2 + 1) * 8 + k] || l2 > 0 && aboolean[(k1 * 16 + (l2 - 1)) * 8 + k] || k < 7 && aboolean[(k1 * 16 + l2) * 8 + k + 1] || k > 0 && aboolean[(k1 * 16 + l2) * 8 + (k - 1)]);

                        if (flag) {
                            BlockState state = worldIn.getBlockState(position.offset(k1, k, l2));

                            if (k >= 4 && state.liquid()) {
                                return false;
                            }

                            if (k < 4 && !state.isSolid() && worldIn.getBlockState(position.offset(k1, k, l2)).getBlock() != block) {
                                return false;
                            }
                        }
                    }
                }
            }

            for (int l1 = 0; l1 < 16; ++l1) {
                for (int i3 = 0; i3 < 16; ++i3) {
                    for (int i4 = 0; i4 < 8; ++i4) {
                        if (aboolean[(l1 * 16 + i3) * 8 + i4]) {
                            worldIn.setBlock(position.offset(l1, i4, i3), i4 >= 4 ? Blocks.AIR.defaultBlockState() : block.defaultBlockState(), 2);
                        }
                    }
                }
            }

            for (int i2 = 0; i2 < 16; ++i2) {
                for (int j3 = 0; j3 < 16; ++j3) {
                    for (int j4 = 4; j4 < 8; ++j4) {
                        if (aboolean[(i2 * 16 + j3) * 8 + j4]) {
                            BlockPos blockpos = position.offset(i2, j4 - 1, j3);

                            if (worldIn.getBlockState(blockpos).getBlock() == Blocks.DIRT && worldIn.getBrightness(LightLayer.SKY, position.offset(i2, j4, j3)) > 0) {
                                Holder<Biome> biomeHolder = worldIn.getBiome(blockpos);

                                if (!biomeHolder.isBound())
                                    continue;

                                Biome biome = biomeHolder.value();
                                BlockState state = worldIn.getBlockState(worldIn.getHeightmapPos(Heightmap.Types.WORLD_SURFACE, blockpos));

                                if (state.getBlock() == Blocks.MYCELIUM) {
                                    worldIn.setBlock(blockpos, Blocks.MYCELIUM.defaultBlockState(), 2);
                                } else {
                                    worldIn.setBlock(blockpos, Blocks.GRASS_BLOCK.defaultBlockState(), 2);
                                }
                            }
                        }
                    }
                }
            }

            if (block == FABlockRegistry.TAR) {
                for (int j2 = 0; j2 < 16; ++j2) {
                    for (int k3 = 0; k3 < 16; ++k3) {
                        for (int k4 = 0; k4 < 8; ++k4) {
                            boolean flag1 = !aboolean[(j2 * 16 + k3) * 8 + k4] && (j2 < 15 && aboolean[((j2 + 1) * 16 + k3) * 8 + k4] || j2 > 0 && aboolean[((j2 - 1) * 16 + k3) * 8 + k4] || k3 < 15 && aboolean[(j2 * 16 + k3 + 1) * 8 + k4] || k3 > 0 && aboolean[(j2 * 16 + (k3 - 1)) * 8 + k4] || k4 < 7 && aboolean[(j2 * 16 + k3) * 8 + k4 + 1] || k4 > 0 && aboolean[(j2 * 16 + k3) * 8 + (k4 - 1)]);

                            if (flag1 && (k4 < 4 || rand.nextInt(2) != 0) && worldIn.getBlockState(position.offset(j2, k4, k3)).isSolid()) {
                                worldIn.setBlock(position.offset(j2, k4, k3), Blocks.STONE.defaultBlockState(), 2);
                            }
                        }
                    }
                }
            }


            return true;
        }
    }
}
