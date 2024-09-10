package fossilsarcheology.server.structure;

import fossilsarcheology.server.world.FAWorldGenerator;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.server.MinecraftServer;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockIgnoreProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import net.minecraft.world.phys.shapes.CollisionContext;

import java.util.List;
import java.util.Random;

public class StructureUtils {

    public static boolean generateStructureAtWithRandomRotation(ResourceLocation structure, ServerLevel world, BlockPos pos, RandomSource random, boolean checkGround, boolean removeAir) {
        Direction facing = Direction.from2DDataValue(random.nextInt(3));
        Rotation rotation = getRotationFromFacing(facing);
        StructureTemplateManager templateManager = world.getStructureManager();
        StructurePlaceSettings settings = new StructurePlaceSettings().setRotation(rotation).setMirror(Mirror.NONE);
        if (removeAir) {
            settings.addProcessor(new BlockIgnoreProcessor(List.of(Blocks.AIR)));
        }
        StructureTemplate template = templateManager.getOrCreate(structure);
        BlockPos center = balancePos(pos.relative(facing, template.getSize().getZ() / 2).relative(facing.getCounterClockWise(), template.getSize().getX() / 2), new BlockPos(template.getSize()));
        template.placeInWorld(world, BlockPos.ZERO, center, settings, world.getRandom(), 2);
        return true;
    }

    public static boolean canGenOnBlock(Level world, BlockPos pos) {
        BlockState state = world.getBlockState(pos);
        if (!Block.isFaceFull(state.getCollisionShape(world, pos), Direction.UP)) {
            return false;
        }
        if (!Block.isShapeFullBlock(state.getCollisionShape(world, pos))) {
            return false;
        }
        return !Block.isShapeFullBlock(world.getBlockState(pos.above()).getCollisionShape(world, pos)) && !(world.getBlockState(pos.above(2)).getBlock() instanceof LiquidBlock);
    }

    public static boolean generateStructureAt(ResourceLocation structure, ServerLevel world, BlockPos pos, boolean removeAir) {
        Direction facing = Direction.NORTH;
        Rotation rotation = getRotationFromFacing(facing);
        StructureTemplateManager templateManager = world.getStructureManager();
        StructurePlaceSettings settings = new StructurePlaceSettings().setRotation(rotation).setMirror(Mirror.NONE);
        if (removeAir) {
            settings.addProcessor(new BlockIgnoreProcessor(List.of(Blocks.AIR)));
        }
        StructureTemplate template = templateManager.getOrCreate(structure);
        BlockPos center = pos.relative(facing, template.getSize().getZ() / 2).relative(facing.getCounterClockWise(), template.getSize().getX() / 2);
        template.placeInWorld(world, BlockPos.ZERO, center, settings, world.getRandom(), 2);
        return true;
    }

    private static BlockPos balancePos(BlockPos center, BlockPos templateSize) {
        BlockPos heightNE = center.relative(Direction.NORTH, templateSize.getZ() / 2).relative(Direction.EAST, templateSize.getZ() / 2);
        BlockPos heightNW = center.relative(Direction.NORTH, templateSize.getZ() / 2).relative(Direction.WEST, templateSize.getZ() / 2);
        BlockPos heightSE = center.relative(Direction.SOUTH, templateSize.getZ() / 2).relative(Direction.EAST, templateSize.getZ() / 2);
        BlockPos heightSW = center.relative(Direction.SOUTH, templateSize.getZ() / 2).relative(Direction.WEST, templateSize.getZ() / 2);
        int averageHeight = (heightNE.getY() + heightNW.getY() + heightSE.getY() + heightSW.getY()) / 4 + 1;
        return new BlockPos(center.getX(), averageHeight, center.getZ());

    }

    public static Rotation getRotationFromFacing(Direction facing) {
        switch (facing) {
            case EAST:
                return Rotation.CLOCKWISE_90;
            case SOUTH:
                return Rotation.CLOCKWISE_180;
            case WEST:
                return Rotation.COUNTERCLOCKWISE_90;
            default:
                return Rotation.NONE;
        }
    }

    public static void generateStructureAtWithRandomRotationWithLoot(ResourceLocation structure, ResourceLocation loot, ServerLevel world, BlockPos pos, RandomSource random, boolean checkGround, boolean removeAir) {
        Direction facing = Direction.from2DDataValue(random.nextInt(3));
        Rotation rotation = getRotationFromFacing(facing);
        StructureTemplateManager templateManager = world.getStructureManager();
        StructurePlaceSettings settings = new StructurePlaceSettings().setRotation(rotation).setMirror(Mirror.NONE);
        if (removeAir) {
            settings.addProcessor(new BlockIgnoreProcessor(List.of(Blocks.AIR)));
        }
        StructureTemplate template = templateManager.getOrCreate(structure);
        BlockPos center = balancePos(pos.relative(facing, template.getSize().getZ() / 2).relative(facing.getCounterClockWise(), template.getSize().getX() / 2), new BlockPos(template.getSize()));
        settings.addProcessor(new FABlockProcessorLoot(1f, loot));
        template.placeInWorld(world, BlockPos.ZERO, center, settings, world.getRandom(), 2);
    }

    private static boolean isFullCube(Level world, BlockPos pos) {
        return Block.isShapeFullBlock(world.getBlockState(pos).getCollisionShape(world, pos));
    }

    public static boolean generateStructureAtWithRotation(ResourceLocation structure, ServerLevel world, BlockPos pos, RandomSource random, Rotation rotation, boolean checkGround, boolean removeAir) {
        StructureTemplateManager templateManager = world.getStructureManager();
        StructurePlaceSettings settings = new StructurePlaceSettings().setRotation(rotation).setMirror(Mirror.NONE);
        if (removeAir) {
            settings.addProcessor(new BlockIgnoreProcessor(List.of(Blocks.AIR)));
        }
        StructureTemplate template = templateManager.getOrCreate(structure);
        BlockPos center = pos;
        switch (rotation) {
            case NONE:
                center = pos;
                break;
            case CLOCKWISE_90:
                center = pos.offset(template.getSize().getZ() - 1, 0, 0);
                break;
            case COUNTERCLOCKWISE_90:
                center = pos.offset(0, 0, template.getSize().getX() - 1);
                break;
            case CLOCKWISE_180:
                center = pos.offset(template.getSize().getX() - 1, 0, template.getSize().getZ() - 1);
        }
        if (checkGround) {
            BlockPos corner1 = pos.below();
            BlockPos corner2 = pos.offset(template.getSize().getX(), -1, 0);
            BlockPos corner3 = pos.offset(template.getSize().getX(), -1, template.getSize().getZ());
            BlockPos corner4 = pos.offset(0, -1, template.getSize().getZ());
            if (isFullCube(world, center) && isFullCube(world, corner1) && isFullCube(world, corner2) && isFullCube(world, corner3) && isFullCube(world, corner4)) {
                template.placeInWorld(world, BlockPos.ZERO, center, settings, world.getRandom(), 2);
                return true;
            }
            return false;
        } else {
            template.placeInWorld(world, BlockPos.ZERO, center, settings, world.getRandom(), 2);
            return true;
        }
    }

    public static boolean generateStructureAtWithRotationWithLoot(ResourceLocation structure, ResourceLocation loot, ServerLevel world, BlockPos pos, RandomSource random, Rotation rotation, boolean checkGround, boolean removeAir) {
        Mirror mirror = Mirror.values()[random.nextInt(Mirror.values().length)];
        StructureTemplateManager templateManager = world.getStructureManager();
        StructurePlaceSettings settings = new StructurePlaceSettings().setRotation(rotation).setMirror(Mirror.NONE);
        if (removeAir) {
            settings.addProcessor(new BlockIgnoreProcessor(List.of(Blocks.AIR)));
        }
        StructureTemplate template = templateManager.getOrCreate(structure);
        BlockPos center = pos.offset(template.getSize().getX() / 2, 0, template.getSize().getZ() / 2);
        if (checkGround) {
            BlockPos corner1 = pos.below();
            BlockPos corner2 = pos.offset(template.getSize().getX(), -1, 0);
            BlockPos corner3 = pos.offset(template.getSize().getX(), -1, template.getSize().getZ());
            BlockPos corner4 = pos.offset(0, -1, template.getSize().getZ());
            if (isFullCube(world, center) && isFullCube(world, corner1) && isFullCube(world, corner2) && isFullCube(world, corner3) && isFullCube(world, corner4)) {
                settings.addProcessor(structure == FAWorldGenerator.ANU_CASTLE ? new FABlockProcessorAnu(1f, loot) : new FABlockProcessorLoot(1f, loot));
                template.placeInWorld(world, BlockPos.ZERO, center, settings, world.getRandom(), 2);
                return true;
            }
            return false;
        } else {
            settings.addProcessor(structure == FAWorldGenerator.ANU_CASTLE ? new FABlockProcessorAnu(1f, loot) : new FABlockProcessorLoot(1f, loot));
            template.placeInWorld(world, BlockPos.ZERO, center, settings, world.getRandom(), 2);
            return true;
        }
    }

    public static BlockPos getGround(BlockPos pos, Level world) {
        return getGround(pos.getX(), pos.getZ(), world);
    }

    public static BlockPos getGround(int x, int z, Level world) {
        BlockPos skyPos = new BlockPos(x, world.getHeight(), z);
        while ((!isFullCube(world, skyPos) || canHeightSkipBlock(skyPos, world)) && skyPos.getY() > 1) {
            skyPos = skyPos.below();
        }
        return skyPos;
    }

    private static boolean canHeightSkipBlock(BlockPos pos, Level world) {
        BlockState state = world.getBlockState(pos);
        return state.is(BlockTags.LOGS) || state.getBlock() instanceof LeavesBlock || state.getBlock() instanceof LiquidBlock;
    }
}
