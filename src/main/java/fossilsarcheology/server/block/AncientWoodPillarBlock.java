package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class AncientWoodPillarBlock extends RotatedPillarBlock implements DefaultRenderedItem {
    protected AncientWoodPillarBlock() {
        super(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)
            .sound(SoundType.WOOD)
            .strength(1.4f, 1.0f)
        );
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);

        FlammableBlockRegistry.getDefaultInstance().add(this, 5, 5);
    }
}
