package fossilsarcheology.server.item;

import net.minecraft.core.component.DataComponents;

public class ItemFrozenMeat extends BasicSwordItem {

    public ItemFrozenMeat() {
        super(FAItemRegistry.ICED_MEAT_MATERIAL, "iced_meat", new Properties()
            .component(DataComponents.MAX_STACK_SIZE, 64)
        );
    }
}
