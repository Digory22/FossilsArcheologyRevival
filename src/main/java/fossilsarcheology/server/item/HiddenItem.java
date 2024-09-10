package fossilsarcheology.server.item;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.entity.utility.EntityWorseDebugTest;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

import java.util.List;

public class HiddenItem extends Item implements DefaultRenderedItem {

    public HiddenItem() {
        super(new Properties());
        FAItemRegistry.setItemId(this, "pinkerton");
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level worldIn = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Player playerIn = context.getPlayer();
        if (worldIn.getBlockState(pos).getBlock() == Blocks.GOLD_BLOCK) {
            EntityWorseDebugTest weezer = new EntityWorseDebugTest(worldIn);
            weezer.absMoveTo(pos.getX() + 0.5, pos.getY() + 1.9, pos.getZ() + 0.5, 0, 0);
            if (!worldIn.isClientSide) {
                worldIn.addFreshEntity(weezer);
            }
            weezer.setYRot(playerIn.getYHeadRot());
            if (!playerIn.isCreative()) {
                context.getItemInHand().shrink(1);
            }
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag tooltipFlag) {
        tooltip.add(Component.translatable(stack.getDescriptionId() + ".desc"));
    }
}
