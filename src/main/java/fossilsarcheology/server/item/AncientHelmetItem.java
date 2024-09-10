package fossilsarcheology.server.item;

import fossilsarcheology.Revival;
import fossilsarcheology.client.render.ArmorRenderHandler;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorItem;

public class AncientHelmetItem extends ArmorItem implements DefaultRenderedItem {
    public AncientHelmetItem() {
        super(Holder.direct(FAItemRegistry.ANCIENT_HELMET_MATERIAL), Type.HELMET, new Properties());
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.ITEMS);
        FAItemRegistry.setItemId(this, "ancient_helmet");

        if (Revival.isClient) {
            ArmorRenderHandler.register(this);
        }
    }
}
