package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;

public class FossilLogBlock extends RotatedPillarBlock implements DefaultRenderedItem {
    protected FossilLogBlock(String name) {
        super(Properties.of()
            .sound(SoundType.WOOD)
            .strength(1.4f, 1.0f)
        );
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
        FAItemRegistry.setItemId(this, name);

        FlammableBlockRegistry.getDefaultInstance().add(this, FlammableBlockRegistry.getDefaultInstance().get(Blocks.OAK_LOG));
    }


}
