package fossilsarcheology.server.block;

import com.mojang.serialization.MapCodec;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import io.github.fabricators_of_create.porting_lib.common.util.PlantType;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class FourTallFlowerBlock extends BushBlock implements DefaultRenderedItem, BonemealableBlock {

    public static final IntegerProperty LAYER = IntegerProperty.create("layer", 0, 3);
    private static final AABB AABB = new AABB(0.30000001192092896D, 0.0D, 0.30000001192092896D, 0.699999988079071D, 1D, 0.699999988079071D);

    public FourTallFlowerBlock(String name) {
        super(Properties.ofFullCopy(Blocks.TALL_GRASS)
            .randomTicks()
            .sound(SoundType.GRASS)
            .strength(0.5f)
            .dynamicShape()
        );
        this.registerDefaultState(this.defaultBlockState().setValue(LAYER, 0));
        FAItemRegistry.setItemId(this, name);
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);

        FlammableBlockRegistry.getDefaultInstance().add(this, 40, 40);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.create(AABB);
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.create(AABB);
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader worldIn, BlockPos pos) {
        if (state.getBlock() == this && state.getValue(LAYER) == 0) {
            BlockState soil = worldIn.getBlockState(pos.below());
            return soil.getBlock().canSustainPlant(soil, worldIn, pos.below(), net.minecraft.core.Direction.UP, this);
        }
        if (state.getBlock() == this && state.getValue(LAYER) != 0) {
            BlockState below = worldIn.getBlockState(pos.below());
            return below.getBlock() == this;
        }
        return this.mayPlaceOn(worldIn.getBlockState(pos.below()), worldIn, pos.below());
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

    @Override
    protected void tick(BlockState state, ServerLevel worldIn, BlockPos pos, RandomSource random) {
        if (!this.canSurvive(state, worldIn, pos)) {
            if (state.getValue(LAYER) == 0) {
                worldIn.addFreshEntity(new ItemEntity(worldIn, pos.getX(), pos.getY(), pos.getZ(), new ItemStack(this)));
            }
            worldIn.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
        }
    }

    @Override
    protected MapCodec<? extends BushBlock> codec() {
        return null;
    }

    @Override
    public boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return super.mayPlaceOn(state, level, pos) && level.getBlockState(pos.above()).isAir() && level.getBlockState(pos.above(2)).isAir() && level.getBlockState(pos.above(3)).isAir();
    }

    @Override
    public void setPlacedBy(Level worldIn, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        worldIn.setBlock(pos, this.defaultBlockState().setValue(LAYER, 0), 2);
        worldIn.setBlock(pos.above(), this.defaultBlockState().setValue(LAYER, 1), 2);
        worldIn.setBlock(pos.above(2), this.defaultBlockState().setValue(LAYER, 2), 2);
        worldIn.setBlock(pos.above(3), this.defaultBlockState().setValue(LAYER, 3), 2);
    }

    private void spreadAsBonemeal(Level world, BlockPos pos) {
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
            if (world.isEmptyBlock(tryPos.above()) && world.isEmptyBlock(tryPos.above(2)) && world.isEmptyBlock(tryPos.above(3)) && world.isEmptyBlock(tryPos.above(4)) && mayPlaceOn(world.getBlockState(tryPos), world, tryPos)) {
                tries++;
                if (!world.isClientSide) {
                    world.setBlock(tryPos.above(), this.defaultBlockState().setValue(LAYER, 0), 2);
                    world.setBlock(tryPos.above(2), this.defaultBlockState().setValue(LAYER, 1), 2);
                    world.setBlock(tryPos.above(3), this.defaultBlockState().setValue(LAYER, 2), 2);
                    world.setBlock(tryPos.above(4), this.defaultBlockState().setValue(LAYER, 3), 2);
                }
            } else {
                continue;
            }
        }
    }

    @Override
    public void playerDestroy(Level worldIn, Player player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack tool) {
        if (state.getValue(LAYER) == 0) {
            worldIn.destroyBlock(pos, true);
            for (int i = 1; i < 3; i++) {
                if (worldIn.getBlockState(pos.above(i)).getBlock() == this) {
                    worldIn.destroyBlock(pos.above(i), false);
                }
            }
        } else {
            worldIn.destroyBlock(pos, false);
        }
        super.playerDestroy(worldIn, player, pos, state, blockEntity, tool);
    }

    @Override
    public PlantType getPlantType(BlockGetter world, BlockPos pos) {
        return PlantType.PLAINS;
    }

    @Override
    public BlockState getPlant(BlockGetter world, BlockPos pos) {
        return defaultBlockState();
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(LAYER);
    }

}
