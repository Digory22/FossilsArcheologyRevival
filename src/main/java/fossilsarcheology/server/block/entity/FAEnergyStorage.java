package fossilsarcheology.server.block.entity;

import io.github.fabricators_of_create.porting_lib.core.util.INBTSerializable;
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.fabricmc.fabric.api.transfer.v1.transaction.base.SnapshotParticipant;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import team.reborn.energy.api.EnergyStorage;

public class FAEnergyStorage implements EnergyStorage, INBTSerializable<CompoundTag> {

    public int energy;
    protected int capacity;
    protected int maxReceive;
    protected int maxExtract;

    public FAEnergyStorage(int capacity) {
        this(capacity, capacity, capacity, 0);
    }

    public FAEnergyStorage(int capacity, int maxTransfer) {
        this(capacity, maxTransfer, maxTransfer, 0);
    }

    public FAEnergyStorage(int capacity, int maxReceive, int maxExtract) {
        this(capacity, maxReceive, maxExtract, 0);
    }

    public FAEnergyStorage(int capacity, int maxReceive, int maxExtract, int energy) {
        this.capacity = capacity;
        this.maxReceive = maxReceive;
        this.maxExtract = maxExtract;
        this.energy = Math.max(0, Math.min(capacity, energy));
    }

    @Override
    public long insert(long maxAmount, TransactionContext transaction) {
        if (!supportsInsertion())
            return 0;

        var snapshot = new TransactionalInteger(energy);
        snapshot.updateSnapshots(transaction);

        long energyReceived = Math.min(capacity - energy, Math.min(this.maxReceive, maxAmount));
        snapshot.total += energyReceived;

        return energyReceived;
    }

    @Override
    public long extract(long maxAmount, TransactionContext transaction) {
        if (!supportsExtraction())
            return 0;

        var snapshot = new TransactionalInteger(energy);
        snapshot.updateSnapshots(transaction);

        long energyExtracted = Math.min(energy, Math.min(this.maxExtract, maxAmount));
        snapshot.total -= energyExtracted;

        return energyExtracted;
    }

    @Override
    public long getAmount() {
        return energy;
    }

    @Override
    public long getCapacity() {
        return capacity;
    }

    @Override
    public boolean supportsExtraction() {
        return this.maxExtract > 0;
    }

    @Override
    public boolean supportsInsertion() {
        return this.maxReceive > 0;
    }

    @Override
    public CompoundTag serializeNBT(HolderLookup.Provider provider) {
        CompoundTag tag = new CompoundTag();
        tag.putInt("EnergyStored", energy);
        return tag;
    }

    @Override
    public void deserializeNBT(HolderLookup.Provider provider, CompoundTag nbt) {
        energy = nbt.getInt("EnergyStored");
    }

    public class TransactionalInteger extends SnapshotParticipant<Long> {
        public long total;

        public TransactionalInteger(long total) {
            this.total = total;
        }

        @Override
        protected Long createSnapshot() {
            return this.total;
        }

        @Override
        protected void readSnapshot(Long snapshot) {
            this.total = snapshot;
        }

        @Override
        protected void onFinalCommit() {
            energy = (int) total;
        }
    }
}
