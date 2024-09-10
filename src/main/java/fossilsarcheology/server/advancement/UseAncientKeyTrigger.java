package fossilsarcheology.server.advancement;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.mojang.serialization.Codec;
import fossilsarcheology.server.fabric.advancements.AbstractCriterionInstance;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.PlayerAdvancements;
import net.minecraft.server.level.ServerPlayer;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class UseAncientKeyTrigger implements CriterionTrigger<UseAncientKeyTrigger.Instance> {
    private static final ResourceLocation ID = ResourceLocation.parse("fossil:ancient_key");
    private final Map<PlayerAdvancements, UseAncientKeyTrigger.Listeners> listeners = Maps.newHashMap();

    public ResourceLocation getId() {
        return ID;
    }

    public void addPlayerListener(PlayerAdvancements playerAdvancementsIn, Listener<UseAncientKeyTrigger.Instance> listener) {
        UseAncientKeyTrigger.Listeners dNATrigger$listeners = this.listeners.get(playerAdvancementsIn);

        if (dNATrigger$listeners == null) {
            dNATrigger$listeners = new UseAncientKeyTrigger.Listeners(playerAdvancementsIn);
            this.listeners.put(playerAdvancementsIn, dNATrigger$listeners);
        }

        dNATrigger$listeners.add(listener);
    }

    public void removePlayerListener(PlayerAdvancements playerAdvancementsIn, Listener<UseAncientKeyTrigger.Instance> listener) {
        UseAncientKeyTrigger.Listeners dNATrigger$listeners = this.listeners.get(playerAdvancementsIn);

        if (dNATrigger$listeners != null) {
            dNATrigger$listeners.remove(listener);

            if (dNATrigger$listeners.isEmpty()) {
                this.listeners.remove(playerAdvancementsIn);
            }
        }
    }

    public void removePlayerListeners(PlayerAdvancements playerAdvancementsIn) {
        this.listeners.remove(playerAdvancementsIn);
    }

    public UseAncientKeyTrigger.Instance deserializeInstance(JsonObject json, JsonDeserializationContext context) {
        return new UseAncientKeyTrigger.Instance();
    }

    @Override
    public Codec<Instance> codec() {
        return Codec.unit(Instance::new);
    }

    public void trigger(ServerPlayer player) {
        UseAncientKeyTrigger.Listeners dNATrigger$listeners = this.listeners.get(player.getAdvancements());
        if (dNATrigger$listeners != null) {
            dNATrigger$listeners.trigger(player);
        }
    }

    public static class Instance extends AbstractCriterionInstance {

        public Instance() {
            super(UseAncientKeyTrigger.ID);
        }

        public boolean test() {
            return true;
        }
    }

    static class Listeners {
        private final PlayerAdvancements playerAdvancements;
        private final Set<Listener<UseAncientKeyTrigger.Instance>> listeners = Sets.newHashSet();

        public Listeners(PlayerAdvancements playerAdvancementsIn) {
            this.playerAdvancements = playerAdvancementsIn;
        }

        public boolean isEmpty() {
            return this.listeners.isEmpty();
        }

        public void add(Listener<UseAncientKeyTrigger.Instance> listener) {
            this.listeners.add(listener);
        }

        public void remove(Listener<UseAncientKeyTrigger.Instance> listener) {
            this.listeners.remove(listener);
        }

        public void trigger(ServerPlayer player) {
            List<Listener<UseAncientKeyTrigger.Instance>> list = null;

            for (Listener<UseAncientKeyTrigger.Instance> listener : this.listeners) {
                if (listener.trigger().test()) {
                    if (list == null) {
                        list = Lists.newArrayList();
                    }

                    list.add(listener);
                }
            }

            if (list != null) {
                for (Listener<UseAncientKeyTrigger.Instance> listener1 : list) {
                    listener1.run(this.playerAdvancements);
                }
            }
        }
    }
}