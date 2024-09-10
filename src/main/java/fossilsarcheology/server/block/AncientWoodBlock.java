package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class AncientWoodBlock extends Block implements DefaultRenderedItem {
    public AncientWoodBlock() {
        super(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)
            .strength(2.0F)
            .sound(SoundType.WOOD)
        );
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
        FlammableBlockRegistry.getDefaultInstance().add(this, 5, 5);
    }
}
