package fossilsarcheology.server.fabric.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.entity.LivingEntity;

@FunctionalInterface
public interface LivingTickEvent {
    Event<LivingTickEvent> EVENT = EventFactory.createArrayBacked(LivingTickEvent.class, events -> entity -> {
        for (LivingTickEvent event : events) {
            event.onTick(entity);
        }
    });

    void onTick(LivingEntity entity);
}
