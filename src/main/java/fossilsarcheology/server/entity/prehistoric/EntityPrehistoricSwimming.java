package fossilsarcheology.server.entity.prehistoric;

import com.github.alexthe666.citadel.animation.Animation;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.ai.LargeSwimNodeProcessor;
import fossilsarcheology.server.entity.ai.PathNavigateAmphibious;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.PathFinder;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public abstract class EntityPrehistoricSwimming extends EntityPrehistoric {
    protected static final EntityDataAccessor<Boolean> IS_BREACHING = SynchedEntityData.defineId(EntityPrehistoricSwimming.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Float> BREACHING_PITCH = SynchedEntityData.defineId(EntityPrehistoricSwimming.class, EntityDataSerializers.FLOAT);
    private static final int MAX_TIME_ON_LAND = 1000;
    private static final int MAX_TIME_IN_WATER = 1000;
    public boolean movesOnLand;
    public Animation FISH_ANIMATION;
    public float onLandProgress;
    public int timeInWater = 0;
    public int timeOnLand = 0;
    public float flyProgress;
    public float prevBreachPitch;
    protected boolean isAmphibious = false;
    protected boolean isLandNavigator;
    protected int breachCooldown = 0;
    protected boolean isGoingDownAfterBreach = false;
    protected float jumpX;
    protected float jumpY;
    protected float jumpZ;

    public EntityPrehistoricSwimming(Level world, PrehistoricEntityType type, double baseDamage, double maxDamage, double baseHealth, double maxHealth, double baseSpeed, double maxSpeed, double baseArmor, double maxArmor) {
        this(FAEntityRegistry.getType("" + type.resourceName), world, type, baseDamage, maxDamage, baseHealth, maxHealth, baseSpeed, maxSpeed, baseArmor, maxArmor);
    }

    public EntityPrehistoricSwimming(EntityType<? extends EntityPrehistoricSwimming> entityType, Level world, PrehistoricEntityType type, double baseDamage, double maxDamage, double baseHealth, double maxHealth, double baseSpeed, double maxSpeed, double baseArmor, double maxArmor) {
        super(entityType, world, type, baseDamage, maxDamage, baseHealth, maxHealth, baseSpeed, maxSpeed, baseArmor, maxArmor);
        this.switchNavigator(true);
        this.hasBabyTexture = false;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(IS_BREACHING, false);
        builder.define(BREACHING_PITCH, 0f);
    }

    public boolean doesBreachAttack() {
        return false;
    }

    public boolean isBreaching() {
        return this.entityData.get(IS_BREACHING);
    }

    public void setBreaching(boolean breaching) {
        this.entityData.set(IS_BREACHING, breaching);
    }

    public float getBreachPitch() {
        return this.entityData.get(BREACHING_PITCH);
    }

    public void setBreachPitch(float pitch) {
        this.entityData.set(BREACHING_PITCH, pitch);
    }

    public void incrementBreachPitch(float pitch) {
        entityData.set(BREACHING_PITCH, getBreachPitch() + pitch);
    }

    public void decrementBreachPitch(float pitch) {
        entityData.set(BREACHING_PITCH, getBreachPitch() - pitch);
    }

    protected void switchNavigator(boolean onLand) {
        if (onLand) {
            this.moveControl = new MoveControl(this);
            this.navigation = new PathNavigateAmphibious(this, level());
            this.isLandNavigator = true;
        } else {
            this.moveControl = new EntityPrehistoricSwimming.SwimmingMoveHelper();
            this.navigation = new EntityPrehistoricSwimming.PathNavigateLargeSwimmer(this, level());
            this.isLandNavigator = false;
        }
    }

    public boolean shouldLeaveWater() {
        return isAmphibious && this.timeInWater > MAX_TIME_IN_WATER && timeOnLand < MAX_TIME_ON_LAND;
    }

    public boolean shouldEnterWater() {
        if (!isAmphibious) {
            return true;
        }
        return this.timeInWater == 0 && timeOnLand > MAX_TIME_ON_LAND;
    }

    protected double getStrongAttackPower() {
        return this.getAttributeValue(Attributes.ATTACK_DAMAGE) * 2;
    }

    public static AttributeSupplier.Builder createPrehistoricSwimmingAttribute() {
        return EntityPrehistoric.createPrehistoricEntityAttributes()
            .add(Attributes.MOVEMENT_SPEED, 0.25);
    }

    public abstract double swimSpeed();

    private double getScaledSwimSpeed() {
        return getAgeScale() / maxSize * swimSpeed();
    }

    @Override
    protected MovementEmission getMovementEmission() {
        return MovementEmission.NONE;
    }

    @Override
    public boolean onClimbable() {
        return false;
    }

    public void destroyBoat(Entity sailor) {
        if (sailor.getVehicle() != null && sailor.getVehicle() instanceof Boat boat && !level().isClientSide) {
            boat.discard();
            if (this.level().getGameRules().getBoolean(GameRules.RULE_DOENTITYDROPS)) {
                for (int i = 0; i < 3; ++i) {
                    boat.spawnAtLocation(new ItemStack(boat.getVariant().getPlanks(), 1), 0.0F);
                }
                for (int j = 0; j < 2; ++j) {
                    boat.spawnAtLocation(new ItemStack(Items.STICK, 1), 0.0F);
                }
            }
        }
    }

    @Override
    public void baseTick() {
        super.baseTick();
        prevBreachPitch = this.getBreachPitch();

        if (breachCooldown > 0) {
            breachCooldown--;
        }

        if (this.doesBreachAttack()) {
            if (this.getTarget() != null) {
                if (canReachPrey()) {
                    if (this.isBreaching()) {
                        isGoingDownAfterBreach = true;
                        this.setBreaching(false);
                    }
                }
                if (!isEntitySubmerged(this.getTarget()) && this.getTarget().isInWater() && this.isInWater() && !this.getTarget().isPassengerOfSameVehicle(this) && breachCooldown == 0) {
                    this.setBreaching(true);
                    isGoingDownAfterBreach = false;
                    breachCooldown = 120;
                    jumpX = (float) this.getTarget().xo;
                    jumpY = (float) this.getTarget().yo + 1F;
                    jumpZ = (float) this.getTarget().zo;
                }
                if (isEntitySubmerged(this.getTarget()) || !this.getTarget().isInWater()) {
                    this.setBreaching(false);
                    isGoingDownAfterBreach = false;
                }
                if (this.isBreaching() && !isGoingDownAfterBreach) {
                    double targetX = jumpX - xo;
                    double targetY = jumpY - yo;
                    double targetZ = jumpZ - zo;
                    double motionX = this.getDeltaMovement().x,
                           motionY = this.getDeltaMovement().y,
                           motionZ = this.getDeltaMovement().z;
                    motionX += (Math.signum(targetX) * 0.5D - motionX) * 0.100000000372529 * 2D;
                    motionY += (Math.signum(targetY) * 0.5D - motionY) * 0.100000000372529 * 5D;// 0.10000000149011612D
                    motionZ += (Math.signum(targetZ) * 0.5D - motionZ) * 0.100000000372529 * 2D; // 0.10000000149011612D
                    float angle = (float) (Math.atan2(motionZ, motionX) * 180.0D / Math.PI) - 90.0F;
                    this.setDeltaMovement(motionX, motionY, motionZ);
                    float rotation = Mth.wrapDegrees(angle - getYRot());
                    setZza(0.5F);
                    this.setYRot(this.getYRot() + rotation);
                    double dist = Math.sqrt(this.distanceToSqr(jumpX, jumpY, jumpZ));
                    if (dist < 2.5D) {
                        this.setBreaching(false);
                        isGoingDownAfterBreach = true;
                    }
                }
                if (!isEntitySubmerged(this.getTarget()) && !this.getTarget().isInWater()) {
                    this.setTarget(null);
                }
            }
            if (this.isInWater()) {
                isGoingDownAfterBreach = false;
            }
            if ((!onGround() || !isInWater())) {
                double ydist = this.yOld - this.yo;//down 0.4 up -0.4
                float BreachDist = (float) ((Math.abs(this.getDeltaMovement().x) + Math.abs(this.getDeltaMovement().z)) * 2F);
                this.incrementBreachPitch((float) (ydist) * 15);

                this.setBreachPitch(Mth.clamp(this.getBreachPitch(), -60, 60));
                float plateau = 0;
                if (this.getBreachPitch() > plateau) {
                    this.decrementBreachPitch(1);
                } else if (this.getBreachPitch() < -plateau) {
                    this.incrementBreachPitch(1);
                }
            } else {
                this.setBreachPitch(0);
            }
        }
        if (this.useSwimAI() && this.isLandNavigator && !this.level().isClientSide) {
            switchNavigator(false);
        }
        if (!this.useSwimAI() && !this.isLandNavigator && !this.level().isClientSide) {
            switchNavigator(true);
        }
        this.yBodyRot = this.getYRot();
        if ((this.isInSittingPose() || this.isSleeping()) && this.isInWater()) {
            this.setInSittingPose(false);
            this.setSleeping(false);
        }
        if (this.getRidingPlayer() != null && this.isInWater()) {
            if (this.getRidingPlayer().getXRot() > 45) {
                this.setDeltaMovement(this.getDeltaMovement().subtract(0, 0.2 * swimSpeed(), 0));
            }
            if (this.getRidingPlayer().getXRot() < -45) {
                this.setDeltaMovement(this.getDeltaMovement().add(0, 0.2 * swimSpeed(), 0));
            }
        }
        if (this.isInWaterMaterial()) {
            this.timeInWater++;
            this.timeOnLand = 0;
        }
        if (this.onGround() && !this.isInWaterMaterial()) {
            this.timeInWater = 0;
            this.timeOnLand++;
        }
    }

    /*@Override
    public boolean isOverWater() {
        return this.world.handleMaterialAcceleration(this.getAttackBoundingBox().grow(0.0D, -50.0D, 0.0D).shrink(0.001D), Material.WATER, this);
    }*/

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("TimeOnLand", this.timeOnLand);
        compound.putInt("TimeInWater", this.timeInWater);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.timeOnLand = compound.getInt("TimeOnLand");
        this.timeInWater = compound.getInt("TimeInWater");

    }

    protected boolean useSwimAI() {
        return this.isInWater() || this.level().getBlockState(this.getBlockPosBelowThatAffectsMyMovement()).getFluidState().is(FluidTags.WATER);
    }

    @Override
    public boolean isInWater() {
        return super.isInWater() || this.isInWaterMaterial() || this.getInBlockState().is(BlockTags.CORALS);
    }

    @Override
    public @Nullable LivingEntity getControllingPassenger() {
        if (this.type.isVivariousAquatic()) {
            if (this.isInWater())
                return super.getControllingPassenger();
            else
                return null;
        }

        return super.getControllingPassenger();
    }

    public boolean isEntitySubmerged(LivingEntity entity){
        return level().getBlockState(entity.blockPosition().above()).getFluidState().is(FluidTags.WATER);
    }

    @Override
    public void travel(Vec3 vec) {
        double strafe = vec.x,
              vertical = vec.y,
              forward = vec.z;

        float f4;
        if (this.isInSittingPose() || !this.isAmphibious && !this.isInWaterMaterial()) {
            super.travel(Vec3.ZERO);
            return;
        }
        if (this.hasControllingPassenger()) {
            LivingEntity controller = (LivingEntity) this.getControllingPassenger();
            if (controller != null) {
                strafe = controller.xxa * 0.5F;
                forward = controller.zza;
                if (forward <= 0.0F) {
                    forward *= 0.25F;
                }
                this.fallDistance = 0;
                if (this.isInWater()) {
                    forward = controller.zza * 0.25F;
                    strafe = controller.xxa * 0.125F;
                    this.moveRelative(1F, new Vec3(strafe, vertical, forward));
                    f4 = 0.01F;
                    double d0 = this.getScaledSwimSpeed() * 0.5F;
                    if (!this.onGround()) {
                        d0 *= 0.5F;
                    }
                    if (d0 > 0.0F) {
                        f4 += (0.54600006F - f4) * d0 / 3.0F;
                    }
                    this.move(MoverType.SELF, this.getDeltaMovement());
                    this.setDeltaMovement(this.getDeltaMovement().multiply(
                        f4 * 0.900000011920929D,
                        f4 * 0.900000011920929D,
                        f4 * 0.900000011920929D
                    ));
                    this.addDeltaMovement(new Vec3(0, 0.01185, 0));
                } else {
                    forward = controller.zza * 0.25F;
                    strafe = controller.xxa * 0.125F;

                    this.setSpeed(1);
                    super.travel(new Vec3(strafe, vertical, forward));
                    return;
                }
                this.setSpeed(1);
                super.travel(new Vec3(strafe, vertical = 0, forward));
                this.oAttackAnim = this.attackAnim;
                double deltaX = this.xo - this.xOld;
                double deltaZ = this.zo - this.zOld;
                double deltaY = this.yo - this.yOld;
                double delta = Math.sqrt(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ) * 4.0F;
                if (delta > 1.0F) {
                    delta = 1.0F;
                }
                this.attackAnim += (delta - this.attackAnim) * 0.4F;
                this.swingTime += this.attackAnim;
                return;
            }
        }
        if (!this.level().isClientSide()) {
            if (this.isInWater()) {
                this.moveRelative(0.1F, new Vec3(strafe * (float) swimSpeed(), vertical * (float) swimSpeed(), forward * (float) swimSpeed()));
                f4 = 0.8F;
                float speedModifier = (float) this.getAttributeValue(Attributes.WATER_MOVEMENT_EFFICIENCY);
                if (speedModifier > 3.0F) {
                    speedModifier = 3.0F;
                }
                if (!this.onGround()) {
                    speedModifier *= 0.15F;
                }
                if (speedModifier > 0.0F) {
                    f4 += (0.54600006F - f4) * speedModifier / 3.0F;
                }
                this.move(MoverType.SELF, this.getDeltaMovement());
                this.setDeltaMovement(this.getDeltaMovement().multiply(
                    f4 * 0.9,
                    f4 * 0.9,
                    f4 * 0.9
                ));
            } else {
                super.travel(new Vec3(strafe, vertical, forward));
            }
        }
        this.oAttackAnim = this.attackAnim;
        double deltaX = this.xo - this.xOld;
        double deltaZ = this.zo - this.zOld;
        double deltaY = this.yo - this.yOld;
        double delta = Math.sqrt(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ) * 4.0F;
        if (delta > 1.0F) {
            delta = 1.0F;
        }
        this.attackAnim += (delta - this.attackAnim) * 0.4F;
        this.swingTime += this.attackAnim;
    }

    @Override
    public Vec3 position() {
        return new Vec3(this.xo, this.yo + 0.5D, this.zo);
    }

    @Override
    public void tick() {
        int i = this.getAirSupply();
        super.tick();
        if (!canBreathOnLand()) {
            if (this.isAlive() && !this.isInWater()) {
                --i;
                this.setAirSupply(i);

                if (this.getAirSupply() == -40) {
                    this.setAirSupply(0);
                    this.hurt(this.damageSources().drown(), 2.0F);
                }
            } else {
                this.setAirSupply(500);
            }
        }
    }

    public boolean canBreathOnLand() {
        return true;
    }

    public boolean canDinoHunt(Entity target, boolean hunger) {
        if (doesBreachAttack() && target.isInWater()) {
            return super.canDinoHunt(target, hunger);
        }
        return super.canDinoHunt(target, hunger) && (target.isInWater() || canHuntMobsOnLand());
    }

    public boolean canHuntMobsOnLand() {
        return true;
    }

    class PathNavigateLargeSwimmer extends WaterBoundPathNavigation {

        public PathNavigateLargeSwimmer(Mob MobIn, Level worldIn) {
            super(MobIn, worldIn);
        }

        @Override
        protected PathFinder createPathFinder(int maxVisitedNodes) {
            this.nodeEvaluator = new LargeSwimNodeProcessor();
            this.nodeEvaluator.setCanPassDoors(true);
            this.nodeEvaluator.setCanFloat(true);
            return new PathFinder(this.nodeEvaluator, maxVisitedNodes);
        }

        @Override
        protected Vec3 getTempMobPos() {
            return new Vec3(this.mob.xo, this.mob.yo + 0.49F, this.mob.zo);
        }

        @Override
        protected boolean canUpdatePath() {
            return this.mob.isInWater();
        }

        @Override
        protected boolean canMoveDirectly(Vec3 posVec31, Vec3 posVec32) {
            HitResult raytraceresult = this.level.clip(new ClipContext(posVec31, new Vec3(posVec32.x, posVec32.y + 0.49F, posVec32.z), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.mob));
            return raytraceresult == null || raytraceresult.getType() == HitResult.Type.MISS;
        }
    }

    class SwimmingMoveHelper extends MoveControl {
        private final EntityPrehistoricSwimming dinosaur = EntityPrehistoricSwimming.this;

        public SwimmingMoveHelper() {
            super(EntityPrehistoricSwimming.this);
        }

        @Override
        public void tick() {
            if (this.operation == Operation.MOVE_TO && !this.dinosaur.hasControllingPassenger()) {
                double distanceX = this.wantedX - this.dinosaur.xo;
                double distanceY = this.wantedY - this.dinosaur.yo;
                double distanceZ = this.wantedZ - this.dinosaur.zo;
                double distance = Math.abs(distanceX * distanceX + distanceY * distanceY + distanceZ * distanceZ);
                distance = Math.sqrt(distance);
                distanceY /= distance;
                float angle = (float) (Math.atan2(distanceZ, distanceX) * 180.0D / Math.PI) - 90.0F;
                float maxChange = this.dinosaur.getMaxTurnDistancePerTick();
                if (distance > 0.2F) {
                    this.dinosaur.setYRot(this.rotlerp(this.dinosaur.getYRot(), angle, maxChange));
                }
                this.dinosaur.setSpeed(0.65F);
                this.dinosaur.addDeltaMovement(new Vec3(0, (double) this.dinosaur.getSpeed() * distanceY * 0.1D, 0));
            } else if (this.operation == Operation.JUMPING) {
                this.mob.setSpeed((float) (this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED)));
                if (this.mob.onGround()) {
                    this.operation = Operation.WAIT;
                }
            } else {
                this.dinosaur.setSpeed(0.0F);
            }
        }
    }
}
