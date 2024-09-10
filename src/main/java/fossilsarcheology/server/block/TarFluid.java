package fossilsarcheology.server.block;

import fossilsarcheology.server.item.FAItemRegistry;
import io.github.fabricators_of_create.porting_lib.fluids.BaseFlowingFluid;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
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
    public Item getBucket() {
        return FAItemRegistry.TAR_BUCKET;
    }

    @Override
    protected boolean canBeReplacedWith(FluidState state, BlockGetter level, BlockPos pos, Fluid fluid, Direction direction) {
        return direction == Direction.DOWN && !fluid.is(FluidTags.WATER);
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

        @Override
        protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
            super.createFluidStateDefinition(builder);
            builder.add(LEVEL);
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
