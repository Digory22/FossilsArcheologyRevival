package fossilsarcheology.server.item;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.entity.EntityFishBase;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class FishItem extends PrehistoricItemEntity implements DefaultRenderedItem {
    public final boolean isEggs;

    public FishItem(PrehistoricEntityType type, boolean isEggs) {
        super(isEggs ? "egg" : "fish", type, new Properties()
            .component(DataComponents.MAX_STACK_SIZE, 1)
        );
        this.isEggs = isEggs;
    }

    public boolean spawnFish(Level world, double x, double y, double z) {
        Entity egg = type.invokeClass(world);
        if (egg != null) {
            egg.absMoveTo(x, y + 1, z, world.random.nextFloat() * 360.0F, 0.0F);
            if (egg instanceof EntityFishBase) {
                EntityFishBase prehistoric = (EntityFishBase) egg;
                if (this.isEggs) {
                    prehistoric.setAge(-24000);
                } else {
                    prehistoric.setAge(12000);
                }
                if (!world.isClientSide) {
                    world.addFreshEntity(egg);
                }
            }
        }
        return egg != null;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level world = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Player player = context.getPlayer();
        InteractionHand hand = context.getHand();
        boolean success = this.spawnFish(world, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
        if (success && !player.isCreative()) {
            player.getItemInHand(hand).shrink(1);
        }
        return success ? InteractionResult.SUCCESS : InteractionResult.FAIL;
    }
}
