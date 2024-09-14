package fossilsarcheology.server.block.entity;

import fossilsarcheology.Revival;
import fossilsarcheology.server.block.FeederBlock;
import fossilsarcheology.server.container.FeederContainer;
import fossilsarcheology.server.entity.prehistoric.Diet;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import fossilsarcheology.server.fabric.CustomDataPacketHandlingBlockEntity;
import fossilsarcheology.server.fabric.transfer.SidedInvWrapper;
import fossilsarcheology.server.message.MessageOpenBlockPos;
import fossilsarcheology.server.message.MessageUpdateFeeder;
import fossilsarcheology.server.util.FoodMappings;
import io.github.fabricators_of_create.porting_lib.transfer.item.SlottedStackStorage;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerPlayer;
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

public class TileEntityFeeder extends BlockEntity implements ExtendedScreenHandlerFactory<MessageOpenBlockPos>, WorldlyContainer, BlockEntityTicker<TileEntityFeeder>, CustomDataPacketHandlingBlockEntity {
    private static final int[] SLOTS_TOP = new int[]{0, 1};
    SlottedStackStorage handlerTop = new SidedInvWrapper(this, Direction.UP);
    public int meat;
    public int plant;
    private int prevMeat;
    private int prevPlant;
    private int tickCount;
    private NonNullList<ItemStack> stacks = NonNullList.withSize(2, ItemStack.EMPTY);
    private String customName;

    public TileEntityFeeder(BlockPos pos, BlockState blockState) {
        super(FABlockEntityRegistry.getBlockEntityByClass(TileEntityFeeder.class), pos, blockState);

        if (ItemStorage.SIDED.getProvider(blockState.getBlock()) == null) {
            ItemStorage.SIDED.registerForBlockEntity(((blockEntity, direction) -> {
                if (direction == Direction.UP)
                    return ((TileEntityFeeder) blockEntity).handlerTop;
                else
                    return null;
            }), FABlockEntityRegistry.getBlockEntityByClass(TileEntityFeeder.class));
        }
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

    public void setCustomName(String name) {
        this.customName = name;
    }

    @Override
    protected void loadAdditional(CompoundTag compound, HolderLookup.Provider registries) {
        super.loadAdditional(compound, registries);
        this.stacks = NonNullList.withSize(this.getContainerSize(), ItemStack.EMPTY);
        ContainerHelper.loadAllItems(compound, this.stacks, registries);
        this.meat = compound.getInt("Meat");
        this.plant = compound.getInt("Plant");
        if (compound.contains("CustomName")) {
            this.customName = compound.getString("CustomName");
        }
    }

    @Override
    protected void saveAdditional(CompoundTag compound, HolderLookup.Provider registries) {
        super.saveAdditional(compound, registries);
        compound.putInt("Meat", this.meat);
        compound.putInt("Plant", this.plant);
        ContainerHelper.saveAllItems(compound, this.stacks, registries);
        /*if (this.hasCustomName()) {
            compound.putString("CustomName", this.customName);
        }*/
    }

    @Override
    public int getMaxStackSize() {
        return 64;
    }

    @Override
    public boolean stillValid(Player player) {
        return this.level.getBlockEntity(this.getBlockPos()) == this && player.distanceToSqr(this.getBlockPos().getX() + 0.5D, this.getBlockPos().getY() + 0.5D, this.getBlockPos().getZ() + 0.5D) <= 64.0D;
    }

    @Override
    public void startOpen(Player player) {

    }

    @Override
    public void stopOpen(Player player) {

    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        if (slot == 0) {
            return FoodMappings.INSTANCE.getItemFoodAmount(stack, Diet.CARNIVORE_EGG) > 0 || FoodMappings.INSTANCE.getItemFoodAmount(stack, Diet.PISCCARNIVORE) > 0;
        }
        if (slot == 1) {
            return FoodMappings.INSTANCE.getItemFoodAmount(stack, Diet.HERBIVORE) > 0;
        }
        return false;
    }

    @Override
    public void clearContent() {
        this.stacks.clear();
    }

    @Override
    public int[] getSlotsForFace(Direction side) {
        return side != Direction.DOWN ? SLOTS_TOP : new int[]{};
    }
    
    @Override
    public boolean canPlaceItemThroughFace(int index, ItemStack stack, Direction direction) {
        return this.canPlaceItem(index, stack);
    }
    
    @Override
    public boolean canTakeItemThroughFace(int index, ItemStack stack, Direction direction) {
        return direction != Direction.DOWN;
    }

    /*@SuppressWarnings("deprecation")
    @Override
    public String getCustomName() {
        return this.hasCustomName() ? Component.literal(this.customName) : Component.translatable("tile.feeder.name");
    }

    @Override
    public boolean hasCustomName() {
        return this.customName != null && this.customName.length() > 0;
    }*/

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        CompoundTag tag = new CompoundTag();
        return ClientboundBlockEntityDataPacket.create(this, (entity, access) -> {
            this.saveAdditional(tag, access);
            return tag;
        });
    }

    @Override
    public void onDataPacket(Connection netManager, ClientboundBlockEntityDataPacket packet) {
        this.loadAdditional(packet.getTag(), Minecraft.getInstance().level.registryAccess());
    }

    public boolean isEmpty(PrehistoricEntityType type) {
        if (type.diet == Diet.CARNIVORE || type.diet == Diet.CARNIVORE_EGG || type.diet == Diet.PISCCARNIVORE || type.diet == Diet.PISCIVORE || type.diet == Diet.INSECTIVORE) {
            return this.meat == 0;
        }
        if (type.diet == Diet.HERBIVORE) {
            return this.plant == 0;
        }
        return type.diet == Diet.OMNIVORE && this.meat == 0 && this.meat == 0;
    }

    public int feedDinosaur(EntityPrehistoric mob) {
        int feedamount = 0;
        if (!this.isEmpty(mob.type)) {
            if (mob.type.diet == Diet.CARNIVORE || mob.type.diet == Diet.CARNIVORE_EGG || mob.type.diet == Diet.PISCCARNIVORE || mob.type.diet == Diet.PISCIVORE || mob.type.diet == Diet.INSECTIVORE) {
                this.meat--;
                this.level.broadcastEntityEvent(mob, (byte) 47);
                feedamount++;
            }
            if (mob.type.diet == Diet.HERBIVORE) {
                this.plant--;
                this.level.broadcastEntityEvent(mob, (byte) 45);
                feedamount++;
            }
            if (mob.type.diet == Diet.OMNIVORE) {
                if (this.meat == 0 && this.plant != 0) {
                    this.meat--;
                    feedamount++;
                } else if (this.meat != 0 && this.plant == 0) {
                    this.meat--;
                    feedamount++;
                } else if (this.meat != 0) {
                    this.meat--;
                    feedamount++;
                }
            }
        }
        if (!this.level.isClientSide) {
            Revival.NETWORK_WRAPPER.sendToAll(new MessageUpdateFeeder(this.getBlockPos(), this.meat, this.plant));
        }
        FeederBlock.updateFeederBlockState(this.plant > 0, this.meat > 0, this.level, this.getBlockPos());
        mob.setHunger(mob.getHunger() + feedamount);
        return feedamount;
    }

    @Override
    public void tick(Level level, BlockPos blockPos, BlockState blockState, TileEntityFeeder blockEntity) {
        this.tickCount++;
        this.prevMeat = this.meat;
        this.prevPlant = this.plant;
        this.meat = Math.max(this.meat, 0);
        this.plant = Math.max(this.plant, 0);
        if (!this.level.isClientSide) {
            if (!this.getItem(0).isEmpty() && this.canPlaceItem(0, this.getItem(0))) {
                if (this.tickCount % 5 == 0 && meat < 10000) {
                    int foodPoints = FoodMappings.INSTANCE.getItemFoodAmount(this.getItem(0), Diet.CARNIVORE_EGG);
                    if (foodPoints > 0) {
                        this.meat += foodPoints;
                        this.removeItem(0, 1);
                    }
                }
            }
            if (!this.getItem(0).isEmpty() && this.canPlaceItem(0, this.getItem(0))) {
                if (this.tickCount % 5 == 0 && meat < 10000) {
                    int foodPoints = FoodMappings.INSTANCE.getItemFoodAmount(this.getItem(0), Diet.PISCIVORE);
                    if (foodPoints > 0) {
                        this.meat += foodPoints;
                        this.removeItem(0, 1);
                    }
                }
            }
            if (!this.getItem(1).isEmpty() && this.canPlaceItem(1, this.getItem(1))) {
                if (this.tickCount % 5 == 0 && plant < 10000) {
                    int foodPoints = FoodMappings.INSTANCE.getItemFoodAmount(this.getItem(1), Diet.HERBIVORE);
                    if (foodPoints > 0) {
                        this.plant += foodPoints;
                        this.removeItem(1, 1);
                    }
                }
            }
            if (this.prevMeat != this.meat || this.prevPlant != this.plant) {
                FeederBlock.updateFeederBlockState(this.plant > 0, this.meat > 0, this.level, this.getBlockPos());
            }
        }
    }

    /*@Override
    public boolean shouldRefresh(Level world, BlockPos blockPos, BlockState oldState, BlockState newSate) {
        return oldState.getBlock() != newSate.getBlock();
    }*/

    public int getMeatBarScaled(int i) {
        return this.meat * i / 10000;
    }

    public int getVegBarScaled(int i) {
        return this.plant * i / 10000;
    }

    /*@SuppressWarnings("unchecked")
    @Override
    public <T> T getCapability(net.minecraftforge.common.capabilities.Capability<T> capability, @javax.annotation.Nullable net.minecraft.core.Direction facing) {
        if (facing != null && capability == net.minecraftforge.items.CapabilityItemHandler.ITEM_HANDLER_CAPABILITY)
            return (T) handlerTop;
        return super.getCapability(capability, facing);
    }*/

    @Override
    public MessageOpenBlockPos getScreenOpeningData(ServerPlayer player) {
        return new MessageOpenBlockPos(this.getBlockPos());
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new FeederContainer(i, inventory, this);
    }

    @Override
    public Component getDisplayName() {
        if (this.customName != null)
            return Component.literal(this.customName);

        return Component.translatable(this.getBlockState().getBlock().getDescriptionId());
    }
}
