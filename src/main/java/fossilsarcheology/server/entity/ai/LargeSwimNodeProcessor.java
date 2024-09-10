package fossilsarcheology.server.entity.ai;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.PathNavigationRegion;
import net.minecraft.world.level.pathfinder.PathfindingContext;
import net.minecraft.world.level.pathfinder.SwimNodeEvaluator;

public class LargeSwimNodeProcessor extends SwimNodeEvaluator {
    public LargeSwimNodeProcessor() {
        super(false);
    }

    @Override
    public void prepare(PathNavigationRegion level, Mob mob) {
        this.currentContext = new PathfindingContext(level, mob);
        this.mob = mob;
        this.nodes.clear();
        this.entityWidth = Mth.floor(mob.getBbWidth() + 1.0F);
        this.entityHeight = 1;
        this.entityDepth = Mth.floor(mob.getBbWidth() + 1.0F);
    }

}
