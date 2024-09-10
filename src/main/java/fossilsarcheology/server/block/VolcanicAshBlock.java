package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;

public class VolcanicAshBlock extends Block implements DefaultRenderedItem {
    public VolcanicAshBlock(String type) {
        super(Properties.ofFullCopy(type.equals("ask") ? Blocks.DIRT : Blocks.STONE)
            .strength(type.equals("ash") ? 0.2f : 1.5f)
            .sound(type.equals("ash") ? SoundType.GRAVEL : SoundType.STONE)
        );
        FAItemRegistry.setItemId(this, "volcanic_" + type);
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
    }
}