package fossilsarcheology.server.block.entity;

import fossilsarcheology.server.block.SifterBlock;
import fossilsarcheology.server.container.SifterContainer;
import fossilsarcheology.server.fabric.transfer.SidedInvWrapper;
import fossilsarcheology.server.message.MessageOpenBlockPos;
import fossilsarcheology.server.recipe.FAMachineRecipeRegistry;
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
import net.minecraft.tags.BlockTags;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Nameable;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.Random;

public class TileEntitySifter extends BlockEntity implements ExtendedScreenHandlerFactory<MessageOpenBlockPos>, WorldlyContainer, BlockEntityTicker, Nameable {

    private static final int[] slots_bottom = new int[]{1, 2, 3, 4, 5}; // output
    private static final int[] slots_top = new int[]{0};// fuel
    public int sifterBurnTime = 0;
    public int currentItemBurnTime = 0;
    public int sifterCookTime = 0;
    SlottedStackStorage handlerTop = new SidedInvWrapper(this, net.minecraft.core.Direction.UP);
    SlottedStackStorage handlerBottom = new SidedInvWrapper(this, net.minecraft.core.Direction.DOWN);
    private String customName;
    private NonNullList<ItemStack> stacks = NonNullList.withSize(6, ItemStack.EMPTY);
    private int rawIndex = -1;
    private int spaceIndex = -1;

    public TileEntitySifter(BlockPos pos, BlockState blockState) {
        super(FABlockEntityRegistry.getBlockEntityByClass(TileEntitySifter.class), pos, blockState);
    }

    private static int getItemBurnTime(ItemStack stack) {
        return 100;
    }

    public static boolean isItemFuel(ItemStack stack) {
        return getItemBurnTime(stack) > 0;
    }

    public static boolean isAnalyzable(ItemStack stack) {
        return FAMachineRecipeRegistry.getSifterRecipeForItem(stack) != null;
    }

    public static EnumSiftType getSiftTypeFromStack(ItemStack stack) {
        if (stack.getItem() instanceof BlockItem) {
            Block block = ((BlockItem) stack.getItem()).getBlock();
            BlockState state = block.defaultBlockState();
            if (state.is(BlockTags.SAND) && !(state.is(BlockTags.CONCRETE_POWDER))) {
                return EnumSiftType.SAND;
            }
            if (state.is(BlockTags.DIRT)) {
                return EnumSiftType.GROUND;
            }
        }
        return EnumSiftType.NONE;
    }

    @Override
    public int getContainerSize() {
        return this.stacks.size();
    }

    @Override
    public boolean isEmpty() {
        for (ItemStack stack : this.stacks) {
            if (!stack.isEmpty()) {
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
    public ItemStack removeItem(int slot, int count) {
        if (!this.stacks.get(slot).isEmpty()) {
            if (this.stacks.get(slot).getCount() <= count) {
                ItemStack var3 = this.stacks.get(slot);
                this.stacks.set(slot, ItemStack.EMPTY);
                return var3;
            } else {
                ItemStack var3 = this.stacks.get(slot).split(count);
                if (this.stacks.get(slot).getCount() == 0) {
                    this.stacks.set(slot, ItemStack.EMPTY);
                }
                return var3;
            }
        }
        return ItemStack.EMPTY;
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

    @Override
    protected void loadAdditional(CompoundTag var1, HolderLookup.Provider registries) {
        super.loadAdditional(var1, registries);
        this.stacks = NonNullList.withSize(this.getContainerSize(), ItemStack.EMPTY);
        ContainerHelper.loadAllItems(var1, this.stacks, registries);

        this.sifterBurnTime = var1.getShort("BurnTime");
        this.sifterCookTime = var1.getShort("CookTime");
        this.currentItemBurnTime = 100;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);

        tag.putShort("BurnTime", (short) this.sifterBurnTime);
        tag.putShort("CookTime", (short) this.sifterCookTime);
        ContainerHelper.saveAllItems(tag, this.stacks, registries);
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

    public int getSiftProgressScaled(int var1) {
        return this.sifterCookTime * var1 / 200;
    }

    public int getSiftTimeRemainingScaled(int var1) {
        if (this.currentItemBurnTime == 0) {
            this.currentItemBurnTime = 100;
        }

        return this.sifterBurnTime * var1 / this.currentItemBurnTime;
    }

    public boolean isBurning() {
        return this.sifterBurnTime > 0;
    }

    @Override
    public void tick(Level world, BlockPos pos, BlockState blockState, BlockEntity blockEntity) {
        boolean var1 = this.sifterBurnTime > 0;
        boolean var2 = false;
        if (this.sifterBurnTime > 0) {
            --this.sifterBurnTime;
        }

        if (!world.isClientSide) {
            if (this.sifterBurnTime == 0 && this.canSmelt()) {
                this.currentItemBurnTime = this.sifterBurnTime = 100;

                if (this.sifterBurnTime > 0) {
                    var2 = true;
                }
            }

            if (this.isBurning() && this.canSmelt()) {
                ++this.sifterCookTime;

                if (this.sifterCookTime == 200) {
                    this.sifterCookTime = 0;
                    this.smeltItem();
                    var2 = true;
                }
            } else {
                this.sifterCookTime = 0;
            }

            if (var1 != this.sifterBurnTime > 0) {
                var2 = true;
                SifterBlock.setState(this.sifterBurnTime > 0, world, pos);
            }
        }

        if (var2) {
            this.setChanged();
        }
    }

    private boolean canSmelt() {
        this.spaceIndex = -1;
        this.rawIndex = -1;
        for (int var1 = 0; var1 < 1; ++var1) {
            if (!this.stacks.get(var1).isEmpty()) {
                if (isAnalyzable(this.stacks.get(var1))) {
                    this.rawIndex = var1;
                    break;
                }
            }
        }
        if (this.rawIndex == -1) {
            return false;
        } else {
            for (int var1 = 5; var1 > 0; --var1) {
                if (this.stacks.get(var1).isEmpty()) {
                    this.spaceIndex = var1;
                    break;
                }
            }
            return this.spaceIndex != -1 && this.rawIndex != -1;
        }
    }

    public void smeltItem() {
        if (this.canSmelt()) {
            ItemStack result = ItemStack.EMPTY;
            result = FAMachineRecipeRegistry.getSifterRecipeForItem(this.stacks.get(rawIndex)).generateOutput(new Random());
            for (int slots = 1; slots < 5; slots++) {
                ItemStack stackInSlot = this.stacks.get(slots);
                if (!stackInSlot.isEmpty()) {
                    if (ItemStack.isSameItemSameComponents(stackInSlot, result) && stackInSlot.getCount() + result.getCount() < 64) {
                        stackInSlot.grow(result.getCount());
                        if (this.stacks.get(this.rawIndex).getCount() > 1) {
                            this.stacks.get(this.rawIndex).shrink(1);
                        } else {
                            this.stacks.set(this.rawIndex, ItemStack.EMPTY);
                        }
                        break;
                    }
                } else if (stackInSlot.isEmpty()) {
                    this.stacks.set(slots, result);
                    this.stacks.get(this.rawIndex).shrink(1);
                    break;
                }
            }
        }
    }

    public boolean isStackValidForSlot(int par1, ItemStack par2ItemStack) {
        return par1 <= 8 && (par1 >= 8 || isItemFuel(par2ItemStack));
    }

    @Override
    public boolean canPlaceItem(int par1, ItemStack par2ItemStack) {
        return par1 == 0 && isItemFuel(par2ItemStack);
    }

    @Override
    public void clearContent() {
        this.stacks.clear();
    }

    @Override
    public int[] getSlotsForFace(Direction side) {
        return side == Direction.UP ? slots_top : slots_bottom;
    }

    @Override
    public boolean canPlaceItemThroughFace(int index, ItemStack itemStackIn, Direction direction) {
        return this.canPlaceItem(index, itemStackIn);
    }

    @Override
    public boolean canTakeItemThroughFace(int index, ItemStack stack, Direction direction) {
        return direction != Direction.UP || index != 1 || stack.getItem() == Items.BUCKET;
    }

    @Override
    public Component getName() {
        return Component.translatable("block.fossil.sifter_idle");
    }

    @Override
    public boolean hasCustomName() {
        return false;
    }

    static {
        ItemStorage.SIDED.registerFallback((world, pos, state, blockEntity, context) -> {
            if (context != null && blockEntity instanceof TileEntitySifter sifter) {
                if (context == Direction.DOWN)
                    return sifter.handlerBottom;
                else if (context == Direction.UP)
                    return sifter.handlerTop;
            }

            return null;
        });
    }

    public enum EnumSiftType {
        NONE, GROUND, SAND
    }

    @Override
    public MessageOpenBlockPos getScreenOpeningData(ServerPlayer player) {
        return new MessageOpenBlockPos(this.getBlockPos());
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new SifterContainer(i, inventory, this);
    }

    @Override
    public Component getDisplayName() {
        if (this.customName != null)
            return Component.literal(this.customName);

        return Component.translatable(this.getBlockState().getBlock().getDescriptionId());
    }
}
