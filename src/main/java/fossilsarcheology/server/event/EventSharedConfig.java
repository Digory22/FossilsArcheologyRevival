package fossilsarcheology.server.event;

import fossilsarcheology.Revival;
import fuzs.forgeconfigapiport.fabric.api.neoforge.v4.NeoForgeModConfigEvents;

public class EventSharedConfig {
    public EventSharedConfig() {
        NeoForgeModConfigEvents.reloading(Revival.MODID).register(config -> Revival.syncConfig());
    }

}
