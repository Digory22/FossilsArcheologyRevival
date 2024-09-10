package fossilsarcheology.server.entity.utility;

import fossilsarcheology.server.fabric.EntityProperties;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;

public class FossilsPlayerProperties extends EntityProperties<Player> {

    public boolean killedAnu;
    public boolean hasHatchedDinosaur;
    public int killedBiofossilCooldown;

    @Override
    public void saveNBTData(CompoundTag compound) {
        compound.putBoolean("KilledAnu", killedAnu);
        compound.putInt("KilledBiofossil", killedBiofossilCooldown);
        compound.putBoolean("RaisedDinosaur", hasHatchedDinosaur);
    }

    @Override
    public void loadNBTData(CompoundTag compound) {
        this.killedAnu = compound.getBoolean("KilledAnu");
        this.killedBiofossilCooldown = compound.getInt("KilledBiofossil");
        this.hasHatchedDinosaur = compound.getBoolean("RaisedDinosaur");
    }

    @Override
    public void init() {
    }

    @Override
    public String getID() {
        return "Fossils - Player Tracker";
    }

    @Override
    public Class getEntityClass() {
        return Player.class;
    }
}
