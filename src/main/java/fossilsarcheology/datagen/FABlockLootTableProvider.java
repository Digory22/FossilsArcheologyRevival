package fossilsarcheology.datagen;

import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.item.FAItemRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.concurrent.CompletableFuture;

public class FABlockLootTableProvider extends FabricBlockLootTableProvider {
    protected FABlockLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        this.add(FABlockRegistry.AMBER_ORE,
            LootTable.lootTable()
                .pool(
                    LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1f))
                        .with(
                            LootItem.lootTableItem(FAItemRegistry.AMBER)
                                .apply(
                                    SetItemCountFunction.setCount(UniformGenerator.between(2f, 4f))
                                )
                                .apply(ApplyBonusCount.addUniformBonusCount(this.registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE), 2))
                                .build()
                        )
                        .build()
                )
        );
        this.dropSelf(FABlockRegistry.ANALYZER);
        this.dropOther(FABlockRegistry.ANALYZER_ACTIVE, FABlockRegistry.ANALYZER);

        this.dropSelf(FABlockRegistry.CULTIVATE_IDLE);
        this.dropOther(FABlockRegistry.CULTIVATE_ACTIVEE, FABlockRegistry.CULTIVATE_IDLE);

        this.dropSelf(FABlockRegistry.WORKTABLE_IDLE);
        this.dropOther(FABlockRegistry.WORKTABLE_ACTIVE, FABlockRegistry.WORKTABLE_IDLE);

        this.dropSelf(FABlockRegistry.SIFTER_IDLE);
        this.dropOther(FABlockRegistry.SIFTER_ACTIVE, FABlockRegistry.SIFTER_IDLE);

        this.add(FABlockRegistry.CALAMITES_LEAVES, this.createLeavesDrops(FABlockRegistry.CALAMITES_LEAVES, FABlockRegistry.CALAMITES_SAPLING, NORMAL_LEAVES_SAPLING_CHANCES));
        this.add(FABlockRegistry.CORDAITES_LEAVES, this.createLeavesDrops(FABlockRegistry.CORDAITES_LEAVES, FABlockRegistry.CORDAITES_SAPLING, NORMAL_LEAVES_SAPLING_CHANCES));
        this.add(FABlockRegistry.SIGILLARIA_LEAVES, this.createLeavesDrops(FABlockRegistry.SIGILLARIA_LEAVES, FABlockRegistry.SIGILLARIA_SAPLING, NORMAL_LEAVES_SAPLING_CHANCES));
        this.add(FABlockRegistry.PALM_LEAVES, this.createLeavesDrops(FABlockRegistry.PALM_LEAVES, FABlockRegistry.PALM_SAPLING, NORMAL_LEAVES_SAPLING_CHANCES));

        for (Block block : FABlockRegistry.BLOCKS) {
            if (this.map.keySet().stream().anyMatch(a -> a.location().equals(block.getLootTable().location())))
                continue;

            this.dropSelf(block);
        }
    }
}
