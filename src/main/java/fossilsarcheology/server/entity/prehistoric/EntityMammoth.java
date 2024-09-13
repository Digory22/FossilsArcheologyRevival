package fossilsarcheology.server.entity.prehistoric;

import com.google.common.base.Predicate;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.entity.ai.*;
import io.github.fabricators_of_create.porting_lib.extensions.extensions.IShearable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootTable;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class EntityMammoth extends EntityPrehistoricFlocking implements IShearable {

    private static final EntityDataAccessor<Boolean> SHEARED = SynchedEntityData.defineId(EntityMammoth.class, EntityDataSerializers.BOOLEAN);
    private static final MobEffectInstance BIOME_EFFECT = new MobEffectInstance(MobEffects.WEAKNESS, 60, 1);
    protected boolean isSheared;
    private int eatGrassTimes = 0;

    public EntityMammoth(Level world) {
        super(world, PrehistoricEntityType.MAMMOTH, 2, 12, 10, 66, 0.2, 0.25, 0, 10);
        this.setActualSize(1.2F, 0.7F);
        this.pediaScale = 60F;
        minSize = 1.1F;
        maxSize = 3.6F;
        teenAge = 7;
        developsResistance = true;
        breaksBlocks = true;
        this.ridingY = 1.25F;
        this.eatGrassTimes = 0;
        this.setSheared(false);
    }

    public void registerGoals() {
        this.goalSelector.addGoal(0, new DinoAIFleeBattle(this, 1.0D));
        this.goalSelector.addGoal(1, new DinoMeleeAttackAI(this, 1.0D, false));
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(3, new DinoAIFlockWander(this));
        this.goalSelector.addGoal(3, new DinoAIEatFeedersAndBlocks(this));
        this.targetSelector.addGoal(0, new DinoAIEatItems(this));
        this.goalSelector.addGoal(4, new DinoAIRiding(this, 1.0F));
        this.goalSelector.addGoal(5, new DinoAIFollowOwner(this, 1.0D, 10.0F, 2.0F));
        this.goalSelector.addGoal(8, new DinoAIWatchClosest(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new DinoAILookIdle(this));
        this.targetSelector.addGoal(1, new DinoAIOwnerHurtByTarget(this));
        this.targetSelector.addGoal(2, new DinoAIOwnerHurtTarget(this));
        this.targetSelector.addGoal(3, new DinoAIHurtByTarget(this));
        this.targetSelector.addGoal(4, new DinoAIHunt(this, LivingEntity.class, true, (Predicate<Entity>) entity -> entity instanceof LivingEntity));
    }

    @Nullable
    protected ResourceKey<LootTable> getDefaultLootTable() {
        return ResourceKey.create(Registries.LOOT_TABLE, PrehistoricEntityType.MAMMOTH_LOOT);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(SHEARED, false);
    }

    @Override
    public int getAttackLength() {
        return 35;
    }

    @Override
    public int getSpeakLength() {
        return 35;
    }

    @Override
    public boolean isShearable(ItemStack item, Level world, BlockPos pos) {
        return !this.isSheared() && !this.isBaby() && !this.isSkeleton();
    }

    @Override
    public List<ItemStack> onSheared(Player player, ItemStack item, Level world, BlockPos pos, int fortune) {
        ArrayList var7 = new ArrayList();
        int var8 = 1 + this.random.nextInt(20);
        for (int var9 = 0; var9 < var8; ++var9) {
            var7.add(new ItemStack(Blocks.BROWN_WOOL, 1));
        }
        this.setSheared(true);
        this.playSound(SoundEvents.SHEEP_SHEAR, 1.0F, 1.0F);
        return var7;
    }

    @Override
    public String getTexture() {
        if (this.isSkeleton()) {
            return "fossil:textures/model/" + type.toString().toLowerCase() + "_0/" + type.toString().toLowerCase() + "_skeleton.png";
        }
        String toggle = this.hasFeatherToggle ? !this.featherToggle ? "feathered/" : "scaled/" : "";
        String gender = this.isBaby() ? "_baby" : this.getGender() == 0 ? "_female" : "_male";
        String sleeping = !this.isSleeping() ? this.isActuallyWeak() ? "_sleeping" : "" : "_sleeping";
        String toggleList = this.hasFeatherToggle ? !this.featherToggle ? "_feathered" : "_scaled" : "";
        return "fossil:textures/model/" + type.toString().toLowerCase() + "_0/" + toggle + type.toString().toLowerCase() + gender + toggleList + sleeping + (this.isSheared() ? "_sheared" : "") + ".png";
    }

    @Override
    public void setSpawnValues() {
    }

    @Override
    public void addAdditionalSaveData(CompoundTag var1) {
        super.addAdditionalSaveData(var1);
        var1.putInt("GrassTicks", this.eatGrassTimes);
        var1.putBoolean("Sheared", this.isSheared());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag var1) {
        super.readAdditionalSaveData(var1);
        this.setSheared(var1.getBoolean("Sheared"));
        this.eatGrassTimes = var1.getInt("GrassTicks");
    }

    @Override
    public void doFoodEffect(Item item) {
        super.doFoodEffect(item);
        if (this.isSheared()) {
            ++this.eatGrassTimes;
            if (this.eatGrassTimes >= 5) {
                this.setSheared(false);
                this.eatGrassTimes = 0;
            }
        }
    }

    @Override
    public void tick() {
        int i = Mth.floor(this.xo);
        int j = Mth.floor(this.yo);
        int k = Mth.floor(this.zo);
        if (!this.hasEffect(MobEffects.WEAKNESS) && this.level().getBiome(new BlockPos(i, 0, k)).value().getBaseTemperature() > 1.0 && !this.isSheared() && !this.isSkeleton()) {
            this.addEffect(BIOME_EFFECT);
        }
        if (this.getAnimation() == ATTACK_ANIMATION && this.getAnimationTick() == 17 && this.getTarget() != null) {
            doAttack();
            doAttackKnockback(2F);
        }
        super.tick();
    }

    @Override
    public PrehistoricEntityTypeAI.Activity aiActivityType() {
        return PrehistoricEntityTypeAI.Activity.DIURINAL;
    }

    @Override
    public PrehistoricEntityTypeAI.Attacking aiAttackType() {
        return PrehistoricEntityTypeAI.Attacking.KNOCKUP;
    }

    @Override
    public PrehistoricEntityTypeAI.Climbing aiClimbType() {
        return PrehistoricEntityTypeAI.Climbing.NONE;
    }

    @Override
    public PrehistoricEntityTypeAI.Following aiFollowType() {
        return PrehistoricEntityTypeAI.Following.NONE;
    }

    @Override
    public PrehistoricEntityTypeAI.Jumping aiJumpType() {
        return PrehistoricEntityTypeAI.Jumping.BASIC;
    }

    @Override
    public PrehistoricEntityTypeAI.Response aiResponseType() {
        return PrehistoricEntityTypeAI.Response.TERITORIAL;
    }

    @Override
    public PrehistoricEntityTypeAI.Stalking aiStalkType() {
        return PrehistoricEntityTypeAI.Stalking.NONE;
    }

    @Override
    public PrehistoricEntityTypeAI.Taming aiTameType() {
        return PrehistoricEntityTypeAI.Taming.IMPRINTING;
    }

    @Override
    public PrehistoricEntityTypeAI.Untaming aiUntameType() {
        return PrehistoricEntityTypeAI.Untaming.ATTACK;
    }

    @Override
    public PrehistoricEntityTypeAI.Moving aiMovingType() {
        return PrehistoricEntityTypeAI.Moving.WALK;
    }

    @Override
    public PrehistoricEntityTypeAI.WaterAbility aiWaterAbilityType() {
        return PrehistoricEntityTypeAI.WaterAbility.NONE;
    }

    @Override
    public boolean doesFlock() {
        return true;
    }

    @Override
    protected int getMaxGroupSize() {
        return 7;
    }

    @Override
    public Item getOrderItem() {
        return Items.STICK;
    }

    @Override
    public int getAdultAge() {
        return 14;
    }

    @Override
    public float getMaleSize() {
        return 1.15F;
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        if (this.getAnimation() != ATTACK_ANIMATION) {
            this.setAnimation(ATTACK_ANIMATION);
        }
        return false;
    }

    @Override
    public int getMaxHunger() {
        return 150;
    }

    public boolean isSheared() {
        if (level().isClientSide) {
            boolean isStanding = this.entityData.get(SHEARED);
            this.isSheared = isStanding;
            return isStanding;
        }

        return isSheared;
    }

    public void setSheared(boolean sheared) {
        this.entityData.set(SHEARED, sheared);
        if (!level().isClientSide) {
            this.isSheared = sheared;
        }
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return FASoundRegistry.MAMMOTH_LIVING;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return FASoundRegistry.MAMMOTH_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return FASoundRegistry.MAMMOTH_DEATH;
    }

    @Override
    public boolean canBeRidden() {
        return true;
    }

}
