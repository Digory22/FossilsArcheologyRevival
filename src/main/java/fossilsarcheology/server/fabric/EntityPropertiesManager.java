package fossilsarcheology.server.fabric;

import com.mojang.serialization.codecs.RecordCodecBuilder;
import fossilsarcheology.Revival;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

public class EntityPropertiesManager {
    private static final Map<Class<? extends EntityProperties<?>>, AttachmentType<? extends EntityProperties<?>>> propertiesToAttachments = new HashMap<>();

    public static <A extends LivingEntity, T extends EntityProperties<A>> AttachmentType<T> getPropertiesType(Class<? extends T> propertiesClass) {
        if (!propertiesToAttachments.containsKey(propertiesClass)) {
            try {
                var properties = propertiesClass.getDeclaredConstructor().newInstance();

                propertiesToAttachments.put(propertiesClass, AttachmentRegistry.<T>builder()
                        .initializer(() -> {
                            try {
                                var props = propertiesClass.getDeclaredConstructor().newInstance();
                                props.init();

                                return props;
                            } catch (Exception e) {
                                throw new RuntimeException(e);
                            }
                        })
                        .persistent(
                            RecordCodecBuilder
                                .create(instance ->
                                    instance.group(
                                        CompoundTag.CODEC
                                            .fieldOf("data")
                                            .forGetter(props -> {
                                                var tag = new CompoundTag();
                                                props.saveNBTData(tag);
                                                return tag;
                                            })
                                    )
                                        .apply(instance, tag -> {
                                            T props;
                                            try {
                                                props = propertiesClass.getDeclaredConstructor().newInstance();
                                            } catch (Exception e) {
                                                throw new RuntimeException(e);
                                            }

                                            props.loadNBTData(tag);
                                            props.init();

                                            return props;
                                        })
                                )
                        )
                    .buildAndRegister(ResourceLocation.fromNamespaceAndPath(Revival.MODID, properties.getID()))
                );
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        return (AttachmentType<T>) propertiesToAttachments.get(propertiesClass);
    }
}
