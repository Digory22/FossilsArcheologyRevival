package fossilsarcheology.server.recipe;

import fossilsarcheology.Revival;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.block.FAFluidRegistry;
import fossilsarcheology.server.entity.prehistoric.MobType;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.item.variant.DinosaurBoneType;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.entity.BannerPattern;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FARecipeRegistry {

    public static String[] dyes = {"Black", "Red", "Green", "Brown", "Blue", "Purple", "Cyan", "LightGray", "Gray", "Pink", "Lime", "Yellow", "LightBlue", "Magenta", "Orange", "White"};

    private FARecipeRegistry() {
    }

    public record ShapelessRecipe(
        ResourceLocation id,
        String group,
        ItemStack output,
        Ingredient... ingredients
    ) {}

    public record SmeltingRecipe(
        ItemLike input,
        ItemStack output,
        float xp
    ) {}

    public static final List<ShapelessRecipe> SHAPELESS_RECIPES = new ArrayList<>();
    public static final List<SmeltingRecipe> SMELTING_RECIPES = new ArrayList<>();
    public static final Map<BannerPattern, ResourceLocation> BANNER_TO_ID = new HashMap<>();
    public static final Map<BannerPattern, ItemStack> BANNER_TO_ITEM = new HashMap<>();

    public static void blocks() {
        for (DinosaurBoneType bone : DinosaurBoneType.values()) {
            addShapelessRecipe(ResourceLocation.parse("fossil:bonemeal_from_" + bone.getResourceName() + "_leg_bone"), ResourceLocation.parse("fossil"), new ItemStack(Items.WHITE_DYE, 3), Ingredient.of(FAItemRegistry.LEG_BONE.createFromBone(1, bone)));
            addShapelessRecipe(ResourceLocation.parse("fossil:bonemeal_from_" + bone.getResourceName() + "_unique_item"), ResourceLocation.parse("fossil"), new ItemStack(Items.WHITE_DYE, 3), Ingredient.of(FAItemRegistry.UNIQUE_ITEM.createFromBone(1, bone)));
            addShapelessRecipe(ResourceLocation.parse("fossil:bonemeal_from_" + bone.getResourceName() + "_foot"), ResourceLocation.parse("fossil"), new ItemStack(Items.WHITE_DYE, 3), Ingredient.of(FAItemRegistry.FOOT.createFromBone(1, bone)));
            addShapelessRecipe(ResourceLocation.parse("fossil:bonemeal_from_" + bone.getResourceName() + "_skull"), ResourceLocation.parse("fossil"), new ItemStack(Items.WHITE_DYE, 3), Ingredient.of(FAItemRegistry.SKULL.createFromBone(1, bone)));
            addShapelessRecipe(ResourceLocation.parse("fossil:bonemeal_from_" + bone.getResourceName() + "_arm_bone"), ResourceLocation.parse("fossil"), new ItemStack(Items.WHITE_DYE, 3), Ingredient.of(FAItemRegistry.ARM_BONE.createFromBone(1, bone)));
            addShapelessRecipe(ResourceLocation.parse("fossil:bonemeal_from_" + bone.getResourceName() + "_ribcage"), ResourceLocation.parse("fossil"), new ItemStack(Items.WHITE_DYE, 3), Ingredient.of(FAItemRegistry.RIBCAGE.createFromBone(1, bone)));
            addShapelessRecipe(ResourceLocation.parse("fossil:bonemeal_from_" + bone.getResourceName() + "_vertabrae"), ResourceLocation.parse("fossil"), new ItemStack(Items.WHITE_DYE, 3), Ingredient.of(FAItemRegistry.VERTEBRAE.createFromBone(1, bone)));
        }
        addSmelting(FABlockRegistry.DENSE_SAND, new ItemStack(FABlockRegistry.STRONG_GLASS), 3.0F);
        addSmelting(FAItemRegistry.RAW_CHICKEN_SOUP, new ItemStack(FAItemRegistry.COOKED_CHICKEN_SOUP), 1.0F);
        addSmelting(Items.EGG, new ItemStack(FAItemRegistry.COOKED_EGG), 1.0F);
        addSmelting(FABlockRegistry.PALM_LOG, new ItemStack(Items.CHARCOAL, 1), 0.15F);
        addSmelting(FABlockRegistry.CALAMITES_LOG, new ItemStack(Items.CHARCOAL, 1), 0.15F);
        addSmelting(FABlockRegistry.CORDAITES_LOG, new ItemStack(Items.CHARCOAL, 1), 0.15F);
        addSmelting(FABlockRegistry.SIGILLARIA_LOG, new ItemStack(Items.CHARCOAL, 1), 0.15F);
        for (int i = 0; i < PrehistoricEntityType.values().length; i++) {
            if (PrehistoricEntityType.values()[i].mobType == MobType.DINOSAUR) {
                addSmelting(PrehistoricEntityType.values()[i].eggItem, new ItemStack(FAItemRegistry.COOKED_EGG), 1.0F);
            }
            if (PrehistoricEntityType.values()[i].mobType == MobType.BIRD) {
                addSmelting(PrehistoricEntityType.values()[i].birdEggItem, new ItemStack(FAItemRegistry.COOKED_EGG), 1.0F);
                addSmelting(PrehistoricEntityType.values()[i].bestBirdEggItem, new ItemStack(FAItemRegistry.COOKED_EGG), 1.0F);
            }
            if (PrehistoricEntityType.values()[i].mobType == MobType.CHICKEN) {
                addSmelting(PrehistoricEntityType.values()[i].bestBirdEggItem, new ItemStack(FAItemRegistry.COOKED_EGG), 1.0F);
            }
            if (PrehistoricEntityType.values()[i].foodItem != null) {
                addSmelting(PrehistoricEntityType.values()[i].foodItem, new ItemStack(PrehistoricEntityType.values()[i].cookedFoodItem), 1.5F);
            }
            if (PrehistoricEntityType.values()[i].fishItem != null && PrehistoricEntityType.values()[i] != PrehistoricEntityType.NAUTILUS) {
                addSmelting(PrehistoricEntityType.values()[i].fishItem, new ItemStack(PrehistoricEntityType.values()[i].cookedFoodItem), 1.5F);
            }
            if (PrehistoricEntityType.values()[i].fishItem != null && PrehistoricEntityType.values()[i] == PrehistoricEntityType.NAUTILUS) {
                addSmelting(PrehistoricEntityType.values()[i].fishItem, new ItemStack(FAItemRegistry.SJL), 1.5F);
            }

        }
    }

    public static void addShapelessRecipe(ResourceLocation name, ResourceLocation group, @NotNull ItemStack output, Ingredient... params) {
        SHAPELESS_RECIPES.add(new ShapelessRecipe(name, group.toString(), output, params));
    }

    public static void addSmelting(ItemLike input, ItemStack output, float xp) {
        SMELTING_RECIPES.add(new SmeltingRecipe(input, output, xp));
    }

    public static void banners(RegistryAccess registries) {
        addBanner(registries, "amphora", FABlockRegistry.AMPHORA_VASE.createStackFromMeta(1, 1));
        addBanner(registries, "kylix", FABlockRegistry.KYLIX_VASE.createStackFromMeta(1, 1));
        addBanner(registries, "volute", FABlockRegistry.VOLUTE_VASE.createStackFromMeta(1, 1));
        addBanner(registries, "ancient_clock", new ItemStack(FAItemRegistry.ANCIENT_CLOCK));
        addBanner(registries, "ancient_sword", new ItemStack(FAItemRegistry.ANCIENT_SWORD));
        addBanner(registries, "dna", new ItemStack(FABlockRegistry.CULTIVATE_IDLE));
        addBanner(registries, "nautilus", new ItemStack(FAItemRegistry.SHELL));
        addBanner(registries, "biofossil", new ItemStack(FAItemRegistry.BIOFOSSIL));
    }

    public static BannerPattern addBanner(RegistryAccess registries, String name, ItemStack craftingStack) {
        var id = Revival.id(name);
        var pattern = Registry.register(registries.registryOrThrow(Registries.BANNER_PATTERN), id, new BannerPattern(id, "item.fossil.banner." + name));
        BANNER_TO_ITEM.put(pattern, craftingStack);
        BANNER_TO_ID.put(pattern, id);
        return pattern;
    }
}
