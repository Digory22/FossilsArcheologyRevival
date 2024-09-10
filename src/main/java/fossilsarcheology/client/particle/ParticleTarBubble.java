package fossilsarcheology.client.particle;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Camera;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.opengl.GL11;

@Environment(EnvType.CLIENT)
public class ParticleTarBubble extends Particle {

    private static final ResourceLocation TEXTURE = ResourceLocation.parse("fossil:textures/particle/tar_bubble.png");
    private static final ResourceLocation TEXTURE_POPPED = ResourceLocation.parse("fossil:textures/particle/tar_bubble_popped.png");
    private boolean popped;

    public ParticleTarBubble(ClientLevel world, float posX, float posY, float posZ, double motionX, double motionY, double motionZ) {
        super(world, posX, posY, posZ, motionX, motionY, motionZ);
        this.alpha = 1F;
        this.lifetime = (int) (5.0D / (Math.random() * 0.8D + 0.2D));
        this.xd *= 0.10000000149011612D;
        this.yd *= 0.10000000149011612D;
        this.zd *= 0.10000000149011612D;
    }

    @Override
    public void render(VertexConsumer buffer, Camera camera, float partialTicks) {
        if (age > lifetime) {
            this.remove();
        }

        int isMirror = Minecraft.getInstance().options.getCameraType() == CameraType.THIRD_PERSON_FRONT ? 1 : 0;
        float xRot = camera.getXRot();
        float yRot = camera.getYRot();
        var rotationX = Mth.cos(yRot * 0.017453292F) * (float)(1 - isMirror * 2);
        var rotationZ = Mth.sin(yRot * 0.017453292F) * (float)(1 - isMirror * 2);
        var rotationYZ = -rotationZ * Mth.sin(xRot * 0.017453292F) * (float)(1 - isMirror * 2);
        var rotationXY = rotationX * Mth.sin(xRot * 0.017453292F) * (float)(1 - isMirror * 2);
        var rotationXZ = Mth.cos(xRot * 0.017453292F);

        popped = age > lifetime - 2;
        this.scale( 0.1F * (this.lifetime));
        float f3 = (float) (this.x - xo);
        float f4 = (float) (this.y - yo);
        float f5 = (float) (this.z - zo);
        float width = bbWidth * 0.09F;
        int i = this.getLightColor(partialTicks);
        int j = i >> 16 & 65535;
        int k = i & 65535;

        Vec3[] avec3d = new Vec3[]{new Vec3(-rotationX * width - rotationXY * width, -rotationZ * width, -rotationYZ * width - rotationXZ * width), new Vec3(-rotationX * width + rotationXY * width, rotationZ * width, -rotationYZ * width + rotationXZ * width), new Vec3(rotationX * width + rotationXY * width, rotationZ * width, rotationYZ * width + rotationXZ * width), new Vec3(rotationX * width - rotationXY * width, -rotationZ * width, rotationYZ * width - rotationXZ * width)};
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        RenderSystem.depthMask(true);
        float f8 = (float) Math.PI / 2 + this.roll + (this.roll - this.oRoll) * partialTicks;
        float f9 = Mth.cos(f8 * 0.5F);
        float f10 = Mth.sin(f8 * 0.5F) * (float) camera.getLookVector().x;
        float f11 = Mth.sin(f8 * 0.5F) * (float) camera.getLookVector().y;
        float f12 = Mth.sin(f8 * 0.5F) * (float) camera.getLookVector().z;
        Vec3 vec3d = new Vec3(f10, f11, f12);

        for (int l = 0; l < 4; ++l) {
            avec3d[l] = vec3d.scale(2.0D * (float) avec3d[l].dot(vec3d)).add(avec3d[l].scale((f9 * f9) - vec3d.dot(vec3d))).add(vec3d.cross(avec3d[l]).scale(2.0F * f9));
        }
        if (popped) {
            RenderSystem.setShaderTexture(0, TEXTURE_POPPED);
        } else {
            RenderSystem.setShaderTexture(0, TEXTURE);
        }
        /*double currentMinU = 0.25D * particleTextureIndexX;
        double currentMaxU = currentMinU + 0.25D;
        double currentMinV = 0.25D * particleTextureIndexY;
        double currentMaxV = currentMinV + 0.25D;*/
        float alpha = this.alpha;

        buffer.addVertex(f3 + (float) avec3d[0].x, f4 + (float) avec3d[0].y, f5 + (float) avec3d[0].z)
            .setUv(0, 1).setColor(1, 1, 1, alpha).setUv2(j, k);
        buffer.addVertex(f3 + (float) avec3d[1].x, f4 + (float) avec3d[1].y, f5 + (float) avec3d[1].z).setUv(1, 1).setColor(1, 1, 1, alpha).setUv2(j, k);
        buffer.addVertex(f3 + (float) avec3d[2].x, f4 + (float) avec3d[2].y, f5 + (float) avec3d[2].z).setUv(1, 0).setColor(1, 1, 1, alpha).setUv2(j, k);
        buffer.addVertex(f3 + (float) avec3d[3].x, f4 + (float) avec3d[3].y, f5 + (float) avec3d[3].z).setUv(0, 0).setColor(1, 1, 1, alpha).setUv2(j, k);
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.CUSTOM;
    }

    public void setParticleTextureIndex(int particleTextureIndex) {
    }

    public int getFXLayer() {
        return 3;
    }

    @Override
    public void tick() {
        super.tick();
        this.xd *= 1.015D;
        this.yd *= 0.9599999785423279D;
        this.zd *= 0.9599999785423279D;
    }
}
