package fossilsarcheology.server.world.gen;


import fossilsarcheology.Revival;
import fossilsarcheology.server.structure.StructureUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class HellBoatWorldGen extends Feature<NoneFeatureConfiguration> {
    public HellBoatWorldGen() {
        super(NoneFeatureConfiguration.CODEC);
    }
//    protected static final WeightedRandomCHESTContent[] field_111019_a = new WeightedRandomCHESTContent[]{new WeightedRandomCHESTContent(Item.byBlock(FABlockRegistry.ANCIENT_GLASS), 0, 2, 5, 25), new WeightedRandomCHESTContent(FAItemRegistry.INSTANCE.relic, 0, 1, 2, 76), new WeightedRandomCHESTContent(FAItemRegistry.INSTANCE.ancientSword, 0, 1, 3, 15), new WeightedRandomCHESTContent(Item.byBlock(FABlockRegistry.INSTANCE.blockSkull), 0, 1, 2, 60), new WeightedRandomCHESTContent(Item.byBlock(FABlockRegistry.SKULL_LANTERN), 0, 1, 2, 45), new WeightedRandomCHESTContent(Item.byBlock(FABlockRegistry.INSTANCE.drum), 0, 1, 1, 28), new WeightedRandomCHESTContent(FAItemRegistry.INSTANCE.potteryShards, 0, 1, 3, 70), new WeightedRandomCHESTContent(FAItemRegistry.INSTANCE.goldjavelin, 0, 1, 1, 33), new WeightedRandomCHESTContent(FAItemRegistry.INSTANCE.ironjavelin, 0, 1, 1, 46), new WeightedRandomCHESTContent(FAItemRegistry.INSTANCE.stoneboard, 0, 1, 3, 25), new WeightedRandomCHESTContent(Items.bone, 0, 1, 3, 85), new WeightedRandomCHESTContent(Items.emerald, 0, 1, 3, 25), new WeightedRandomCHESTContent(Items.flint, 0, 1, 3, 35), new WeightedRandomCHESTContent(Items.blaze_rod, 0, 1, 3, 30), new WeightedRandomCHESTContent(Items.ghast_tear, 0, 1, 2, 25), new WeightedRandomCHESTContent(Item.byBlock(Blocks.bookshelf), 0, 1, 5, 35), new WeightedRandomCHESTContent(Item.byBlock(Blocks.glowstone), 0, 1, 4, 35), new WeightedRandomCHESTContent(Item.byBlock(Blocks.OBSIDIAN), 0, 1, 6, 25), new WeightedRandomCHESTContent(Items.netherbrick, 0, 1, 12, 65), new WeightedRandomCHESTContent(Item.byBlock(Blocks.tnt), 0, 1, 6, 25)};


    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        ServerLevel world = context.level().getLevel();
        RandomSource rand = context.random();
        BlockPos pos = context.origin();

        StructureUtils.generateStructureAtWithRandomRotation(Revival.id("hellboat"), world, pos, rand, true, false);

        return true;

    }
}