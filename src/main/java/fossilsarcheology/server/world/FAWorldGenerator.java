package fossilsarcheology.server.world;

import fossilsarcheology.Revival;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.prehistoric.*;
import fossilsarcheology.server.util.LootTableList;
import io.github.fabricators_of_create.porting_lib.tags.Tags;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBiomeTags;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;

import java.util.List;

public class FAWorldGenerator /*implements IWorldGenerator*/ {

    public static final ResourceLocation ANU_CASTLE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "anu_castle");

    public static final ResourceLocation ANU_CASTLE_CHEST = LootTableList.register(ResourceLocation.fromNamespaceAndPath(Revival.MODID, "anu_castle"));

    public static ResourceLocation AZTEC_TEMPLE_CHEST = Revival.id("aztec_temple_chest");
    public static ResourceLocation EGYPTIAN_ACADEMY_CHEST = Revival.id("egyptian_academy_chest");

    public FAWorldGenerator() {
        Registry.register(BuiltInRegistries.FEATURE, Revival.id("world_generator"), new FAWorldGeneratorFeature());

        BiomeModifications.addFeature(BiomeSelectors.all(), GenerationStep.Decoration.SURFACE_STRUCTURES, ResourceKey.create(Registries.PLACED_FEATURE, Revival.id("world_generator")));

        // natural spawning
        if (true) {
            BiomeModifications.addSpawn(BiomeSelectors.includeByKey(List.of(Biomes.LUKEWARM_OCEAN, Biomes.WARM_OCEAN)), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityNautilus.class), 105, 2, 3);
            BiomeModifications.addSpawn(BiomeSelectors.includeByKey(List.of(Biomes.COLD_OCEAN)), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityCoelacanth.class), 95, 1, 4);
            BiomeModifications.addSpawn(BiomeSelectors.includeByKey(List.of(Biomes.LUKEWARM_OCEAN, Biomes.OCEAN)), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityAlligatorGar.class), 103, 3, 6);
            BiomeModifications.addSpawn(BiomeSelectors.includeByKey(List.of(Biomes.FROZEN_OCEAN, Biomes.DEEP_FROZEN_OCEAN)), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntitySturgeon.class), 87, 1, 4);

            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_SAVANNA), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityTriceratops.class), 92, 1, 3);
            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_SAVANNA), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityVelociraptor.class), 105, 3, 7);
            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_CONIFEROUS_TREE), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityVelociraptor.class), 105, 3, 7);
            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_TAIGA), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityTyrannosaurus.class), 85, 1, 3);
            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_DESERT), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityPteranodon.class), 105, 1, 3);
            BiomeModifications.addSpawn(BiomeSelectors.includeByKey(List.of(Biomes.COLD_OCEAN, Biomes.DEEP_COLD_OCEAN)), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityPlesiosaurus.class), 115, 3, 7);
            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_OCEAN), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityMosasaurus.class), 93, 3, 4);
            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_TAIGA), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityStegosaurus.class), 107, 1, 4);

            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_TAIGA), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityDilophosaurus.class), 102, 1, 4);
            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_DESERT), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityDilophosaurus.class), 102, 1, 4);
            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_PLAINS), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityDilophosaurus.class), 102, 1, 4);

            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_PLAINS), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityBrachiosaurus.class), 102, 2, 6);
            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_SAVANNA), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntitySpinosaurus.class), 102, 2, 4);
            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_CONIFEROUS_TREE), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityCompsognathus.class), 112, 3, 6);

            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_PLAINS), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityAnkylosaurus.class), 102, 2, 4);
            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_PLATEAU), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityAnkylosaurus.class), 102, 2, 4);

            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_FOREST), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityPachycephalosaurus.class), 105, 2, 4);

            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_FOREST), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityDeinonychus.class), 102, 2, 4);
            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_PLAINS), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityDeinonychus.class), 102, 2, 4);
            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_WET), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityDeinonychus.class), 102, 2, 4);

            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_SAVANNA), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityGallimimus.class), 104, 3, 5);
            BiomeModifications.addSpawn(BiomeSelectors.includeByKey(List.of(Biomes.DEEP_COLD_OCEAN)), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityLiopleurodon.class), 107, 2, 7);

            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_PLATEAU), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityAllosaurus.class), 102, 1, 5);
            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_PLAINS), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityAllosaurus.class), 102, 1, 5);

            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_RIVER), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntitySarcosuchus.class), 105, 2, 4);
            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_SWAMP), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityCeratosaurus.class), 102, 1, 3);
            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_FOREST), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityDryosaurus.class), 102, 1, 5);

            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_SAVANNA), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityTherizinosaurus.class), 105, 2, 4);
            BiomeModifications.addSpawn(BiomeSelectors.tag(Tags.Biomes.IS_CONIFEROUS_TREE), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityTherizinosaurus.class), 105, 2, 4);

            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_TAIGA), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityParasaurolophus.class), 102, 1, 5);
            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_DESERT), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityCitipati.class), 105, 2, 4);
            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_DRY), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityDiplodocus.class), 105, 2, 5);

            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_BIRCH_FOREST), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityOrnitholestes.class), 105, 2, 5);
            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_MOUNTAIN_SLOPE), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityOrnitholestes.class), 105, 2, 5);

            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_RIVER), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityHenodus.class), 105, 2, 4);
            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_RIVER), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityIcthyosaurus.class), 105, 1, 5);
            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_OCEAN), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityIcthyosaurus.class), 105, 1, 5);

            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_WET), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityMeganeura.class), 105, 1, 3);
            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_RIVER), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityMegalograptus.class), 105, 1, 5);

            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_SAVANNA), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityConfuciusornis.class), 105, 2, 4);
            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_DESERT), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityConfuciusornis.class), 105, 2, 4);

            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_HILL), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityDodo.class), 105, 2, 6);
            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_HILL), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityGastornis.class), 105, 2, 7);
            BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.DARK_FOREST), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityKelenken.class), 105, 2, 6);

            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_DESERT), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityPhorusrhacos.class), 105, 2, 4);
            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_BADLANDS), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityPhorusrhacos.class), 105, 2, 4);

            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_SWAMP), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityTitanis.class), 105, 2, 5);
            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_SNOWY_PLAINS), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityMammoth.class), 115, 2, 6);

            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_SNOWY), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntitySmilodon.class), 105, 1, 5);

            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_SAVANNA), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityQuagga.class), 105, 2, 6);
            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_FOREST), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityQuagga.class), 105, 2, 6);

            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_SNOWY_PLAINS), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityElasmotherium.class), 115, 2, 4);
            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_TAIGA), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityMegaloceros.class), 95, 2, 4);

            BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.HAS_WOODLAND_MANSION), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityMegalania.class), 105, 2, 5);
            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_OCEAN), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityMegalodon.class), 115, 1, 3);

            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_SAVANNA), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityPlatybelodon.class), 102, 2, 4);
            BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.MANGROVE_SWAMP), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityTiktaalik.class), 102, 2, 3);
            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_RIVER), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityCrassigyrinus.class), 103, 2, 4);
            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_SWAMP), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityDiplocaulus.class), 102, 2, 5);

            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_DESERT), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityEdaphosaurus.class), 103, 2, 4);
            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_BADLANDS), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityEdaphosaurus.class), 103, 2, 4);

            BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_SWAMP), MobCategory.CREATURE, FAEntityRegistry.getSingleTypeFromClass(EntityArthropleura.class), 103, 2, 4);
        }
        
        /*Registry.register(BuiltInRegistries.FEATURE, Revival.id("spikes_block"), new SpikesBlockWorldGen());
        Registry.register(BuiltInRegistries.FEATURE, Revival.id("ash_path"), new WorldGenAshPath(WorldGenAshPath.AshPathConfiguration.CODEC));
        Registry.register(BuiltInRegistries.FEATURE, Revival.id("calamites"), new WorldGenCalamites(NoneFeatureConfiguration.CODEC));
        Registry.register(BuiltInRegistries.FEATURE, Revival.id("cordaites"), new WorldGenCordaites(NoneFeatureConfiguration.CODEC));
        Registry.register(BuiltInRegistries.FEATURE, Revival.id("palm"), new WorldGenPalm());
        Registry.register(BuiltInRegistries.FEATURE, Revival.id("permafrost"), new WorldGenPermafrost());
        Registry.register(BuiltInRegistries.FEATURE, Revival.id("sigillaria"), new WorldGenSigillaria());
        Registry.register(BuiltInRegistries.FEATURE, Revival.id("tar_pit"), new WorldGenTarPit());
        Registry.register(BuiltInRegistries.FEATURE, Revival.id("volcano_cone"), new WorldGenVolcanoCone());
        Registry.register(BuiltInRegistries.FEATURE, Revival.id("volcano_fossils"), new WorldGenVolcanoFossils());

        Registry.register(BuiltInRegistries.FEATURE, Revival.id("anu_castle"), new WorldGenAnuCastle());
        Registry.register(BuiltInRegistries.FEATURE, Revival.id("treasure_room"), new WorldGenTreasureRoom());

        var modifications = BiomeModifications.create(Revival.id("world_generator"));

        modifications.add(ModificationPhase.ADDITIONS, ctx -> ctx.hasTag(BiomeTags.IS_OVERWORLD), (selection, modification) -> {
            if (Revival.CONFIG_OPTIONS.generateFossils) {
                //boolean mesa = selection.hasTag(BiomeTags.IS_BADLANDS);
                modification.getGenerationSettings().addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, ResourceKey.create(Registries.PLACED_FEATURE, Revival.id("fossil_ore")));
            }

            if (Revival.CONFIG_OPTIONS.generatePermafrost) {
                boolean snowy = selection.hasTag(ConventionalBiomeTags.IS_SNOWY);
                modification.getGenerationSettings().addFeature(GenerationStep.Decoration.UNDERGROUND_DECORATION, ResourceKey.create(Registries.PLACED_FEATURE, snowy ? Revival.id("permafrost_snowy") : Revival.id("permafrost")));
            }

            if (Revival.CONFIG_OPTIONS.generateTarSites) {
                modification.getGenerationSettings().addFeature(GenerationStep.Decoration.FLUID_SPRINGS, ResourceKey.create(Registries.PLACED_FEATURE, Revival.id("tar_pit")));
            }

            if (Revival.CONFIG_OPTIONS.generatePrehistoricTrees && selection.hasTag(ConventionalBiomeTags.IS_SWAMP)) {
                modification.getGenerationSettings().addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ResourceKey.create(Registries.PLACED_FEATURE, Revival.id("palm")));
            }

            if (Revival.CONFIG_OPTIONS.generateVolcanicRock) {
                modification.getGenerationSettings().addFeature(GenerationStep.Decoration.UNDERGROUND_DECORATION, ResourceKey.create(Registries.PLACED_FEATURE, Revival.id("volcanic_rock")));
            }

            if (Revival.CONFIG_OPTIONS.generateTarSites && !selection.hasTag(BiomeTags.IS_NETHER) && !selection.hasTag(Tags.Biomes.IS_SANDY)) {

            }
        });*/
    }
    private static boolean canStructureSpawnInDim(int dimID){
        for(int ourDimIDs : Revival.CONFIG_OPTIONS.overworldGenerationDimensions){
            if(ourDimIDs == dimID){
                return true;
            }
        }
        return false;
    }
}
