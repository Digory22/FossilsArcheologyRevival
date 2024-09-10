package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public class FossilTrapdoorBlock extends TrapDoorBlock implements DefaultRenderedItem {

    protected FossilTrapdoorBlock(BlockSetType type, BlockState parent, String name) {
        super(type, Properties.ofFullCopy(parent.getBlock())
            .strength(2f, 5f)
            .sound(SoundType.WOOD)
        );
        FAItemRegistry.setItemId(this, name);
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
    }


}
