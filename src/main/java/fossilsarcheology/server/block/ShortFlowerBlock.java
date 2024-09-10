package fossilsarcheology.server.block;

import com.mojang.serialization.MapCodec;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import io.github.fabricators_of_create.porting_lib.tags.Tags;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.BlockHitResult;

import java.util.Random;

public class ShortFlowerBlock extends BushBlock implements DefaultRenderedItem {

    public ShortFlowerBlock(String name) {
        super(Properties.ofFullCopy(Blocks.CORNFLOWER) // <3
            .randomTicks()
            .sound(SoundType.GRASS)
        );
        FAItemRegistry.setItemId(this, name);
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);

        FlammableBlockRegistry.getDefaultInstance().add(this, 20, 20);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level worldIn, BlockPos pos, Player playerIn, InteractionHand hand, BlockHitResult hitResult) {
        if (this == FABlockRegistry.BENNETTITALES_SMALL_FLOWER) {
            this.grow(FABlockRegistry.BENNETTITALES_LARGE_FLOWER, playerIn.getItemInHand(hand), worldIn, pos, playerIn);
            return ItemInteractionResult.SUCCESS;
        } else if (this == FABlockRegistry.HORSETAIL_SMALL_FLOWER) {
            this.grow(FABlockRegistry.HORSETAIL_LARGE_FLOWER, playerIn.getItemInHand(hand), worldIn, pos, playerIn);
            return ItemInteractionResult.SUCCESS;
        } else {
            this.spreadAsBonemeal(playerIn.getItemInHand(hand), worldIn, pos, playerIn);
        }
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    private void spreadAsBonemeal(ItemStack itemstack, Level world, BlockPos pos, Player player) {
        if (itemstack != null) {
            if (itemstack.getItem() != null) {
                if (itemstack.is(Tags.Items.DYES)) {
                    if (itemstack.is(Tags.Items.DYES_BLACK)) {
                        RandomSource rand = RandomSource.create();
                        if (world.isClientSide) {
                            world.addParticle(ParticleTypes.HAPPY_VILLAGER, pos.getX() + (rand.nextDouble() - 0.5D), pos.getY() + rand.nextDouble(), pos.getZ() + (rand.nextDouble() - 0.5D), 0.0D, 0.0D, 0.0D);
                            world.addParticle(ParticleTypes.HAPPY_VILLAGER, pos.getX() + (rand.nextDouble() - 0.5D), pos.getY() + rand.nextDouble(), pos.getZ() + (rand.nextDouble() - 0.5D), 0.0D, 0.0D, 0.0D);
                            world.addParticle(ParticleTypes.HAPPY_VILLAGER, pos.getX() + (rand.nextDouble() - 0.5D), pos.getY() + rand.nextDouble(), pos.getZ() + (rand.nextDouble() - 0.5D), 0.0D, 0.0D, 0.0D);
                        }
                        int maxTries = rand.nextInt(3);
                        int tries = 0;
                        int timeout = 0;
                        while (tries < maxTries && timeout < 101) {
                            timeout++;
                            BlockPos tryPos = pos.offset(rand.nextInt(10) - 4, rand.nextInt(8) - 4, rand.nextInt(10) - 4);
                            if (world.isEmptyBlock(tryPos.above()) && canSurvive(world.getBlockState(tryPos), world, tryPos)) {
                                tries++;
                                if (!world.isClientSide) {
                                    world.setBlock(tryPos.above(), this.defaultBlockState(), 3);
                                }
                            } else {
                                continue;
                            }
                        }

                        if (!player.isCreative()) {
                            itemstack.shrink(1);
                        }
                    }
                }
            }
        }
        world.setBlock(pos, this.defaultBlockState(), 3);
    }

    public void grow(TallFlowerBlock plantBlock, ItemStack itemstack, Level world, BlockPos pos, Player player) {
        if (itemstack != null && world.isEmptyBlock(pos.above())) {
            if (itemstack.getItem() != null) {
                if (itemstack.is(Tags.Items.DYES)) {
                    if (itemstack.is(Tags.Items.DYES_BLACK)) {
                        RandomSource rand = RandomSource.create();
                        world.addParticle(ParticleTypes.HAPPY_VILLAGER, pos.getX() + (rand.nextDouble() - 0.5D), pos.getY() + rand.nextDouble(), pos.getZ() + (rand.nextDouble() - 0.5D), 0.0D, 0.0D, 0.0D);
                        world.setBlockAndUpdate(pos, plantBlock.defaultBlockState().setValue(TallFlowerBlock.HALF, DoubleBlockHalf.LOWER));
                        world.setBlockAndUpdate(pos.above(), plantBlock.defaultBlockState().setValue(TallFlowerBlock.HALF, DoubleBlockHalf.UPPER));
                        if (!player.isCreative()) {
                            itemstack.shrink(1);
                        }
                    }
                }
            }
        }
    }

    @Override
    protected MapCodec<? extends BushBlock> codec() {
        return null;
    }
}
