package fossilsarcheology.server.entity.utility;

import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.entity.FAEntityRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

public class EntityAnuStatue extends Mob {

    public EntityAnuStatue(Level worldIn) {
        super(FAEntityRegistry.getSingleTypeFromClass(EntityAnuStatue.class), worldIn);
    }

    protected void registerGoals() {
        this.goalSelector.addGoal(0, new LookAtPlayerGoal(this, Player.class, 64.0F));
    }

    public boolean hurt(DamageSource source, float amount) {
        return false;
    }

    public void baseTick() {
        super.baseTick();
        this.setDeltaMovement(
            this.getDeltaMovement().x,
            this.getDeltaMovement().y + 0.095 * 0.6,
            this.getDeltaMovement().z
        );
        if (this.tickCount > 200) {
            this.level().explode(this, this.xo, this.yo, this.zo, 5, Level.ExplosionInteraction.MOB);
            this.createPortal();
        }
    }

    private void createPortal() {
        BlockPos pos = this.blockPosition();
        level().setBlockAndUpdate(pos.below(), Blocks.OBSIDIAN.defaultBlockState());
        level().setBlockAndUpdate(pos, FABlockRegistry.ANU_PORTAL.defaultBlockState());
        level().setBlockAndUpdate(pos.above(), FABlockRegistry.ANU_PORTAL.defaultBlockState());
        level().setBlockAndUpdate(pos.above(2), Blocks.OBSIDIAN.defaultBlockState());
        this.discard();
    }


    public void playSummonSong() {
        this.playSound(FASoundRegistry.ANU_TOTEM, 1, 1);
    }
}
