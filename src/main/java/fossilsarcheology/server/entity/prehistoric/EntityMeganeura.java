package fossilsarcheology.server.entity.prehistoric;

import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.mixin.MoveControlAccessor;
import fossilsarcheology.server.entity.ai.*;
import fossilsarcheology.server.util.BlockStateUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.Optional;
import java.util.function.Predicate;

public class EntityMeganeura extends EntityPrehistoricSwimming {

    protected static final EntityDataAccessor<Optional<BlockPos>> ATTACHED_BLOCK_POS = SynchedEntityData.defineId(EntityMeganeura.class, EntityDataSerializers.OPTIONAL_BLOCK_POS);
    protected static final EntityDataAccessor<Direction> ATTACHED_FACE = SynchedEntityData.defineId(EntityMeganeura.class, EntityDataSerializers.DIRECTION);
    private int attachCooldown = 0;
    private int attachTicks = 0;

    public EntityMeganeura(EntityType<EntityMeganeura> entityType, Level world) {
        super(entityType, world, PrehistoricEntityType.MEGANEURA, 1, 2, 4, 18, 0.15, 0.2, 0, 4);
        this.setActualSize(2.2F, 1.95F);
        minSize = 0.15F;
        maxSize = 0.3F;
        teenAge = 4;
        pediaScale = 45;
    }

    public static BlockPos getPositionRelativetoGround(Entity entity, Level world, double x, double z, RandomSource rand) {
        BlockPos pos = BlockPos.containing(x, entity.yo, z);
        while (world.isEmptyBlock(pos.below()) && pos.getY() > 0) {
            pos = pos.below();
        }
        return pos.above(2 + rand.nextInt(3));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ATTACHED_FACE, Direction.DOWN);
        builder.define(ATTACHED_BLOCK_POS, Optional.empty());
    }

    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.entityData.set(ATTACHED_FACE, Direction.from3DDataValue(compound.getByte("AttachFace")));
        this.attachCooldown = compound.getInt("AttachCooldown");
        this.attachTicks = compound.getInt("AttachTicks");
        if (compound.contains("APX")) {
            int i = compound.getInt("APX");
            int j = compound.getInt("APY");
            int k = compound.getInt("APZ");
            this.entityData.set(ATTACHED_BLOCK_POS, Optional.of(new BlockPos(i, j, k)));
        } else {
            this.entityData.set(ATTACHED_BLOCK_POS, Optional.empty());
        }
    }

    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putByte("AttachFace", (byte) this.entityData.get(ATTACHED_FACE).get3DDataValue());
        BlockPos blockpos = this.getAttachmentPos();
        compound.putInt("AttachCooldown", attachCooldown);
        compound.putInt("AttachTicks", attachTicks);
        if (blockpos != null) {
            compound.putInt("APX", blockpos.getX());
            compound.putInt("APY", blockpos.getY());
            compound.putInt("APZ", blockpos.getZ());
        }
    }

    public Direction getAttachmentFacing() {
        return this.entityData.get(ATTACHED_FACE);
    }

    @Nullable
    public BlockPos getAttachmentPos() {
        return (BlockPos) ((Optional) this.entityData.get(ATTACHED_BLOCK_POS)).orElse(null);
    }

    public void setAttachmentPos(@Nullable BlockPos pos) {
        this.entityData.set(ATTACHED_BLOCK_POS, Optional.ofNullable(pos));
    }

    @Override
    public void push(Entity entity) {
    }

    @Override
    public boolean hurt(DamageSource dmg, float i) {
        if (dmg == this.damageSources().inWall()) {
            return false;
        }
        this.attachTicks = 0;
        attachCooldown = 1000 + random.nextInt(1500);
        this.entityData.set(ATTACHED_FACE, Direction.DOWN);
        this.setAttachmentPos(null);
        return super.hurt(dmg, i);
    }

    @Nullable
    protected ResourceKey<LootTable> getDefaultLootTable() {
        return ResourceKey.create(Registries.LOOT_TABLE, PrehistoricEntityType.BONELESS_LOOT);
    }

    public void registerGoals() {
        this.goalSelector.addGoal(0, new DinoAIFindWaterTarget(this, 10, true));
        this.goalSelector.addGoal(1, new MeganeuraAIGetInWater(this, 1.0D));
        this.goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(3, new DinoAIEatFeedersAndBlocks(this));
        this.targetSelector.addGoal(0, new DinoAIEatItems(this));
        this.goalSelector.addGoal(4, new MeganeuraAIFollowOwner(this, 1.0D, 10.0F, 2.0F));
        this.goalSelector.addGoal(3, new AIWander());
        this.goalSelector.addGoal(5, new DinoMeleeAttackAI(this, 1.5D, false));
        this.goalSelector.addGoal(6, new DinoAILeapAtTarget(this));
        this.goalSelector.addGoal(8, new DinoAIWatchClosest(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new DinoAILookIdle(this));
        this.targetSelector.addGoal(1, new DinoAIOwnerHurtByTarget(this));
        this.targetSelector.addGoal(2, new DinoAIOwnerHurtTarget(this));
        this.targetSelector.addGoal(3, new DinoAIHurtByTarget(this));
        this.targetSelector.addGoal(4, new DinoAIHunt(this, LivingEntity.class, true, (Predicate<Entity>) entity -> entity instanceof LivingEntity));
        this.navigation.getNodeEvaluator().setCanFloat(true);
    }

    @Override
    public void tick() {
        super.tick();
        boolean flying = isFlying();
        if (attachCooldown > 0) {
            attachCooldown--;
        }
        boolean flag = true;
        if (this.getAttachmentPos() == null) {
            attachTicks = 0;
            if(minorHorizontalCollision && attachCooldown == 0 && !onGround()){
                attachCooldown = 5;
                Vec3 vec3d = this.getEyePosition(0);
                Vec3 vec3d1 = this.getLookAngle();
                Vec3 vec3d2 = vec3d.add(vec3d1.x * 1, vec3d1.y * 1, vec3d1.z * 1);
                BlockHitResult rayTrace = this.level().clip(new ClipContext(vec3d, vec3d2, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
                if (rayTrace != null && rayTrace.getLocation() != null) {
                    BlockPos sidePos = rayTrace.getBlockPos();
                    if(!level().getBlockState(sidePos).getCollisionShape(level(), sidePos).getFaceShape(rayTrace.getDirection()).isEmpty()){
                        this.setAttachmentPos(sidePos);
                        this.entityData.set(ATTACHED_FACE, rayTrace.getDirection().getOpposite());
                        this.setDeltaMovement(0, 0, 0);
                    }
                }
            }
        } else if(flag){
            BlockPos pos = this.getAttachmentPos();
            double dist = distanceToSqr(pos.getCenter());
            if (!level().getBlockState(pos).getCollisionShape(level(), pos).getFaceShape(this.getAttachmentFacing()).isEmpty()) {
                attachTicks++;
                attachCooldown = 150;
                this.yBodyRot = 180.0F;
                this.yBodyRotO = 180.0F;
                this.setYRot(180.0F);
                this.yRotO = 180.0F;
                this.setYHeadRot(180.0F);
                this.yHeadRotO = 180.0F;
                ((MoveControlAccessor) this.moveControl).setOperation(MoveControl.Operation.WAIT);
                this.setDeltaMovement(0, 0, 0);
            } else {
                this.attachTicks = 0;
                this.entityData.set(ATTACHED_FACE, Direction.DOWN);
                this.setAttachmentPos(null);
            }
        }
        if(attachTicks > 1150 && random.nextInt(123) == 0 || this.getAttachmentPos() != null && this.getTarget() != null){
            this.attachTicks = 0;
            attachCooldown = 1000 + random.nextInt(1500);
            this.entityData.set(ATTACHED_FACE, Direction.DOWN);
            this.setAttachmentPos(null);
        }

        if (flying && flyProgress < 20.0F) {
            flyProgress += 0.5F;
            if (sitProgress != 0)
                sitProgress = sleepProgress = 0F;
        } else if (!flying && flyProgress > 0.0F) {
            flyProgress -= 0.5F;
            if (sitProgress != 0)
                sitProgress = sleepProgress = 0F;
        }
        if (!this.isMovementBlockedSoft() && !this.useSwimAI() && this.getAttachmentPos() == null) {
            this.addDeltaMovement(new Vec3(0, 0.08, 0));
        } else if (!this.isBaby()) {
            ((MoveControlAccessor) this.moveControl).setOperation(MoveControl.Operation.WAIT);
        }
        if (flying && this.tickCount % 20 == 0 && !level().isClientSide && !this.isBaby()  && this.getAttachmentPos() == null) {
            this.playSound(FASoundRegistry.MEGANEURA_FLY, this.getSoundVolume(), 1);
        }
        if (this.getAnimation() == ATTACK_ANIMATION && this.getAnimationTick() == 9 && this.getTarget() != null && this.canReachPrey()) {
            doAttack();
        }
    }

    private boolean isFlying() {
        return !this.onGround() && !this.isMovementBlockedSoft();
    }

    protected void switchNavigator(boolean onLand) {
        if (onLand) {
            this.moveControl = new FlightMoveHelper(this);
            this.navigation = new FlyingPathNavigation(this, level());
            this.isLandNavigator = true;
        } else {
            this.moveControl = new EntityPrehistoricSwimming.SwimmingMoveHelper();
            this.navigation = new WaterBoundPathNavigation(this, level());
            this.isLandNavigator = false;
        }
    }

    public boolean isSleeping() {
        return false;
    }

    @Override
    public String getTexture() {
        String gender = this.isBaby() ? "_baby" : this.getGender() == 0 ? "_female" : "_male";
        if (this.isSkeleton()) {
            return "fossil:textures/model/" + type.toString().toLowerCase() + "_0/" + type.toString().toLowerCase() + "_skeleton.png";
        }
        return "fossil:textures/model/" + type.toString().toLowerCase() + "_0/" + type.toString().toLowerCase() + gender + ".png";
    }

    protected boolean useSwimAI() {
        return this.isBaby();
    }

    @Override
    public int getAdultAge() {
        return 9;
    }

    @Override
    public void setSpawnValues() {

    }

    @Override
    protected void checkFallDamage(double y, boolean onGround, BlockState state, BlockPos pos) {
    }

    @Override
    public PrehistoricEntityTypeAI.Activity aiActivityType() {

        return PrehistoricEntityTypeAI.Activity.DIURINAL;
    }

    @Override
    public PrehistoricEntityTypeAI.Attacking aiAttackType() {

        return PrehistoricEntityTypeAI.Attacking.BASIC;
    }

    @Override
    public PrehistoricEntityTypeAI.Climbing aiClimbType() {

        return PrehistoricEntityTypeAI.Climbing.NONE;
    }

    @Override
    public PrehistoricEntityTypeAI.Following aiFollowType() {

        return PrehistoricEntityTypeAI.Following.AGRESSIVE;
    }

    @Override
    public PrehistoricEntityTypeAI.Jumping aiJumpType() {

        return PrehistoricEntityTypeAI.Jumping.BASIC;
    }

    @Override
    public PrehistoricEntityTypeAI.Response aiResponseType() {

        return PrehistoricEntityTypeAI.Response.SCARED;
    }

    @Override
    public PrehistoricEntityTypeAI.Stalking aiStalkType() {

        return PrehistoricEntityTypeAI.Stalking.NONE;
    }

    @Override
    public PrehistoricEntityTypeAI.Taming aiTameType() {

        return PrehistoricEntityTypeAI.Taming.FEEDING;
    }

    @Override
    public PrehistoricEntityTypeAI.Untaming aiUntameType() {

        return PrehistoricEntityTypeAI.Untaming.ATTACK;
    }

    @Override
    public PrehistoricEntityTypeAI.Moving aiMovingType() {

        return PrehistoricEntityTypeAI.Moving.FLIGHT;
    }

    @Override
    public PrehistoricEntityTypeAI.WaterAbility aiWaterAbilityType() {

        return PrehistoricEntityTypeAI.WaterAbility.IGNOREANDFISH;
    }

    @Override
    public double swimSpeed() {
        return 0.25D;
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        if (this.getAnimation() == NO_ANIMATION) {
            this.setAnimation(ATTACK_ANIMATION);
        }
        return false;
    }

    @Override
    public boolean doesFlock() {
        return false;
    }

    @Override
    public Item getOrderItem() {
        return Items.ARROW;
    }

    @Override
    public float getMaleSize() {
        return 0.8F;
    }

    @Override
    public int getMaxHunger() {
        return 45;
    }

    @Override
    public boolean canBeRidden() {
        return false;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return FASoundRegistry.MEGANEURA_LIVING;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return FASoundRegistry.MEGANEURA_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return FASoundRegistry.MEGANEURA_DEATH;
    }

    protected float getSoundVolume() {
        return 0.5F;
    }

    public boolean isDirectPathBetweenPoints(Vec3 target) {
        BlockHitResult rayTrace = level().clip(new ClipContext(this.position().add(0, -0.25, 0), target, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
        if (rayTrace != null && rayTrace.getLocation() != null) {
            BlockPos sidePos = rayTrace.getBlockPos();
            BlockPos pos = BlockPos.containing(rayTrace.getLocation());
            if (!level().isEmptyBlock(pos) || !level().isEmptyBlock(sidePos)) {
                return true;
            } else {
                return rayTrace.getType() != HitResult.Type.MISS;
            }
        }
        return true;
    }

    class FlightMoveHelper extends MoveControl {
        public FlightMoveHelper(EntityMeganeura meganura) {
            super(meganura);
            this.speedModifier = 3F;
        }
        
        public void tick() {
            if (this.operation == Operation.MOVE_TO) {
                if (EntityMeganeura.this.horizontalCollision) {
                    EntityMeganeura.this.setYRot(EntityMeganeura.this.getYRot() + 180.0F);
                    this.speedModifier = 0.1F;
                    BlockPos target = EntityMeganeura.getPositionRelativetoGround(EntityMeganeura.this, EntityMeganeura.this.level(), EntityMeganeura.this.xo + EntityMeganeura.this.random.nextInt(15) - 7, EntityMeganeura.this.zo + EntityMeganeura.this.random.nextInt(15) - 7, EntityMeganeura.this.random);
                    this.wantedX = target.getX();
                    this.wantedY = target.getY();
                    this.wantedZ = target.getZ();
                }
                double d0 = this.wantedX - EntityMeganeura.this.xo;
                double d1 = this.wantedY - EntityMeganeura.this.yo;
                double d2 = this.wantedZ - EntityMeganeura.this.zo;
                double d3 = d0 * d0 + d1 * d1 + d2 * d2;
                d3 = Mth.sqrt((float) d3);

                if (d3 < EntityMeganeura.this.getAttackBoundingBox().getSize()) {
                    this.operation = Operation.WAIT;
                    EntityMeganeura.this.setDeltaMovement(EntityMeganeura.this.getDeltaMovement().multiply(0.5, 0.5, 0.5));
                } else {
                    EntityMeganeura.this.addDeltaMovement(new Vec3(
                        d0 / d3 * 0.1D * this.speedModifier,
                        d1 / d3 * 0.1D * this.speedModifier,
                        d2 / d3 * 0.1D * this.speedModifier
                    ));

                    if (EntityMeganeura.this.getTarget() == null) {
                        EntityMeganeura.this.setYRot(-((float) Mth.atan2(EntityMeganeura.this.getDeltaMovement().x, EntityMeganeura.this.getDeltaMovement().z)) * (180F / (float) Math.PI));
                        EntityMeganeura.this.yBodyRot = EntityMeganeura.this.getYRot();
                    } else {
                        double d4 = EntityMeganeura.this.getTarget().xo - EntityMeganeura.this.xo;
                        double d5 = EntityMeganeura.this.getTarget().zo - EntityMeganeura.this.zo;
                        EntityMeganeura.this.setYRot(-((float) Mth.atan2(d4, d5)) * (180F / (float) Math.PI));
                        EntityMeganeura.this.yBodyRot = EntityMeganeura.this.getYRot();
                    }
                }
            }
        }
    }

    class AIWander extends Goal {
        BlockPos target;
        boolean isGoingToAttach = false;

        public AIWander() {
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        public boolean canUse() {
            if(EntityMeganeura.this.attachCooldown == 0){
                for(int i = 0; i < 15; i++){
                    BlockPos randomPos = new BlockPos(EntityMeganeura.this.blockPosition()).offset(random.nextInt(16) - 8, random.nextInt(10) - 5, random.nextInt(16) - 8);
                    if(!level().isEmptyBlock(randomPos)){
                        BlockHitResult rayTrace = level().clip(new ClipContext(EntityMeganeura.this.position().add(0, 0.25, 0), randomPos.getCenter().add(0.5, 0.5, 0.5), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, EntityMeganeura.this));
                        if (rayTrace != null && rayTrace.getLocation() != null) {
                            if(!BlockStateUtils.isSideSolid(level(), rayTrace.getBlockPos(), rayTrace.getDirection())){
                                target = rayTrace.getBlockPos();
                                isGoingToAttach = true;
                            }
                        }
                    }
                }
            }
            target = EntityMeganeura.getPositionRelativetoGround(EntityMeganeura.this, EntityMeganeura.this.level(), EntityMeganeura.this.xo + EntityMeganeura.this.random.nextInt(16) - 8, EntityMeganeura.this.zo + EntityMeganeura.this.random.nextInt(16) - 8, EntityMeganeura.this.random);
            return !EntityMeganeura.this.useSwimAI() && !EntityMeganeura.this.isInSittingPose() && EntityMeganeura.this.isDirectPathBetweenPoints((target.getCenter()).add(0.5D, 0.5D, 0.5D)) && EntityMeganeura.this.random.nextInt(4) == 0 && EntityMeganeura.this.getAttachmentPos() == null;
        }

        public boolean canContinueToUse() {
            return false;
        }

        public void tick() {
            if (!EntityMeganeura.this.isDirectPathBetweenPoints(target.getCenter())) {
                target = EntityMeganeura.getPositionRelativetoGround(EntityMeganeura.this, EntityMeganeura.this.level(), EntityMeganeura.this.xo + EntityMeganeura.this.random.nextInt(15) - 7, EntityMeganeura.this.zo + EntityMeganeura.this.random.nextInt(15) - 7, EntityMeganeura.this.random);
            }
            if (EntityMeganeura.this.level().isEmptyBlock(target) || isGoingToAttach) {
                if (!EntityMeganeura.this.isFlying()) {
                    EntityMeganeura.this.switchNavigator(false);
                }
                EntityMeganeura.this.moveControl.setWantedPosition((double) target.getX() + 0.5D, (double) target.getY() + 0.5D, (double) target.getZ() + 0.5D, 0.25D);
                if (EntityMeganeura.this.getTarget() == null) {
                    EntityMeganeura.this.getLookControl().setLookAt((double) target.getX() + 0.5D, (double) target.getY() + 0.5D, (double) target.getZ() + 0.5D, 180.0F, 20.0F);

                }
            }
        }
    }

}
