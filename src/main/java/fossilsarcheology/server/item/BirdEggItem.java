package fossilsarcheology.server.item;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import fossilsarcheology.server.entity.projectile.EntityBirdEgg;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class BirdEggItem extends PrehistoricItemEntity implements DefaultRenderedItem {
    private final boolean cultivated;

    public BirdEggItem(PrehistoricEntityType type, boolean cultivated) {
        super(cultivated ? "egg_cultivated" : "egg", type, new Properties().component(DataComponents.MAX_STACK_SIZE, 16));
        this.cultivated = cultivated;
    }

    public void baseTick(ItemStack stack, Level worldIn, Entity entityIn, int itemSlot, boolean isSelected) {
        if (!worldIn.isClientSide && entityIn instanceof ServerPlayer) {
            DinoEggItem.EGG_TRIGGER.trigger((ServerPlayer) entityIn);
        }
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!player.isCreative()) {
            stack.shrink(1);
        }
        EntityBirdEgg egg = new EntityBirdEgg(FAEntityRegistry.getSingleTypeFromClass(EntityBirdEgg.class), world, player, this.cultivated);
        player.playSound(SoundEvents.ARROW_SHOOT, 0.5F, 0.4F / (world.random.nextFloat() * 0.4F + 0.8F));
        egg.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1.5F, 1.0F);
        if (!world.isClientSide) {
            world.addFreshEntity(egg);
        }
        egg.setEnumType(this.type);
        return InteractionResultHolder.success(stack);
    }
}
