package fossilsarcheology.server.item;

import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.utility.EntityToyBall;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class ToyBallItem extends Item {

    //Fixme: Toy balls do not show up in creative except for the F&A creative tab
    public ToyBallItem() {
        super(new Properties().component(DataComponents.BASE_COLOR, DyeColor.BLACK));

        FAItemRegistry.setItemId(this, "toyball");

        for (DyeColor color : DyeColor.values()) {
            var stack = new ItemStack(this);
            stack.set(DataComponents.BASE_COLOR, color);

            FAItemRegistry.addItemToCreativeTab(stack, FATabRegistry.ITEMS);
        }
    }

    @Override
    public String getDescriptionId(ItemStack stack) {
        return super.getDescriptionId(stack) + "." + stack.getOrDefault(DataComponents.BASE_COLOR, DyeColor.BLACK).getSerializedName();
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level worldIn = context.getLevel();
        Player playerIn = context.getPlayer();
        InteractionHand hand = context.getHand();
        BlockPos pos = context.getClickedPos();

        EntityToyBall ball = new EntityToyBall(FAEntityRegistry.getSingleTypeFromClass(EntityToyBall.class), worldIn);
        ItemStack stack = playerIn.getItemInHand(hand);
        ball.setColor(15 - stack.getOrDefault(DataComponents.BASE_COLOR, DyeColor.BLACK).getId());
        ball.absMoveTo(pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, 0, 0);
        if (!worldIn.isClientSide)
            worldIn.addFreshEntity(ball);
        stack.shrink(1);
        return InteractionResult.SUCCESS;
    }

    /*@Override
    public void getSubItems(CreativeTabs creativeTabs, NonNullList<ItemStack> list) {
        if (this.isInCreativeTab(creativeTabs)) {
            for (int i = 0; i < 16; ++i) {
                list.add(new ItemStack(this, 1, i));
            }
        }
    }*/
}
