package fossilsarcheology.server.item;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.entity.StoneTabletEntity;
import fossilsarcheology.server.tab.FATabRegistry;
import fossilsarcheology.server.util.PlayerUtils;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;

public class StoneTabletItem extends Item implements DefaultRenderedItem {
    public StoneTabletItem() {
        super(new Properties());
        FAItemRegistry.setItemId(this, "stone_tablet");
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.ITEMS);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        BlockPos pos = context.getClickedPos();
        Direction facing = context.getClickedFace();
        Player player = context.getPlayer();
        InteractionHand hand = context.getHand();
        Level world = context.getLevel();

        BlockPos placePos = pos.relative(facing);
        if (facing != Direction.DOWN && facing != Direction.UP && PlayerUtils.canPlayerEdit(player, pos, facing, player.getItemInHand(hand))) {
            StoneTabletEntity entity = new StoneTabletEntity(world, placePos, facing);
            if (entity.survives()) {
                if (!world.isClientSide) {
                    entity.playPlacementSound();
                    world.addFreshEntity(entity);
                }
                player.getItemInHand(hand).shrink(1);
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.FAIL;
    }
}
