package fossilsarcheology.server.fabric;

import com.github.alexthe666.citadel.server.entity.CitadelEntityData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public abstract class EntityProperties<T extends LivingEntity> {
    public static <A extends LivingEntity, T extends EntityProperties<A>> T getProperties(A entity, Class<T> propertiesClass) {
        return entity.getAttachedOrElse(EntityPropertiesManager.getPropertiesType(propertiesClass), null);
    }

    public static <A extends LivingEntity, T extends EntityProperties<A>> T getOrCreateProperties(A entity, Class<T> propertiesClass) {
        return entity.getAttachedOrCreate(EntityPropertiesManager.getPropertiesType(propertiesClass));
    }

    public int getTrackingTime() {
        return 20;
    }

    public abstract void saveNBTData(CompoundTag tag);
    public abstract void loadNBTData(CompoundTag tag);

    public abstract void init();
    public abstract String getID();
    public abstract Class<T> getEntityClass();
}
