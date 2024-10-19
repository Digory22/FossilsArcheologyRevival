package fossilsarcheology.server.block.entity;

import fossilsarcheology.Revival;
import fossilsarcheology.server.block.CultivateBlock;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.container.CultivateContainer;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import fossilsarcheology.server.fabric.transfer.TransferSerializer;
import fossilsarcheology.server.item.DNAItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.message.MessageOpenBlockPos;
import fossilsarcheology.server.recipe.FAMachineRecipeRegistry;
import fossilsarcheology.server.util.TransferUtil;
import io.github.fabricators_of_create.porting_lib.transfer.item.ItemStackHandler;
import io.github.fabricators_of_create.porting_lib.transfer.item.SlottedStackStorage;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.SlottedStorage;
import net.fabricmc.fabric.api.transfer.v1.storage.base.CombinedSlottedStorage;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.Nameable;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import team.reborn.energy.api.EnergyStorage;

import java.util.List;
import java.util.Map;
import java.util.Random;

public class TileEntityCultivate extends BlockEntity implements BlockEntityTicker<TileEntityCultivate>, Nameable, EnergyStorage, Container, ExtendedScreenHandlerFactory<MessageOpenBlockPos> {
    public final SlottedStackStorage inputInventory = new ItemStackHandler(1);
    public final SlottedStackStorage fuelInventory = new ItemStackHandler(1);
    private final SlottedStackStorage outputInventory = new ItemStackHandler(1);
    public final SlottedStorage<ItemVariant> globalInventory = new CombinedSlottedStorage<>(List.of(this.inputInventory, this.fuelInventory, this.outputInventory));
    public final SlottedStackStorage wrappedOutputInventory = new DirectionalInvWrapper(this.outputInventory, DirectionalInvWrapper.Mode.OUTPUT);
    public int fuelTime = 0;
    public int totalFuelTime = 0;
    public int cultivationTime = 0;
    public boolean isActive;
    public boolean isPlant;
    public FAEnergyStorage energyStorage;
    private Component customName;
    private final ContainerData dataAccess;

    public TileEntityCultivate(BlockPos pos, BlockState state) {
        super(FABlockEntityRegistry.getBlockEntityByClass(TileEntityCultivate.class), pos, state);
        energyStorage = new FAEnergyStorage(Revival.CONFIG_OPTIONS.machineMaxEnergy, Revival.CONFIG_OPTIONS.machineTransferRate, Revival.CONFIG_OPTIONS.machineTransferRate, 0);

        dataAccess = new ContainerData() {
            @Override
            public int get(int index) {
                return switch (index) {
                    case CultivateContainer.FUEL_TIME_ID -> fuelTime;
                    case CultivateContainer.CULTIVATE_TIME_ID -> cultivationTime;
                    case CultivateContainer.ENERGY_ID -> energyStorage.energy;
                    case CultivateContainer.DNA_TYPE_ID -> getDNAType();
                    case CultivateContainer.TOTAL_FUEL_TIME_ID -> totalFuelTime;
                    default -> 0;
                };
            }

            @Override
            public void set(int index, int value) {
                switch (index) {
                    case CultivateContainer.FUEL_TIME_ID -> fuelTime = value;
                    case CultivateContainer.CULTIVATE_TIME_ID -> cultivationTime = value;
                    case CultivateContainer.ENERGY_ID -> energyStorage.energy = value;
                    case CultivateContainer.TOTAL_FUEL_TIME_ID -> totalFuelTime = value;
                };
            }

            @Override
            public int getCount() {
                return 5;
            }
        };
    }

    public static int getFuelValue(ItemStack stack) {
        for (Map.Entry<ItemStack, Integer> values : FAMachineRecipeRegistry.cultivateFuelValues.entrySet()) {
            if (ItemStack.isSameItem(values.getKey(), stack)) {
                return values.getValue();
            }
        }
        return 0;
    }

    public static int getItemFuelTime(ItemStack stack) {
        if (!stack.isEmpty()) {
            ItemStack output = new ItemStack(stack.getItem(), 1);
            return getFuelValue(output);
        }
        return 0;
    }

    public static ItemStack getCultivationOutput(ItemStack input) {
        if (input.getItem() == FAItemRegistry.FOSSIL_SEED_FERN) {
            return new ItemStack(FAItemRegistry.FERN_SEED, 1);
        }
        if (input.getItem() == FAItemRegistry.PALAE_SAPLING_FOSSIL) {
            return new ItemStack(Item.byBlock(FABlockRegistry.PALM_SAPLING), 1);
        }
        if (input.getItem() == FAItemRegistry.CALAMITES_SAPLING_FOSSIL) {
            return new ItemStack(Item.byBlock(FABlockRegistry.CALAMITES_SAPLING), 1);
        }
        if (input.getItem() == FAItemRegistry.FOSSIL_SEED) {
            var stack = new ItemStack(FAItemRegistry.SEED, 1);
            stack.applyComponents(input.getComponents());
            return stack;
        }

        if (PrehistoricEntityType.getEgg(input.getItem()) != null) {
            return new ItemStack(PrehistoricEntityType.getEgg(input.getItem()), 1);
        }

        if (PrehistoricEntityType.getEmbryo(input.getItem()) != null) {
            return new ItemStack(PrehistoricEntityType.getEmbryo(input.getItem()), 1);
        }
        if (PrehistoricEntityType.getBestBirdEgg(input.getItem()) != null) {
            return new ItemStack(PrehistoricEntityType.getBestBirdEgg(input.getItem()), 1);
        }

        return ItemStack.EMPTY;
    }

    public static boolean canPutStackInInput(ItemStack stack) {
        if (stack != null && !stack.isEmpty()) {
            ItemStack cultivatedStack = FAMachineRecipeRegistry.getCultivateResult(stack).copy();
            return !cultivatedStack.isEmpty();
        }
        return false;
    }

    @Override
    protected void loadAdditional(CompoundTag nbt, HolderLookup.Provider registries) {
        super.loadAdditional(nbt, registries);
        TransferSerializer.readNBT(this.globalInventory, nbt.getCompound("inventory"));

        this.fuelTime = nbt.getShort("fuel_time");
        this.cultivationTime = nbt.getShort("cultivation_time");
        this.isPlant = nbt.getBoolean("is_plant");
        this.totalFuelTime = getItemFuelTime(this.fuelInventory.getStackInSlot(0));
        this.energyStorage.deserializeNBT(registries, nbt);

        if (nbt.contains("CustomName")) {
            this.customName = Component.Serializer.fromJson(nbt.getString("CustomName"), registries);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag nbt, HolderLookup.Provider registries) {
        super.saveAdditional(nbt, registries);
        nbt.put("inventory", TransferSerializer.writeNBT(this.globalInventory));
        nbt.putShort("fuel_time", (short) this.fuelTime);
        nbt.putBoolean("is_plant", this.isPlant);
        nbt.putShort("cultivation_time", (short) this.cultivationTime);
        if (customName != null) {
            nbt.putString("CustomName", Component.Serializer.toJson(customName, registries));
        }
        CompoundTag secondTag = this.energyStorage.serializeNBT(registries);
        nbt.putInt("EnergyStored", secondTag.getInt("EnergyStored"));
    }

    private boolean isSeed(ItemStack stack) {
        return stack.getItem() == FAItemRegistry.FOSSIL_SEED_FERN || stack.getItem() == FAItemRegistry.CALAMITES_SAPLING_FOSSIL || stack.getItem() == FAItemRegistry.PALAE_SAPLING_FOSSIL || stack.getItem() == FAItemRegistry.FOSSIL_SEED;
    }

    @Override
    public void tick(Level world, BlockPos pos, BlockState blockState, TileEntityCultivate blockEntity) {
        if (Revival.CONFIG_OPTIONS.machinesRequireEnergy) {
            for (Direction facing : Direction.values()) {
                if (world.getBlockEntity(pos.relative(facing)) != null && EnergyStorage.SIDED.find(world, pos.relative(facing), facing.getOpposite()) != null) {
                    EnergyStorage storage = EnergyStorage.SIDED.find(world, pos.relative(facing), facing.getOpposite());
                    if (storage != null) {
                        try (Transaction transaction = Transaction.openOuter()) {
                            long energy = storage.extract(Revival.CONFIG_OPTIONS.machineTransferRate, transaction);
                            this.energyStorage.insert(energy, transaction);
                            transaction.commit();
                        }
                    }
                }
            }
        }
        boolean wasActive = this.cultivationTime > 0;
        boolean dirty = false;
        isActive = this.cultivationTime > 0;
        if (this.inputInventory.getStackInSlot(0).isEmpty()) {
            isPlant = isSeed((this.inputInventory.getStackInSlot(0)));
        }
        if (this.fuelTime > 0) {
            if (!Revival.CONFIG_OPTIONS.machinesRequireEnergy || energyStorage.energy > 0) {
                --this.fuelTime;
            }
        }

        if (!level.isClientSide) {
            if (this.fuelTime == 0 && this.canCultivate(null)) {
                ItemStack fuelStack = this.fuelInventory.getStackInSlot(0);
                this.totalFuelTime = this.fuelTime = getItemFuelTime(fuelStack);

                if (this.fuelTime > 0) {
                    dirty = true;

                    if (!fuelStack.isEmpty()) {
                        ItemStack containerItem = fuelStack.getItem().getRecipeRemainder(fuelStack);
                        if (!containerItem.isEmpty()) {
                            this.fuelInventory.setStackInSlot(0, containerItem);
                        } else {
                            fuelStack.shrink(1);
                        }
                    }
                }
            }

            if (this.fuelTime > 0 && this.canCultivate(null)) {
                this.cultivationTime++;
                try (Transaction transaction = Transaction.openOuter()) {
                    this.energyStorage.extract(Revival.CONFIG_OPTIONS.machineEnergyUsage, transaction);
                    if (this.cultivationTime >= 6000) {
                        this.cultivationTime = 0;
                        this.cultivate(transaction);
                        dirty = true;
                    }
                    transaction.commit();
                }
            } else if (this.cultivationTime != 0 && !this.canCultivate(null)) {
                this.cultivationTime = 0;
            }

            if (wasActive != this.cultivationTime > 0) {
                dirty = true;
                isPlant = isSeed((this.inputInventory.getStackInSlot(0)));
                CultivateBlock.setState(this.cultivationTime > 0, world, pos);
            }
        }

        if (dirty) {
            this.setChanged();
        }

        if (this.cultivationTime == 3001 && new Random().nextInt(100) < 20) {
            FABlockRegistry.CULTIVATE_IDLE.onBlockRemovalLost(world, pos, true);
        }
    }

    private boolean canCultivate(Transaction tx) {
        boolean hasPower = true;
        if (Revival.CONFIG_OPTIONS.machinesRequireEnergy) {
            hasPower = this.energyStorage.energy > 0;
        }
        ItemStack inputStack = this.inputInventory.getStackInSlot(0);
        if (!inputStack.isEmpty()) {
            ItemStack cultivatedStack = FAMachineRecipeRegistry.getCultivateResult(inputStack).copy();
            if (cultivatedStack.isEmpty()) {
                return false;
            }

            if (hasPower) {
                try (Transaction transaction = Transaction.openNested(tx)) {
                    var simulatedInsert = this.outputInventory.insertSlot(0, ItemVariant.of(cultivatedStack), cultivatedStack.getCount(), transaction);
                    transaction.abort();

                    return simulatedInsert > 0L;
                }
            }
        }
        return false;
    }

    public void cultivate(Transaction tx) {
        if (this.canCultivate(tx)) {
            try (Transaction transaction = tx.openNested()) {
                ItemStack inputStack = this.inputInventory.getStackInSlot(0).copyWithCount(1);
                this.inputInventory.extractSlot(0, ItemVariant.of(inputStack), 1, transaction);
                ItemStack cultivatedStack = FAMachineRecipeRegistry.getCultivateResult(inputStack).copy();
                this.outputInventory.insertSlot(0, ItemVariant.of(cultivatedStack), cultivatedStack.getCount(), transaction);
                transaction.commit();

                ItemStack containerStack = inputStack.getItem().getRecipeRemainder(inputStack);
                if (!containerStack.isEmpty()) {
                    this.inputInventory.setStackInSlot(0, containerStack);
                }
            }
        }
    }

    public void setCustomName(Component name) {
        this.customName = name;
    }

    public int getDNAType() {
        ItemStack inputStack = this.inputInventory.getStackInSlot(0);
        if (!inputStack.isEmpty()) {
            if (inputStack.getItem() == PrehistoricEntityType.COELACANTH.dnaItem || inputStack.getItem() == PrehistoricEntityType.STURGEON.dnaItem || inputStack.getItem() == PrehistoricEntityType.ALLIGATOR_GAR.dnaItem) {
                return 1;
            }
            if (inputStack.getItem() == FAItemRegistry.FOSSIL_SEED_FERN || inputStack.getItem() == FAItemRegistry.CALAMITES_SAPLING_FOSSIL || inputStack.getItem() == FAItemRegistry.PALAE_SAPLING_FOSSIL
                    || inputStack.getItem() == FAItemRegistry.SIGILLARIA_SAPLING_FOSSIL || inputStack.getItem() == FAItemRegistry.CORDAITES_SAPLING_FOSSIL || inputStack.getItem() == FAItemRegistry.FOSSIL_SEED) {
                return 2;
            }
            if (inputStack.getItem() instanceof DNAItem && ((DNAItem) inputStack.getItem()).isBugDNA()) {
                return 3;
            }
        }
        return 0;
    }

    static {
        EnergyStorage.SIDED.registerFallback((world, pos, state, blockEntity, context) -> {
            if (Revival.CONFIG_OPTIONS.machinesRequireEnergy && blockEntity instanceof TileEntityCultivate cultivate) {
                return cultivate.energyStorage;
            }

            return null;
        });

        ItemStorage.SIDED.registerFallback((world, pos, state, blockEntity, context) -> {
            if (blockEntity instanceof TileEntityCultivate cultivate) {
                if (context == null) {
                    return cultivate.globalInventory;
                } else if (context == Direction.UP) {
                    return cultivate.inputInventory;
                } else if (context == Direction.DOWN) {
                    return cultivate.wrappedOutputInventory;
                } else {
                    return cultivate.fuelInventory;
                }
            }

            return null;
        });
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

    @Override
    public Component getName() {
        return this.hasCustomName() ? this.customName : Component.translatable("block.fossil.culture_vat_idle");
    }

    @Override
    public boolean hasCustomName() {
        return this.customName != null && !this.customName.getString().isEmpty();
    }

    @Override
    public long insert(long maxAmount, TransactionContext transaction) {
        return energyStorage.insert(maxAmount, transaction);
    }

    @Override
    public long getAmount() {
        return energyStorage.getAmount();
    }

    @Override
    public long getCapacity() {
        return energyStorage.getCapacity();
    }

    @Override
    public long extract(long maxAmount, TransactionContext transaction) {
        return 0;
    }

    @Override
    public boolean supportsExtraction() {
        return false;
    }

    @Override
    public boolean supportsInsertion() {
        return Revival.CONFIG_OPTIONS.machinesRequireEnergy;
    }

    @Override
    public int getContainerSize() {
        return 3;
    }

    @Override
    public boolean isEmpty() {
        return TransferUtil.isEmpty(this.globalInventory);
    }

    @Override
    public ItemStack getItem(int slot) {
        var variant = this.globalInventory.getSlot(slot);
        return variant.getResource().toStack((int) variant.getAmount());
    }

    @Override
    public ItemStack removeItem(int slot, int amount) {
        var variant = this.globalInventory.getSlot(slot);
        var total = io.github.fabricators_of_create.porting_lib.transfer.TransferUtil.extract(this.globalInventory, variant.getResource(), amount);
        return variant.getResource().toStack((int) total);
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        var variant = this.globalInventory.getSlot(slot);
        var total = io.github.fabricators_of_create.porting_lib.transfer.TransferUtil.simulateExtractView(variant, variant.getResource(), variant.getAmount());
        return variant.getResource().toStack((int) total);
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        var variant = this.globalInventory.getSlot(slot);
        var remove = io.github.fabricators_of_create.porting_lib.transfer.TransferUtil.insert(variant, ItemVariant.of(stack), stack.getCount());
        stack.setCount(stack.getCount() - (int) remove);
    }

    @Override
    public boolean stillValid(Player player) {
        return player.distanceToSqr(this.getBlockPos().getCenter()) <= 8 * 8;
    }

    @Override
    public void clearContent() {
        TransferUtil.clear(this.globalInventory);
    }

    @Override
    public MessageOpenBlockPos getScreenOpeningData(ServerPlayer player) {
        return new MessageOpenBlockPos(this.getBlockPos());
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new CultivateContainer(i, inventory, this, dataAccess);
    }

    @Override
    public Component getDisplayName() {
        if (this.customName != null)
            return this.customName;

        return Component.translatable(this.getBlockState().getBlock().getDescriptionId());
    }
}
