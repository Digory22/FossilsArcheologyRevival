package fossilsarcheology.server.structure;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fossilsarcheology.server.block.AnubiteStatueBlock;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.block.SkullBlock;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import org.jetbrains.annotations.Nullable;

public class FABlockProcessorAnu extends FABlockProcessorLoot {
    public static final MapCodec<FABlockProcessorAnu> CODEC = RecordCodecBuilder.mapCodec(instance ->
        instance.group(
                Codec.floatRange(0.0F, 1.0F)
                    .fieldOf("integrity")
                    .forGetter(processor -> processor.chance),
                ResourceLocation.CODEC
                    .fieldOf("loot_table")
                    .forGetter(processor -> processor.loot_table)
            )
            .apply(instance, FABlockProcessorAnu::new)
    );
    public static final StructureProcessorType<FABlockProcessorAnu> TYPE = () -> CODEC;

    public FABlockProcessorAnu(float integrity, ResourceLocation loot) {
        super(integrity, loot);
    }

    @Override
    protected StructureProcessorType<?> getType() {
        return TYPE;
    }

    @Nullable
    @Override
    public StructureTemplate.StructureBlockInfo processBlock(LevelReader worldIn, BlockPos offset, BlockPos pos, StructureTemplate.StructureBlockInfo blockInfoIn, StructureTemplate.StructureBlockInfo relativeBlockInfo, StructurePlaceSettings settings) {
        var rotation = settings.getRotation();
        if (blockInfoIn.state().is(ConventionalBlockTags.GLASS_PANES)) {
            return new StructureTemplate.StructureBlockInfo(pos, FABlockRegistry.ANCIENT_GLASS.defaultBlockState(), null);
        }
        if (blockInfoIn.state().getBlock() == Blocks.GLASS) {
            return new StructureTemplate.StructureBlockInfo(pos, Blocks.BLACK_STAINED_GLASS.defaultBlockState(), null);
        }
        if (blockInfoIn.state().is(BlockTags.WALL_SIGNS)) {
            return new StructureTemplate.StructureBlockInfo(pos, Blocks.AIR.defaultBlockState(), null);
        }
        if (blockInfoIn.state().getBlock() == Blocks.JACK_O_LANTERN) {
            Direction facing = blockInfoIn.state().rotate(rotation).getValue(HorizontalDirectionalBlock.FACING);
            return new StructureTemplate.StructureBlockInfo(pos, FABlockRegistry.SKULL_LANTERN.defaultBlockState().setValue(SkullBlock.FACING, facing), null);
        }
        if (blockInfoIn.state().getBlock() == Blocks.PUMPKIN) {
            Direction facing = blockInfoIn.state().rotate(rotation).getValue(HorizontalDirectionalBlock.FACING);
            return new StructureTemplate.StructureBlockInfo(pos, FABlockRegistry.ANUBITE_STATUE.defaultBlockState().setValue(AnubiteStatueBlock.FACING, facing), null);
        }
        return super.processBlock(worldIn, offset, pos, blockInfoIn, relativeBlockInfo, settings);
    }
}