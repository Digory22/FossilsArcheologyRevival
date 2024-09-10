package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;

public class FossilPlanksBlock extends Block implements DefaultRenderedItem {

    public FossilPlanksBlock(String name) {
        super(Properties.ofFullCopy(Blocks.OAK_PLANKS)
            .strength(2f, 5f)
            .sound(SoundType.WOOD)
        );
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);

        FlammableBlockRegistry.getDefaultInstance().add(this, 20, 10);
    }
}

