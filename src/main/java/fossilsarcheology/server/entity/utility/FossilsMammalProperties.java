package fossilsarcheology.server.entity.utility;

import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import fossilsarcheology.server.fabric.EntityProperties;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.animal.Animal;

public class FossilsMammalProperties extends EntityProperties<Animal> {
    public int embryoProgress;
    public PrehistoricEntityType embryo = null;

    @Override
    public int getTrackingTime() {
        return 20;
    }

    @Override
    public void saveNBTData(CompoundTag compound) {
        if (embryo != null) {
            compound.putInt("Embryo", embryo.ordinal());
        } else {
            compound.putInt("Embryo", -1);

        }
        compound.putInt("EmbryoProgress", embryoProgress);

    }

    @Override
    public void loadNBTData(CompoundTag compound) {
        this.embryoProgress = compound.getInt("EmbryoProgress");
        int ordinal = compound.getInt("Embryo");
        if (ordinal < 0) {
            this.embryo = null;
        } else {
            this.embryo = PrehistoricEntityType.values()[ordinal];
        }

    }

    public boolean isPregnant() {
        return embryoProgress > 0;
    }

    @Override
    public void init() {
    }

    @Override
    public String getID() {
        return "Fossils - Mammal Tracker";
    }

    @Override
    public Class<Animal> getEntityClass() {
        return Animal.class;
    }
}
