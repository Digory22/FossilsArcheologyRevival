package fossilsarcheology.server.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.architectury.fluid.FluidStack;
import fossilsarcheology.server.ServerProxy;
import fossilsarcheology.server.block.FAFluidRegistry;
import fossilsarcheology.server.item.FAItemRegistry;
import net.fabricmc.fabric.api.transfer.v1.context.ContainerItemContext;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidStorage;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageUtil;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

public class RecipeTarDrops implements Recipe<SingleRecipeInput> {
    /*public static final RecipeSerializer<RecipeTarDrops> SERIALIZER = new RecipeSerializer<RecipeTarDrops>() {
        @Override
        public MapCodec<RecipeTarDrops> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, RecipeTarDrops> streamCodec() {
            return STREAM_CODEC;
        }
    };*/

    private int number = 1000;

    @Override
    public boolean matches(SingleRecipeInput inv, Level worldIn) {
        int bucketCount = 0;
        for (int i = 0; i < 9; i++) {
            if (inv.getItem(i).getItem() == Items.BUCKET) {
                var fluid = FluidStorage.ITEM.find(inv.getItem(i), null);
                FluidVariant variant = StorageUtil.findExtractableResource(fluid, null);
                if (variant != null && variant.getFluid() == FAFluidRegistry.TAR_FLUID) {
                    bucketCount++;
                }
            }
        }
        return bucketCount == 1;
    }

    @Override
    public ItemStack assemble(SingleRecipeInput input, HolderLookup.Provider registries) {
        return new ItemStack(FAItemRegistry.TARDROP, 4);
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return new ItemStack(FAItemRegistry.TARDROP, 4);
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        //return SERIALIZER;
        return null;
    }

    @Override
    public RecipeType<?> getType() {
        return ServerProxy.TAR_DROPS;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }
}
