package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.WoodType;

public class FossilFenceGateBlock extends FenceGateBlock implements DefaultRenderedItem {

    public FossilFenceGateBlock(String name) {
        super(WoodType.OAK, Properties.of()
            .strength(2f, 5f)
            .sound(SoundType.WOOD)
        );
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
        FAItemRegistry.setItemId(this, name);

        FlammableBlockRegistry.getDefaultInstance().add(this, FlammableBlockRegistry.getDefaultInstance().get(Blocks.OAK_FENCE_GATE));
    }
}
