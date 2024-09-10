package fossilsarcheology.server.world.anu;


import fossilsarcheology.server.world.FAWorldRegistry;
import net.minecraft.core.BlockPos;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/*public class WorldProviderAnu extends WorldProvider {

    @Override
    public void init() {
        this.biomeProvider = new BiomeProviderSingle(FAWorldRegistry.ANU_BIOME);
        this.doesWaterVaporize = true;
        this.nether = true;

    }

    @Override
    public IChunkGenerator createChunkGenerator() {
        return new ChunkProviderAnu(this.world, this.world.getSeed());
    }


    @Override
    public float calculateCelestialAngle(long worldTime, float partialTicks) {
        return 0.0F;
    }

    @Override
    public boolean canRespawnHere() {
        return false;
    }

    @Override
    @Environment(EnvType.CLIENT)
    public Vec3 getFogColor(float p_76562_1_, float p_76562_2_) {
        return new Vec3(0.2, 0.03, 0.03);
    }

    @Override
    public boolean isSurfaceWorld() {
        return false;
    }

    @Override
    protected void generateLightBrightnessTable() {
        float f = 0.1F;

        for (int i = 0; i <= 15; ++i) {
            float f1 = 1.0F - (float) i / 15.0F;
            this.lightBrightnessTable[i] = (1.0F - f1) / (f1 * 3.0F + 1.0F) * (1.0F - f) + f;
        }
    }

    @Override
    @Environment(EnvType.CLIENT)
    public float[] calcSunriseSunsetColors(float celestialAngle, float partialTicks) {
        return null;
    }

    @Override
    @Environment(EnvType.CLIENT)
    public float getCloudHeight() {
        return 8.0F;
    }

    @Override
    public boolean canCoordinateBeSpawn(int x, int z) {
        return this.world.getBlockState(this.world.getHeight(new BlockPos(x, 0, z))).getMaterial().blocksMovement();
    }

    @Override
    public int getAverageGroundLevel() {
        return 50;
    }

    @Override
    @Environment(EnvType.CLIENT)
    public boolean doesXZShowFog(int x, int z) {
        return false;
    }

    @Override
    public int getRespawnDimension(ServerPlayer player) {
        return 0;
    }

    @Override
    public DimensionType getDimensionType() {
        return FAWorldRegistry.ANU_LAIR;
    }

    public BlockPos getSpawnCoordinate() {
        return new BlockPos(-74, 63, -115);
    }

    public BlockPos getSpawnPoint() {
        return new BlockPos(-74, 63, -115);
    }

    public BlockPos getRandomizedSpawnPoint() {
        return getSpawnPoint();
    }
}
*/