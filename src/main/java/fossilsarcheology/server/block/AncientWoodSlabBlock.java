package fossilsarcheology.server.block;

import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;

public abstract class AncientWoodSlabBlock extends FossilSlabBlock {
    public AncientWoodSlabBlock(String name, float hardness, float resistance, SoundType soundType) {
        super(name, hardness, resistance, soundType, Blocks.OAK_SLAB, FABlockRegistry.ANCIENT_WOOD);
        FlammableBlockRegistry.getDefaultInstance().add(this, 5, 5);
    }

    @Override
    public BlockItem getBlockItem() {
        return new FossilSlabBlockItem(this, FABlockRegistry.ANCIENT_WOOD_SINGLESLAB, FABlockRegistry.ANCIENT_WOOD_SINGLESLAB);
    }

    public static class Half extends FossilSlabBlock {
        public Half(String name, float hardness, float resistance, SoundType soundType) {
            super(name, hardness, resistance, soundType, Blocks.OAK_SLAB, FABlockRegistry.ANCIENT_WOOD);
        }

        @Override
        public Item getSlabItem() {
            return Item.byBlock(FABlockRegistry.ANCIENT_WOOD_SINGLESLAB);
        }

        @Override
        public BlockItem getBlockItem() {
            return new FossilSlabBlockItem(this, FABlockRegistry.ANCIENT_WOOD_SINGLESLAB, FABlockRegistry.ANCIENT_WOOD_SINGLESLAB);
        }
    }
}
