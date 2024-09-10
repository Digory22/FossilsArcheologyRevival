package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;

import java.util.List;

public class IcedStoneBlock extends Block implements DefaultRenderedItem {
    public IcedStoneBlock() {
        super(Properties.ofFullCopy(Blocks.STONE)
            .sound(SoundType.GLASS)
            .strength(1.5f, 10.0f)
        );
        FAItemRegistry.setItemId(this, "iced_stone");
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        return List.of(new ItemStack(Items.COBBLESTONE));
    }

    @Override
    protected void tick(BlockState state, ServerLevel worldIn, BlockPos pos, RandomSource random) {
        if (worldIn.getBrightness(LightLayer.BLOCK, pos) > 11 - state.getLightBlock(worldIn, pos)) {
            this.turnIntoRock(worldIn, pos);
        }
    }

    protected void turnIntoRock(Level worldIn, BlockPos pos) {
        if (worldIn.dimensionType().ultraWarm()) {
            worldIn.removeBlock(pos, false);
        } else {
            this.getDrops(worldIn.getBlockState(pos), new LootParams.Builder((ServerLevel) worldIn))
                    .forEach(stack -> {
                        worldIn.addFreshEntity(new ItemEntity(worldIn, pos.getX(), pos.getY(), pos.getZ(), stack));
                    });
            worldIn.setBlockAndUpdate(pos, Blocks.STONE.defaultBlockState());
            worldIn.updateNeighborsAt(pos, Blocks.STONE);
        }
    }
}
