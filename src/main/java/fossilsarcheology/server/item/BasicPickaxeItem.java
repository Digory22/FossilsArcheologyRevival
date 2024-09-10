package fossilsarcheology.server.item;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;

public class BasicPickaxeItem extends PickaxeItem implements DefaultRenderedItem {

    public BasicPickaxeItem(Tier toolmaterial, String name) {
        super(toolmaterial, new Properties());
        FAItemRegistry.setItemId(this, name);
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.ITEMS);
    }
}
