package fossilsarcheology.server.item;

import fossilsarcheology.server.block.EnumFossilPlant;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.item.components.FAComponents;
import fossilsarcheology.server.tab.FATabRegistry;
import fossilsarcheology.server.util.PlayerUtils;
import io.github.fabricators_of_create.porting_lib.common.util.IPlantable;
import io.github.fabricators_of_create.porting_lib.common.util.PlantType;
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
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Random;

public class FossilSeedsItem extends Item implements IPlantable {
    public final boolean isFossil;

    public FossilSeedsItem(boolean isFossil) {
        super(new Properties());
        this.isFossil = isFossil;
        for (EnumFossilPlant type : EnumFossilPlant.values()) {
            var stack = new ItemStack(this, 1);
            stack.set(FAComponents.FOSSIL_PLANT, type);
            FAItemRegistry.addItemToCreativeTab(stack, FATabRegistry.ITEMS);
        }
        FAItemRegistry.setItemId(this, isFossil ? "fossilseed" : "seed");
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        InteractionHand hand = context.getHand();
        Player player = context.getPlayer();
        Level world = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Direction facing = context.getClickedFace();

        ItemStack stack = player.getItemInHand(hand);
        if (!isFossil && PlayerUtils.canPlayerEdit(player, pos, facing, stack) && PlayerUtils.canPlayerEdit(player, pos.above(), facing, stack)) {
            EnumFossilPlant enumType = stack.get(FAComponents.FOSSIL_PLANT);
            int clearance = enumType.getClearance();
            boolean hasClearance = true;
            for (int i = 0; i < clearance; i++) {
                BlockPos up = pos.above(1 + i);
                if (!world.isEmptyBlock(up)) {
                    hasClearance = false;
                }
            }
            if (hasClearance && canPlant(world.getBlockState(pos)) && world.isEmptyBlock(pos.above()) && (world.getBlockState(pos).getBlock() != FABlockRegistry.WELWITSCHIA_FLOWER)) {
                if (this.placePlantBlock(stack, world, pos.above(), RandomSource.create())) {
                    world.playSound(player, pos, SoundType.GRASS.getBreakSound(), SoundSource.BLOCKS, 1F, new Random().nextFloat() * 0.1F + 0.8F);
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

    public boolean canPlant(BlockState state) {
        return state.getBlock() == Blocks.GRASS_BLOCK || state.getSoundType().equals(SoundType.GRAVEL) || state.getSoundType().equals(SoundType.SAND) || state.getBlock() == Blocks.FARMLAND;
    }

    private boolean placePlantBlock(ItemStack stack, Level world, BlockPos pos, RandomSource rand) {
        EnumFossilPlant enumType = stack.get(FAComponents.FOSSIL_PLANT);
        enumType.onPlace(world, pos);
        return true;
    }

    @Override
    public String getDescriptionId(ItemStack itemStack) {
        return super.getDescriptionId() + "_" + itemStack.get(FAComponents.FOSSIL_PLANT).getSerializedName();
    }

    @Override
    public PlantType getPlantType(BlockGetter world, BlockPos pos) {
        return PlantType.PLAINS;
    }

    @Override
    public BlockState getPlant(BlockGetter world, BlockPos pos) {
        EnumFossilPlant enumType = EnumFossilPlant.values()[0];
        return enumType.defaultState();
    }
}
