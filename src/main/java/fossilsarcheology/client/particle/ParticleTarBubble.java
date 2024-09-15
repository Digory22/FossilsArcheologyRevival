package fossilsarcheology.client.particle;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import org.jetbrains.annotations.Nullable;

@Environment(EnvType.CLIENT)
public class ParticleTarBubble extends TextureSheetParticle {
    private final SpriteSet set;

    public ParticleTarBubble(ClientLevel world, double posX, double posY, double posZ, double motionX, double motionY, double motionZ, SpriteSet set) {
        super(world, posX, posY, posZ, motionX, motionY, motionZ);
        this.set = set;
        this.alpha = 1F;
        this.lifetime = (int) (5.0D / (Math.random() * 0.8D + 0.2D));
        this.xd *= 0.10000000149011612D;
        this.yd *= 0.10000000149011612D;
        this.zd *= 0.10000000149011612D;
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    @Override
    public void render(VertexConsumer buffer, Camera camera, float partialTicks) {
        if (this.sprite == null) // are you sure about that
            return;

        super.render(buffer, camera, partialTicks);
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

        var popped = age > lifetime - 2;;

        if (popped) {
            this.setSpriteFromAge(this.set);
        } else {
            this.pickSprite(this.set);
        }
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet set;

        public Provider(SpriteSet set) {
            this.set = set;
        }

        @Nullable
        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            var particle = new ParticleTarBubble(level, x, y, z, xSpeed, ySpeed, zSpeed, this.set);
            return particle;
        }
    }
}
