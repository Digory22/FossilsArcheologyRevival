package fossilsarcheology.server.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.*;

public class FABlockEntityRegistry {
    private static final Map<String, BlockEntityType<?>> FA_BLOCK_ENTITIES = new HashMap<>();
    private static final Map<Class<? extends BlockEntity>, List<BlockEntityType<?>>> FA_BLOCK_ENTITY_CLASSES = new HashMap<>();

    public static <T extends BlockEntity> List<BlockEntityType<? extends T>> getBlockEntitiesByClass(Class<? extends T> clazz) {
        return (List<BlockEntityType<? extends T>>) (Object) FA_BLOCK_ENTITY_CLASSES.getOrDefault(clazz, new LinkedList<>());
    }

    public static <T extends BlockEntity> BlockEntityType<? extends T> getBlockEntityByClass(Class<? extends T> clazz) {
        return getBlockEntitiesByClass(clazz).get(0);
    }

    public static <T extends BlockEntity> BlockEntityType<? extends T> getBlockEntityById(String id) {
        return (BlockEntityType<? extends T>) FA_BLOCK_ENTITIES.get(id);
    }

    public static <T extends BlockEntity> void registerTileEntity(Class<? extends T> clazz, String id, Block... blocks) {
        var loc = ResourceLocation.parse(id);
        var type = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, loc, new BlockEntityType<T>(
            (pos, state) -> {
                try {
                    var constructor = clazz.getDeclaredConstructor(BlockPos.class, BlockState.class);

                    return constructor.newInstance(pos, state);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            },
            Set.of(blocks),
            null
        ));

        FA_BLOCK_ENTITIES.put(loc.getPath(), type);
        FA_BLOCK_ENTITY_CLASSES.computeIfAbsent(clazz, $ -> new LinkedList<>())
            .add(type);
    }
}
