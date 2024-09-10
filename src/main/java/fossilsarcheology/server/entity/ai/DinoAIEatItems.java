package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.util.FoodMappings;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.item.ItemEntity;

import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;

public class DinoAIEatItems extends Goal {
    private final EntityPrehistoric prehistoric;
    private final ItemsSorter targetSorter;
    private ItemEntity targetItem;

    public DinoAIEatItems(EntityPrehistoric prehistoric) {
        super();
        this.prehistoric = prehistoric;
        this.targetSorter = new ItemsSorter(prehistoric);
        this.setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        if (this.prehistoric.getHunger() >= this.prehistoric.getMaxHunger()) {
            return false;
        } else if (this.prehistoric.isMovementBlockedSoft()) {
            return false;
        }
        this.targetItem = this.getNearestItem(16);
        return this.targetItem != null;
    }

    @Override
    public boolean canContinueToUse() {
        if (this.targetItem == null || !this.targetItem.isAlive()) {
            return false;
        } else if (this.prehistoric.getHunger() >= this.prehistoric.getMaxHunger()) {
            return false;
        }
        return !this.prehistoric.isMovementBlockedSoft();
    }

    @Override
    public void tick() {
        double distance = Math.sqrt(Math.pow(this.prehistoric.xo - this.targetItem.xo, 2.0D) + Math.pow(this.prehistoric.zo - this.targetItem.zo, 2.0D));
        this.prehistoric.getNavigation().moveTo(this.targetItem.xo, this.targetItem.yo, this.targetItem.zo, 1D);
        if (distance < Math.max(this.prehistoric.getAttackBoundingBox().getSize(), 2.5D)) {
            if (this.targetItem != null) {
                this.prehistoric.eatItem(this.targetItem.getItem());
                this.targetItem.getItem().shrink(1);
            }
        }
        if (this.prehistoric.getNavigation().isDone()) {
            stop();
        }
    }

    private ItemEntity getNearestItem(int range) {
        List<ItemEntity> nearbyItems = this.prehistoric.level().getEntitiesOfClass(ItemEntity.class, this.prehistoric.getAttackBoundingBox().inflate(range, range, range));
        nearbyItems.sort(this.targetSorter);

        for (ItemEntity currentItem : nearbyItems) {
            if (!currentItem.getItem().isEmpty()) {
                int foodValue = FoodMappings.INSTANCE.getItemFoodAmount(currentItem.getItem(), this.prehistoric.type.diet);
                if (foodValue > 0 && !this.prehistoric.isPreyBlocked(currentItem)) {
                    return currentItem;
                }
            }
        }

        return null;
    }

    public class ItemsSorter implements Comparator<Entity> {
        private final Entity entity;

        public ItemsSorter(Entity entity) {
            this.entity = entity;
        }

        @Override
        public int compare(Entity entity1, Entity entity2) {
            double distance1 = this.entity.distanceToSqr(entity1);
            double distance2 = this.entity.distanceToSqr(entity2);
            return Double.compare(distance1, distance2);
        }
    }
}
