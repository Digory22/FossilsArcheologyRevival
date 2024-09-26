package fossilsarcheology.server.world;

import fossilsarcheology.Revival;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.structure.StructureUtils;
import fossilsarcheology.server.util.LootTableList;
import fossilsarcheology.server.world.gen.*;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBiomeTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.LakeFeature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public class FAWorldGeneratorFeature extends Feature<NoneFeatureConfiguration> {
    public FAWorldGeneratorFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    public static final ResourceLocation OVERWORLD = ResourceLocation.withDefaultNamespace("overworld");
    public static final ResourceLocation THE_NETHER = ResourceLocation.withDefaultNamespace("the_nether");

    private static final ResourceLocation TAR_SITE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "tar_site");
    private static final ResourceLocation FOSSIL_SITE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "fossil_site");
    private static final ResourceLocation FOSSIL_SITE_TENT = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "fossil_site_tent");
    private static final ResourceLocation MOAI = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "moai");
    private static final ResourceLocation MOAI_WITH_HAT = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "moai_with_hat");
    private static final ResourceLocation AZTEC_TEMPLE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "aztec_temple");
    private static final ResourceLocation AZTEC_WEAPONS_SHOP = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "aztec_weapons_shop");
    private static final ResourceLocation EGYPTIAN_ACADEMY = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "egyptian_academy");
    private static final ResourceLocation TREASURE_ROOM = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "treasure_room");

    private static final ResourceLocation AZTEC_WEAPONS_CHEST = LootTableList.register(ResourceLocation.fromNamespaceAndPath(Revival.MODID, "aztec_weapons_shop"));

    private static final BlockPos TREASURE_ROOM_POS = new BlockPos(0, 56, 0);

    public static ResourceLocation AZTEC_TEMPLE_CHEST = FAWorldGenerator.AZTEC_TEMPLE_CHEST;
    public static ResourceLocation EGYPTIAN_ACADEMY_CHEST = FAWorldGenerator.EGYPTIAN_ACADEMY_CHEST;

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        boolean wasPlaced = false;

        BlockPos origin = context.origin();
        ChunkPos chunkPos = new ChunkPos(origin);
        int chunkX = chunkPos.x;
        int chunkZ = chunkPos.z;
        RandomSource random = context.random();
        ResourceKey<Level> dimension = context.level().getLevel().dimension();
        WorldGenLevel world = context.level();

        if (Revival.CONFIG_OPTIONS.generatePermafrost && false) {
            Holder<Biome> biome = world.getBiome(new BlockPos(chunkX * 16 + 8, 0, chunkZ * 16 + 8));
            for (int i = 0; i < (biome.is(ConventionalBiomeTags.IS_SNOWY) ? 9 : 4); i++) {
                int Xcoord = chunkX * 16 + random.nextInt(16);
                int Ycoord = random.nextInt(30);
                int Zcoord = chunkZ * 16 + random.nextInt(16);
                (new WorldGenPermafrost()).place(new FeaturePlaceContext<>(
                    context.topFeature(), context.level(), context.chunkGenerator(),
                    context.random(), new BlockPos(Xcoord, Ycoord, Zcoord),
                    new WorldGenPermafrost.PermafrostFeatureConfiguration(FABlockRegistry.PERMAFROST.defaultBlockState(), 4 + random.nextInt(4), BlockTags.STONE_ORE_REPLACEABLES)
                ));
            }
        }

        if (dimension.location().equals(OVERWORLD) && false) {
            int x = chunkX * 16 + random.nextInt(16);
            int z = chunkZ * 16 + random.nextInt(16);

            Holder<Biome> biome = world.getBiome(new BlockPos(x, world.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z), z));

            if (biome.is(ConventionalBiomeTags.IS_SWAMP) && random.nextInt(500) == 0) {
                /*if (Revival.CONFIG_OPTIONS.generateTarSites) {
                    for (int k = 0; k < 10; k++) {
                        int y = random.nextInt(128);
                        (new WorldGenTarPit()).place(new FeaturePlaceContext<>(
                            context.topFeature(), context.level(), context.chunkGenerator(),
                            context.random(), new BlockPos(x, y, z), new WorldGenTarPit.TarPitFeatureConfiguration(FABlockRegistry.TAR)
                        ));
                    }
                }*/
                if (Revival.CONFIG_OPTIONS.generatePrehistoricTrees) {
                    for (int count = 0; count < 2; count++) {
                        BlockPos pos = world.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG, new BlockPos(x, 0, z));
                        new WorldGenPalm().place(new FeaturePlaceContext<>(
                            context.topFeature(), context.level(), context.chunkGenerator(),
                            context.random(), pos, context.config()
                        ));
                    }
                }
            }
            if (Revival.CONFIG_OPTIONS.generateVolcanicRock) {
                for (int i = 0; i < 10; i++) {
                    int y = random.nextInt(16);
                    (new WorldGenPermafrost()).place(new FeaturePlaceContext<>(
                        context.topFeature(), context.level(), context.chunkGenerator(),
                        context.random(), new BlockPos(x, y, z),
                        new WorldGenPermafrost.PermafrostFeatureConfiguration(FABlockRegistry.VOLCANIC_ROCK.defaultBlockState(), 6 + random.nextInt(3), BlockTags.STONE_ORE_REPLACEABLES)
                    ));
                }
            }
        }


        /*if (Revival.CONFIG_OPTIONS.generateHellShips && dimension.location().equals(THE_NETHER)) {
            if (random.nextInt(Math.max(Revival.CONFIG_OPTIONS.generateHellShipRarity, 1)) == 0) {
                int x = chunkX * 16 + random.nextInt(16);
                int z = chunkZ * 16 + random.nextInt(16);
                if (world.getBlockState(new BlockPos(x, 31, z)).getFluidState().is(FluidTags.LAVA)) {
                    new HellBoatWorldGen().place(new FeaturePlaceContext<>(
                        context.topFeature(),
                        context.level(),
                        context.chunkGenerator(),
                        context.random(),
                        new BlockPos(x, 32, z),
                        context.config()
                    ));

                    wasPlaced = true;
                }
            }
        }*/
        int x = (chunkX * 16) + 8;
        int z = (chunkZ * 16) + 8;
        BlockPos height = StructureUtils.getGround(x, z, world);
        Holder<Biome> biome = world.getBiome(height);

        /*if (Revival.CONFIG_OPTIONS.generateTarSites && dimension.location().equals(OVERWORLD) && random.nextInt(Math.max(Revival.CONFIG_OPTIONS.generateTarSiteRarity, 1)) == 0 && provider.hasSkyLight() && !provider.ultraWarm() && biome.is(BiomeTags.IS_OVERWORLD) && !biome.is(Tags.Biomes.IS_SANDY) && StructureUtils.canGenOnBlock(world, height)) {
            if (StructureUtils.generateStructureAtWithRandomRotation(TAR_SITE, level, height.below(3), random, true, false)) {
                BlockPos tentPos = random.nextBoolean() ? height.offset(10 + random.nextInt(6), 10 + random.nextInt(6), 10 + random.nextInt(6)) : height.offset(-10 - random.nextInt(6), -10 - random.nextInt(6), -10 - random.nextInt(6));
                StructureUtils.generateStructureAtWithRandomRotation(FOSSIL_SITE_TENT, level, StructureUtils.getGround(tentPos, world), random, false, false);
                Villager villager = EntityType.VILLAGER.create(level);
                villager.setVillagerData(new VillagerData(VillagerType.byBiome(biome), FAVillagerRegistry.PALAEONTOLOGIST_PROFESSION, 0));
                villager.absMoveTo(tentPos.getX() - 0.5D, world.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG, tentPos).getY() + 1.0D, tentPos.getZ() - 0.5D, 0, 0);
                world.addFreshEntity(villager);

                wasPlaced = true;
            }
        }

        if (Revival.CONFIG_OPTIONS.generateFossilSites && dimension.location().equals(OVERWORLD) && random.nextInt(Math.max(Revival.CONFIG_OPTIONS.generateFossilSiteRarity, 1)) == 0 && provider.hasSkyLight() && !provider.ultraWarm() && biome.is(BiomeTags.IS_OVERWORLD) && !biome.is(Tags.Biomes.IS_SANDY) && StructureUtils.canGenOnBlock(world, height)) {
            if (StructureUtils.generateStructureAtWithRandomRotation(FOSSIL_SITE, level, height.below(3), random, true, false)) {
                BlockPos tentPos = random.nextBoolean() ? height.offset(10 + random.nextInt(6), 10 + random.nextInt(6), 10 + random.nextInt(6)) : height.offset(-10 - random.nextInt(6), -10 - random.nextInt(6), -10 - random.nextInt(6));
                StructureUtils.generateStructureAtWithRandomRotation(FOSSIL_SITE_TENT, level, StructureUtils.getGround(tentPos, world), random, false, false);
                Villager villager = EntityType.VILLAGER.create(level);
                villager.setVillagerData(new VillagerData(VillagerType.byBiome(biome), FAVillagerRegistry.PALAEONTOLOGIST_PROFESSION, 0));
                villager.absMoveTo(tentPos.getX() - 0.5D, world.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG, tentPos).getY() + 1.0D, tentPos.getZ() - 0.5D, 0, 0);
                world.addFreshEntity(villager);

                wasPlaced = true;
            }
        }
        if (Revival.CONFIG_OPTIONS.generateMoai && dimension.location().equals(OVERWORLD) && random.nextInt(Math.max(Revival.CONFIG_OPTIONS.generateMoaiRarity, 1)) == 0 && provider.hasSkyLight() && !provider.ultraWarm() && biome.is(BiomeTags.IS_BEACH) && !biome.is(ConventionalBiomeTags.IS_COLD) && !biome.is(ConventionalBiomeTags.IS_SNOWY) && world.getBlockState(height.below()).isSolid() && StructureUtils.canGenOnBlock(world, height)) {
            StructureUtils.generateStructureAtWithRandomRotation(random.nextInt(3) == 0 ? MOAI_WITH_HAT : MOAI, level, height.below(random.nextInt(5)), random, false, true);

            wasPlaced = true;
        }
        if (Revival.CONFIG_OPTIONS.generateAztecWeaponShops && dimension.location().equals(OVERWORLD) && random.nextInt(Math.max(Revival.CONFIG_OPTIONS.generateWeaponShopRarity, 1)) == 0 && provider.hasSkyLight() && !provider.ultraWarm() && biome.is(BiomeTags.IS_JUNGLE) && StructureUtils.canGenOnBlock(world, height)) {
            StructureUtils.generateStructureAtWithRandomRotationWithLoot(AZTEC_WEAPONS_SHOP, AZTEC_WEAPONS_CHEST, level, height, random, true, false);

            wasPlaced = true;
        }
        if (Revival.CONFIG_OPTIONS.generateTemple && dimension.location().equals(OVERWORLD) && random.nextInt(Math.max(Revival.CONFIG_OPTIONS.generateTempleRarity, 1)) == 0 && provider.hasSkyLight() && !provider.ultraWarm() && biome.is(BiomeTags.IS_JUNGLE) && StructureUtils.canGenOnBlock(world, height)) {
            StructureUtils.generateStructureAtWithRandomRotationWithLoot(AZTEC_TEMPLE, AZTEC_TEMPLE_CHEST, level, height, random, true, false);

            wasPlaced = true;
        }
        if (Revival.CONFIG_OPTIONS.generateAcademy && dimension.location().equals(OVERWORLD) && random.nextInt(Math.max(Revival.CONFIG_OPTIONS.generateAcademyRarity, 1)) == 0 && provider.hasSkyLight() && !provider.ultraWarm() && biome.is(Tags.Biomes.IS_SANDY) && biome.is(ConventionalBiomeTags.IS_DRY) && biome.is(ConventionalBiomeTags.IS_HOT_OVERWORLD) && StructureUtils.canGenOnBlock(world, height)) {
            StructureUtils.generateStructureAtWithRandomRotationWithLoot(EGYPTIAN_ACADEMY, EGYPTIAN_ACADEMY_CHEST, level, height.below(), random, true, false);

            wasPlaced = true;
        }*/
        /*if (chunkPos.equals(WorldGenAnuCastle.ANU_CHUNK_POS) && dimension.equals(FADimension.DARKNESS_LAIR)) {
            int counter = 0;
            counter++;
            if (counter == 1) {
                StructureUtils.generateStructureAtWithRotationWithLoot(FAWorldGenerator.ANU_CASTLE, FAWorldGenerator.ANU_CASTLE_CHEST, level, new BlockPos(-140, 63, -140), random, Rotation.NONE, false, false);
                int structurebase = 140;
                int base = 14;
                for (int y = 50; y < 63; y++) {
                    base--;
                    for (int baseX = -70 - base; baseX < structurebase - 70 + base; baseX++) {
                        for (int baseZ = -70 - base; baseZ < structurebase - 70 + base; baseZ++) {
                            world.setBlock(new BlockPos(baseX, y, baseZ), Blocks.NETHERRACK.defaultBlockState(), 3);
                        }
                    }
                }
                world.setBlock(new BlockPos(0, 73, 0), FABlockRegistry.SARCOPHAGUS.defaultBlockState(), 3);

                wasPlaced = true;
            }
        }
        if (chunkPos.equals(new ChunkPos(TREASURE_ROOM_POS)) && dimension.equals(FADimension.TREASURE)) {
            int counter = 0;
            counter++;
            if (counter == 1) {
                StructureUtils.generateStructureAt(TREASURE_ROOM, level, TREASURE_ROOM_POS, false);

                wasPlaced = true;
            }
        }*/

        /*if (Revival.CONFIG_OPTIONS.spawnNautilus && biome.is(BiomeTags.IS_OCEAN) && random.nextInt(Math.max(Revival.CONFIG_OPTIONS.nautilusSpawnRate, 1)) == 0) {
            for (int i = 0; i < 1 + random.nextInt(3); i++) {
                int ex = chunkX * 16 + random.nextInt(16);
                int zee = chunkZ * 16 + random.nextInt(16);
                int why = 30 + random.nextInt(Math.max(world.getSeaLevel() - 30, 1));
                if (world.getBlockState(new BlockPos(ex, why, zee)).getFluidState().is(FluidTags.WATER)) {
                    EntityNautilus fish = new EntityNautilus(level);
                    fish.absMoveTo(ex + 0.5F, why + 0.5F, zee + 0.5F);
                    world.addFreshEntity(fish);

                    wasPlaced = true;
                }
            }
        }
        if (Revival.CONFIG_OPTIONS.spawnCoelacanth && biome.is(BiomeTags.IS_OCEAN) && random.nextInt(Math.max(Revival.CONFIG_OPTIONS.coelacanthSpawnRate, 1)) == 0) {
            for (int i = 0; i < 1 + random.nextInt(3); i++) {
                int ex = chunkX * 16 + random.nextInt(16);
                int zee = chunkZ * 16 + random.nextInt(16);
                int why = 10 + random.nextInt(25);
                if (world.getBlockState(new BlockPos(ex, why, zee)).getFluidState().is(FluidTags.WATER)) {
                    EntityCoelacanth fish = new EntityCoelacanth(level);
                    fish.absMoveTo(ex + 0.5F, why + 0.5F, zee + 0.5F);
                    world.addFreshEntity(fish);

                    wasPlaced = true;
                }
            }
        }
        if (Revival.CONFIG_OPTIONS.spawnAlligatorGar && biome.is(ConventionalBiomeTags.IS_SWAMP) && random.nextInt(Math.max(Revival.CONFIG_OPTIONS.alligatorGarSpawnRate, 1)) == 0) {
            for (int i = 0; i < 1 + random.nextInt(3); i++) {
                int ex = chunkX * 16 + random.nextInt(16);
                int zee = chunkZ * 16 + random.nextInt(16);
                int why = 40 + random.nextInt(Math.max(world.getSeaLevel() - 40, 1));
                if (world.getBlockState(new BlockPos(ex, why, zee)).getFluidState().is(FluidTags.WATER)) {
                    EntityAlligatorGar fish = new EntityAlligatorGar(level);
                    fish.absMoveTo(ex + 0.5F, why + 0.5F, zee + 0.5F);
                    world.addFreshEntity(fish);

                    wasPlaced = true;
                }
            }
        }
        if (Revival.CONFIG_OPTIONS.spawnSturgeon && biome.is(BiomeTags.IS_RIVER) && random.nextInt(Math.max(Revival.CONFIG_OPTIONS.sturgeonSpawnRate, 1)) == 0) {
            for (int i = 0; i < 1 + random.nextInt(3); i++) {
                int ex = chunkX * 16 + random.nextInt(16);
                int zee = chunkZ * 16 + random.nextInt(16);
                int why = 40 + random.nextInt(Math.max(world.getSeaLevel() - 40, 1));
                if (world.getBlockState(new BlockPos(ex, why, zee)).getFluidState().is(FluidTags.WATER)) {
                    EntitySturgeon fish = new EntitySturgeon(level);
                    fish.absMoveTo(ex + 0.5F, why + 0.5F, zee + 0.5F);
                    world.addFreshEntity(fish);

                    wasPlaced = true;
                }
            }
        }*/

        if (biome.is(FAWorldRegistry.VOLCANO_BIOME) && false) {
            if (random.nextInt(50) == 0) {
                new WorldGenVolcanoCone()
                    .place(new FeaturePlaceContext<>(context.topFeature(), world, context.chunkGenerator(), random, world.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG, origin).above(3), NoneFeatureConfiguration.INSTANCE));
            }

            if (random.nextInt(10) == 0) {
                new WorldGenVolcanoFossils()
                    .place(new FeaturePlaceContext<>(context.topFeature(), world, context.chunkGenerator(), random, world.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG, origin).below(5 + random.nextInt(12)), NoneFeatureConfiguration.INSTANCE));
            }

            for (int l = 0; l < 2; ++l) {
                int i1 = random.nextInt(16) + 8;
                int j1 = random.nextInt(16) + 8;
                new WorldGenAshPath(WorldGenAshPath.AshPathConfiguration.CODEC)
                    .place(new FeaturePlaceContext<>(
                        context.topFeature(), world,
                        context.chunkGenerator(), random,
                        world.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG, origin.offset(i1, world.getHeight(Heightmap.Types.WORLD_SURFACE_WG, origin.getX(), origin.getZ()), j1)),
                        new WorldGenAshPath.AshPathConfiguration(4 + random.nextInt(6), false)
                    ));
            }

            for (int i = 0; i < 5; i++) {
                int i2 = random.nextInt(16) + 8;
                int k3 = random.nextInt(16) + 8;
                if (random.nextInt(8) == 0) {
                    (new LakeFeature(LakeFeature.Configuration.CODEC))
                        .place(new FeaturePlaceContext<>(
                            context.topFeature(), world,
                            context.chunkGenerator(), random,
                            origin.offset(i2, world.getHeight(Heightmap.Types.WORLD_SURFACE_WG, origin.getX(), origin.getZ()) + 3, k3),
                            new LakeFeature.Configuration(
                                BlockStateProvider.simple(Blocks.LAVA),
                                BlockStateProvider.simple(FABlockRegistry.VOLCANIC_ASH)
                            )
                        ));
                }
            }
        }

        return wasPlaced;
    }
}
