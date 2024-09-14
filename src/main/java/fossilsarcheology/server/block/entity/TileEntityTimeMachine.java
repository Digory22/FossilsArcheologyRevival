package fossilsarcheology.server.block.entity;

import fossilsarcheology.server.container.TimeMachineContainer;
import fossilsarcheology.server.fabric.transfer.SidedInvWrapper;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.message.MessageOpenBlockPos;
import io.github.fabricators_of_create.porting_lib.transfer.item.SlottedStackStorage;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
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

public class TileEntityTimeMachine extends BlockEntity implements ExtendedScreenHandlerFactory<MessageOpenBlockPos>, WorldlyContainer, BlockEntityTicker {

    private static final int[] slot = new int[]{0};// fuel
    public int clockCounter;
    public float clockTo;
    public float clockFrom;
    public float clockMulti;
    public float currectFacingAngle;
    public float sendingCurrentFacing;
    public float targetFacingAngle;
    public boolean playerClosing = false;
    SlottedStackStorage handlerTop = new SidedInvWrapper(this, net.minecraft.core.Direction.UP);
    private NonNullList<ItemStack> stacks = NonNullList.withSize(1, ItemStack.EMPTY);
    public int chargeLevel = 0;
    private int restoringLayer = 0;

    public TileEntityTimeMachine(BlockPos pos, BlockState blockState) {
        super(FABlockEntityRegistry.getBlockEntityByClass(TileEntityTimeMachine.class), pos, blockState);
    }

    @Override
    public int[] getSlotsForFace(Direction side) {
        return slot;
    }

    @Override
    public boolean canPlaceItemThroughFace(int index, ItemStack itemStackIn, Direction direction) {
        return true;
    }

    @Override
    public boolean canTakeItemThroughFace(int index, ItemStack stack, Direction direction) {
        return true;
    }

    @Override
    public int getContainerSize() {
        return this.stacks.size();
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public ItemStack getItem(int index) {
        return this.stacks.get(index);
    }

    @Override
    public ItemStack removeItem(int index, int count) {
        if (!this.stacks.get(index).isEmpty()) {
            ItemStack var3;

            if (this.stacks.get(index).getCount() <= count) {
                var3 = this.stacks.get(index);
                this.stacks.set(index, ItemStack.EMPTY);
                return var3;
            } else {
                var3 = this.stacks.get(index).split(count);

                if (this.stacks.get(index).getCount() == 0) {
                    this.stacks.set(index, ItemStack.EMPTY);
                }

                return var3;
            }
        } else {
            return ItemStack.EMPTY;
        }
    }

    @Nullable
    @Override
    public ItemStack removeItemNoUpdate(int index) {
        return ContainerHelper.takeItem(this.stacks, index);
    }

    @Override
    public void setItem(int index, @Nullable ItemStack stack) {
        this.stacks.set(index, stack);

        if (stack != ItemStack.EMPTY && stack.getCount() > this.getMaxStackSize()) {
            stack.setCount(this.getMaxStackSize());
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        //ListTag var2 = tag.getList("Items", 10);
        this.chargeLevel = tag.getShort("chargeLevel");
        this.stacks = NonNullList.withSize(this.getContainerSize(), ItemStack.EMPTY);
        ContainerHelper.loadAllItems(tag, this.stacks, registries);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        //NBTTagList var2 = new NBTTagList();
        tag.putShort("chargeLevel", (short) this.chargeLevel);
        ContainerHelper.saveAllItems(tag, this.stacks, registries);
    }

    @Override
    public int getMaxStackSize() {
        return 64;
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    @Override
    public void startOpen(Player player) {

    }

    @Override
    public void stopOpen(Player player) {

    }

    @Override
    public boolean canPlaceItem(int index, ItemStack stack) {
        return stack.getItem() == FAItemRegistry.ANCIENT_CLOCK;
    }

    @Override
    public void clearContent() {
        this.stacks.clear();
    }

    @Override
    public void tick(Level world, BlockPos pos, BlockState blockState, BlockEntity blockEntity) {
        this.sendingCurrentFacing = this.currectFacingAngle;
        Player var1 = world.getNearestPlayer((float) pos.getX() + 0.5F, (float) pos.getY() + 0.5F, (float) pos.getZ() + 0.5F, 3.0D, false);

        if (var1 != null) {
            this.playerClosing = true;
            double var2 = var1.xo - (double) ((float) pos.getX() + 0.5F);
            double var4 = var1.zo - (double) ((float) pos.getZ() + 0.5F);
            this.targetFacingAngle = (float) Math.atan2(var4, var2) + ((float) Math.PI / 2F);
        } else {
            this.playerClosing = false;
            this.targetFacingAngle += 0.02F;
        }

        while (this.currectFacingAngle >= (float) Math.PI) {
            this.currectFacingAngle -= ((float) Math.PI * 2F);
        }

        while (this.currectFacingAngle < -(float) Math.PI) {
            this.currectFacingAngle += ((float) Math.PI * 2F);
        }

        while (this.targetFacingAngle >= (float) Math.PI) {
            this.targetFacingAngle -= ((float) Math.PI * 2F);
        }

        while (this.targetFacingAngle < -(float) Math.PI) {
            this.targetFacingAngle += ((float) Math.PI * 2F);
        }

        float var6;

        for (var6 = this.targetFacingAngle - this.currectFacingAngle; var6 >= (float) Math.PI; var6 -= ((float) Math.PI * 2F)) {
        }

        while (var6 < -(float) Math.PI) {
            var6 += ((float) Math.PI * 2F);
        }

        this.currectFacingAngle += var6 * 0.4F;
        ++this.clockCounter;
        float var3 = (this.clockFrom - this.clockTo) * 0.4F;
        float var7 = 0.2F;

        if (var3 < -var7) {
            var3 = -var7;
        }

        if (var3 > var7) {
            var3 = var7;
        }

        this.clockMulti += (var3 - this.clockMulti) * 0.9F;
        this.clockTo += this.clockMulti;

        if (this.isClockInPlace() && chargeLevel < 1000) {
            charge();
        }
    }

    private void charge() {
        if (!this.isCharged()) {
            ++this.chargeLevel;
        }
    }

    public int getChargeLevel() {
        return this.chargeLevel;
    }

    public boolean isCharged() {
        return this.chargeLevel == 1000;
    }

    public boolean isClockInPlace() {
        return stacks.get(0).getItem() == FAItemRegistry.ANCIENT_CLOCK;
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

    static {
        ItemStorage.SIDED.registerFallback((world, pos, state, blockEntity, context) -> {
            if (context == Direction.UP && blockEntity instanceof TileEntityTimeMachine timeMachine) {
                return timeMachine.handlerTop;
            }

            return null;
        });
    }

    @Override
    public MessageOpenBlockPos getScreenOpeningData(ServerPlayer player) {
        return new MessageOpenBlockPos(this.getBlockPos());
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new TimeMachineContainer(i, inventory, this);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable(this.getBlockState().getBlock().getDescriptionId());
    }
}
