package fossilsarcheology.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import fossilsarcheology.server.fabric.ShieldBlockItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

@Mixin(Player.class)
public abstract class PlayerMixin extends LivingEntity {

    @Shadow public abstract void disableShield();

    protected PlayerMixin(EntityType<? extends LivingEntity> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "blockUsingShield", at = @At("TAIL"))
    public void port_lib$blockShieldItem(LivingEntity entity, CallbackInfo ci) {
        if(entity.getMainHandItem().getItem() instanceof ShieldBlockItem shieldBlockItem) {
            if (shieldBlockItem.canDisableShield(entity.getMainHandItem(), this.useItem, this, entity))
                disableShield();
        }
    }
}