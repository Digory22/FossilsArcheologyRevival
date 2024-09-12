package fossilsarcheology.mixin;

import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import it.unimi.dsi.fastutil.objects.ObjectList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = BasicModelPart.class, remap = false)
public interface BasicModelPartAccessor {
    @Accessor
    ObjectList<BasicModelPart> getChildModels();
}
