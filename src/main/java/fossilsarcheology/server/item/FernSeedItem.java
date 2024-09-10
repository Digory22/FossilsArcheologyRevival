package fossilsarcheology.server.item;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.block.FernsBlock;
import fossilsarcheology.server.tab.FATabRegistry;
import fossilsarcheology.server.util.PlayerUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Random;

public class FernSeedItem extends Item implements DefaultRenderedItem {

    public FernSeedItem() {
        super(new Properties());
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.ITEMS);
        FAItemRegistry.setItemId(this, "fern_seed");
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        InteractionHand hand = context.getHand();
        Player player = context.getPlayer();
        Level world = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Direction facing = context.getClickedFace();

        ItemStack stack = player.getItemInHand(hand);
        if (PlayerUtils.canPlayerEdit(player, pos, facing, stack) && PlayerUtils.canPlayerEdit(player, pos.above(), facing, stack)) {
            if (canPlant(world.getBlockState(pos)) && world.isEmptyBlock(pos.above()) && FernsBlock.checkUnderTree(world, pos)) {
                if (this.placePlantBlock(stack, world, pos.getX(), pos.getY(), pos.getZ(), context.getLevel().getRandom())) {
                    world.playSound(player, pos, FABlockRegistry.DILLHOFFIA_FLOWER.defaultBlockState().getSoundType().getBreakSound(), SoundSource.BLOCKS, 1F, new Random().nextFloat() * 0.1F + 0.8F);
                }
                stack.shrink(1);
                return InteractionResult.SUCCESS;
            } else {
                return InteractionResult.PASS;
            }
        } else {
            return InteractionResult.PASS;
        }
    }

    private boolean placePlantBlock(ItemStack stack, Level world, int x, int y, int z, RandomSource rand) {
        world.setBlockAndUpdate(new BlockPos(x, y + 1, z), FABlockRegistry.FERNS.defaultBlockState());
        return true;
    }

    public boolean canPlant(BlockState state) {
        return FernsBlock.canGrowOn(state);
    }

}
