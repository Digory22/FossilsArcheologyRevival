package fossilsarcheology.server.world.gen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fossilsarcheology.server.block.FABlockRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

import java.util.function.Predicate;

public class WorldGenPermafrost extends Feature<WorldGenPermafrost.PermafrostFeatureConfiguration> {
    public static record PermafrostFeatureConfiguration(
        BlockState state,
        int blockCount,
        TagKey<Block> predicateTag
    ) implements FeatureConfiguration {
        public static final Codec<PermafrostFeatureConfiguration> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                BlockState.CODEC
                    .fieldOf("state")
                    .forGetter(PermafrostFeatureConfiguration::state),
                Codec.INT
                    .fieldOf("blockCount")
                    .forGetter(PermafrostFeatureConfiguration::blockCount),
                TagKey.codec(Registries.BLOCK)
                    .optionalFieldOf("predicate", BlockTags.STONE_ORE_REPLACEABLES)
                    .forGetter(PermafrostFeatureConfiguration::predicateTag)
            )
                .apply(instance, PermafrostFeatureConfiguration::new)
        );
    }

    private static final BlockState ICED_STONE = FABlockRegistry.ICED_STONE.defaultBlockState();

    public WorldGenPermafrost() {
        super(PermafrostFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<PermafrostFeatureConfiguration> context) {
        PermafrostFeatureConfiguration config = context.config();
        WorldGenLevel worldIn = context.level();
        BlockPos position = context.origin();
        RandomSource rand = context.random();

        int numberOfBlocks = config.blockCount();
        BlockState oreBlock = config.state();
        TagKey<Block> predicateTag = config.predicateTag();

        float f = rand.nextFloat() * (float) Math.PI;
        double d0 = (float) (position.getX() + 8) + Mth.sin(f) * (float) numberOfBlocks / 8.0F;
        double d1 = (float) (position.getX() + 8) - Mth.sin(f) * (float) numberOfBlocks / 8.0F;
        double d2 = (float) (position.getZ() + 8) + Mth.cos(f) * (float) numberOfBlocks / 8.0F;
        double d3 = (float) (position.getZ() + 8) - Mth.cos(f) * (float) numberOfBlocks / 8.0F;
        double d4 = position.getY() + rand.nextInt(3) - 2;
        double d5 = position.getY() + rand.nextInt(3) - 2;

        for (int i = 0; i < numberOfBlocks; ++i) {
            float f1 = (float) i / (float) numberOfBlocks;
            double d6 = d0 + (d1 - d0) * (double) f1;
            double d7 = d4 + (d5 - d4) * (double) f1;
            double d8 = d2 + (d3 - d2) * (double) f1;
            double d9 = rand.nextDouble() * (double) numberOfBlocks / 16.0D;
            double d10 = (double) (Mth.sin((float) Math.PI * f1) + 1.0F) * d9 + 1.0D;
            double d11 = (double) (Mth.sin((float) Math.PI * f1) + 1.0F) * d9 + 1.0D;
            int j = Mth.floor(d6 - d10 / 2.0D);
            int k = Mth.floor(d7 - d11 / 2.0D);
            int l = Mth.floor(d8 - d10 / 2.0D);
            int i1 = Mth.floor(d6 + d10 / 2.0D);
            int j1 = Mth.floor(d7 + d11 / 2.0D);
            int k1 = Mth.floor(d8 + d10 / 2.0D);

            for (int l1 = j; l1 <= i1; ++l1) {
                double d12 = ((double) l1 + 0.5D - d6) / (d10 / 2.0D);

                if (d12 * d12 < 1.0D) {
                    for (int i2 = k; i2 <= j1; ++i2) {
                        double d13 = ((double) i2 + 0.5D - d7) / (d11 / 2.0D);

                        if (d12 * d12 + d13 * d13 < 1.0D) {
                            for (int j2 = l; j2 <= k1; ++j2) {
                                double d14 = ((double) j2 + 0.5D - d8) / (d10 / 2.0D);

                                if (d12 * d12 + d13 * d13 + d14 * d14 < 1.0D) {
                                    BlockPos blockpos = new BlockPos(l1, i2, j2);

                                    BlockState state = worldIn.getBlockState(blockpos);
                                    if (state.is(predicateTag)) {
                                        if (oreBlock.getBlock() == FABlockRegistry.PERMAFROST) {
                                            for (Direction facing : Direction.values()) {
                                                BlockState state2 = worldIn.getBlockState(blockpos.relative(facing));
                                                if (state2.is(predicateTag)) {
                                                    worldIn.setBlock(blockpos.relative(facing), ICED_STONE, 2);
                                                }
                                            }
                                        }
                                        worldIn.setBlock(blockpos, oreBlock, 2);
                                    }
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