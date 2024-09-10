package fossilsarcheology.server.entity.prehistoric;

import fossilsarcheology.server.entity.EntityFishBase;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class EntitySturgeon extends EntityFishBase {
    public EntitySturgeon(Level par1World) {
        super(par1World, PrehistoricEntityType.STURGEON);
    }

    @Override
    public String getTexture() {
        return "fossil:textures/model/fish/sturgeon.png";
    }

    @Override
    protected double getSwimSpeed() {
        return 0.35D;
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return false;
    }
}
