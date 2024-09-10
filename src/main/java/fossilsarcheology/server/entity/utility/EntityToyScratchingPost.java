package fossilsarcheology.server.entity.utility;

import fossilsarcheology.server.item.FAItemRegistry;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;

public class EntityToyScratchingPost extends EntityToyBase {

    public EntityToyScratchingPost(Level world) {
        super(EntityToyScratchingPost.class, world, 20);
    }

    @Override
    protected ItemStack getItem() {
        return new ItemStack(FAItemRegistry.TOY_SCRATCHING_POST);
    }

    @Override
    protected SoundEvent getAttackNoise() {
        return SoundEvents.WOOL_BREAK;
    }

    @Override
    public void baseTick() {
        super.baseTick();
        this.setDeltaMovement(0, this.getDeltaMovement().y, 0);
        if (!isOnBlock()) {
            if (!this.level().isClientSide && !spawnedItem && !this.isDeadOrDying()) {
                this.level().addFreshEntity(new ItemEntity(this.level(), this.xo, this.yo, this.zo, this.getItem()));
                spawnedItem = true;
            }
            this.discard();
            this.playSound(getAttackNoise(), 1, 1);
        }
    }

    public boolean isOnBlock() {
        int blockX = Mth.floor(this.xo);
        int blockY = Mth.floor(this.yo) - 1;
        int blockZ = Mth.floor(this.zo);
        return !this.level().isEmptyBlock(new BlockPos(blockX, blockY, blockZ));
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public boolean canBeCollidedWith() {
        return !this.isDeadOrDying();
    }

    @Override
    public float getVoicePitch() {
        return super.getVoicePitch() * 0.2F;
    }
}
