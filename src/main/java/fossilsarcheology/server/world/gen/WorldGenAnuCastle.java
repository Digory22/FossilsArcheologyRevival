package fossilsarcheology.server.world.gen;

import com.mojang.serialization.Codec;
import fossilsarcheology.Revival;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.structure.StructureUtils;
import fossilsarcheology.server.util.LootTableList;
import fossilsarcheology.server.world.FADimension;
import fossilsarcheology.server.world.FAWorldGenerator;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class WorldGenAnuCastle extends Feature<NoneFeatureConfiguration> {
    public WorldGenAnuCastle() {
        super(NoneFeatureConfiguration.CODEC);
    }

    public static final BlockPos ANU_CASTLE_POS = new BlockPos(70, 63, -70);
    public static final ChunkPos ANU_CHUNK_POS = new ChunkPos(ANU_CASTLE_POS);

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        if (new ChunkPos(context.origin()).equals(ANU_CHUNK_POS)) {
            StructureUtils.generateStructureAtWithRotationWithLoot(FAWorldGenerator.ANU_CASTLE, FAWorldGenerator.ANU_CASTLE_CHEST, context.level().getLevel(), new BlockPos(-140, 63, -140), context.random(), Rotation.NONE, false, false);
            int structurebase = 140;
            int base = 14;
            for (int y = 50; y < 63; y++) {
                base--;
                for (int baseX = -70 - base; baseX < structurebase - 70 + base; baseX++) {
                    for (int baseZ = -70 - base; baseZ < structurebase - 70 + base; baseZ++) {
                        context.level().setBlock(new BlockPos(baseX, y, baseZ), Blocks.NETHERRACK.defaultBlockState(), 3);
                    }
                }
            }
            context.level().setBlock(new BlockPos(0, 73, 0), FABlockRegistry.SARCOPHAGUS.defaultBlockState(), 3);

            return true;
        }

        return false;
    }
}
