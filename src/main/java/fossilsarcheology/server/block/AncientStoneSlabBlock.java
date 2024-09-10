package fossilsarcheology.server.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;

public abstract class AncientStoneSlabBlock extends FossilSlabBlock {
    public AncientStoneSlabBlock(String name, float hardness, float resistance, SoundType soundType) {
        super(name, hardness, resistance, soundType, Blocks.STONE_SLAB, FABlockRegistry.ANCIENT_STONE_BRICK);
    }

    @Override
    public BlockItem getBlockItem() {
        return new FossilSlabBlockItem(this, FABlockRegistry.ANCIENT_STONE_SINGLESLAB);
    }

    public static class Half extends FossilSlabBlock {
        public Half(String name, float hardness, float resistance, SoundType soundType) {
            super(name, hardness, resistance, soundType, Blocks.STONE, FABlockRegistry.ANCIENT_STONE_SINGLESLAB);
        }

        @Override
        public Item getSlabItem() {
            return Item.byBlock(FABlockRegistry.ANCIENT_STONE_SINGLESLAB);
        }

        @Override
        public BlockItem getBlockItem() {
            return new FossilSlabBlockItem(this, FABlockRegistry.ANCIENT_STONE_SINGLESLAB);
        }
    }
}
