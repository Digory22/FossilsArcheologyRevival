package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class AmberOreBlock extends DropExperienceBlock implements DefaultRenderedItem {
    public AmberOreBlock() {
        super(ConstantInt.of(1), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
            .strength(3f)
        );
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
    }
}
