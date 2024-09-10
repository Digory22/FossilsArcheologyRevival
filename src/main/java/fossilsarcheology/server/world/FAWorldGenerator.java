package fossilsarcheology.server.world;

import fossilsarcheology.Revival;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.entity.FAVillagerRegistry;
import fossilsarcheology.server.entity.prehistoric.EntityAlligatorGar;
import fossilsarcheology.server.entity.prehistoric.EntityCoelacanth;
import fossilsarcheology.server.entity.prehistoric.EntityNautilus;
import fossilsarcheology.server.entity.prehistoric.EntitySturgeon;
import fossilsarcheology.server.structure.StructureUtils;
import fossilsarcheology.server.util.LootTableList;
import fossilsarcheology.server.world.gen.*;
import io.github.fabricators_of_create.porting_lib.tags.Tags;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.ModificationPhase;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBiomeTags;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.Random;

public class FAWorldGenerator /*implements IWorldGenerator*/ {

    public static final ResourceLocation ANU_CASTLE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "anu_castle");

    public static final ResourceLocation ANU_CASTLE_CHEST = LootTableList.register(ResourceLocation.fromNamespaceAndPath(Revival.MODID, "anu_castle"));

    public static ResourceLocation AZTEC_TEMPLE_CHEST = Revival.id("aztec_temple_chest");
    public static ResourceLocation EGYPTIAN_ACADEMY_CHEST = Revival.id("egyptian_academy_chest");

    public FAWorldGenerator() {
        Registry.register(BuiltInRegistries.FEATURE, Revival.id("world_generator"), new FAWorldGeneratorFeature());
        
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
