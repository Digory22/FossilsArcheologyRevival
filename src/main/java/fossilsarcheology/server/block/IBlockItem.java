package fossilsarcheology.server.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;

public interface IBlockItem {
    BlockItem getBlockItem(Block block);
}
