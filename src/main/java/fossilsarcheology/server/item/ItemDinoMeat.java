package fossilsarcheology.server.item;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import net.minecraft.resources.ResourceLocation;

public class ItemDinoMeat extends BasicFoodItem implements DefaultRenderedItem {
    public final String resourceName;

    public ItemDinoMeat(int amount, float saturation, boolean isWolfMeat, String name, PrehistoricEntityType type) {
        super(amount, saturation, isWolfMeat, name);
        this.resourceName = type.resourceName + "_" + name;
    }

    @Override
    public String getResource(ResourceLocation registryName) {
        return this.resourceName;
    }
}
