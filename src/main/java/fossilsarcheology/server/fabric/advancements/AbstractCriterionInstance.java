package fossilsarcheology.server.fabric.advancements;

import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.advancements.critereon.CriterionValidator;
import net.minecraft.resources.ResourceLocation;

public abstract class AbstractCriterionInstance implements CriterionTriggerInstance {
    private final ResourceLocation id;

    public AbstractCriterionInstance(ResourceLocation id) {
        this.id = id;
    }

    public ResourceLocation getId() {
        return id;
    }

    @Override
    public void validate(CriterionValidator validator) {
    }

    public abstract boolean test();
}
