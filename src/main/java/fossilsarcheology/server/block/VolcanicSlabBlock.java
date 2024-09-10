package fossilsarcheology.server.block;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

public abstract class VolcanicSlabBlock extends FossilSlabBlock {
    public VolcanicSlabBlock(String name, float hardness, float resistance, SoundType soundType) {
        super(name, hardness, resistance, soundType, Blocks.STONE, FABlockRegistry.VOLCANIC_BRICK);
    }

    @Override
    public BlockItem getBlockItem() {
        return new FossilSlabBlockItem(this, FABlockRegistry.VOLCANIC_SINGLESLAB);
    }

    /*public static class Double extends FossilSlabBlock {
        public Double(String name, float hardness, float resistance, SoundType soundType) {
            super(name, hardness, resistance, soundType, Material.ROCK, FABlockRegistry.VOLCANIC_BRICK);
            this.setHarvestLevel("pickaxe", 0);
        }

        @Override
        public BlockItem getBlockItem() {
            return new FossilSlabBlockItem(this, FABlockRegistry.VOLCANIC_SINGLESLAB, FABlockRegistry.VOLCANIC_DOUBLESLAB);
        }

        @Override
        public Item getSlabItem() {
            return Item.byBlock(FABlockRegistry.VOLCANIC_SINGLESLAB);
        }

        @Override
        public boolean isDouble() {
            return true;
        }
    }*/

    public static class Half extends FossilSlabBlock {
        public Half(String name, float hardness, float resistance, SoundType soundType) {
            super(name, hardness, resistance, soundType, Blocks.STONE, FABlockRegistry.VOLCANIC_BRICK);
        }

        @Override
        public BlockItem getBlockItem() {
            return new FossilSlabBlockItem(this, FABlockRegistry.VOLCANIC_SINGLESLAB);
        }

        @Override
        public Item getSlabItem() {
            return Item.byBlock(FABlockRegistry.VOLCANIC_SINGLESLAB);
        }

        /*@Override
        public boolean isDouble() {
            return false;
        }*/
    }
}
