package fossilsarcheology.server.world.village;

/*
import com.github.alexthe666.citadel.server.generation.VillageHouseManager;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.Random;

public class VillageComponentArcheologistHouse extends StructureVillagePieces.Village {
    int villagerCount = 0;
    private int averageGroundLevel = -1;

    public VillageComponentArcheologistHouse() {
        super();
    }

    public VillageComponentArcheologistHouse(StructureVillagePieces.Start startPiece, int p2, RandomSource random, StructureBoundingBox structureBox, Direction facing) {
        super();
        this.villagerCount = 0;
        this.setCoordBaseMode(facing);
        this.boundingBox = structureBox;
    }

    public static VillageComponentArcheologistHouse buildComponent(StructureVillagePieces.Start startPiece, List<StructureComponent> pieces, RandomSource random, int x, int y, int z, Direction facing, int p5) {
        StructureBoundingBox structureboundingbox = StructureBoundingBox.getComponentToAddBoundingBox(x, y, z, 0, 0, -1, 11, 12, 14, facing);
        return canVillageGoDeeper(structureboundingbox) && StructureComponent.findIntersecting(pieces, structureboundingbox) == null ? new VillageComponentArcheologistHouse(startPiece, p5, random, structureboundingbox, facing) : null;
    }

    @Override
    public boolean addComponentParts(Level world, RandomSource random, StructureBoundingBox sbb) {
        if (this.averageGroundLevel < 0) {
            this.averageGroundLevel = this.getAverageGroundLevel(world, sbb);
            if (this.averageGroundLevel < 0) {
                return false;
            }
            this.boundingBox.offset(0, this.averageGroundLevel - this.boundingBox.maxY + 4, 0);
        }
        BlockPos blockpos = new BlockPos(this.getXWithOffset(11, -1), this.getYWithOffset(0), this.getZWithOffset(11, -1));
        Direction facing = this.getCoordBaseMode().getOpposite();
        BlockPos genPos = blockpos.up();
        if (facing == Direction.SOUTH) {
            genPos = genPos.offset(Direction.WEST, 11).offset(Direction.SOUTH, 2);
        }
        return new WorldGenArcheologistHouse(this, facing.rotateY()).generate(world, random, genPos);
    }

    public BlockState getBiomeBlock(BlockState state) {
        return getBiomeSpecificBlockState(state);
    }

}
*/