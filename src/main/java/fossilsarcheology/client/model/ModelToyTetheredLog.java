package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.animation.IAnimatedEntity;
import com.github.alexthe666.citadel.client.model.AdvancedEntityModel;
import com.github.alexthe666.citadel.client.model.AdvancedModelBox;
import com.github.alexthe666.citadel.client.model.ModelAnimator;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import fossilsarcheology.server.entity.utility.EntityToyTetheredLog;

import java.util.ArrayList;
import java.util.List;

public class ModelToyTetheredLog extends AdvancedEntityModel<EntityToyTetheredLog> {
    public final AdvancedModelBox rope0;
    public final AdvancedModelBox rope1;
    public final AdvancedModelBox rope2;
    public final AdvancedModelBox log;
    private final ModelAnimator animator;

    public ModelToyTetheredLog() {
        this.textureWidth = this.texWidth = 64;
        this.textureHeight = this.texHeight = 32;
        this.rope1 = new AdvancedModelBox(this, 0, 0);
        this.rope1.setRotationPoint(0.0F, 5.0F, 0.0F);
        this.rope1.addBox(-1.0F, 0.0F, -1.0F, 2, 5, 2, 0.0F);
        this.rope2 = new AdvancedModelBox(this, 0, 0);
        this.rope2.setRotationPoint(0.0F, 5.0F, 0.0F);
        this.rope2.addBox(-1.0F, 0.0F, -1.0F, 2, 5, 2, 0.0F);
        this.log = new AdvancedModelBox(this, 0, 0);
        this.log.setRotationPoint(0.0F, 5.0F, 0.0F);
        this.log.addBox(-4.0F, 0.0F, -4.0F, 8, 16, 8, 0.0F);
        this.rope0 = new AdvancedModelBox(this, 0, 0);
        this.rope0.setRotationPoint(0.0F, -7.0F, 0.0F);
        this.rope0.addBox(-1.0F, 0.0F, -1.0F, 2, 5, 2, 0.0F);
        this.rope0.addChild(this.rope1);
        this.rope1.addChild(this.rope2);
        this.rope2.addChild(this.log);
        this.updateDefaultPose();
        this.animator = ModelAnimator.create();
    }

    private List<AdvancedModelBox> cachedParts;

    @Override
    public Iterable<AdvancedModelBox> getAllParts() {
        if (cachedParts == null) {
            cachedParts = new ArrayList<>();
            cachedParts.addAll(ModelUtils.getAllAdvancedChildren(rope0));
        }

        return cachedParts;
    }

    @Override
    public void setupAnim(EntityToyTetheredLog entity, float f, float f1, float f2, float f3, float f4) {
        animator.update(entity);
        this.resetToDefaultPose();
        animate((IAnimatedEntity) entity, f, f1, f2, f3, f4, 1f);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        this.rope0.render(poseStack, buffer, packedLight, packedOverlay, color);
    }

    @Override
    public Iterable<BasicModelPart> parts() {
        return (Iterable<BasicModelPart>) (Object) this.getAllParts();
    }

    public void animate(IAnimatedEntity entity, float f, float f1, float f2, float f3, float f4, float f5) {

        animator.setAnimation(EntityToyTetheredLog.KNOCKBACK_ANIMATION);
        animator.startKeyframe(5);
        ModelUtils.rotate(animator, rope0, -15, 0, 0);
        ModelUtils.rotate(animator, rope1, -15, 0, 0);
        ModelUtils.rotate(animator, rope2, -15, 0, 0);
        ModelUtils.rotate(animator, log, -15, 0, 0);
        animator.endKeyframe();
        animator.resetKeyframe(5);
        animator.startKeyframe(5);
        ModelUtils.rotate(animator, rope0, 15, 0, 0);
        ModelUtils.rotate(animator, rope1, 15, 0, 0);
        ModelUtils.rotate(animator, rope2, 15, 0, 0);
        ModelUtils.rotate(animator, log, 15, 0, 0);
        animator.endKeyframe();
        animator.resetKeyframe(5);
    }
}
