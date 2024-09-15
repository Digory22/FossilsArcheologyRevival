package fossilsarcheology.datagen;

import fossilsarcheology.server.block.FABlockRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;

public class FABlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public FABlockTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
            .add(keys(
                FABlockRegistry.ANCIENT_GLASS,
                FABlockRegistry.ANCIENT_STONE,
                FABlockRegistry.ANCIENT_STONE_BRICK,
                FABlockRegistry.ANCIENT_STONE_SINGLESLAB,
                FABlockRegistry.ANCIENT_STONE_STAIRS,

                FABlockRegistry.ICED_STONE,
                FABlockRegistry.STRONG_GLASS,
                FABlockRegistry.TIME_MACHINE,
                FABlockRegistry.OBSIDIAN_SPIKES,

                FABlockRegistry.FAKE_OBSIDIAN,
                FABlockRegistry.SKULL_BLOCK,
                FABlockRegistry.SKULL_LANTERN,

                FABlockRegistry.VOLCANIC_SINGLESLAB,

                FABlockRegistry.FOSSIL
            ));

        this.tag(BlockTags.MINEABLE_WITH_AXE)
            .add(keys(
                FABlockRegistry.ANCIENT_WOOD,
                FABlockRegistry.ANCIENT_WOOD_SINGLESLAB,
                FABlockRegistry.ANCIENT_WOOD_PILLAR,
                FABlockRegistry.ANCIENT_WOOD_PLATE,
                FABlockRegistry.ANCIENT_WOOD_STAIRS,

                FABlockRegistry.WORKTABLE_IDLE,
                FABlockRegistry.WORKTABLE_ACTIVE,
                FABlockRegistry.SIFTER_IDLE,
                FABlockRegistry.SIFTER_ACTIVE,

                FABlockRegistry.PALM_WOOD
            ));

        this.tag(BlockTags.MINEABLE_WITH_SHOVEL)
            .add(keys(
                FABlockRegistry.PERMAFROST,
                FABlockRegistry.SLIME_TRAIL
            ));

        this.tag(BlockTags.NEEDS_STONE_TOOL)
            .add(keys(
                FABlockRegistry.ANCIENT_GLASS,
                FABlockRegistry.ICED_STONE,
                FABlockRegistry.STRONG_GLASS
            ));

        this.tag(BlockTags.NEEDS_IRON_TOOL)
            .add(keys(
                FABlockRegistry.PERMAFROST,
                FABlockRegistry.FOSSIL
            ));

        this.tag(BlockTags.NEEDS_DIAMOND_TOOL)
            .add(keys(
                FABlockRegistry.TIME_MACHINE,
                FABlockRegistry.OBSIDIAN_SPIKES,
                FABlockRegistry.FAKE_OBSIDIAN
            ));

        this.tag(BlockTags.LOGS)
            .add(keys(
                FABlockRegistry.CALAMITES_LOG,
                FABlockRegistry.CORDAITES_LOG,
                FABlockRegistry.PALM_LOG,
                FABlockRegistry.SIGILLARIA_LOG,

                FABlockRegistry.PALM_WOOD
            ));

        this.tag(BlockTags.LEAVES)
            .add(keys(
                FABlockRegistry.CALAMITES_LEAVES,
                FABlockRegistry.CORDAITES_LEAVES,
                FABlockRegistry.PALM_LEAVES,
                FABlockRegistry.SIGILLARIA_LEAVES
            ));

        this.tag(BlockTags.CLIMBABLE)
            .add(keys(
               FABlockRegistry.CYATHEA_FLOWER,
               FABlockRegistry.TEMPSKYA_FLOWER
            ));

        this.tag(BlockTags.PLANKS)
            .add(keys(
                FABlockRegistry.ANCIENT_WOOD,
                FABlockRegistry.PALM_PLANKS,
                FABlockRegistry.CORDAITES_PLANKS,
                FABlockRegistry.SIGILLARIA_PLANKS
            ));

        this.tag(ConventionalBlockTags.VILLAGER_JOB_SITES)
            .add(keys(
                FABlockRegistry.SIFTER_IDLE,
                FABlockRegistry.WORKTABLE_IDLE,
                FABlockRegistry.ANALYZER,

                FABlockRegistry.SIFTER_ACTIVE,
                FABlockRegistry.WORKTABLE_ACTIVE,
                FABlockRegistry.ANALYZER_ACTIVE
            ));
    }

    private ResourceKey<Block>[] keys(Block... blocks) {
        return Arrays.stream(blocks).map(this::keyOf).toArray(ResourceKey[]::new);
    }

    private ResourceKey<Block> keyOf(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).orElseThrow();
    }
}
