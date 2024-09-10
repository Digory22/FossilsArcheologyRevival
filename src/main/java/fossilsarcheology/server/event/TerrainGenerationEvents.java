package fossilsarcheology.server.event;

import fossilsarcheology.Revival;
import fossilsarcheology.server.world.FAWorldRegistry;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.ModificationPhase;
import net.minecraft.core.BlockPos;
import net.minecraft.data.worldgen.Carvers;
import net.minecraft.data.worldgen.features.MiscOverworldFeatures;
import net.minecraft.world.level.levelgen.GenerationStep;

public class TerrainGenerationEvents {
    /*public TerrainGenerationEvents() {
        BiomeModifications.create(Revival.id("remove_lakes")).add(ModificationPhase.REMOVALS, ctx -> ctx.getBiomeKey().location().equals(Revival.id("volcano")), (selection, modification) -> {
            modification.getGenerationSettings().removeFeature()
        });
    }
    @SubscribeEvent
    public void onGenerateEvent(PopulateChunkEvent.Populate event) {
        if (event.getType() == PopulateChunkEvent.Populate.EventType.LAKE) {
            if (event.getWorld().getBiome(new BlockPos(event.getChunkX() * 16, 0, event.getChunkZ() * 16)) == FAWorldRegistry.VOLCANO_BIOME) {
                event.setResult(Event.Result.DENY);
            }
        }
    }*/
}
