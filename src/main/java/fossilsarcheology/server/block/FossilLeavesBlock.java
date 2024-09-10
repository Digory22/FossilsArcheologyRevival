package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;

public class FossilLeavesBlock extends LeavesBlock implements DefaultRenderedItem {
    private byte[] adjacentTreeBlocks;
    private Block sapling;

    public FossilLeavesBlock(String name, Block sapling) {
        super(Properties.of()
            .explosionResistance(1f));
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
        FAItemRegistry.setItemId(this, name);
        this.sapling = sapling;

        FlammableBlockRegistry.getDefaultInstance().add(this, FlammableBlockRegistry.getDefaultInstance().get(Blocks.OAK_LEAVES));
    }

}
