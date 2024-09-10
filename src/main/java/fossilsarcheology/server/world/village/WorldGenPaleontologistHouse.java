package fossilsarcheology.server.world.village;

/*
import fossilsarcheology.Revival;
import fossilsarcheology.server.entity.FAVillagerRegistry;
import fossilsarcheology.server.structure.FABlockProcessorVillage;
import net.minecraft.world.entity.passive.EntityVillager;
import net.minecraft.init.Blocks;
import net.minecraft.server.MinecraftServer;
import net.minecraft.core.Direction;
import net.minecraft.util.Mirror;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Rotation;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraft.world.gen.structure.template.TemplateManager;
import net.minecraft.world.storage.loot.LootTableList;

import java.util.Random;

public class WorldGenPaleontologistHouse extends WorldGenerator {

    private static final ResourceLocation HOUSE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "paleontologist_villager_house");
    private static final ResourceLocation CHEST = LootTableList.register(ResourceLocation.fromNamespaceAndPath(Revival.MODID, "paleontologist_house"));
    private VillageComponentPaleontologistHouse component;
    private Rotation rotation;
    private Direction facing;

    public WorldGenPaleontologistHouse(VillageComponentPaleontologistHouse component, Direction facing) {
        this.component = component;
        this.facing = facing;
        switch (facing) {
            case SOUTH:
                rotation = Rotation.CLOCKWISE_180;
                break;
            case EAST:
                rotation = Rotation.CLOCKWISE_90;
                break;
            case WEST:
                rotation = Rotation.COUNTERCLOCKWISE_90;
                break;
            default:
                rotation = Rotation.NONE;
                break;
        }
    }

    @Override
    public boolean generate(Level worldIn, RandomSource rand, BlockPos position) {
        if (worldIn == null) {
            return false;
        }
        MinecraftServer server = worldIn.getMinecraftServer();
        TemplateManager templateManager = worldIn.getSaveHandler().getStructureTemplateManager();
        PlacementSettings settings = new PlacementSettings().setRotation(rotation).setMirror(Mirror.NONE).setReplacedBlock(Blocks.AIR);
        Template template = templateManager.getTemplate(server, HOUSE);
        Biome biome = worldIn.getBiome(position);
        int xSize = template.getSize().getX() / 2;
        int zSize = template.getSize().getZ() / 2;

        template.addBlocksToWorld(worldIn, position.up(6).offset(Direction.NORTH, xSize).offset(Direction.SOUTH, zSize), new FABlockProcessorVillage(position.up(3), settings, CHEST, biome, facing), settings, 2);
        if (component.villagerCount < 1) {
            EntityVillager villager = new EntityVillager(worldIn);
            villager.setProfession(FAVillagerRegistry.PALAEONTOLOGIST_PROFESSION);
            BlockPos center = position.add(template.getSize().getX() / 2, 4, template.getSize().getZ() / 2);
            BlockPos villagerPos = center.up(6);
            villager.absMoveTo(villagerPos.getX() + 0.5D, villagerPos.getY() + 0.5D, villagerPos.getZ() + 0.5D, 0, 0);
            worldIn.spawnEntity(villager);
            component.villagerCount++;
        }
        return true;
    }
}
*/