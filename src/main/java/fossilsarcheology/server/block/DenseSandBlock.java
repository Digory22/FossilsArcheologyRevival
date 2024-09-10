package fossilsarcheology.server.block;

import com.mojang.serialization.MapCodec;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.SoundType;

public class DenseSandBlock extends FallingBlock implements DefaultRenderedItem, IDinoUnbreakable {
    public DenseSandBlock() {
        super(Properties.of()
            .strength(3f, 15f)
            .sound(SoundType.SAND)
        );
        FAItemRegistry.setItemId(this, "dense_sand");
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
    }

    @Override
    protected MapCodec<? extends FallingBlock> codec() {
        return null;
    }
}
