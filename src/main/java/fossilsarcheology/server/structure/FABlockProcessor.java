package fossilsarcheology.server.structure;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.levelgen.structure.TemplateStructurePiece;
import net.minecraft.world.level.levelgen.structure.templatesystem.*;
import org.jetbrains.annotations.Nullable;

import java.util.Random;

public class FABlockProcessor extends StructureProcessor {
    public static final MapCodec<FABlockProcessor> CODEC = RecordCodecBuilder.mapCodec(instance ->
        instance.group(
            Codec.floatRange(0.0F, 1.0F)
                .fieldOf("integrity")
                .forGetter(processor -> processor.chance)
            )
            .apply(instance, FABlockProcessor::new)
    );
    public static final StructureProcessorType<FABlockProcessor> TYPE = () -> CODEC;

    public final float chance;

    public FABlockProcessor(float integrity) {
        this.chance = integrity;
    }

    @Nullable
    @Override
    public StructureTemplate.StructureBlockInfo processBlock(LevelReader level, BlockPos offset, BlockPos pos, StructureTemplate.StructureBlockInfo blockInfo, StructureTemplate.StructureBlockInfo relativeBlockInfo, StructurePlaceSettings settings) {
        var random = settings.getRandom(pos);
        return this.chance < 1.0F && random.nextFloat() > this.chance ? null : relativeBlockInfo;
    }

    @Override
    protected StructureProcessorType<?> getType() {
        return TYPE;
    }
}