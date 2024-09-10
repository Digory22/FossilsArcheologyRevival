package fossilsarcheology.server.block;

import com.mojang.serialization.MapCodec;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import io.github.fabricators_of_create.porting_lib.common.util.IPlantable;
import io.github.fabricators_of_create.porting_lib.common.util.PlantType;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Random;

public class TallFlowerBlock extends DoublePlantBlock implements DefaultRenderedItem, BonemealableBlock, IPlantable {
    public TallFlowerBlock(String name) {
        super(Properties.ofFullCopy(Blocks.TALL_GRASS)
            .sound(SoundType.GRASS)
            .randomTicks()
        );
        FAItemRegistry.setItemId(this, name);
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
        this.registerDefaultState(this.defaultBlockState().setValue(HALF, DoubleBlockHalf.LOWER));

        FlammableBlockRegistry.getDefaultInstance().add(this, 5, 5);
    }

    @Override
    public MapCodec<? extends DoublePlantBlock> codec() {
        return null;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.create(new AABB(0.30000001192092896D, 0.0D, 0.30000001192092896D, 0.699999988079071D, 1D, 0.699999988079071D));
    }

    @Override
    protected boolean canBeReplaced(BlockState state, BlockPlaceContext useContext) {
        if (this == FABlockRegistry.MUTANT_FLOWER) {
            return useContext.getLevel().isEmptyBlock(useContext.getClickedPos().above()) && useContext.getLevel().getBlockState(useContext.getClickedPos().below()).isSolid();
        }
        return super.canBeReplaced(state, useContext) && useContext.getLevel().isEmptyBlock(useContext.getClickedPos().above());
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader worldIn, BlockPos pos) {
        if (state.getValue(HALF) == DoubleBlockHalf.UPPER) {
            //worldIn.setBlockAndUpdate(pos.down(), this.defaultBlockState().setValue(HALF, DoubleBlockHalf.LOWER), 2);
            return worldIn.getBlockState(pos.below()).getBlock() == this;
        } else {
            BlockState iblockstate = worldIn.getBlockState(pos.above());
            if (this == FABlockRegistry.MUTANT_FLOWER) {
                return iblockstate.getBlock() == this && worldIn.getBlockState(pos.below()).isSolid();
            }
            return iblockstate.getBlock() == this && super.canSurvive(iblockstate, worldIn, pos);
        }
    }

    @Override
    public void setPlacedBy(Level worldIn, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        worldIn.setBlock(pos, this.defaultBlockState().setValue(HALF, DoubleBlockHalf.LOWER), 2);
        worldIn.setBlock(pos.above(), this.defaultBlockState().setValue(HALF, DoubleBlockHalf.UPPER), 2);
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel worldIn, RandomSource random, BlockPos pos, BlockState state) {
        spreadAsBonemeal(worldIn, pos);
    }

    private void spreadAsBonemeal(Level world, BlockPos pos) {
        RandomSource rand = RandomSource.create();
        if (world.isClientSide) {
            world.addParticle(ParticleTypes.HAPPY_VILLAGER, pos.getX() + (rand.nextDouble() - 0.5D), pos.getY() + rand.nextDouble(), pos.getZ() + (rand.nextDouble() - 0.5D), 0.0D, 0.0D, 0.0D);
            world.addParticle(ParticleTypes.HAPPY_VILLAGER, pos.getX() + (rand.nextDouble() - 0.5D), pos.getY() + rand.nextDouble(), pos.getZ() + (rand.nextDouble() - 0.5D), 0.0D, 0.0D, 0.0D);
            world.addParticle(ParticleTypes.HAPPY_VILLAGER, pos.getX() + (rand.nextDouble() - 0.5D), pos.getY() + rand.nextDouble(), pos.getZ() + (rand.nextDouble() - 0.5D), 0.0D, 0.0D, 0.0D);
        }
        int maxTries = rand.nextInt(2);
        int tries = 0;
        int timeout = 0;
        while (tries < maxTries && timeout < 101) {
            timeout++;
            BlockPos tryPos = pos.offset(rand.nextInt(10) - 4, rand.nextInt(8) - 4, rand.nextInt(10) - 4);
            if (world.isEmptyBlock(tryPos.above()) && world.isEmptyBlock(tryPos.above(2)) && ((world.getBlockState(tryPos).is(BlockTags.DIRT) || world.getBlockState(tryPos).is(Blocks.FARMLAND)))) {
                tries++;
                if (!world.isClientSide) {
                    world.setBlock(tryPos.above(), this.defaultBlockState().setValue(HALF, DoubleBlockHalf.LOWER), 2);
                    world.setBlock(tryPos.above(2), this.defaultBlockState().setValue(HALF, DoubleBlockHalf.UPPER), 2);
                }
            } else {
                continue;
            }
        }
    }

    @Override
    public PlantType getPlantType(BlockGetter world, BlockPos pos) {
        return PlantType.PLAINS;
    }

    @Override
    public BlockState getPlant(BlockGetter world, BlockPos pos) {
        return defaultBlockState();
    }
}
