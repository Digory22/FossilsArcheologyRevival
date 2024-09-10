package fossilsarcheology.server.block;

import fossilsarcheology.Revival;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class RevivalBlockTags {
    public static final TagKey<Block> BASIC_AXE_BREAKABLE = TagKey.create(Registries.BLOCK, Revival.id("needs_basic_axe"));
}
