package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;

public class FossilFenceBlock extends FenceBlock implements DefaultRenderedItem {

    public FossilFenceBlock(BlockState parent, String name) {
        super(Properties.ofFullCopy(parent.getBlock())
            .strength(2f, 5f)
            .sound(SoundType.WOOD)
        );
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
        FAItemRegistry.setItemId(this, name);

        FlammableBlockRegistry.getDefaultInstance().add(this, FlammableBlockRegistry.getDefaultInstance().get(Blocks.OAK_FENCE));
    }

}
