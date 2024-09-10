package fossilsarcheology.server.item;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.level.block.Block;

public class ItemFossilDoor extends DoubleHighBlockItem implements DefaultRenderedItem {


    public ItemFossilDoor(Block block, String name) {
        super(block, new Properties());
        FAItemRegistry.setItemId(this, name);
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
    }
}
