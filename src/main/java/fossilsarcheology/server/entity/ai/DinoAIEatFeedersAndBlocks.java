package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.block.entity.TileEntityFeeder;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.util.FoodMappings;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.EnumSet;

public class DinoAIEatFeedersAndBlocks extends DinoAIMoveToBlock {
    private static final int RADIUS = 8;
    private final EntityPrehistoric entity;
    private int feedingTicks;

    private BlockPos lastCheckedPos = null;
    private boolean lastCheckedValue = false;
    private int checkTicks = 35;

    public DinoAIEatFeedersAndBlocks(EntityPrehistoric entity) {
        super(entity, 1.0F, 35);
        this.entity = entity;
        this.setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        if (this.entity.getHunger() >= this.entity.getMaxHunger()) {
            return false;
        }
        if (this.entity.isMovementBlockedSoft()) {
            return false;
        }
        boolean execute = super.canUse();
        if (execute) {
            entity.shouldWander = false;
        }
        return execute;
    }

    @Override
    public boolean canContinueToUse() {
        if (this.entity.getHunger() >= this.entity.getMaxHunger()) {
            return false;
        }
        return !this.entity.isMovementBlockedSoft() && destinationBlock != null && shouldTarget(destinationBlock);
    }

    @Override
    public void tick() {
        super.tick();
        boolean isFeeder = false;
        if(this.destinationBlock != null){
            this.entity.getNavigation().moveTo((double) ((float) this.destinationBlock.getX()) + 0.5D, this.destinationBlock.getY() + 1, (double) ((float) this.destinationBlock.getZ()) + 0.5D, 1);
        }
        if (this.getIsAboveDestination() && this.destinationBlock != null) {
            BlockPos up = this.destinationBlock;
            Block block = this.entity.level().getBlockState(up).getBlock();
            if (shouldTarget(destinationBlock)) {
                double distance = this.getDistance(up);
                double check = Math.max(this.getRequiredDistance(1.5F), 1.5F);
                if (distance < check) {
                    if(entity.level().getBlockState(destinationBlock).getBlock() == FABlockRegistry.FEEDER){
                        isFeeder = true;
                        BlockEntity entity = this.entity.level().getBlockEntity(destinationBlock);
                        TileEntityFeeder feeder = (TileEntityFeeder)entity;
                        if (this.entity.getHunger() < this.entity.getMaxHunger() && !feeder.isEmpty(this.entity.type)) {
                            this.feedingTicks++;
                            feeder.feedDinosaur(this.entity);
                            this.entity.setHealth(Math.min(this.entity.getMaxHealth(), (int) (this.entity.getHealth() + this.feedingTicks / 4)));
                            this.entity.doFoodEffect();
                        } else {
                            this.feedingTicks = 0;
                            this.stop();
                            return;
                        }
                    }else if(FoodMappings.INSTANCE.getBlockFoodAmount(this.entity.level().getBlockState(destinationBlock).getBlock(), this.entity.type.diet) > 0){
                        this.entity.setHunger(Math.min(this.entity.getMaxHunger(), this.entity.getHunger() + FoodMappings.INSTANCE.getBlockFoodAmount(block, this.entity.type.diet)));
                        this.entity.setHealth(Math.min(this.entity.getMaxHealth(), (int) (this.entity.getHealth() + FoodMappings.INSTANCE.getBlockFoodAmount(block, this.entity.type.diet) / 10)));
                        this.entity.playSound(SoundEvents.GENERIC_EAT, 1, 1);
                        this.entity.level().destroyBlock(up, false);
                        this.stop();
                    }else{
                        this.stop();
                    }

                    return;
                }
               if(!isFeeder){
                   if (!this.entity.rayTraceFeeder(up, true) || FoodMappings.INSTANCE.getBlockFoodAmount(this.entity.level().getBlockState(up).getBlock(), this.entity.type.diet) == 0 || !canReachBlock(this.entity, up)) {
                       this.stop();
                   }
               }

            }
        }
    }

    private boolean shouldTarget(BlockPos pos){
        if (lastCheckedPos != null && lastCheckedPos.distSqr(pos) <= 16 && checkTicks-- > 0) {
            return lastCheckedValue;
        }

        checkTicks = 100;
        lastCheckedPos = pos;

        BlockState state = this.entity.level().getBlockState(pos);
        if (state.is(FABlockRegistry.FEEDER)) {
            BlockEntity entity = this.entity.level().getBlockEntity(pos);
            if (entity instanceof TileEntityFeeder) {
                TileEntityFeeder feeder = (TileEntityFeeder) entity;
                var value = !feeder.isEmpty(this.entity.type);
                lastCheckedValue = value;
                return value;
            }
        }
        var value = FoodMappings.INSTANCE.getBlockFoodAmount(state.getBlock(), this.entity.type.diet) > 0 && this.entity.rayTraceFeeder(pos, true);
        lastCheckedValue = value;
        return value;
    }

    @Override
    protected boolean shouldMoveTo(Level worldIn, BlockPos below) {
        BlockPos pos = below;
        return shouldTarget(pos) && canReachBlock(entity, pos);
    }

    public void stop() {
        this.entity.shouldWander = true;
        this.runDelay = 0;
        this.feedingTicks = 0;
    }

    private double getDistance(BlockPos pos) {
        double deltaX = this.entity.getX() - (pos.getX() + 0.5);
        double deltaY = this.entity.getY() - (pos.getY() + 0.5);
        double deltaZ = this.entity.getZ() - (pos.getZ() + 0.5);
        return deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ;
    }


    public boolean canReachBlock(Entity entity, BlockPos leafBlock) {
        return true;
    }

    @Override
    protected boolean overrideDelay() {
        return this.entity.getHunger() <= 0.25 * this.entity.getMaxHunger();
    }
}
