package fossilsarcheology.server.structure;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fossilsarcheology.server.block.FigurineBlock;
import fossilsarcheology.server.block.VaseBlock;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBiomeTags;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import org.jetbrains.annotations.Nullable;

public class FABlockProcessorVillage extends FABlockProcessorLoot {
    public static final Codec<FABlockProcessorVillage> CODEC = RecordCodecBuilder.create(instance ->
        instance.group(
            Codec.FLOAT
                .fieldOf("integrity")
                .forGetter(s -> s.chance),
            ResourceLocation.CODEC
                .fieldOf("loot")
                .forGetter(s -> s.loot_table),
            Biome.CODEC
                .fieldOf("biome")
                .forGetter(s -> s.biome)
        )
            .apply(instance, FABlockProcessorVillage::new)
    );

    private Holder<Biome> biome;

    public FABlockProcessorVillage(float integrity, ResourceLocation loot, Holder<Biome> biome) {
        super(integrity, loot);
        this.biome = biome;
    }

    @Nullable
    @Override
    public StructureTemplate.StructureBlockInfo processBlock(LevelReader level, BlockPos offset, BlockPos pos, StructureTemplate.StructureBlockInfo blockInfoIn, StructureTemplate.StructureBlockInfo relativeBlockInfo, StructurePlaceSettings settings) {
        RandomSource random = settings.getRandom(pos);
        Direction facing = settings.getRotation().rotate(Direction.NORTH);

        if (blockInfoIn.state().getBlock() instanceof FigurineBlock) {
            CompoundTag tag = blockInfoIn.nbt() == null ? new CompoundTag() : blockInfoIn.nbt();
            tag.putInt("FigurineType", random.nextInt(15));
            tag.putInt("Rot", Math.max(facing.get2DDataValue(), 0));
            return new StructureTemplate.StructureBlockInfo(pos, blockInfoIn.state(), tag);
        }
        if (blockInfoIn.state().getBlock() instanceof VaseBlock) {
            CompoundTag tag = blockInfoIn.nbt() == null ? new CompoundTag() : blockInfoIn.nbt();
            tag.putInt("Rot", Math.max(facing.get2DDataValue(), 0));
            return new StructureTemplate.StructureBlockInfo(pos, blockInfoIn.state(), tag);
        }
        if (blockInfoIn.state().getBlock() instanceof ChestBlock) {
            return super.processBlock(level, offset, pos, blockInfoIn, relativeBlockInfo, settings);
        } else {
            return new StructureTemplate.StructureBlockInfo(pos, getBiomeSpecificBlockState(blockInfoIn.state(), biome), null);
        }
    }

    @SuppressWarnings("deprecation")
    protected BlockState getBiomeSpecificBlockState(BlockState blockstateIn, Holder<Biome> biome) {
        //net.minecraftforge.event.terraingen.BiomeEvent.GetVillageBlockID event = new net.minecraftforge.event.terraingen.BiomeEvent.GetVillageBlockID(biome, blockstateIn);
        //net.minecraftforge.common.MinecraftForge.TERRAIN_GEN_BUS.post(event);
        int structureType = 0;

        if ((biome.is(ConventionalBiomeTags.IS_DESERT) || biome.is(ConventionalBiomeTags.IS_BEACH)) && biome.is(ConventionalBiomeTags.IS_DRY)) {
            structureType = 1;
        } else if (biome.is(ConventionalBiomeTags.IS_SAVANNA)) {
            structureType = 2;
        } else if (biome.is(ConventionalBiomeTags.IS_CONIFEROUS_TREE)) {
            structureType = 3;
        }

        //if (event.getResult() == net.minecraftforge.fml.common.eventhandler.Event.Result.DENY)
            //return event.getReplacement();
        if (blockstateIn.getBlock() instanceof DoorBlock && blockstateIn.getValue(DoorBlock.HALF) == DoubleBlockHalf.LOWER) {
            Direction facing = blockstateIn.getValue(DoorBlock.FACING);
            return biomeDoor(structureType).setValue(DoorBlock.FACING, facing);
        }
        if (blockstateIn.getBlock() instanceof DoorBlock && blockstateIn.getValue(DoorBlock.HALF) == DoubleBlockHalf.UPPER) {
            Direction facing = blockstateIn.getValue(DoorBlock.FACING);
            return biomeDoor(structureType).setValue(DoorBlock.FACING, facing).setValue(DoorBlock.HALF, DoubleBlockHalf.UPPER);
        }
        if (structureType == 1) {
            if (blockstateIn.is(BlockTags.LOGS)) {
                return Blocks.SANDSTONE.defaultBlockState();
            }

            if (blockstateIn.getBlock() == Blocks.COBBLESTONE) {
                return Blocks.SANDSTONE.defaultBlockState();
            }
            if (blockstateIn.getBlock() == Blocks.DIRT) {
                return Blocks.SAND.defaultBlockState();
            }
            if (blockstateIn.getBlock() == Blocks.GRASS_BLOCK) {
                return Blocks.SANDSTONE.defaultBlockState();
            }
            if (blockstateIn.is(BlockTags.PLANKS)) {
                return Blocks.SMOOTH_SANDSTONE.defaultBlockState();
            }

            if (blockstateIn.getBlock() == Blocks.OAK_STAIRS) {
                return Blocks.SANDSTONE_STAIRS.defaultBlockState().setValue(StairBlock.FACING, blockstateIn.getValue(StairBlock.FACING));
            }

            if (blockstateIn.getBlock() == Blocks.STONE_STAIRS) {
                return Blocks.SANDSTONE_STAIRS.defaultBlockState().setValue(StairBlock.FACING, blockstateIn.getValue(StairBlock.FACING));
            }

            if (blockstateIn.getBlock() == Blocks.GRAVEL) {
                return Blocks.SANDSTONE.defaultBlockState();
            }
        } else if (structureType == 3) {
            if (blockstateIn.is(BlockTags.LOGS)) {
                return Blocks.SPRUCE_LOG.defaultBlockState().setValue(RotatedPillarBlock.AXIS, blockstateIn.getValue(RotatedPillarBlock.AXIS));
            }

            if (blockstateIn.is(BlockTags.PLANKS)) {
                return Blocks.SPRUCE_PLANKS.defaultBlockState();
            }

            if (blockstateIn.getBlock() == Blocks.OAK_STAIRS) {
                return Blocks.SPRUCE_STAIRS.defaultBlockState().setValue(StairBlock.FACING, blockstateIn.getValue(StairBlock.FACING));
            }

            if (blockstateIn.getBlock() == Blocks.OAK_FENCE) {
                return Blocks.SPRUCE_FENCE.defaultBlockState();
            }
        } else if (structureType == 2) {
            if (blockstateIn.is(BlockTags.LOGS)) {
                return Blocks.ACACIA_LOG.defaultBlockState().setValue(RotatedPillarBlock.AXIS, blockstateIn.getValue(RotatedPillarBlock.AXIS));
            }

            if (blockstateIn.is(BlockTags.PLANKS)) {
                return Blocks.ACACIA_PLANKS.defaultBlockState();
            }

            if (blockstateIn.getBlock() == Blocks.OAK_STAIRS) {
                return Blocks.ACACIA_STAIRS.defaultBlockState().setValue(StairBlock.FACING, blockstateIn.getValue(StairBlock.FACING));
            }

            if (blockstateIn.getBlock() == Blocks.COBBLESTONE) {
                return Blocks.ACACIA_LOG.defaultBlockState().setValue(RotatedPillarBlock.AXIS, Direction.Axis.Y);
            }

            if (blockstateIn.getBlock() == Blocks.OAK_FENCE) {
                return Blocks.ACACIA_FENCE.defaultBlockState();
            }
        }
        if (blockstateIn.getBlock() == Blocks.GRASS_BLOCK && structureType != 1) {
            return Blocks.DIRT_PATH.defaultBlockState();
        }
        return blockstateIn;
    }

    protected BlockState biomeDoor(int structureType) {
        switch (structureType) {
            case 2:
                return Blocks.ACACIA_DOOR.defaultBlockState();
            case 3:
                return Blocks.SPRUCE_DOOR.defaultBlockState();
            default:
                return Blocks.OAK_DOOR.defaultBlockState();
        }
    }

}