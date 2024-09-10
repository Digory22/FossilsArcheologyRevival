package fossilsarcheology.server.structure;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fossilsarcheology.server.block.FigurineBlock;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import org.jetbrains.annotations.Nullable;

public class FABlockProcessorLoot extends FABlockProcessor {
    public static final MapCodec<FABlockProcessorLoot> CODEC = RecordCodecBuilder.mapCodec(instance ->
        instance.group(
            Codec.floatRange(0.0F, 1.0F)
                .fieldOf("integrity")
                .forGetter(processor -> processor.chance),
            ResourceLocation.CODEC
                .fieldOf("loot_table")
                .forGetter(processor -> processor.loot_table)
        )
            .apply(instance, FABlockProcessorLoot::new)
    );
    public static final StructureProcessorType<FABlockProcessorLoot> TYPE = () -> CODEC;

    ResourceLocation loot_table;

    public FABlockProcessorLoot(float integrity, ResourceLocation loot) {
        super(integrity);
        this.loot_table = loot;
    }

    @Nullable
    @Override
    public StructureTemplate.StructureBlockInfo processBlock(LevelReader level, BlockPos offset, BlockPos pos, StructureTemplate.StructureBlockInfo blockInfoIn, StructureTemplate.StructureBlockInfo relativeBlockInfo, StructurePlaceSettings settings) {
        if (blockInfoIn.state().getBlock() instanceof ChestBlock) {
            RandomSource rand = settings.getRandom(pos);
            CompoundTag tag = blockInfoIn.nbt() == null ? new CompoundTag() : blockInfoIn.nbt();
            tag.putString("LootTable", LootHelper.getLoot(loot_table, rand).toString());
            tag.putLong("LootTableSeed", rand.nextLong());
            StructureTemplate.StructureBlockInfo newInfo = new StructureTemplate.StructureBlockInfo(pos, blockInfoIn.state(), tag);
            return newInfo;
        }

        return super.processBlock(level, offset, pos, blockInfoIn, relativeBlockInfo, settings);
    }

    @Override
    protected StructureProcessorType<?> getType() {
        return TYPE;
    }
}