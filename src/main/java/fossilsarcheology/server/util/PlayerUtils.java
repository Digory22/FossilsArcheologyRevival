package fossilsarcheology.server.util;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.pattern.BlockInWorld;

public class PlayerUtils {
    public static boolean canPlayerEdit(Player player, BlockPos pos, Direction facing, ItemStack stack) {
        if (player.getAbilities().mayBuild)
            return true;
        else if (stack.isEmpty())
            return false;
        else {
            BlockPos offset = pos.relative(facing.getOpposite());
            return stack.canPlaceOnBlockInAdventureMode(new BlockInWorld(player.level(), offset, false));
        }
    }
}
