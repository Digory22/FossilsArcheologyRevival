package fossilsarcheology.server.item;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.utility.EntityToyScratchingPost;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class ToyScratchingPost extends Item implements DefaultRenderedItem {

    public ToyScratchingPost() {
        super(new Properties());
        FAItemRegistry.setItemId(this, "toy_scratching_post");
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.ITEMS);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Direction facing = context.getClickedFace();
        Level worldIn = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Player playerIn = context.getPlayer();

        if (facing == Direction.UP && worldIn.isEmptyBlock(pos.above()) && worldIn.isEmptyBlock(pos.above(2))) {
            EntityToyScratchingPost ball = new EntityToyScratchingPost(FAEntityRegistry.getSingleTypeFromClass(EntityToyScratchingPost.class), worldIn);
            ball.absMoveTo(pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, 0, 0);
            if (!worldIn.isClientSide)
                worldIn.addFreshEntity(ball);
            ball.setYRot(playerIn.getYHeadRot());
            if (!playerIn.isCreative())
                context.getItemInHand().shrink(1);
        }
        return InteractionResult.SUCCESS;
    }
}
