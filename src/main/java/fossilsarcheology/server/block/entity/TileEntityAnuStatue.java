package fossilsarcheology.server.block.entity;

import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.entity.utility.EntityAnuStatue;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.entity.player.Player;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.SimpleExplosionDamageCalculator;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Optional;

public class TileEntityAnuStatue extends BlockEntity implements BlockEntityTicker {
    public TileEntityAnuStatue(BlockPos pos, BlockState blockState) {
        super(FABlockEntityRegistry.getBlockEntityByClass(TileEntityAnuStatue.class), pos, blockState);
    }

    @Override
    public void tick(Level world, BlockPos pos, BlockState blockState, BlockEntity blockEntity) {
        for (int var7 = 0; var7 < world.players().size(); ++var7) {
            Player P = world.players().get(var7);

            if (Math.pow(pos.getX() - P.xo, 2D) + Math.pow(pos.getY() - P.yo, 2D) + Math.pow(pos.getZ() - P.zo, 2D) < 40) {
                //P.addStat(FossilAchievements.FIND_ANU_TOTEM, 1);
            }
        }

        if (world.getBlockState(new BlockPos(pos.getX() - 1, pos.getY(), pos.getZ() - 1)).getBlock() == FABlockRegistry.FIGURINE && world.getBlockState(new BlockPos(pos.getX() + 1, pos.getY(), pos.getZ() - 1)).getBlock() == FABlockRegistry.FIGURINE && world.getBlockState(new BlockPos(pos.getX() + 1, pos.getY(), pos.getZ() + 1)).getBlock() == FABlockRegistry.FIGURINE && world.getBlockState(new BlockPos(pos.getX() - 1, pos.getY(), pos.getZ() + 1)).getBlock() == FABlockRegistry.FIGURINE && world.getBlockState(new BlockPos(pos.getX() - 1, pos.getY(), pos.getZ())).getBlock() == Blocks.REDSTONE_WIRE && world.getBlockState(new BlockPos(pos.getX() + 1, pos.getY(), pos.getZ())).getBlock() == Blocks.REDSTONE_WIRE && world.getBlockState(new BlockPos(pos.getX(), pos.getY(), pos.getZ() - 1)).getBlock() == Blocks.REDSTONE_WIRE && world.getBlockState(new BlockPos(pos.getX(), pos.getY(), pos.getZ() + 1)).getBlock() == Blocks.REDSTONE_WIRE) {
            for (int var7 = 0; var7 < world.players().size(); ++var7) {
                Player P = world.players().get(var7);

                if (Math.pow(pos.getX() - P.xo, 2D) + Math.pow(pos.getY() - P.yo, 2D) + Math.pow(pos.getZ() - P.zo, 2D) < 90) {
                    //P.addStat(FossilAchievements.ANU_PORTAL, 1);
                }
            }
            world.explode(null, pos.getX() + 0.5F, pos.getY(), pos.getZ() + 0.5, 5F, true, Level.ExplosionInteraction.BLOCK);
            EntityAnuStatue newMob = new EntityAnuStatue(world);
            if (!world.isClientSide) {
                newMob.absMoveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 0, 0);

                world.addFreshEntity(newMob);
            }
            newMob.playSummonSong();
            world.setBlockAndUpdate(new BlockPos(pos.getX() - 1, pos.getY(), pos.getZ()), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(new BlockPos(pos.getX() + 1, pos.getY(), pos.getZ()), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(new BlockPos(pos.getX(), pos.getY(), pos.getZ() - 1), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(new BlockPos(pos.getX(), pos.getY(), pos.getZ() + 1), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(new BlockPos(pos.getX() - 1, pos.getY(), pos.getZ() - 1), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(new BlockPos(pos.getX() + 1, pos.getY(), pos.getZ() + 1), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(new BlockPos(pos.getX() - 1, pos.getY(), pos.getZ() + 1), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(new BlockPos(pos.getX() + 1, pos.getY(), pos.getZ() - 1), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(new BlockPos(pos.getX(), pos.getY(), pos.getZ()), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(new BlockPos(pos.getX(), pos.getY() + 1, pos.getZ()), Blocks.AIR.defaultBlockState());

        }
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}
