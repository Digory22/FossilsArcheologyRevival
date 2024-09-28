package fossilsarcheology.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.SpawnPlacements;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Map;

@Mixin(SpawnPlacements.class)
public class SpawnPlacementsMixin {
    @WrapOperation(method = "register", at = @At(value = "INVOKE", target = "Ljava/util/Map;put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"))
    private static <K, V> V fuckItIDontHaveTimeForThis(Map<K, V> instance, K k, V v, Operation<V> original) {
        if (instance.containsKey(k)) {
            return null;
        }

        //noinspection MixinExtrasOperationParameters
        return original.call(instance, k, v);
    }
}
