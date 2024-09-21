package fossilsarcheology.server.entity.prehistoric;

import fossilsarcheology.server.entity.FAEntityRegistry;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.stream.Stream;

public abstract class EntityPrehistoricFlocking extends EntityPrehistoric {

    private int groupSize = 1;
    private EntityPrehistoricFlocking groupLeader;

    public EntityPrehistoricFlocking(Level world, PrehistoricEntityType type, double baseDamage, double maxDamage, double baseHealth, double maxHealth, double baseSpeed, double maxSpeed, double baseArmor, double maxArmor) {
        super(FAEntityRegistry.getType(type.resourceName), world, type, baseDamage, maxDamage, baseHealth, maxHealth, baseSpeed, maxSpeed, baseArmor, maxArmor);
    }

    public boolean doesFlock() {
        return true;
    }

    public void leaveGroup() {
        this.groupLeader.decreaseGroupSize();
        this.groupLeader = null;
    }

    protected boolean hasNoLeader() {
        return !this.hasGroupLeader();
    }

    public boolean hasGroupLeader() {
        return this.groupLeader != null && this.groupLeader.isAlive();
    }

    private void increaseGroupSize() {
        ++this.groupSize;
    }

    private void decreaseGroupSize() {
        --this.groupSize;
    }

    public boolean canGroupGrow() {
        return this.isGroupLeader() && this.groupSize < this.getMaxGroupSize();
    }

    public boolean isGroupLeader() {
        return this.groupSize > 1;
    }

    public boolean inRangeOfGroupLeader() {
        return this.distanceToSqr(this.groupLeader) <= 121.0D;
    }

    public void moveToGroupLeader() {
        if (this.hasGroupLeader() ) {
            Vec3 vec = LandRandomPos.getPos(this.groupLeader, 5, 7);
            if(this.distanceToSqr(this.groupLeader) <= 44.0D){
                vec = LandRandomPos.getPos(this, 6, 7);
            }
            if(vec != null){
                this.getNavigation().moveTo(vec.x, vec.y, vec.z, 1);

            }
        }

    }

    public EntityPrehistoricFlocking createAndSetLeader(EntityPrehistoricFlocking leader) {
        this.groupLeader = leader;
        leader.increaseGroupSize();
        return leader;
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, @Nullable SpawnGroupData livingdata) {
        livingdata = super.finalizeSpawn(level, difficulty, spawnType, livingdata);
        if (livingdata == null) {
            livingdata = new EntityPrehistoricFlocking.GroupData(this);
        } else if (livingdata instanceof GroupData) {
            this.createAndSetLeader(((EntityPrehistoricFlocking.GroupData)livingdata).groupLeader);
        }

        return livingdata;
    }

    public void createFromStream(Stream<EntityPrehistoricFlocking> stream) {
        stream.limit((long)(this.getMaxGroupSize() - this.groupSize)).filter((fishe) -> {
            return fishe != this;
        }).forEach((fishe) -> {
            fishe.createAndSetLeader(this);
        });
    }

    protected abstract int getMaxGroupSize();

    public void tick() {
        super.tick();
        if (this.isGroupLeader() && this.level().random.nextInt(200) == 1) {
            List<EntityPrehistoricFlocking> lvt_1_1_ = (List<EntityPrehistoricFlocking>) this.level().getEntitiesOfClass(this.getClass(), this.getAttackBoundingBox().inflate(getGroupDist(), getGroupDist(), getGroupDist()));
            if (lvt_1_1_.size() <= 1) {
                this.groupSize = 1;
            }
        }
    }

    protected double getGroupDist(){
        return 32.0D;
    }

    public boolean shouldFollowFlock() {
        return !this.isSleeping() && !this.isInSittingPose() && this.getOrderType() != OrderType.FOLLOW;
    }

    public boolean shouldWanderInFlock() {
        return shouldFollowFlock() && this.getTarget() == null;
    }

    public static class GroupData implements SpawnGroupData {
        public final EntityPrehistoricFlocking groupLeader;

        public GroupData(EntityPrehistoricFlocking groupLeaderIn) {
            this.groupLeader = groupLeaderIn;
        }
    }
}
