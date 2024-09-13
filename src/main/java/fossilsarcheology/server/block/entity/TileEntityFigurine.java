package fossilsarcheology.server.block.entity;

import fossilsarcheology.server.block.FigurineBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class TileEntityFigurine extends BlockEntity {

    private int figurineType;
    private int figurineRotation;

    public TileEntityFigurine(BlockPos pos, BlockState blockState) {
        super(FABlockEntityRegistry.getBlockEntityByClass(TileEntityFigurine.class), pos, blockState);
        if (blockState.hasProperty(FigurineBlock.VARIANT)) {
            this.figurineType = blockState.getValue(FigurineBlock.VARIANT).ordinal();
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("FigurineType", figurineType);
        tag.putInt("Rot", figurineRotation);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.figurineType = tag.getInt("FigurineType");
        this.figurineRotation = tag.getInt("Rot");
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


    public int getFigurineType() {
        return this.figurineType;
    }

    public void setFigurineType(int par1) {
        this.figurineType = par1;
    }

    public int getFigurineRotation() {
        return this.figurineRotation;
    }

    public void setFigurineRotation(int par1) {
        this.figurineRotation = par1;
    }


}
