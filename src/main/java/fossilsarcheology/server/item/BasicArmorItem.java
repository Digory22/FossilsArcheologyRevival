package fossilsarcheology.server.item;

import fossilsarcheology.Revival;
import fossilsarcheology.client.render.ArmorRenderHandler;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;

public class BasicArmorItem extends ArmorItem implements DefaultRenderedItem {

    public BasicArmorItem(ArmorMaterial material, int renderIndex, EquipmentSlot slot, String name) {
        super(Holder.direct(material), Type.values()[renderIndex], new Properties()
            .equipmentSlot((e, s) -> slot)
            .stacksTo(1)
        );
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.ITEMS);
        FAItemRegistry.setItemId(this, name);

        if (Revival.isClient) {
            ArmorRenderHandler.register(this);
        }
    }
}

