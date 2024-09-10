package fossilsarcheology.server.item;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.Tier;

public class BasicShovelItem extends ShovelItem implements DefaultRenderedItem {

    public BasicShovelItem(Tier toolmaterial, String name) {
        super(toolmaterial, new Properties());
        FAItemRegistry.setItemId(this, name);
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.ITEMS);
    }
}
