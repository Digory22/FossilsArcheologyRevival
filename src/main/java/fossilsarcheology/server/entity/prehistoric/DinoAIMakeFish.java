package fossilsarcheology.server.entity.prehistoric;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.ItemStack;

public class DinoAIMakeFish extends Goal {

    private final EntityPrehistoricSwimming dinosaur;

    public DinoAIMakeFish(EntityPrehistoricSwimming dinosaur) {
        this.dinosaur = dinosaur;
    }

    @Override
    public boolean canUse() {
        if (!this.dinosaur.isHungry()) {
            return false;
        }
        if (this.dinosaur.getRandom().nextInt(205) != 0) {
            return false;
        }
        if (!this.dinosaur.isInWater()) {
            return false;
        }
        return this.dinosaur.FISH_ANIMATION != null;
    }

    @Override
    public boolean canContinueToUse() {
        if (!this.dinosaur.isHungry()) {
            return false;
        }
        return this.dinosaur.isInWater();
    }

    @Override
    public void start() {
        if (this.dinosaur.isInWater()) {
            if (this.dinosaur.getAnimation() != this.dinosaur.FISH_ANIMATION) {
                this.dinosaur.setAnimation(this.dinosaur.FISH_ANIMATION);
            }
        }
    }

    @Override
    public void tick() {
        if (this.dinosaur.getAnimation() == this.dinosaur.FISH_ANIMATION) {
            if (this.dinosaur.getAnimationTick() == 20) {
                var item = BuiltInRegistries.ITEM.getRandomElementOf(ConventionalItemTags.RAW_FISHES_FOODS, this.dinosaur.getRandom()).orElse(null);

                if (item == null)
                    return;

                ItemStack stack2 = new ItemStack(item.value(), 1 + this.dinosaur.getRandom().nextInt(2));
                this.dinosaur.spawnAtLocation(stack2, 1);
                stop();
            }
        }
    }
}
