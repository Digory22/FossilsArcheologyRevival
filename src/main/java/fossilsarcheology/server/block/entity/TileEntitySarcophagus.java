package fossilsarcheology.server.block.entity;

import fossilsarcheology.server.entity.monster.EntityAnu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.state.BlockState;

public class TileEntitySarcophagus extends BlockEntity implements BlockEntityTicker<TileEntitySarcophagus> {
    public int chestState = 0;
    public int chestLidCounter;

    public TileEntitySarcophagus(BlockPos pos, BlockState blockState) {
        super(FABlockEntityRegistry.getBlockEntitiesByClass(TileEntitySarcophagus.class).get(0), pos, blockState);
    }

    @Override
    public void tick(Level world, BlockPos pos, BlockState state, TileEntitySarcophagus blockEntity) {
        if (this.chestState != 3) {
            if (chestLidCounter != 0 && chestLidCounter < 91) {
                chestLidCounter++;
            }
            if (chestLidCounter == 91) {
                chestState = 3;
                EntityAnu newMob = new EntityAnu(world);
                if (!world.isClientSide) {
                    newMob.absMoveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 0, 0);

                    world.addFreshEntity(newMob);
                }
                newMob.initializeMob();
                world.playSound(null, pos.getX(), (double) pos.getY() + 0.5D, pos.getZ(), SoundEvents.CHEST_CLOSE, SoundSource.BLOCKS, 0.5F, world.random.nextFloat() * 0.1F + 0.9F);
            }
        } else {
            if (chestLidCounter != 0 && chestLidCounter > 0) {
                chestLidCounter--;
            }
            if (chestLidCounter == 0) {
                chestState = 0;
            }
        }
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        var tag = new CompoundTag();
        this.saveAdditional(new CompoundTag(), registries);
        return tag;
    }
}
