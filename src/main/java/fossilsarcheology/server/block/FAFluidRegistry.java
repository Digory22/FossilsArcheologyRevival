package fossilsarcheology.server.block;

import io.github.fabricators_of_create.porting_lib.fluids.BaseFlowingFluid;
import io.github.fabricators_of_create.porting_lib.fluids.FluidType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.Fluid;

public class FAFluidRegistry {

    //public static final Fluid TAR_FLUID = new Fluid("fossil_tar", ResourceLocation.fromNamespaceAndPath("fossil", "blocks/tar"), ResourceLocation.fromNamespaceAndPath("fossil", "blocks/tar_flowing")).setDensity(3000).setTemperature(400).setViscosity(8000);
    public static final FluidType TAR_FLUID_TYPE = new FluidType(FluidType.Properties.create()
        .density(3000)
        .temperature(400)
        .viscosity(8000)
        .canConvertToSource(false)
        .canSwim(false)
        .canExtinguish(false)
        .motionScale(0.1)
        .canHydrate(false)
        .fallDistanceModifier(0)
        .supportsBoating(true)
    );

    public static final TarFluid TAR_FLUID = new TarFluid.Source();
    public static final TarFluid TAR_FLUID_FLOWING = new TarFluid.Flowing();

    public static void register() {
        Registry.register(BuiltInRegistries.FLUID, ResourceLocation.fromNamespaceAndPath("fossil", "tar"), TAR_FLUID);
        Registry.register(BuiltInRegistries.FLUID, ResourceLocation.fromNamespaceAndPath("fossil", "tar_flowing"), TAR_FLUID_FLOWING);
    }
}