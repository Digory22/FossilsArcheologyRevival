package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.PathFinder;

public class PathNavigateDinosaur extends GroundPathNavigation {
    public BlockPos targetPosition;
    private EntityPrehistoric dinosaur;

    public PathNavigateDinosaur(EntityPrehistoric dinosaur, Level worldIn) {
        super(dinosaur, worldIn);
        this.dinosaur = dinosaur;
    }

    @Override
    protected PathFinder createPathFinder(int maxVisitedNodes) {
        this.nodeEvaluator = new NodeProcessorDinosaur();
        this.nodeEvaluator.setCanOpenDoors(true);
        this.nodeEvaluator.setCanFloat(true);
        return new PathFinder(this.nodeEvaluator, maxVisitedNodes);
    }

    @Override
    public Path createPath(BlockPos pos, int accuracy) {
        this.targetPosition = pos;
        return super.createPath(pos, accuracy);
    }

    @Override
    public Path createPath(Entity entity, int accuracy) {
        this.targetPosition = entity.blockPosition();
        return super.createPath(entity, accuracy);
    }

    @Override
    public boolean canFloat() {
        return true;
    }
    
    @Override
    public boolean moveTo(Entity entityIn, double speedIn) {
        Path path = this.createPath(entityIn, 1);
        if (path != null) {
            return this.moveTo(path, speedIn);
        } else {
            this.targetPosition = entityIn.blockPosition();
            this.speedModifier = speedIn;
            return true;
        }
    }
}