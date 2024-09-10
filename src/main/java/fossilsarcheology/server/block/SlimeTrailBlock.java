package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.RailBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootParams;

import java.util.List;
import java.util.Random;

public class SlimeTrailBlock extends RailBlock implements DefaultRenderedItem {
    @SuppressWarnings("deprecation")
    public SlimeTrailBlock() {
        super(Properties.of()
            .strength(0.3f)
            .sound(SoundType.SLIME_BLOCK)
            .friction(1.12f)
        );
        FAItemRegistry.setItemId(this, "slimetrail");
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        if (params.getLevel().random.nextInt(3) == 0)
            return List.of(new ItemStack(Items.SLIME_BALL));

        return List.of();
    }

}

