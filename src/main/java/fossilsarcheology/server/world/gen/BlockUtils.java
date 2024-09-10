package fossilsarcheology.server.world.gen;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.Random;

@Deprecated
public class BlockUtils {
    private static final BlockPos.MutableBlockPos MUTABLE_POS = new BlockPos.MutableBlockPos();

    @Deprecated
    public static void setBlock(Level world, int x, int y, int z, BlockState state, int flags) {
        MUTABLE_POS.set(x, y, z);
        world.setBlock(MUTABLE_POS, state, flags);
    }

    @Deprecated
    public static void setBlock(Level world, int x, int y, int z, Block block, int meta, int flags) {
        MUTABLE_POS.set(x, y, z);
        world.setBlock(MUTABLE_POS, block.defaultBlockState(), flags);
    }

    @Deprecated
    public static Block getBlock(Level world, int x, int y, int z) {
        MUTABLE_POS.set(x, y, z);
        return world.getBlockState(MUTABLE_POS).getBlock();
    }

    @Deprecated
    public static BlockState getBlockMeta(Level world, int x, int y, int z) {
        MUTABLE_POS.set(x, y, z);
        BlockState state = world.getBlockState(MUTABLE_POS);
        //return state.getBlock().getMetaFromState(state);
        return state;
    }

    @Deprecated
    public static void setChest(Level world, int x, int y, int z, BlockState state, int flags, ResourceKey<LootTable> loot) {
        world.setBlock(new BlockPos(x, y, z), state, 3);
        if (state.getBlock() instanceof ChestBlock) {
            BlockEntity entity = world.getBlockEntity(new BlockPos(x, y, z));
            if (entity instanceof ChestBlockEntity) {
                ((ChestBlockEntity) entity).setLootTable(loot, new Random().nextLong());
            }
        }
    }
}
