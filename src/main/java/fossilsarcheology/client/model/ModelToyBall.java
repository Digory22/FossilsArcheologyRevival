package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.client.model.AdvancedEntityModel;
import com.github.alexthe666.citadel.client.model.AdvancedModelBox;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import fossilsarcheology.server.entity.utility.EntityToyBall;

import java.util.List;

public class ModelToyBall extends AdvancedEntityModel<EntityToyBall> {
    public final AdvancedModelBox ball;

    public ModelToyBall() {
        this.textureWidth = this.texWidth = 32;
        this.textureHeight = this.texHeight = 16;
        this.ball = new AdvancedModelBox(this, 0, 0);
        this.ball.setRotationPoint(0.0F, 20.0F, 0.0F);
        this.ball.addBox(-4.0F, -4.0F, -4.0F, 8, 8, 8, 0.0F);
    }

    @Override
    public Iterable<AdvancedModelBox> getAllParts() {
        return List.of(ball);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        this.ball.render(poseStack, buffer, packedLight, packedOverlay, color);
    }

    @Override
    public Iterable<BasicModelPart> parts() {
        return List.of(ball);
    }

    @Override
    public void setupAnim(EntityToyBall entity, float f, float f1, float f2, float f3, float f4) {
        ball.rotateAngleX = (float) Math.toRadians(((EntityToyBall) entity).rollValue * 7);
    }
}
