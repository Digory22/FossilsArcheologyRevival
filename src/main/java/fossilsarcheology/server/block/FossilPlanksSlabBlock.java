package fossilsarcheology.server.block;

import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;

public abstract class FossilPlanksSlabBlock extends FossilSlabBlock {
    private String name;

    public FossilPlanksSlabBlock(Block parent, String name, float hardness, float resistance, SoundType soundType) {
        super(name, hardness, resistance, soundType, Blocks.OAK_PLANKS, parent);
        this.name = name;
        FlammableBlockRegistry.getDefaultInstance().add(this, FlammableBlockRegistry.getDefaultInstance().get(Blocks.OAK_SLAB));
    }

    protected SlabBlock singleSlab() {
        if (name.contains("palm")) {
            return FABlockRegistry.PALM_PLANKS_SINGLESLAB;
        }
        if (name.contains("calamites")) {
            return FABlockRegistry.CALAMITES_PLANKS_SINGLESLAB;
        }
        if (name.contains("sigillaria")) {
            return FABlockRegistry.SIGILLARIA_PLANKS_SINGLESLAB;
        }
        if (name.contains("cordaites")) {
            return FABlockRegistry.CORDAITES_PLANKS_SINGLESLAB;
        }
        return FABlockRegistry.CALAMITES_PLANKS_SINGLESLAB;
    }

    protected SlabBlock doubleSlab() {
        /*if (name.contains("palm")) {
            return FABlockRegistry.PALM_PLANKS_DOUBLESLAB;
        }
        if (name.contains("calamites")) {
            return FABlockRegistry.CALAMITES_PLANKS_DOUBLESLAB;
        }
        if (name.contains("sigillaria")) {
            return FABlockRegistry.SIGILLARIA_PLANKS_DOUBLESLAB;
        }
        if (name.contains("cordaites")) {
            return FABlockRegistry.CORDAITES_PLANKS_DOUBLESLAB;
        }*/
        return FABlockRegistry.CALAMITES_PLANKS_SINGLESLAB;
    }


    @Override
    public BlockItem getBlockItem() {
        return new FossilSlabBlockItem(this, singleSlab(), doubleSlab());
    }

    public static class Double extends FossilPlanksSlabBlock {
        public Double(Block parent, String name, float hardness, float resistance, SoundType soundType) {
            super(parent, name, hardness, resistance, soundType);
        }

        @Override
        public BlockItem getBlockItem() {
            return new FossilSlabBlockItem(this, singleSlab(), doubleSlab());
        }

        @Override
        public Item getSlabItem() {
            return Item.byBlock(singleSlab());
        }
    }

    public static class Half extends FossilPlanksSlabBlock {
        public Half(Block parent, String name, float hardness, float resistance, SoundType soundType) {
            super(parent, name, hardness, resistance, soundType);
        }

        @Override
        public BlockItem getBlockItem() {
            return new FossilSlabBlockItem(this, singleSlab(), doubleSlab());
        }

        @Override
        public Item getSlabItem() {
            return Item.byBlock(singleSlab());
        }
    }
}
