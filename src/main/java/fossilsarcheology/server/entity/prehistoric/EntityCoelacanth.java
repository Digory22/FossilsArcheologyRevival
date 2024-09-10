package fossilsarcheology.server.entity.prehistoric;

import fossilsarcheology.server.entity.EntityFishBase;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

public class EntityCoelacanth extends EntityFishBase {
    public EntityCoelacanth(Level par1World) {
        super(par1World, PrehistoricEntityType.COELACANTH);
    }

    @Override
    public boolean checkSpawnRules(LevelAccessor level, MobSpawnType reason) {
        return this.yo < 35 && super.checkSpawnRules(level, reason);
    }

    @Override
    public String getTexture() {
        return "fossil:textures/model/fish/coelacanth.png";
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
