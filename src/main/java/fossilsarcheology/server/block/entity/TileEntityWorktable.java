package fossilsarcheology.server.block.entity;

import fossilsarcheology.server.block.WorktableBlock;
import fossilsarcheology.server.container.WorktableContainer;
import fossilsarcheology.server.fabric.transfer.SidedInvWrapper;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.message.MessageOpenBlockPos;
import fossilsarcheology.server.recipe.FAMachineRecipeRegistry;
import fossilsarcheology.server.recipe.RecipeWorktable;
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
import net.minecraft.world.Nameable;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class TileEntityWorktable extends BlockEntity implements ExtendedScreenHandlerFactory<MessageOpenBlockPos>, WorldlyContainer, BlockEntityTicker, Nameable {
    private static final int[] slots_top = new int[]{1}; // input
    private static final int[] slots_bottom = new int[]{2}; // output
    private static final int[] slots_sides = new int[]{0};// fuel
    public int furnaceBurnTime = 0;
    public int currentItemBurnTime = 0;
    public int furnaceCookTime = 0;
    SlottedStackStorage handlerTop = new SidedInvWrapper(this, net.minecraft.core.Direction.UP);
    SlottedStackStorage handlerBottom = new SidedInvWrapper(this, net.minecraft.core.Direction.DOWN);
    SlottedStackStorage handlerSide = new SidedInvWrapper(this, net.minecraft.core.Direction.WEST);
    private NonNullList<ItemStack> stacks = NonNullList.withSize(3, ItemStack.EMPTY);
    private String customName;

    public TileEntityWorktable(BlockPos pos, BlockState blockState) {
        super(FABlockEntityRegistry.getBlockEntityByClass(TileEntityWorktable.class), pos, blockState);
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
    public ItemStack getItem(int var1) {
        return this.stacks.get(var1);
    }

    @Override
    public ItemStack removeItem(int slot, int amount) {
        return ContainerHelper.removeItem(this.stacks, slot, amount);
    }

    @Override
    protected void loadAdditional(CompoundTag var1, HolderLookup.Provider registries) {
        super.loadAdditional(var1, registries);
        this.stacks = NonNullList.withSize(this.getContainerSize(), ItemStack.EMPTY);
        ContainerHelper.loadAllItems(var1, this.stacks, registries);

        this.furnaceBurnTime = var1.getShort("BurnTime");
        this.furnaceCookTime = var1.getShort("CookTime");
        this.currentItemBurnTime = this.getItemBurnTime(this.stacks.get(1));

        if (var1.contains("CustomName")) {
            this.customName = var1.getString("CustomName");
        }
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
        return true;
    }

    @Override
    public void clearContent() {
        this.stacks.clear();
    }

    public int getCookProgressScaled(int var1) {
        return this.furnaceCookTime * var1 / this.timeToSmelt();
    }

    public int getBurnTimeRemainingScaled(int var1) {
        if (this.currentItemBurnTime == 0) {
            this.currentItemBurnTime = timeToSmelt();
        }

        return this.furnaceBurnTime * var1 / this.currentItemBurnTime;
    }

    private int timeToSmelt() {
        if (this.stacks.get(0).isEmpty()) {
            return 3000;
        }

        if (this.stacks.get(0).getItem() == FAItemRegistry.BROKEN_HELMET) {
            return 3000;
        }

        if (this.stacks.get(0).getItem() == FAItemRegistry.BROKEN_SWORD) {
            return 3000;
        }

        return 300;
    }

    @Override
    public void tick(Level world, BlockPos pos, BlockState blockState, BlockEntity blockEntity) {
        boolean var1 = this.furnaceBurnTime > 0;
        boolean var2 = false;

        if (this.furnaceBurnTime > 0) {
            --this.furnaceBurnTime;
        }

        if (!world.isClientSide) {
            if (this.furnaceBurnTime == 0 && this.canSmelt()) {
                this.currentItemBurnTime = this.furnaceBurnTime = this.getItemBurnTime(this.stacks.get(1));

                if (this.furnaceBurnTime > 0) {
                    var2 = true;

                    if (!this.stacks.get(1).isEmpty()) {
                        if (this.stacks.get(1).getItem().hasCraftingRemainingItem()) {
                            this.stacks.set(1, new ItemStack(this.stacks.get(1).getItem().getCraftingRemainingItem()));
                        } else {
                            this.stacks.get(1).shrink(1);
                        }

                        if (this.stacks.get(1).getCount() == 0) {
                            this.stacks.set(1, ItemStack.EMPTY);
                        }
                    }
                }
            }

            if (this.isBurning() && this.canSmelt()) {
                ++this.furnaceCookTime;

                if (this.furnaceCookTime == timeToSmelt()) {
                    this.furnaceCookTime = 0;
                    this.smeltItem();
                    var2 = true;
                }
            } else {
                this.furnaceCookTime = 0;
            }

            if (var1 != this.furnaceBurnTime > 0) {
                var2 = true;
                WorktableBlock.setState(this.furnaceBurnTime > 0, world, pos);
            }
        }

        if (var2) {
            this.setChanged();
        }
    }

    public boolean isBurning() {
        return this.furnaceBurnTime > 0;
    }

    private ItemStack checkSmelt(ItemStack itemstack) {
        RecipeWorktable recipeWorktable = FAMachineRecipeRegistry.getWorktableRecipeForItem(itemstack);
        if (recipeWorktable != null) {
            return recipeWorktable.getOutput();
        }
        return null;
    }

    public void smeltItem() {
        if (this.canSmelt()) {
            ItemStack var1 = this.checkSmelt(this.stacks.get(0));

            if (this.stacks.get(2).isEmpty()) {
                if (var1 != null) {
                    this.stacks.set(2, var1.copy());
                }
            } else if (this.stacks.get(2).getItem() == var1.getItem()) {
                this.stacks.get(2).grow(var1.getCount());
            }

            if (this.stacks.get(0).getItem().hasCraftingRemainingItem()) {
                this.stacks.set(0, new ItemStack(this.stacks.get(0).getItem().getCraftingRemainingItem()));
            } else {
                this.stacks.get(0).shrink(1);
            }

            if (this.stacks.get(0).getCount() <= 0) {
                this.stacks.set(0, ItemStack.EMPTY);
            }
        }
    }

    private boolean canSmelt() {
        if (this.stacks.get(0).isEmpty()) {
            return false;
        } else {
            ItemStack var1 = this.checkSmelt(this.stacks.get(0));
            return var1 != null && !var1.isEmpty() && (this.stacks.get(2).isEmpty() || (ItemStack.isSameItemSameComponents(this.stacks.get(2), var1) && (this.stacks.get(2).getCount() < this.getMaxStackSize() && this.stacks.get(2).getCount() < this.stacks.get(2).getMaxStackSize() || this.stacks.get(2).getCount() < var1.getMaxStackSize())));
        }
    }

    private int getItemBurnTime(ItemStack itemstack) {
        if (itemstack.isEmpty()) {
            return 0;
        } else {
            Item var2 = itemstack.getItem();
            RecipeWorktable recipeWorktable = FAMachineRecipeRegistry.getWorktableRecipeForItem(this.stacks.get(0));
            if (recipeWorktable != null) {
                return var2 == recipeWorktable.getFuel().getItem() ? 300 : 0;
            }
            return 0;
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);

        tag.putShort("BurnTime", (short) this.furnaceBurnTime);
        tag.putShort("CookTime", (short) this.furnaceCookTime);
        ContainerHelper.saveAllItems(tag, this.stacks, registries);

        if (this.customName != null) {
            tag.putString("CustomName", this.customName);
        }
    }

    @Override
    public ItemStack removeItemNoUpdate(int index) {
        return ContainerHelper.takeItem(this.stacks, index);
    }

    @Override
    public void setItem(int index, ItemStack stack) {
        this.stacks.set(index, stack);

        if (!stack.isEmpty() && stack.getCount() > this.getMaxStackSize()) {
            stack.setCount(this.getMaxStackSize());
        }
    }

    @Override
    public int[] getSlotsForFace(Direction side) {
        return side == Direction.DOWN ? slots_bottom : (side == Direction.UP ? slots_sides : slots_top);
    }

    @Override
    public boolean canPlaceItemThroughFace(int index, ItemStack stack, Direction direction) {
        return this.canPlaceItem(index, stack);
    }

    @Override
    public boolean canTakeItemThroughFace(int index, ItemStack stack, Direction direction) {
        return direction != Direction.DOWN || index != 1 || stack.getItem() == Items.BUCKET;
    }

    @Override
    public Component getName() {
        return this.customName != null ? Component.literal(this.customName) : Component.translatable("block.fossil.worktable_idle");
    }

    @Override
    public boolean hasCustomName() {
        return this.customName != null && !this.customName.isEmpty();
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
            if (context != null && blockEntity instanceof TileEntityWorktable worktable) {
                return switch (context) {
                    case UP -> worktable.handlerTop;
                    case DOWN -> worktable.handlerBottom;
                    default -> worktable.handlerSide;
                };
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
        return new WorktableContainer(i, inventory, this);
    }

    @Override
    public Component getDisplayName() {
        if (this.customName != null)
            return Component.literal(this.customName);

        return Component.translatable(this.getBlockState().getBlock().getDescriptionId());
    }
}
