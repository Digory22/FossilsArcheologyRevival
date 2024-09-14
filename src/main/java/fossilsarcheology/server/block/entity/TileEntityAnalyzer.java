package fossilsarcheology.server.block.entity;

import fossilsarcheology.Revival;
import fossilsarcheology.server.block.AnalyzerBlock;
import fossilsarcheology.server.container.AnalyzerContainer;
import fossilsarcheology.server.fabric.transfer.SidedInvWrapper;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.message.MessageOpenBlockPos;
import fossilsarcheology.server.recipe.FAMachineRecipeRegistry;
import io.github.fabricators_of_create.porting_lib.transfer.item.SlottedStackStorage;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import team.reborn.energy.api.EnergyStorage;

import java.util.Random;

//@Optional.Interface(iface = "cofh.redstoneflux.api.IEnergyReceiver", modid = "redstoneflux", striprefs = true)
public class TileEntityAnalyzer extends BlockEntity implements ExtendedScreenHandlerFactory<MessageOpenBlockPos>, WorldlyContainer, BlockEntityTicker<TileEntityAnalyzer>, EnergyStorage {
    private static final int[] SLOTS_TOP = new int[]{};
    private static final int[] SLOTS_BOTTOM = new int[]{9, 10, 11, 12};
    private static final int[] SLOTS_SIDES = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8};

    public int analyzeFuelTime = 0;
    public int currentFuelTime = 100;
    public int analyzeTime = 0;
    public FAEnergyStorage energyStorage;
    SlottedStackStorage handlerTop = new SidedInvWrapper(this, net.minecraft.core.Direction.UP);
    SlottedStackStorage handlerBottom = new SidedInvWrapper(this, net.minecraft.core.Direction.DOWN);
    private String customName;
    private NonNullList<ItemStack> stacks = NonNullList.withSize(13, ItemStack.EMPTY);
    private int rawIndex = -1;

    public TileEntityAnalyzer(BlockPos pos, BlockState state) {
        super(FABlockEntityRegistry.getBlockEntityByClass(TileEntityAnalyzer.class), pos, state);
        energyStorage = new FAEnergyStorage(Revival.CONFIG_OPTIONS.machineMaxEnergy, Revival.CONFIG_OPTIONS.machineTransferRate, Revival.CONFIG_OPTIONS.machineTransferRate, 0);
    }

    static {
        EnergyStorage.SIDED.registerFallback((world, pos, state, blockEntity, context) -> {
            if (Revival.CONFIG_OPTIONS.machinesRequireEnergy && blockEntity instanceof TileEntityAnalyzer analyzer) {
                return analyzer;
            }

            return null;
        });

        ItemStorage.SIDED.registerFallback((world, pos, state, blockEntity, context) -> {
            if (context != null && blockEntity instanceof TileEntityAnalyzer analyzer) {
                if (context == Direction.DOWN)
                    return analyzer.handlerBottom;
                else if (context == Direction.UP)
                    return analyzer.handlerTop;
            }

            return null;
        });
    }

    private static int getFuelTime(ItemStack stack) {
        return 100;
    }

    public static boolean isFuel(ItemStack stack) {
        return getFuelTime(stack) > 0;
    }

    public static boolean isAnalyzable(ItemStack stack) {
        return FAMachineRecipeRegistry.getAnalyzerRecipeForItem(stack) != null;
    }

    @Override
    public int getContainerSize() {
        return this.stacks.size();
    }

    @Override
    public boolean isEmpty() {
        for (ItemStack itemstack : this.stacks) {
            if (!itemstack.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public ItemStack getItem(int slot) {
        return this.stacks.get(slot);
    }

    @Override
    public ItemStack removeItem(int slot, int amount) {
        return ContainerHelper.removeItem(this.stacks, slot, amount);
    }

    @Override
    public ItemStack removeItemNoUpdate(int index) {
        return ContainerHelper.takeItem(this.stacks, index);
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        this.stacks.set(slot, stack);
        if (!stack.isEmpty() && stack.getCount() > this.getMaxStackSize()) {
            stack.setCount(this.getMaxStackSize());
        }
    }

    public String getCustomName() {
        return customName;
    }

    public void setCustomName(String name) {
        this.customName = name;
    }

    @Override
    protected void loadAdditional(CompoundTag compound, HolderLookup.Provider registries) {
        super.loadAdditional(compound, registries);
        this.stacks = NonNullList.withSize(this.getContainerSize(), ItemStack.EMPTY);
        ContainerHelper.loadAllItems(compound, this.stacks, registries);
        this.analyzeFuelTime = compound.getShort("FuelTime");
        this.analyzeTime = compound.getShort("AnalyzeTime");
        this.currentFuelTime = 100;
        if (compound.contains("CustomName")) {
            this.customName = compound.getString("CustomName");
        }
        this.energyStorage.deserializeNBT(registries, compound);
    }

    @Override
    protected void saveAdditional(CompoundTag compound, HolderLookup.Provider registries) {
        super.saveAdditional(compound, registries);
        compound.putShort("FuelTime", (short) this.analyzeFuelTime);
        compound.putShort("AnalyzeTime", (short) this.analyzeTime);
        ContainerHelper.saveAllItems(compound, this.stacks, registries);
        /*if (this.hasCustomName()) {
            compound.putString("CustomName", this.customName);
        }*/
        CompoundTag secondTag = this.energyStorage.serializeNBT(registries);
        compound.putInt("EnergyStored", secondTag.getInt("EnergyStored"));
    }

    @Override
    public int getMaxStackSize() {
        return 64;
    }

    public int getAnalyzeProgressScaled(int scale) {
        return this.analyzeTime * scale / 200;
    }

    public boolean isAnalyzing() {
        return this.analyzeFuelTime > 0;
    }

    @Override
    public void tick(Level world, BlockPos pos, BlockState blockState, TileEntityAnalyzer blockEntity) {
        if (Revival.CONFIG_OPTIONS.machinesRequireEnergy) {
            for (Direction facing : Direction.values()) {
                if (world.getBlockEntity(pos.relative(facing)) != null && EnergyStorage.SIDED.find(world, pos.relative(facing), facing.getOpposite()) != null) {
                    EnergyStorage storage = EnergyStorage.SIDED.find(world, pos.relative(facing), facing.getOpposite());
                    if (storage != null) {
                        var transaction = Transaction.openOuter();
                        long energy = storage.extract(Revival.CONFIG_OPTIONS.machineTransferRate, transaction);
                        this.energyStorage.insert(energy, transaction);
                        transaction.commit();
                    }
                }
            }
        }
        boolean fueled = this.analyzeFuelTime > 0;
        boolean dirty = false;
        if (this.analyzeFuelTime > 0) {
            --this.analyzeFuelTime;
        }
        if (!this.level.isClientSide) {
            if (this.analyzeFuelTime == 0 && this.canAnalyze()) {
                this.currentFuelTime = this.analyzeFuelTime = 100;
                dirty = true;
            }
            if (this.isAnalyzing() && this.canAnalyze()) {
                ++this.analyzeTime;
                var transaction = Transaction.openOuter();
                this.energyStorage.extract(Revival.CONFIG_OPTIONS.machineEnergyUsage, transaction);
                transaction.commit();
                if (this.analyzeTime == 200) {
                    this.analyzeTime = 0;
                    this.analyzeItem();
                    dirty = true;
                }
            } else {
                this.analyzeTime = 0;
            }
            if (fueled != this.analyzeFuelTime > 0) {
                dirty = true;
                AnalyzerBlock.setState(this.analyzeFuelTime > 0, this.level, this.getBlockPos());
            }
        }
        if (dirty) {
            this.setChanged();
        }
    }

    private boolean canAnalyze() {
        int spaceIndex = -1;
        this.rawIndex = -1;
        boolean hasPower = true;
        if (Revival.CONFIG_OPTIONS.machinesRequireEnergy) {
            hasPower = this.energyStorage.energy > 0;
        }
        boolean flag = false;
        for (int slot = 0; slot < 9; ++slot) {
            if (!this.stacks.get(slot).isEmpty()) {
                if (isAnalyzable(this.stacks.get(slot))) {
                    this.rawIndex = slot;
                    flag = true;
                    break;
                }
            }
        }
        if (this.rawIndex == -1 || !flag) {
            return false;
        } else {
            for (int slot = 12; slot > 8; --slot) {
                if (this.stacks.get(slot).isEmpty()) {
                    spaceIndex = slot;
                    break;
                }
            }
            return spaceIndex != -1 && this.rawIndex != -1 && hasPower;
        }
    }

    public void analyzeItem() {
        if (this.canAnalyze()) {
            ItemStack output = ItemStack.EMPTY;
            RandomSource random = this.level.random;
            ItemStack input = this.stacks.get(rawIndex);
            output = FAMachineRecipeRegistry.getAnalyzerRecipeForItem(input).generateOutput(new Random());
            if (output.getCount() > 1) {
                int maxCount = output.getCount() - 1;
                output.setCount(1 + random.nextInt(maxCount));
            }
            if (!output.isEmpty()) {
                for (int slot = 9; slot < 13; slot++) {
                    ItemStack stack = this.stacks.get(slot);
                    if (stack.isEmpty()) {
                        this.stacks.set(slot, output);
                        break;
                    } else {
                        if (ItemStack.isSameItemSameComponents(stack, output) && stack.getCount() + output.getCount() < 64) {
                            stack.setCount(stack.getCount() + output.getCount());
                            break;
                        }
                    }
                }
            }
            input.shrink(1);
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return this.level.getBlockEntity(this.getBlockPos()) == this && player.distanceToSqr(this.getBlockPos().getX() + 0.5D, this.getBlockPos().getY() + 0.5D, this.getBlockPos().getZ() + 0.5D) <= 64.0D;
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return (slot != 1 || isFuel(stack));
    }

    @Override
    public void clearContent() {
        this.stacks.clear();
    }

    @Override
    public void startOpen(Player player) {
        for (int slots = 12; slots > 8; --slots) {
            if (!this.stacks.get(slots).isEmpty()) {
                if (this.stacks.get(slots).getItem() == FAItemRegistry.STONE_TABLET) {
                    //player.addStat(FossilAchievements.TABLET, 1);
                }
            }
        }
    }

    @Override
    public void stopOpen(Player player) {
    }

    @Override
    public int[] getSlotsForFace(Direction side) {
        return side == Direction.DOWN ? SLOTS_BOTTOM : SLOTS_SIDES;
    }

    @Override
    public boolean canPlaceItemThroughFace(int index, ItemStack stack, Direction direction) {
        return this.canPlaceItem(index, stack);
    }

    @Override
    public boolean canTakeItemThroughFace(int index, ItemStack stack, Direction direction) {
        return direction != Direction.DOWN || index != 1;
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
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
    public boolean supportsInsertion() {
        return Revival.CONFIG_OPTIONS.machinesRequireEnergy;
    }

    @Override
    public boolean supportsExtraction() {
        return false;
    }

    @Override
    public MessageOpenBlockPos getScreenOpeningData(ServerPlayer player) {
        return new MessageOpenBlockPos(this.getBlockPos());
    }

    @Override
    public Component getDisplayName() {
        if (this.customName != null)
            return Component.literal(this.customName);

        return Component.translatable(this.getBlockState().getBlock().getDescriptionId());
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new AnalyzerContainer(i, inventory, this);
    }
}
