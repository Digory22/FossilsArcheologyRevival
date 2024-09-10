package fossilsarcheology.server.item;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.resources.ResourceLocation;

public class PrehistoricItemEntity extends Item implements DefaultRenderedItem {
    public final String resourceName;
    protected PrehistoricEntityType type;

    public PrehistoricItemEntity(String name, PrehistoricEntityType type, Properties properties) {
        super(properties);
        this.type = type;
        FAItemRegistry.setItemId(this, name + type.friendlyName);
        this.resourceName = type.resourceName + "_" + name;
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.ITEMS);
    }

    @Override
    public String getResource(ResourceLocation registryName) {
        return resourceName;
    }
}
