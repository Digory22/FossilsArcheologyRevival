package fossilsarcheology.server.entity;

import fossilsarcheology.Revival;
import fossilsarcheology.client.fabric.ChainBuffer;
import fossilsarcheology.server.entity.ai.FishAIFindWaterTarget;
import fossilsarcheology.server.entity.prehistoric.EntityNautilus;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import fossilsarcheology.server.item.FAItemRegistry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public abstract class EntityFishBase extends TamableAnimal {
    public final PrehistoricEntityType selfType;
    public BlockPos currentTarget;
    @Environment(EnvType.CLIENT)
    public ChainBuffer chainBuffer;
    private boolean turnedToItem = false;
    private int absoluteEggCooldown = 0;

    public EntityFishBase(Level world, PrehistoricEntityType selfType) {
        super((EntityType<? extends TamableAnimal>) FAEntityRegistry.getTypeFromClass(selfType.getEntity()).getFirst(), world);
        this.moveControl = new EntityFishBase.SwimmingMoveHelper();
        this.navigation = new WaterBoundPathNavigation(this, world);
        this.selfType = selfType;
        if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
            this.chainBuffer = new ChainBuffer();
        }
    }

    public static boolean checkSurfaceWaterAnimalSpawnRules(EntityType<? extends EntityFishBase> waterAnimal, LevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random) {
        int i = level.getSeaLevel();
        int j = i - 13;
        return pos.getY() >= j && pos.getY() <= i && level.getFluidState(pos.below()).is(FluidTags.WATER) && level.getBlockState(pos.above()).is(Blocks.WATER);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FishAIFindWaterTarget(this));
        this.goalSelector.addGoal(1, new RandomLookAroundGoal(this));
    }

    @Override
    public boolean isNoAi() {
        return false;
    }

    public abstract String getTexture();

    public static AttributeSupplier.Builder createFishAttributes() {
        return TamableAnimal.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 20.0D)
            .add(Attributes.MOVEMENT_SPEED, 0.25D);
    }

    private void setPedia() {
        Revival.PEDIA_OBJECT = this;
    }

    /*@Nullable
    public ResourceLocation getLootTable() {
        return PrehistoricEntityType.FISH_LOOT;
    }*/

    @Override
    protected MovementEmission getMovementEmission() {
        return MovementEmission.NONE;
    }

    public void swimTowardsTarget() {
        if (currentTarget != null && isTargetInWater() && this.isInWater()) {
            double targetX = currentTarget.getX() + 0.5D - xo;
            double targetY = currentTarget.getY() + 1D - yo;
            double targetZ = currentTarget.getZ() + 0.5D - zo;
            double motionX = this.getDeltaMovement().x;
            double motionY = this.getDeltaMovement().y;
            double motionZ = this.getDeltaMovement().z;
            motionX += (Math.signum(targetX) * 0.5D - motionX) * 0.100000000372529 * getSwimSpeed(); // 0.10000000149011612D
            motionY += (Math.signum(targetY) * 0.5D - motionY) * 0.100000000372529 * getSwimSpeed();// 0.10000000149011612D
            motionZ += (Math.signum(targetZ) * 0.5D - motionZ) * 0.100000000372529 * getSwimSpeed(); // 0.10000000149011612D
            float angle = (float) (Math.atan2(motionZ, motionX) * 180.0D / Math.PI) - 90.0F;
            float rotation = Mth.wrapDegrees(angle - this.getYRot());
            this.setZza(0.5f);
            this.setYRot(this.getYRot() + rotation);
        }
    }

    public boolean isInvulnerableTo(DamageSource source) {
        return source == this.damageSources().inWall() || super.isInvulnerableTo(source);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("AbsEggTick", absoluteEggCooldown);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        absoluteEggCooldown = compound.getInt("AbsEggTick");
    }

    protected abstract double getSwimSpeed();

    @Override
    public void tick() {
        super.tick();
        Revival.PROXY.calculateChainBuffer(this);
        if(absoluteEggCooldown > 0){
            absoluteEggCooldown--;
        }
        if(!this.level().isClientSide){
            EntityFishBase closestMate = this.getClosestMate();
            if (this.isInWater() && closestMate != null && this.getAge() == 0 && closestMate.getAge() == 0 && absoluteEggCooldown <= 0) {
                this.setAge(48000 + random.nextInt(48000));
                closestMate.setAge(48000 + random.nextInt(48000));
                absoluteEggCooldown = 48000 + random.nextInt(12000);
                this.level().addFreshEntity(new ItemEntity(this.level(), this.xo, this.yo, this.zo, new ItemStack(this.selfType.eggItem)));
            }
        }

        this.yBodyRot = this.getYRot();
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, @Nullable SpawnGroupData spawnGroupData) {
        this.setAge(12000);
        return super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
    }

    public EntityFishBase getClosestMate() {
        double d0 = 2;
        var selector = TargetingConditions.forNonCombat()
            .range(d0)
            .selector(entity -> entity instanceof EntityFishBase fishBase && !entity.is(this) && fishBase.selfType == this.selfType);

        List<? extends EntityFishBase> list = this.level().getEntitiesOfClass(this.getClass(), this.getAttackBoundingBox().inflate(d0, d0, d0), entity -> selector.test(this, entity));

        if (list.isEmpty())
            return null;

        list.sort((a, b) -> (int) (a.distanceToSqr(this) - b.distanceToSqr(this)));
        return list.getFirst();
    }

    public boolean isInsideNautilusShell() {
        return this instanceof EntityNautilus && ((EntityNautilus) this).isInShell();
    }

    @Override
    public boolean isInWater() {
        return super.isInWater() || this.isUnderWater();
    }

    protected boolean isTargetInWater() {
        return currentTarget != null && (level().getBlockState(currentTarget).getFluidState().is(FluidTags.WATER) && level().getBlockState(currentTarget.above()).getFluidState().is(FluidTags.WATER));
    }

    @Override
    public InteractionResult interactAt(Player player, Vec3 vec, InteractionHand hand) {
        ItemStack stack = player.getUseItem();
        if (stack != ItemStack.EMPTY && FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT && stack.getItem() == FAItemRegistry.DINOPEDIA) {
            this.setPedia();
            //player.openMenu(Revival.INSTANCE, 6, this.world, (int) this.posX, (int) this.posY, (int) this.posZ);
            Revival.PROXY.openPedia();
            return InteractionResult.SUCCESS;
        }
        if (this.isInsideNautilusShell()) {
            if (stack != ItemStack.EMPTY && stack.getItem() == Items.FLINT) {
                ((EntityNautilus) this).setInShell(false);
                ((EntityNautilus) this).ticksToShell = 60;
            } else if (stack.getItem() != FAItemRegistry.DINOPEDIA) {
                this.playSound(SoundEvents.ITEM_BREAK, 1, this.getRandom().nextFloat() + 0.8F);
                return InteractionResult.FAIL;
            }
        } else {
            if (!level().isClientSide && stack.isEmpty() && this.getAge() > 0) {
                if (!turnedToItem) {
                    turnedToItem = true;
                    this.spawnAtLocation(new ItemStack(this.selfType.fishItem, 1), 0.1F);
                    this.playSound(SoundEvents.ITEM_PICKUP, 1, this.getRandom().nextFloat() + 0.8F);
                }
                this.discard();
                return InteractionResult.SUCCESS;
            }
        }
        return super.interactAt(player, vec, hand);
    }

    @Override
    public boolean checkSpawnRules(LevelAccessor level, MobSpawnType reason) {
        return this.yo < (double) this.level().getSeaLevel() && this.isInWater();
    }

    public boolean checkSpawnObstruction(LevelReader level) {
        return level.isUnobstructed(this, Shapes.create(this.getBoundingBox()));
    }

    @Override
    public int getAmbientSoundInterval() {
        return 120;
    }

    @Override
    protected int getBaseExperienceReward() {
        return 1 + this.level().random.nextInt(3);
    }

    @Override
    public void baseTick() {
        int i = this.getAirSupply();
        super.baseTick();
        if (!this.isInsideNautilusShell()) {
            if (this.isAlive() && !this.isInWater()) {
                --i;
                this.setAirSupply(i);

                if (this.getAirSupply() == -20) {
                    this.setAirSupply(0);
                    this.hurt(this.damageSources().drown(), 2.0F);
                }
            } else {
                this.setAirSupply(300);
            }
        }
    }

    @Override
    public boolean onClimbable() {
        return false;
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        return null;
    }

    public boolean isDirectPathBetweenPoints(Vec3 vec1, Vec3 vec2) {
        HitResult movingobjectposition = this.level().clip(new ClipContext(vec1, new Vec3(vec2.x, vec2.y, vec2.z), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
        return movingobjectposition == null || movingobjectposition.getType() != HitResult.Type.BLOCK;
    }

    @Override
    public boolean dismountsUnderwater() {
        return false;
    }

    @Override
    public void travel(Vec3 travelVector) {
        var strafe = travelVector.x;
        var vertical = travelVector.y;
        var forward = travelVector.z;

        float f4;
        if (this.isInSittingPose() || this.isInsideNautilusShell()) {
            super.travel(Vec3.ZERO);
            return;
        }
        if (this.hasControllingPassenger() && this.getControllingPassenger().canControlVehicle()) {
            LivingEntity controller = (LivingEntity) this.getControllingPassenger();
            if (controller != null) {
                strafe = controller.xxa * 0.5F;
                forward = controller.zza;
                if (forward <= 0.0F) {
                    forward *= 0.25F;
                }
                this.fallDistance = 0;
                if (this.isInWater()) {
                    this.moveRelative(1F, travelVector);
                    f4 = 0.8F;
                    float d0 = 3;
                    if (!this.onGround()) {
                        d0 *= 0.5F;
                    }
                    if (d0 > 0.0F) {
                        f4 += (0.54600006F - f4) * d0 / 3.0F;
                    }
                    //this.move(MoverType.SELF, this.getDeltaMovement().x, this.getDeltaMovement().y, this.getDeltaMovement().z);
                    this.setDeltaMovement(this.getDeltaMovement().multiply(
                        f4 * 0.900000011920929D,
                        f4 * 0.900000011920929D,
                        f4 * 0.900000011920929D
                    ));
                    this.yya += 0.01185D;
                } else {
                    forward = controller.zza * 0.25F;
                    strafe = controller.xxa * 0.125F;

                    this.setSpeed(2);
                    super.travel(new Vec3(strafe, vertical, forward));
                    return;
                }
                this.setSpeed(2);
                super.travel(new Vec3(strafe, vertical = 0, forward));
                this.oAttackAnim = this.attackAnim;
                double deltaX = this.xo - this.xOld;
                double deltaZ = this.zo - this.zOld;
                double deltaY = this.yo - this.yOld;
                float delta = (float) Math.sqrt(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ) * 4.0F;
                if (delta > 1.0F) {
                    delta = 1.0F;
                }
                this.attackAnim += (delta - this.attackAnim) * 0.4F;
                this.swingTime += this.attackAnim;
                return;
            }
        }
        if (this.level() instanceof ServerLevel) {
            if (this.isInWater()) {
                this.moveRelative(0.1F, travelVector);
                f4 = 0.8F;
                float speedModifier = (float) EnchantmentHelper.getEnchantmentLevel(this.level().registryAccess().registryOrThrow(Registries.ENCHANTMENT).getHolderOrThrow(Enchantments.DEPTH_STRIDER), this);
                if (speedModifier > 3.0F) {
                    speedModifier = 3.0F;
                }
                if (!this.onGround()) {
                    speedModifier *= 0.5F;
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
                super.travel(travelVector);
            }
        }
        this.oAttackAnim = this.attackAnim;
        double deltaX = this.xo - this.xOld;
        double deltaZ = this.zo - this.zOld;
        double deltaY = this.yo - this.yOld;
        float delta = (float) Math.sqrt(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ) * 4.0F;
        if (delta > 1.0F) {
            delta = 1.0F;
        }
        this.attackAnim += (delta - this.attackAnim) * 0.4F;
        this.swingTime += this.attackAnim;
    }

    class SwimmingMoveHelper extends MoveControl {
        private final EntityFishBase dinosaur = EntityFishBase.this;

        public SwimmingMoveHelper() {
            super(EntityFishBase.this);
        }

        @Override
        public void tick() {
            if (this.operation == Operation.MOVE_TO && !this.dinosaur.getNavigation().isDone() && !this.dinosaur.hasControllingPassenger()) {
                if (this.operation == Operation.MOVE_TO && !this.dinosaur.getNavigation().isDone()) {
                    double distanceX = this.wantedX - this.dinosaur.xo;
                    double distanceY = this.wantedY - this.dinosaur.yo;
                    double distanceZ = this.wantedZ - this.dinosaur.zo;
                    double distance = Math.abs(distanceX * distanceX + distanceY * distanceY + distanceZ * distanceZ);
                    distance = Math.sqrt(distance);
                    distanceY /= distance;
                    float angle = (float) (Math.atan2(distanceZ, distanceX) * 180.0D / Math.PI) - 90.0F;
                    this.dinosaur.setYRot(this.rotlerp(this.dinosaur.getYRot(), angle, 30.0F));
                    this.dinosaur.setSpeed(0.65F);
                    Vec3 original = this.dinosaur.getDeltaMovement();
                    this.dinosaur.setDeltaMovement(original.x, original.y + (double) this.dinosaur.getSpeed() * distanceY * 0.1D, original.z);
                } else {
                    this.dinosaur.setSpeed(0.0F);
                }
            }
        }
    }
}
