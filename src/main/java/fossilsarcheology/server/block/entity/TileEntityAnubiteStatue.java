package fossilsarcheology.server.block.entity;

import fossilsarcheology.server.entity.monster.EntityAnubite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.entity.player.Player;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class TileEntityAnubiteStatue extends BlockEntity implements BlockEntityTicker {
    public TileEntityAnubiteStatue(BlockPos pos, BlockState blockState) {
        super(FABlockEntityRegistry.getBlockEntityByClass(TileEntityAnubiteStatue.class), pos, blockState);
    }

    @Override
    public void tick(Level world, BlockPos pos, BlockState blockState, BlockEntity blockEntity) {
        Player player = world.getNearestPlayer(pos.getX(), pos.getY(), pos.getZ(), 5, false);
        if (player != null) {
            if (!player.isCreative()) {
                world.explode(null, pos.getX() + 0.5F, pos.getY(), pos.getZ() + 0.5, 5F, true, Level.ExplosionInteraction.BLOCK);
                EntityAnubite newMob = new EntityAnubite(world);
                if (!world.isClientSide) {
                    newMob.absMoveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 0, 0);
                    world.addFreshEntity(newMob);
                    world.removeBlockEntity(pos);
                    world.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
                }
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
        this.saveAdditional(tag, registries);
        return tag;
    }

}
