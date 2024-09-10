package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.prehistoric.EntityMeganeura;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class MeganeuraAIGetInWater extends DinoAIGetInWater {

    public MeganeuraAIGetInWater(EntityMeganeura thedinoIn, double movementSpeedIn) {
        super(thedinoIn, movementSpeedIn);
        this.setFlags(EnumSet.noneOf(Flag.class));
    }

    @Override
    public boolean canUse() {
        return this.dino instanceof EntityMeganeura && this.dino.isBaby() && super.canUse();
    }

    @Nullable
    protected Vec3 findPossibleShelter() {
        RandomSource random = this.dino.getRandom();
        BlockPos blockpos = BlockPos.containing(this.dino.xo, this.dino.getAttackBoundingBox().minY, this.dino.zo);

        for (int i = 0; i < 30; ++i) {
            BlockPos blockpos1 = blockpos.offset(random.nextInt(40) - 20, random.nextInt(6) - 3, random.nextInt(40) - 20);

            if (this.dino.level().getBlockState(blockpos1).getFluidState().is(FluidTags.WATER)) {
                return new Vec3((double) blockpos1.getX() + 0.5D, blockpos1.getY(), (double) blockpos1.getZ() + 0.5D);
            }
        }

        return null;
    }
}
