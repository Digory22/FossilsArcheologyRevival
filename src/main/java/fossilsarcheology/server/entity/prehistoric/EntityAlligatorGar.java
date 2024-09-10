package fossilsarcheology.server.entity.prehistoric;

import fossilsarcheology.server.entity.EntityFishBase;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class EntityAlligatorGar extends EntityFishBase {
    public EntityAlligatorGar(Level par1World) {
        super(par1World, PrehistoricEntityType.ALLIGATOR_GAR);
    }

    @Override
    public String getTexture() {
        return "fossil:textures/model/fish/alligator_gar.png";
    }

    @Override
    protected double getSwimSpeed() {
        return 0.45D;
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return false;
    }
}
