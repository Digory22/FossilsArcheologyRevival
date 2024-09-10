package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.DinosaurBoneItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.item.enchantment.FAEnchantmentRegistry;
import fossilsarcheology.server.item.variant.DinosaurBoneType;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

import java.util.ArrayList;
import java.util.List;

public class FossilBlock extends Block implements DefaultRenderedItem {
    private int randomMeta;

    public FossilBlock() {
        super(Properties.ofFullCopy(Blocks.STONE)
            .strength(3f, 5f)
            .sound(SoundType.STONE)
        );
        FAItemRegistry.setItemId(this, "fossil");
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
        this.randomMeta = 0;
    }

    public static ItemStack getItemDroppedWithEnchants(BlockState state, RandomSource rand, int paleo_level, int archeo_level) {
        int i = rand.nextInt(1100);
        if (i < 1 + (archeo_level - 1) * 5) {
            return new ItemStack(FAItemRegistry.SCARAB_GEM);
        } else if (i < 3 + 3 * archeo_level) {
            return new ItemStack(FAItemRegistry.BROKEN_SWORD);
        } else if (i < 6 + 5 * archeo_level) {
            return new ItemStack(FAItemRegistry.BROKEN_HELMET);
        } else if (i < 13 * (paleo_level * 1.5F)) {
            int dropRandom = rand.nextInt(DinosaurBoneType.values().length);
            return FAItemRegistry.LEG_BONE.createFromBone(1, DinosaurBoneType.values()[dropRandom]);
        } else if (i < 15 * (paleo_level * 1.5F)) {
            int dropRandom = rand.nextInt(DinosaurBoneType.values().length);
            return FAItemRegistry.SKULL.createFromBone(1, DinosaurBoneType.values()[dropRandom]);
        } else if (i < 17 * (paleo_level * 1.5F)) {
            int dropRandom = rand.nextInt(DinosaurBoneType.values().length);
            return FAItemRegistry.UNIQUE_ITEM.createFromBone(1, DinosaurBoneType.values()[dropRandom]);
        } else if (i < 19 * (paleo_level * 1.5F)) {
            int dropRandom = rand.nextInt(DinosaurBoneType.values().length);
            return FAItemRegistry.FOOT.createFromBone(1, DinosaurBoneType.values()[dropRandom]);
        } else if (i < 21 * (paleo_level * 1.5F)) {
            int dropRandom = rand.nextInt(DinosaurBoneType.values().length);
            return FAItemRegistry.VERTEBRAE.createFromBone(1, DinosaurBoneType.values()[dropRandom]);
        } else if (i < 23 * (paleo_level * 1.5F)) {
            int dropRandom = rand.nextInt(DinosaurBoneType.values().length);
            return FAItemRegistry.ARM_BONE.createFromBone(1, DinosaurBoneType.values()[dropRandom]);
        } else if (i < 25 * (paleo_level * 1.5F)) {
            int dropRandom = rand.nextInt(DinosaurBoneType.values().length);
            return FAItemRegistry.RIBCAGE.createFromBone(1, DinosaurBoneType.values()[dropRandom]);
        } else if (i < 50 * (Math.max(paleo_level, archeo_level) * 1.5F)) {
            return new ItemStack(FABlockRegistry.SKULL_BLOCK);
        } else if (i < 350 * (0.5F + paleo_level * 0.5F)) {
            return new ItemStack(FAItemRegistry.BIOFOSSIL);
        } else if (i < 550 * (0.5F + archeo_level * 0.5F)) {
            return new ItemStack(FAItemRegistry.RELIC_SCRAP);
        } else if (i < 900 * (0.5F + paleo_level * 0.5F)) {
            return new ItemStack(Items.BONE);
        } else if (i < 1200 * (0.5F + paleo_level * 0.5F)) {
            return new ItemStack(FAItemRegistry.PLANT_FOSSIL);
        }
        return new ItemStack(Blocks.COBBLESTONE);
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        var level = params.getLevel();
        var random = level.random;
        var tool = params.getOptionalParameter(LootContextParams.TOOL);
        if (tool != null) {
            var registry = params.getLevel().registryAccess().registryOrThrow(Registries.ENCHANTMENT);

            int arch_level = EnchantmentHelper.getItemEnchantmentLevel(registry.getHolderOrThrow(FAEnchantmentRegistry.ENCHANTMENT_ARCHEOLOGY), tool);
            int paleo_level = EnchantmentHelper.getItemEnchantmentLevel(registry.getHolderOrThrow(FAEnchantmentRegistry.ENCHANTMENT_PALEONTOLOGY), tool);
            if (arch_level != 0 || paleo_level != 0) {
                var newDrop = getItemDroppedWithEnchants(state, random, 1 + paleo_level, 1 + arch_level);
                return List.of(newDrop);
            }
        }

        return getDrops(level, null, state, 0);
    }

    public Item getItemDropped(BlockState state, RandomSource rand, int fortune) {
        int i = rand.nextInt(1100);
        int paleo_level = 1;
        int archeo_level = 1;
        if (i < archeo_level) {
            this.randomMeta = 0;
            return FAItemRegistry.SCARAB_GEM;
        } else if (i < 3 + 3 * archeo_level) {
            this.randomMeta = 0;
            return FAItemRegistry.BROKEN_SWORD;
        } else if (i < 6 + 5 * archeo_level) {
            this.randomMeta = 0;
            return FAItemRegistry.BROKEN_HELMET;
        } else if (i < 13 * (paleo_level * 1.5F)) {
            int dropRandom = rand.nextInt(DinosaurBoneType.values().length);
            this.randomMeta = dropRandom;
            return FAItemRegistry.LEG_BONE;
        } else if (i < 15 * (paleo_level * 1.5F)) {
            int dropRandom = rand.nextInt(DinosaurBoneType.values().length);
            this.randomMeta = dropRandom;
            return FAItemRegistry.SKULL;
        } else if (i < 17 * (paleo_level * 1.5F)) {
            int dropRandom = rand.nextInt(DinosaurBoneType.values().length);
            this.randomMeta = dropRandom;
            return FAItemRegistry.UNIQUE_ITEM;
        } else if (i < 19 * (paleo_level * 1.5F)) {
            int dropRandom = rand.nextInt(DinosaurBoneType.values().length);
            this.randomMeta = dropRandom;
            return FAItemRegistry.FOOT;
        } else if (i < 21 * (paleo_level * 1.5F)) {
            int dropRandom = rand.nextInt(DinosaurBoneType.values().length);
            this.randomMeta = dropRandom;
            return FAItemRegistry.VERTEBRAE;
        } else if (i < 23 * (paleo_level * 1.5F)) {
            int dropRandom = rand.nextInt(DinosaurBoneType.values().length);
            this.randomMeta = dropRandom;
            return FAItemRegistry.ARM_BONE;
        } else if (i < 25 * (paleo_level * 1.5F)) {
            int dropRandom = rand.nextInt(DinosaurBoneType.values().length);
            this.randomMeta = dropRandom;
            return FAItemRegistry.RIBCAGE;
        } else if (i < 50 * (Math.max(paleo_level, archeo_level) * 1.5F)) {
            this.randomMeta = 0;
            return Item.byBlock(FABlockRegistry.SKULL_BLOCK);
        } else if (i < 350 * (0.5F + paleo_level * 0.5F)) {
            this.randomMeta = 0;
            return FAItemRegistry.BIOFOSSIL;
        } else if (i < 550 * (0.5F + archeo_level * 0.5F)) {
            this.randomMeta = 0;
            return FAItemRegistry.RELIC_SCRAP;
        } else if (i < 900 * (0.5F + paleo_level * 0.5F)) {
            this.randomMeta = 0;
            return Items.BONE;
        } else if (i < 1200 * (0.5F + paleo_level * 0.5F)) {
            this.randomMeta = 0;
            return FAItemRegistry.PLANT_FOSSIL;
        }
        this.randomMeta = 0;
        return Item.byBlock(Blocks.COBBLESTONE);
    }

    @SuppressWarnings("deprecation")
    public List<ItemStack> getDrops(Level world, BlockPos pos, BlockState state, int fortune) {
        ArrayList<ItemStack> drops = new ArrayList<>();
        var random = world.getRandom();
        int count = 1;
        for (int i = 0; i < count; i++) {
            Item item = this.getItemDropped(state, random, fortune);
            if (item != null) {
                int meta = randomMeta;
                if(item instanceof DinosaurBoneItem boneItem){
                    meta = random.nextInt(DinosaurBoneType.values().length);
                    drops.add(boneItem.createFromBone(1, DinosaurBoneType.values()[meta]));
                } else {
                    drops.add(new ItemStack(item, 1));
                }
            }
        }
        return drops;
    }

}