package fossilsarcheology.server.entity.prehistoric;

import com.github.alexthe666.citadel.animation.Animation;
import fossilsarcheology.Revival;
import fossilsarcheology.server.entity.FAEntityRegistry;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.FlyingAnimal;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public abstract class EntityPrehistoricFlying extends EntityPrehistoric implements FlyingAnimal {

    private static final EntityDataAccessor<Boolean> FLYING = SynchedEntityData.defineId(EntityPrehistoricFlying.class, EntityDataSerializers.BOOLEAN);
    public BlockPos airTarget;
    public float flyProgress;
    private boolean isFlying;
    private int ticksFlying;
    public Animation TAKEOFF_ANIMATION;

    public EntityPrehistoricFlying(Level world, PrehistoricEntityType type, double baseDamage, double maxDamage, double baseHealth, double maxHealth, double baseSpeed, double maxSpeed, double baseArmor, double maxArmor) {
        super(FAEntityRegistry.getType("fossil." + type.resourceName), world, type, baseDamage, maxDamage, baseHealth, maxHealth, baseSpeed, maxSpeed, baseArmor, maxArmor);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(FLYING, false);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putBoolean("Flying", this.isFlying());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.setFlying(compound.getBoolean("Flying"));

    }

    public boolean isFlying() {
        if (level().isClientSide) {
            boolean isFlying = this.entityData.get(FLYING);
            this.isFlying = isFlying;
            return isFlying;
        }

        return isFlying;
    }

    public void setFlying(boolean flying) {
        this.entityData.set(FLYING, flying);
        if (!level().isClientSide) {
            this.isFlying = flying;
        }
    }

    @Override
    public void tick() {
        super.tick();
        boolean flying = level().isEmptyBlock(this.blockPosition().below());
        if (isFlying() && isSleeping()) {
            setSleeping(false);
        }
        if (!this.onGround() && this.getDeltaMovement().y < 0.0D) {
            this.setDeltaMovement(this.getDeltaMovement().multiply(
                1.0, 0.6, 1.0
            ));
        }
        if (!isFlying() && !this.onGround()) {
            this.attackAnim += 0.4F;
            this.swingTime += (int) this.attackAnim;
        }
        if (flying && flyProgress < 20.0F) {
            flyProgress += 2F;
            if (sitProgress != 0)
                sitProgress = sleepProgress = 0F;
        } else if (!flying && flyProgress > 0.0F) {
            flyProgress -= 1F;
            if (sitProgress != 0)
                sitProgress = sleepProgress = 0F;
        }
        int flightChance = 250;
        if (!this.isFlying() && !this.isMovementBlockedSoft() && random.nextInt(flightChance) == 0 && !this.level().isClientSide && this.isAdult() && this.getControllingPassenger() == null && this.onGround() && tickCount > 50) {
            this.startFlying();
        }
        if (!this.level().isClientSide && isFlying()) {
            ticksFlying++;
        }
        if (!this.level().isClientSide && !isFlying()) {
            ticksFlying = 0;
        }
        if (!this.level().isClientSide && ticksFlying > 80 && this.onGround()) {
            this.setFlying(false);
        }
        if (this.isFlying() && this.canSleep() && !level().isEmptyBlock(this.blockPosition().below(2)) && !this.isInWaterOrRain()) {
            this.setFlying(false);

        }
        if (this.isFlying() && getTarget() == null) {
            flyAround();
        } else if (getTarget() != null) {
            flyTowardsTarget();
        }
        if (this.hasTakeoffAnimation() && !this.isFlying() && this.getAnimation() == TAKEOFF_ANIMATION && this.getAnimationTick() >= getTakeoffTick()) {
            this.setFlying(true);
        }
    }

    public void startFlying(){
        if(this.hasTakeoffAnimation()){
            this.setAnimation(TAKEOFF_ANIMATION);
        }else{
            this.setFlying(true);
        }
    }

    public void flyAround() {
        if (airTarget != null && this.isFlying()) {
            if (!isTargetInAir() || !this.isFlying()) {
                airTarget = null;
            }
            flyTowardsTarget();
        }
    }

    public void flyTowardsTarget() {
        double posX = xo, posY = yo, posZ = zo,
            motionX = getDeltaMovement().x, motionY = getDeltaMovement().y, motionZ = getDeltaMovement().z;

        double bbLength = this.getAttackBoundingBox().getSize() * 2.5D;
        double maxDist = Math.max(3, bbLength * bbLength);
        if (airTarget != null && isTargetInAir() && this.isFlying()) {
            if(this.distanceToSqr(new Vec3(airTarget.getX() + 0.5D, airTarget.getY() + 0.5D, airTarget.getZ() + 0.5D)) > maxDist){
                double targetX = airTarget.getX() + 0.5D - posX;
                double targetY = Math.min(airTarget.getY(), 256) + 1D - posY;
                double targetZ = airTarget.getZ() + 0.5D - posZ;
                motionX += (Math.signum(targetX) * 0.5D - motionX) * 0.100000000372529 * 2;
                motionY += (Math.signum(targetY) * 0.5D - motionY) * 0.100000000372529 * 2;
                motionZ += (Math.signum(targetZ) * 0.5D - motionZ) * 0.100000000372529 * 2;
                float angle = (float) (Math.atan2(motionZ, motionX) * 180.0D / Math.PI) - 90.0F;
                float rotation = Mth.wrapDegrees(angle - getYRot());
                setZza(0.5F);
                yRotO = getYRot();
                if(Math.abs(motionX) > 0.12 || Math.abs(motionZ) > 0.12){
                    this.setYRot(this.getYRot() + rotation);
                }
            }else{
                this.onReachAirTarget(this.airTarget);
                this.airTarget = null;
            }
        } else {
            this.airTarget = null;
        }
        if(horizontalCollision){
            this.airTarget = null;
        }

        this.setDeltaMovement(motionX, motionY, motionZ);
    }

    protected void onReachAirTarget(BlockPos airTarget) {
    }

    protected boolean isTargetInAir() {
        return airTarget != null && ((level().getBlockState(airTarget).isAir()) || level().getBlockState(airTarget).isAir());
    }

    public double distanceToSqr(Vec3 vec) {
        float f = (float) (this.xo - vec.x);
        float f1 = (float) (this.yo - vec.y);
        float f2 = (float) (this.zo - vec.z);
        return f * f + f1 * f1 + f2 * f2;
    }

    protected abstract double getFlySpeed();

    public static BlockPos getBlockInView(EntityPrehistoricFlying dinosaur) {
        float radius = 0.75F * (0.7F * 4) * -3 - dinosaur.getRandom().nextInt(20);
        float neg = dinosaur.getRandom().nextBoolean() ? 1 : -1;
        float angle = (0.01745329251F * dinosaur.yBodyRot) + 3.15F + (dinosaur.getRandom().nextFloat() * neg);
        double extraX = radius * Mth.sin((float) (Math.PI + angle));
        double extraZ = radius * Mth.cos(angle);
        BlockPos radialPos = BlockPos.containing(dinosaur.xo + extraX, 0, dinosaur.zo + extraZ);
        BlockPos ground = dinosaur.level().getHeightmapPos(Heightmap.Types.WORLD_SURFACE, radialPos);
        int distFromGround = (int) dinosaur.yo - ground.getY();
        BlockPos newPos = radialPos.above(distFromGround > 16 ? (int) Math.min(Revival.CONFIG_OPTIONS.flyingTargetMaxHeight, dinosaur.yo + dinosaur.getRandom().nextInt(16) - 8) : (int) dinosaur.yo + dinosaur.getRandom().nextInt(16) + 1);
        if (!isTargetBlocked(dinosaur, newPos.getCenter()) && dinosaur.distanceToSqr(newPos.getCenter()) > 6) {
            return newPos;
        }
        return null;
    }

    public static boolean isTargetBlocked(Entity entity, Vec3 target) {
        if (target != null) {
            BlockHitResult rayTrace = entity.level().clip(new ClipContext(entity.position(), target, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity));
            if (rayTrace != null && rayTrace.getLocation() != null) {
                BlockPos sidePos = rayTrace.getBlockPos();
                BlockPos pos = BlockPos.containing(rayTrace.getLocation());
                return !entity.level().isEmptyBlock(pos) || !entity.level().isEmptyBlock(sidePos);
            }
        }
        return false;
    }

    @Nullable
    public BlockPos generateAirTarget(){
        BlockPos pos = null;
        for (int i = 0; i < 10; i++) {
            pos = getBlockInView(this);
            if (pos != null && this.level().getBlockState(pos).isAir() && !isTargetBlocked(this, pos.getCenter())) {
                return pos;
            }
        }
        return pos;
    }

    @Override
    public Animation[] getAnimations() {
        return new Animation[]{SPEAK_ANIMATION, ATTACK_ANIMATION, TAKEOFF_ANIMATION};
    }

    public boolean hasTakeoffAnimation(){
        return false;
    }

    public int getTakeoffTick() {
        return TAKEOFF_ANIMATION.getDuration() - 1;
    }
}
