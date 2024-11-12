package fossilsarcheology.server.item;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.utility.EntityToyTetheredLog;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class ToyTetheredLog extends Item implements DefaultRenderedItem {

    public ToyTetheredLog() {
        super(new Properties());
        FAItemRegistry.setItemId(this, "toy_tethered_log");
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.ITEMS);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Direction facing = context.getClickedFace();
        Level worldIn = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Player playerIn = context.getPlayer();

        if (facing == Direction.DOWN && worldIn.isEmptyBlock(pos.below(1)) && worldIn.isEmptyBlock(pos.below(2))) {
            EntityToyTetheredLog ball = new EntityToyTetheredLog(FAEntityRegistry.getSingleTypeFromClass(EntityToyTetheredLog.class), worldIn);
            ball.absMoveTo(pos.getX() + 0.5, pos.getY() - 1.9, pos.getZ() + 0.5, 0, 0);
            if (!worldIn.isClientSide)
                worldIn.addFreshEntity(ball);
            ball.setYRot(playerIn.getYHeadRot());
            if (!playerIn.isCreative())
                context.getItemInHand().shrink(1);
        }
        return InteractionResult.SUCCESS;
    }
}
