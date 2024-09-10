package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public class FossilDoorBlock extends DoorBlock implements DefaultRenderedItem {

    protected FossilDoorBlock(BlockSetType type, BlockState parent, String name) {
        super(type, Properties.ofFullCopy(parent.getBlock())
            .strength(2f, 5f)
            .sound(SoundType.WOOD));
        FAItemRegistry.setItemId(this, name);

        FlammableBlockRegistry.getDefaultInstance().add(this, 40, 20);
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return new ItemStack(getDoorItem());
    }

    public Item getDoorItem() {
        if (this == FABlockRegistry.CALAMITES_DOOR) {
            return FAItemRegistry.CALAMITES_DOOR_ITEM;
        }
        if (this == FABlockRegistry.CORDAITES_DOOR) {
            return FAItemRegistry.CORDAITES_DOOR_ITEM;
        }
        if (this == FABlockRegistry.SIGILLARIA_DOOR) {
            return FAItemRegistry.SIGILLARIA_DOOR_ITEM;
        }
        return FAItemRegistry.PALM_DOOR_ITEM;
    }
}
