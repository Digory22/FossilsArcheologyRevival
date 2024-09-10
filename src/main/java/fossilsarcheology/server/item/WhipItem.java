package fossilsarcheology.server.item;


import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FoodOnAStickItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public class WhipItem extends FoodOnAStickItem<EntityPrehistoric> implements DefaultRenderedItem {
    public WhipItem() {
        super(new Properties()
                .component(DataComponents.MAX_DAMAGE, 100)
                .component(DataComponents.MAX_STACK_SIZE, 1),
            (EntityType<EntityPrehistoric>) FAEntityRegistry.getSingleTypeFromClass(EntityPrehistoric.class),
            1
        );
        FAItemRegistry.setItemId(this, "whip");
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.ITEMS);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level worldIn, Player player, InteractionHand hand) {
        if (player.isPassenger() && player.getVehicle() instanceof EntityPrehistoric dinosaur) {
            dinosaur.onWhipRightClick();
            player.getItemInHand(hand).hurtAndBreak(1, player, hand == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND);
            player.swing(hand);
            player.getVehicle().playSound(FASoundRegistry.WHIP, 1.0F, 1.0F);
        } else {
            /*
             * if (!W.isClientSide) { W.spawnEntityInWorld(new
             * EntityWhipAttachment(W, P)); }
             */
            player.swing(hand);
            player.playSound(FASoundRegistry.WHIP, 1.0F, 1.0F);
        }

        return InteractionResultHolder.success(player.getItemInHand(hand));

    }

}