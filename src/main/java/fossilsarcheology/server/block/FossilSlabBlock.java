package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.SlabType;

public abstract class FossilSlabBlock extends SlabBlock implements DefaultRenderedItem, ISlabItem {

    private final Block baseBlock;

    public FossilSlabBlock(String name, float hardness, float resistance, SoundType soundType, Block material, Block baseBlock) {
        super(BlockBehaviour.Properties.ofFullCopy(material)
            .strength(hardness, resistance)
            .sound(soundType)
        );
        BlockState iblockstate = this.defaultBlockState();
        this.baseBlock = baseBlock;
        //this.setLightOpacity(0);
        //this.useNeighborBrightness = true;

        /*if (this.isDouble()) {
            setTranslationKey(name + "_double");
            this.setRegistryName(name + "_double");
        } else {
            iblockstate = iblockstate.setValue(HALF, BlockSlab.EnumBlockHalf.BOTTOM);
            setTranslationKey(name);
            this.setRegistryName(name);
            setCreativeTab(FATabRegistry.BLOCKS);
        }*/
    }

    @Environment(EnvType.CLIENT)
    protected static boolean isHalfSlab(BlockState state) {
        return state.getBlock() instanceof FossilSlabBlock && state.getValue(SlabBlock.TYPE) != SlabType.DOUBLE;
    }

    public abstract static class Half extends FossilSlabBlock {
        public Half(String name, float hardness, float resistance, SoundType soundType, Block material, Block baseBlock) {
            super(name, hardness, resistance, soundType, material, baseBlock);
        }

    }

    class FossilSlabBlockItem extends BlockItem {
        private final SlabBlock singleSlab;
        private final SlabBlock doubleSlab;

        public FossilSlabBlockItem(Block block, SlabBlock singleSlab) {
            this(block, singleSlab, singleSlab);
        }

        public FossilSlabBlockItem(Block block, SlabBlock singleSlab, SlabBlock doubleSlab) {
            super(block, new Item.Properties());
            this.singleSlab = singleSlab;
            this.doubleSlab = doubleSlab;
        }
    }
}
