package fossilsarcheology.mixin;

import fossilsarcheology.server.fabric.event.LivingTickEvent;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class LivingEntityEvent {
    @Inject(method = "tick", at = @At("HEAD"))
    private void far$callTickEvent(CallbackInfo ci) {
        LivingTickEvent.EVENT.invoker().onTick((LivingEntity) (Object) this);
    }
}
