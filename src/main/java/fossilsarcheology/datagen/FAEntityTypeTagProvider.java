package fossilsarcheology.datagen;

import fossilsarcheology.server.entity.EntityFishBase;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.monster.EntityFriendlyPigZombie;
import fossilsarcheology.server.entity.prehistoric.EntityArthropleura;
import fossilsarcheology.server.entity.prehistoric.EntityMegalograptus;
import fossilsarcheology.server.entity.prehistoric.EntityMeganeura;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoricSwimming;
import fossilsarcheology.server.entity.utility.EntityToyBase;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityType;

import java.util.concurrent.CompletableFuture;

public class FAEntityTypeTagProvider extends FabricTagProvider.EntityTypeTagProvider {
    public FAEntityTypeTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        for (EntityType<? extends EntityFishBase> type : FAEntityRegistry.getAllTypesFromClass(EntityFishBase.class)) {
            this.tag(EntityTypeTags.CAN_BREATHE_UNDER_WATER)
                .add(BuiltInRegistries.ENTITY_TYPE.getResourceKey(type).orElseThrow());
        }

        this.tag(EntityTypeTags.ARTHROPOD)
            .add(BuiltInRegistries.ENTITY_TYPE.getResourceKey(FAEntityRegistry.getSingleTypeFromClass(EntityArthropleura.class)).orElseThrow())
            .add(BuiltInRegistries.ENTITY_TYPE.getResourceKey(FAEntityRegistry.getSingleTypeFromClass(EntityMeganeura.class)).orElseThrow())
            .add(BuiltInRegistries.ENTITY_TYPE.getResourceKey(FAEntityRegistry.getSingleTypeFromClass(EntityMegalograptus.class)).orElseThrow());

        this.tag(EntityTypeTags.UNDEAD)
            .add(BuiltInRegistries.ENTITY_TYPE.getResourceKey(FAEntityRegistry.getSingleTypeFromClass(EntityFriendlyPigZombie.class)).orElseThrow());

        for (EntityType<? extends EntityPrehistoricSwimming> type : FAEntityRegistry.getAllTypesFromClass(EntityPrehistoricSwimming.class)) {
            this.tag(EntityTypeTags.CAN_BREATHE_UNDER_WATER)
                .add(BuiltInRegistries.ENTITY_TYPE.getResourceKey(type).orElseThrow());
        }

        for (EntityType<? extends EntityToyBase> type : FAEntityRegistry.getAllTypesFromClass(EntityToyBase.class)) {
            this.tag(EntityTypeTags.CAN_BREATHE_UNDER_WATER)
                .add(BuiltInRegistries.ENTITY_TYPE.getResourceKey(type).orElseThrow());
        }
    }
}
