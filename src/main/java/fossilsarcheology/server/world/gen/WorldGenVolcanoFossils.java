package fossilsarcheology.server.world.gen;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockRotProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

public class WorldGenVolcanoFossils extends Feature<NoneFeatureConfiguration> {
    private static final ResourceLocation STRUCTURE_SPINE_01 = ResourceLocation.withDefaultNamespace("fossil/spine_1");
    private static final ResourceLocation STRUCTURE_SPINE_02 = ResourceLocation.withDefaultNamespace("fossil/spine_2");
    private static final ResourceLocation STRUCTURE_SPINE_03 = ResourceLocation.withDefaultNamespace("fossil/spine_3");
    private static final ResourceLocation STRUCTURE_SPINE_04 = ResourceLocation.withDefaultNamespace("fossil/spine_4");
    private static final ResourceLocation STRUCTURE_SPINE_01_COAL = ResourceLocation.withDefaultNamespace("fossil/spine_1_coal");
    private static final ResourceLocation STRUCTURE_SPINE_02_COAL = ResourceLocation.withDefaultNamespace("fossil/spine_2_coal");
    private static final ResourceLocation STRUCTURE_SPINE_03_COAL = ResourceLocation.withDefaultNamespace("fossil/spine_3_coal");
    private static final ResourceLocation STRUCTURE_SPINE_04_COAL = ResourceLocation.withDefaultNamespace("fossil/spine_4_coal");
    private static final ResourceLocation STRUCTURE_SKULL_01 = ResourceLocation.withDefaultNamespace("fossil/skull_1");
    private static final ResourceLocation STRUCTURE_SKULL_02 = ResourceLocation.withDefaultNamespace("fossil/skull_2");
    private static final ResourceLocation STRUCTURE_SKULL_03 = ResourceLocation.withDefaultNamespace("fossil/skull_3");
    private static final ResourceLocation STRUCTURE_SKULL_04 = ResourceLocation.withDefaultNamespace("fossil/skull_4");
    private static final ResourceLocation STRUCTURE_SKULL_01_COAL = ResourceLocation.withDefaultNamespace("fossil/skull_1_coal");
    private static final ResourceLocation STRUCTURE_SKULL_02_COAL = ResourceLocation.withDefaultNamespace("fossil/skull_2_coal");
    private static final ResourceLocation STRUCTURE_SKULL_03_COAL = ResourceLocation.withDefaultNamespace("fossil/skull_3_coal");
    private static final ResourceLocation STRUCTURE_SKULL_04_COAL = ResourceLocation.withDefaultNamespace("fossil/skull_4_coal");
    private static final ResourceLocation[] FOSSILS = new ResourceLocation[]{STRUCTURE_SPINE_01, STRUCTURE_SPINE_02, STRUCTURE_SPINE_03, STRUCTURE_SPINE_04, STRUCTURE_SKULL_01, STRUCTURE_SKULL_02, STRUCTURE_SKULL_03, STRUCTURE_SKULL_04};
    private static final ResourceLocation[] FOSSILS_COAL = new ResourceLocation[]{STRUCTURE_SPINE_01_COAL, STRUCTURE_SPINE_02_COAL, STRUCTURE_SPINE_03_COAL, STRUCTURE_SPINE_04_COAL, STRUCTURE_SKULL_01_COAL, STRUCTURE_SKULL_02_COAL, STRUCTURE_SKULL_03_COAL, STRUCTURE_SKULL_04_COAL};

    public WorldGenVolcanoFossils() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel worldIn = context.level();
        BlockPos position = context.origin();
        RandomSource random = RandomSource.create(987234911L);
        MinecraftServer minecraftserver = worldIn.getServer();

        Rotation[] arotation = Rotation.values();
        Rotation rotation = arotation[random.nextInt(arotation.length)];
        int i = random.nextInt(FOSSILS.length);
        StructureTemplateManager templatemanager = worldIn.getServer().getStructureManager();
        StructureTemplate template = templatemanager.getOrCreate(FOSSILS[i]);
        StructureTemplate template1 = templatemanager.getOrCreate(FOSSILS_COAL[i]);
        ChunkPos chunkpos = new ChunkPos(position);
        BoundingBox structureboundingbox = new BoundingBox(chunkpos.getMinBlockX(), worldIn.getMinBuildHeight(), chunkpos.getMinBlockZ(), chunkpos.getMaxBlockX(), worldIn.getMaxBuildHeight(), chunkpos.getMaxBlockZ());
        StructurePlaceSettings placementsettings = (new StructurePlaceSettings()).setRotation(rotation).setBoundingBox(structureboundingbox).setRandom(random);
        Vec3i blockpos = template.getSize(rotation);
        BlockPos blockpos1 = template.getZeroPositionWithTransform(position, Mirror.NONE, rotation);
        placementsettings.addProcessor(new BlockRotProcessor(0.9f));
        template.placeInWorld(worldIn, BlockPos.ZERO, blockpos1, placementsettings, random, 2);
        placementsettings.addProcessor(new BlockRotProcessor(0.1f));
        template1.placeInWorld(worldIn, BlockPos.ZERO, blockpos1, placementsettings, random, 2);
        return true;
    }
}