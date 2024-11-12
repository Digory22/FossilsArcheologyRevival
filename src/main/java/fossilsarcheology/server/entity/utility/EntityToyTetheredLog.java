package fossilsarcheology.server.entity.utility;

import com.github.alexthe666.citadel.animation.Animation;
import com.github.alexthe666.citadel.animation.AnimationHandler;
import com.github.alexthe666.citadel.animation.IAnimatedEntity;
import fossilsarcheology.server.item.FAItemRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class EntityToyTetheredLog extends EntityToyBase implements IAnimatedEntity {

    public static final Animation KNOCKBACK_ANIMATION = Animation.create(20);
    private Animation currentAnimation;
    private int animTick;

    public EntityToyTetheredLog(EntityType<? extends EntityToyBase> entityType, Level world) {
        super(entityType, world, 30);
    }

    @Override
    public void baseTick() {
        super.baseTick();
        AnimationHandler.INSTANCE.updateAnimations(this);

        this.setDeltaMovement(0, 0,0);
        if (!isAttachedToBlock()) {
            if (!this.level().isClientSide && !spawnedItem && !this.isDeadOrDying()) {
                this.level().addFreshEntity(new ItemEntity(this.level(), this.xo, this.yo, this.zo, this.getItem()));
                spawnedItem = true;
            }
            this.discard();
            this.playSound(getAttackNoise(), 1, 1);
        }
    }

    public boolean isAttachedToBlock() {
        int blockX = Mth.floor(this.xo);
        int blockY = Mth.floor(this.yo) + 2;
        int blockZ = Mth.floor(this.zo);
        return !this.level().isEmptyBlock(new BlockPos(blockX, blockY, blockZ));
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public boolean canBeCollidedWith() {
        return !this.isDeadOrDying();
    }

    @Override
    public boolean hurt(DamageSource dmg, float f) {
        if (dmg.getDirectEntity() != null)
            this.setYRot(dmg.getDirectEntity().getYRot());
        if (this.getAnimation() == NO_ANIMATION && !level().isClientSide) {
            this.setAnimation(KNOCKBACK_ANIMATION);
        }
        return super.hurt(dmg, f);
    }

    public static AttributeSupplier.Builder createToyTetheredLogAttributes() {
        return EntityToyBase.createMobAttributes()
            .add(Attributes.MOVEMENT_SPEED, 0)
            .add(Attributes.MAX_HEALTH, 1);
    }

    @Override
    protected ItemStack getItem() {
        return new ItemStack(FAItemRegistry.TOY_TETHERED_LOG);
    }

    @Override
    protected SoundEvent getAttackNoise() {
        return SoundEvents.WOOD_HIT;
    }

    @Override
    public int getAnimationTick() {
        return animTick;
    }

    @Override
    public void setAnimationTick(int tick) {
        animTick = tick;
    }

    @Override
    public Animation getAnimation() {
        return currentAnimation;
    }

    @Override
    public void setAnimation(Animation animation) {
        currentAnimation = animation;
    }

    @Override
    public Animation[] getAnimations() {
        return new Animation[]{KNOCKBACK_ANIMATION};
    }

    @Override
    public float getVoicePitch() {
        return super.getVoicePitch() * 0.2F;
    }

}
