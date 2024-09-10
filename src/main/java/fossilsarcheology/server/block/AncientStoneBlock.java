package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class AncientStoneBlock extends Block implements DefaultRenderedItem {
    public AncientStoneBlock() {
        super(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
            .strength(1.5f)
        );
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
    }
}

