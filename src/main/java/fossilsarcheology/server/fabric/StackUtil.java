package fossilsarcheology.server.fabric;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class StackUtil {
    public static ItemStack getStackWithDamage(Item item, int count, int damage) {
        var stack = new ItemStack(item, count);
        stack.set(DataComponents.DAMAGE, item.components().getOrDefault(DataComponents.MAX_DAMAGE, 0) - damage);

        return stack;
    }
}
