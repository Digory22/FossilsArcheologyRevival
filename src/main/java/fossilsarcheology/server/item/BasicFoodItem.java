package fossilsarcheology.server.item;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodConstants;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.Optional;

public class BasicFoodItem extends Item implements DefaultRenderedItem {

    public BasicFoodItem(int amount, float saturation, boolean meat, String name) {
        super(new Item.Properties()
            .food(
                new FoodProperties(amount, FoodConstants.saturationByModifier(amount, saturation), meat, 1.6f, Optional.empty(), List.of())
            ));

        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.ITEMS);
        FAItemRegistry.setItemId(this, name);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        if (stack.getItem() == FAItemRegistry.RAW_CHICKEN_SOUP || stack.getItem() == FAItemRegistry.COOKED_CHICKEN_SOUP) {
            return new ItemStack(Items.BUCKET);
        }

        return super.finishUsingItem(stack, level, livingEntity);
    }
}
