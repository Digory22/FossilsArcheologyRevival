package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.fabric.CustomRenderLayerBlock;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootParams;

import java.util.List;
import java.util.Random;

public class PermafrostBlock extends HalfTransparentBlock implements DefaultRenderedItem, CustomRenderLayerBlock {
    public PermafrostBlock() {
        super(Properties.ofFullCopy(Blocks.ICE)
            .randomTicks()
            .strength(0.5f)
            .sound(SoundType.GRAVEL)
        );
        //this.setLightOpacity(3);
        FAItemRegistry.setItemId(this, "permafrost");
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
    }

    @Override
    protected int getLightBlock(BlockState state, BlockGetter level, BlockPos pos) {
        return 3;
    }

    @Override
    public RenderType getRenderLayer() {
        return RenderType.solid();
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        this.spread(world, pos);
    }

    private void spread(Level world, BlockPos pos) {
        if (world.getBrightness(LightLayer.BLOCK, pos) <= 11 - this.getLightBlock(world.getBlockState(pos), world, pos) && (!world.canSeeSky(pos.above()) || !world.isDay())) {
            RandomSource random = RandomSource.create();
            int runs = 0;
            while (runs < 20) {
                int offsetX = random.nextInt(3) - 1;
                int offsetY = random.nextInt(3) - 1;
                int offsetZ = random.nextInt(3) - 1;
                BlockPos offsetPos = pos.offset(offsetX, offsetY, offsetZ);
                BlockState offsetState = world.getBlockState(offsetPos);
                Block offsetBlock = offsetState.getBlock();
                if (offsetBlock != Blocks.WATER) {
                    if (offsetBlock != Blocks.LAVA && offsetBlock != Blocks.FIRE) {
                        ++runs;
                        continue;
                    }
                    world.setBlockAndUpdate(pos, Blocks.STONE.defaultBlockState());
                    return;
                }
                world.setBlockAndUpdate(offsetPos, Blocks.ICE.defaultBlockState());
                return;
            }
        } else {
            world.setBlockAndUpdate(pos, Blocks.DIRT.defaultBlockState());
        }
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        return List.of(new ItemStack(getItemDropped(state, RandomSource.create(), 0)));
    }

    public Item getItemDropped(BlockState state, RandomSource rand, int fortune) {
        int selection = rand.nextInt(20000);
        if (selection >= 0 && selection < 4000) {
            return FAItemRegistry.FOSSIL_SEED_FERN;
        } else {
            if (selection >= 4000 && selection < 8000) {
                return Item.byBlock(FABlockRegistry.SKULL_BLOCK);
            } else {
                if (selection >= 8000 && selection < 12000) {
                    return FAItemRegistry.ICED_MEAT;
                } else {
                    if (selection >= 12000 && selection < 16000) {
                        return Items.BONE;
                    } else {
                        if (selection >= 16000 && selection < 20000) {
                            return Items.BOOK;
                        } else {
                            return Item.byBlock(Blocks.DIRT);
                        }
                    }
                }
            }
        }
    }
}