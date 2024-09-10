package fossilsarcheology.server.item.components;

import com.mojang.serialization.Codec;
import fossilsarcheology.Revival;
import fossilsarcheology.server.block.EnumFossilPlant;
import fossilsarcheology.server.block.FigurineBlock;
import fossilsarcheology.server.block.VaseVariant;
import fossilsarcheology.server.item.variant.DinosaurBoneType;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.StringRepresentable;

import java.util.Locale;
import java.util.function.Function;

public class FAComponents {
    public static final DataComponentType<DinosaurBoneType> BONE_TYPE = register("bone_type", createEnumComponent(DinosaurBoneType::valueOf));
    public static final DataComponentType<EnumFossilPlant> FOSSIL_PLANT = register("fossil_plant", createEnumComponent(EnumFossilPlant::valueOf));
    public static final DataComponentType<FigurineBlock.EnumType> FIGURINE_TYPE = register("figurine_type", createEnumComponent(FigurineBlock.EnumType::valueOf));
    public static final DataComponentType<VaseVariant> VASE_VARIANT = register("vase_variant", createEnumComponent(VaseVariant::valueOf));

    private static <T extends StringRepresentable> DataComponentType<T> createEnumComponent(Function<String, T> getValue) {
        return DataComponentType.<T>builder()
            .persistent(
                Codec.stringResolver(T::getSerializedName, name -> getValue.apply(name.toUpperCase(Locale.ENGLISH)))
            )
            .networkSynchronized(
                ByteBufCodecs.fromCodec(
                    Codec.stringResolver(T::getSerializedName, name -> getValue.apply(name.toUpperCase(Locale.ENGLISH)))
                )
            )
            .build();
    }

    private static <T> DataComponentType<T> register(String id, DataComponentType<T> type) {
        return Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, ResourceLocation.fromNamespaceAndPath(Revival.MODID, id), type);
    }
}
