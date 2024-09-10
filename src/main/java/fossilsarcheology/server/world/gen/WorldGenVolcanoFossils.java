package fossilsarcheology.server.world.gen;

import net.minecraft.core.Vec3i;
import net.minecraft.server.MinecraftServer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

import java.util.Random;

public class WorldGenVolcanoFossils extends Feature<NoneFeatureConfiguration> {
    private static final ResourceLocation STRUCTURE_SPINE_01 = ResourceLocation.parse("fossils/fossil_spine_01");
    private static final ResourceLocation STRUCTURE_SPINE_02 = ResourceLocation.parse("fossils/fossil_spine_02");
    private static final ResourceLocation STRUCTURE_SPINE_03 = ResourceLocation.parse("fossils/fossil_spine_03");
    private static final ResourceLocation STRUCTURE_SPINE_04 = ResourceLocation.parse("fossils/fossil_spine_04");
    private static final ResourceLocation STRUCTURE_SPINE_01_COAL = ResourceLocation.parse("fossils/fossil_spine_01_coal");
    private static final ResourceLocation STRUCTURE_SPINE_02_COAL = ResourceLocation.parse("fossils/fossil_spine_02_coal");
    private static final ResourceLocation STRUCTURE_SPINE_03_COAL = ResourceLocation.parse("fossils/fossil_spine_03_coal");
    private static final ResourceLocation STRUCTURE_SPINE_04_COAL = ResourceLocation.parse("fossils/fossil_spine_04_coal");
    private static final ResourceLocation STRUCTURE_SKULL_01 = ResourceLocation.parse("fossils/fossil_skull_01");
    private static final ResourceLocation STRUCTURE_SKULL_02 = ResourceLocation.parse("fossils/fossil_skull_02");
    private static final ResourceLocation STRUCTURE_SKULL_03 = ResourceLocation.parse("fossils/fossil_skull_03");
    private static final ResourceLocation STRUCTURE_SKULL_04 = ResourceLocation.parse("fossils/fossil_skull_04");
    private static final ResourceLocation STRUCTURE_SKULL_01_COAL = ResourceLocation.parse("fossils/fossil_skull_01_coal");
    private static final ResourceLocation STRUCTURE_SKULL_02_COAL = ResourceLocation.parse("fossils/fossil_skull_02_coal");
    private static final ResourceLocation STRUCTURE_SKULL_03_COAL = ResourceLocation.parse("fossils/fossil_skull_03_coal");
    private static final ResourceLocation STRUCTURE_SKULL_04_COAL = ResourceLocation.parse("fossils/fossil_skull_04_coal");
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
        //placementsettings.setIntegrity(0.9F);
        template.placeInWorld(worldIn, BlockPos.ZERO, blockpos1, placementsettings, random, 20);
        //placementsettings.setIntegrity(0.1F);
        template1.placeInWorld(worldIn, BlockPos.ZERO, blockpos1, placementsettings, random, 20);
        return true;
    }
}