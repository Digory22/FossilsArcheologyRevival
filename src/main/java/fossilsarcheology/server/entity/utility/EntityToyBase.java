package fossilsarcheology.server.entity.utility;


import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public abstract class EntityToyBase extends Mob {

    public final int toyBonus;
    protected boolean spawnedItem = false;

    public EntityToyBase(Class<? extends EntityToyBase> clazz, Level world, int toyBonus) {
        super(FAEntityRegistry.getSingleTypeFromClass(clazz), world);
        this.toyBonus = toyBonus;

    }

    @Override
    public boolean isNoAi() {
        return false;
    }

    @Override
    public boolean isPersistenceRequired() {
        return true;
    }

    @Override
    public boolean hurt(DamageSource dmg, float f) {
        if (dmg.getDirectEntity() != null) {
            if (dmg.getDirectEntity() instanceof Player) {
                this.playSound(getAttackNoise(), 1, this.getVoicePitch());
                if (!this.level().isClientSide && !spawnedItem && !this.isDeadOrDying()) {
                    this.level().addFreshEntity(new ItemEntity(this.level(), this.xo, this.yo, this.zo, this.getItem()));
                    spawnedItem = true;
                }
                this.discard();
                return true;
            }
            if (dmg.getDirectEntity() instanceof EntityPrehistoric) {
                ((EntityPrehistoric) dmg.getDirectEntity()).doPlayBonus(toyBonus);
                if (getAttackNoise() != null) {
                    this.playSound(getAttackNoise(), 1, this.getVoicePitch());
                }
                return false;
            }
        }

        if (dmg.is(DamageTypes.GENERIC_KILL) || dmg.is(DamageTypes.FELL_OUT_OF_WORLD)) {
            this.discard();
        }

        return dmg.is(DamageTypes.FELL_OUT_OF_WORLD) || dmg.is(DamageTypes.GENERIC_KILL);
    }

    protected abstract ItemStack getItem();

    protected abstract SoundEvent getAttackNoise();

}
