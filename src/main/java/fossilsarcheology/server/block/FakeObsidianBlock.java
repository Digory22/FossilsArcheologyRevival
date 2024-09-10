package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.Random;

public class FakeObsidianBlock extends Block implements DefaultRenderedItem {

    public FakeObsidianBlock() {
        super(Properties.ofFullCopy(Blocks.OBSIDIAN)
            .strength(50f, 2000f)
            .sound(SoundType.STONE)
        );
        FAItemRegistry.setItemId(this, "fake_obsidian");
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        return List.of(new ItemStack(Blocks.OBSIDIAN));
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return getItem(level, pos, state);
    }

    @SuppressWarnings("deprecation")
    public ItemStack getItem(LevelReader worldIn, BlockPos pos, BlockState state) {
        return new ItemStack(Blocks.OBSIDIAN);
    }

    public ItemStack getPickBlock(BlockState state, HitResult target, Level world, BlockPos pos, Player player) {
        return getItem(world, pos, state);
    }

}
