package fossilsarcheology.server.entity.ai;

import fossilsarcheology.Revival;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.PathNavigationRegion;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;

public class NodeProcessorDinosaur extends WalkNodeEvaluator {

    public void prepare(PathNavigationRegion sourceIn, Mob mob) {
        super.prepare(sourceIn, mob);
        if (!Revival.CONFIG_OPTIONS.intensivePathfinding) {
            this.entityWidth = 1;
            this.entityHeight = 1;
            this.entityDepth = 1;
        }
    }
}
