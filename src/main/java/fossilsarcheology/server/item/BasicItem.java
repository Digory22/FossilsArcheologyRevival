package fossilsarcheology.server.item;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class BasicItem extends Item implements DefaultRenderedItem {
    public BasicItem(String name) {
        this(name, new Properties());
    }

    public BasicItem(String name, Item.Properties properties) {
        super(properties);
        FAItemRegistry.setItemId(this, name);
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.ITEMS);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, tooltip, tooltipFlag);

        if (this == FAItemRegistry.STUNTED_ESSENCE) {
            tooltip.add(Component.translatable(this.getDescriptionId(stack) + ".desc"));
        }
    }
}
