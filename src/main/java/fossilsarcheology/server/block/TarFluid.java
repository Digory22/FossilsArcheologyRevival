package fossilsarcheology.server.block;

import fossilsarcheology.Revival;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.item.FAItemRegistry;
import io.github.fabricators_of_create.porting_lib.fluids.BaseFlowingFluid;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;

public abstract class TarFluid extends BaseFlowingFluid {
    protected TarFluid() {
        super(new BaseFlowingFluid.Properties(
            () -> FAFluidRegistry.TAR_FLUID_TYPE,
            () -> FAFluidRegistry.TAR_FLUID,
            () -> FAFluidRegistry.TAR_FLUID_FLOWING
        ));
    }

    @Override
    public Fluid getFlowing() {
        return FAFluidRegistry.TAR_FLUID_FLOWING;
    }

    @Override
    public Fluid getSource() {
        return FAFluidRegistry.TAR_FLUID;
    }

    @Override
    protected void beforeDestroyingBlock(LevelAccessor level, BlockPos pos, BlockState state) {
        BlockEntity blockEntity = state.hasBlockEntity() ? level.getBlockEntity(pos) : null;
        Block.dropResources(state, level, pos, blockEntity);
    }

    @Override
    protected void animateTick(Level worldIn, BlockPos pos, FluidState state, RandomSource rand) {
        if (rand.nextInt(200) == 0) {
            worldIn.playLocalSound((double) pos.getX() + 0.5D, (double) pos.getY() + 0.5D, (double) pos.getZ() + 0.5D, FASoundRegistry.TAR, SoundSource.BLOCKS, 0.5F, rand.nextFloat() * 0.4F + 0.8F, false);
        }
        if (rand.nextInt(3) == 0) {
            float posX = pos.getX() + rand.nextFloat();
            int level = state.getValue(LEVEL);
            float percentage = level >= 8 ? 0 : (level + 1) / 9.0F;
            float posY = pos.getY() + Math.max(1 - percentage, 0.25F);
            float posZ = pos.getZ() + rand.nextFloat();
            double motX = (rand.nextDouble() - 0.5D) * 0.3;
            double motY = 0.3 * rand.nextDouble() + 0.2D;
            double motZ = (rand.nextDouble() - 0.5D) * 0.3;
            Revival.PROXY.spawnFAParticle("tar_bubble", posX, posY, posZ, motX, motY, motZ);
        }
    }

    @Override
    public Item getBucket() {
        return FAItemRegistry.TAR_BUCKET;
    }

    @Override
    protected boolean canBeReplacedWith(FluidState state, BlockGetter level, BlockPos pos, Fluid fluid, Direction direction) {
        return direction == Direction.DOWN && !fluid.is(FluidTags.WATER);
    }

    @Override
    protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
        super.createFluidStateDefinition(builder);
        builder.add(LEVEL);
    }

    @Override
    protected BlockState createLegacyBlock(FluidState state) {
        return FABlockRegistry.TAR.defaultBlockState().setValue(TarBlock.LEVEL, state.getValue(LEVEL));
    }

    public static class Flowing extends TarFluid {
        @Override
        public boolean isSource(FluidState state) {
            return false;
        }

        @Override
        public int getAmount(FluidState state) {
            return state.getValue(LEVEL);
        }
    }

    public static class Source extends TarFluid {
        @Override
        public boolean isSource(FluidState state) {
            return true;
        }

        @Override
        public int getAmount(FluidState state) {
            return 8;
        }
    }
}
