package fossilsarcheology.server.item;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Tier;

public class BasicHoeItem extends HoeItem implements DefaultRenderedItem {

    public BasicHoeItem(Tier toolmaterial, String name) {
        super(toolmaterial, new Properties());
        FAItemRegistry.setItemId(this, name);
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.ITEMS);
    }
}
