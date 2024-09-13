package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.client.model.AdvancedEntityModel;
import com.github.alexthe666.citadel.client.model.AdvancedModelBox;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import fossilsarcheology.server.entity.prehistoric.EntityNautilus;
import net.minecraft.world.entity.Mob;

import java.util.ArrayList;
import java.util.List;

public class ModelNautilus extends AdvancedEntityModel<EntityNautilus> {
    public final AdvancedModelBox shell;
    public final AdvancedModelBox head;
    public final AdvancedModelBox flap;
    public final AdvancedModelBox tenticle_0;
    public final AdvancedModelBox tenticle_1;
    public final AdvancedModelBox tenticle_2;
    public final AdvancedModelBox tenticle_3;
    public final AdvancedModelBox tenticle_4;
    public final AdvancedModelBox tenticle_5;

    public ModelNautilus() {
        this.textureWidth = this.texWidth = 64;
        this.textureHeight = this.texHeight = 32;
        this.head = new AdvancedModelBox(this, 40, 0);
        this.head.setRotationPoint(0.0F, 0.7F, 0.0F);
        this.head.addBox(-1.5F, -2.5F, -4.5F, 3, 5, 5, 0.0F);
        this.setRotateAngle(head, 0.004537856055185257F, 0.0F, 0.0F);
        this.tenticle_5 = new AdvancedModelBox(this, 30, 9);
        this.tenticle_5.setRotationPoint(1.3F, 1.7F, -4.5F);
        this.tenticle_5.addBox(0.0F, -0.5F, -4.0F, 0, 1, 4, 0.0F);
        this.setRotateAngle(tenticle_5, 0.0F, -0.3490658503988659F, 0.7853981633974483F);
        this.tenticle_0 = new AdvancedModelBox(this, 30, 9);
        this.tenticle_0.setRotationPoint(-1.3F, -0.5F, -4.5F);
        this.tenticle_0.addBox(0.0F, -0.5F, -4.0F, 0, 1, 4, 0.0F);
        this.setRotateAngle(tenticle_0, 0.0F, 0.3490658503988659F, 0.7853981633974483F);
        this.tenticle_4 = new AdvancedModelBox(this, 30, 9);
        this.tenticle_4.setRotationPoint(1.3F, 0.6F, -4.5F);
        this.tenticle_4.addBox(0.0F, -0.5F, -4.0F, 0, 1, 4, 0.0F);
        this.setRotateAngle(tenticle_4, 0.0F, -0.4363323129985824F, 0.0F);
        this.tenticle_2 = new AdvancedModelBox(this, 30, 9);
        this.tenticle_2.setRotationPoint(-1.3F, 1.7F, -4.5F);
        this.tenticle_2.addBox(0.0F, -0.5F, -4.0F, 0, 1, 4, 0.0F);
        this.setRotateAngle(tenticle_2, 0.0F, 0.3490658503988659F, -0.7853981633974483F);
        this.flap = new AdvancedModelBox(this, 20, 2);
        this.flap.setRotationPoint(0.0F, -3.9F, 0.0F);
        this.flap.addBox(-2.0F, 0.0F, -6.0F, 4, 2, 6, 0.0F);
        this.setRotateAngle(flap, 0.27314402793711257F, 0.0F, 0.0F);
        this.tenticle_3 = new AdvancedModelBox(this, 30, 9);
        this.tenticle_3.setRotationPoint(1.3F, -0.5F, -4.5F);
        this.tenticle_3.addBox(0.0F, -0.5F, -4.0F, 0, 1, 4, 0.0F);
        this.setRotateAngle(tenticle_3, 0.0F, -0.3490658503988659F, -0.7853981633974483F);
        this.tenticle_1 = new AdvancedModelBox(this, 30, 9);
        this.tenticle_1.setRotationPoint(-1.3F, 0.6F, -4.5F);
        this.tenticle_1.addBox(0.0F, -0.5F, -4.0F, 0, 1, 4, 0.0F);
        this.setRotateAngle(tenticle_1, 0.0F, 0.4363323129985824F, 0.0F);
        this.shell = new AdvancedModelBox(this, 0, 0);
        this.shell.setRotationPoint(0.0F, 20.0F, -1.3F);
        this.shell.addBox(-2.5F, -6.0F, 0.0F, 5, 10, 10, 0.0F);
        this.setRotateAngle(shell, 0.07144541004295828F, 0.0F, -0.004841412281086836F);
        this.shell.addChild(this.head);
        this.head.addChild(this.tenticle_5);
        this.head.addChild(this.tenticle_0);
        this.head.addChild(this.tenticle_4);
        this.head.addChild(this.tenticle_2);
        this.shell.addChild(this.flap);
        this.head.addChild(this.tenticle_3);
        this.head.addChild(this.tenticle_1);
        this.updateDefaultPose();
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        this.shell.render(poseStack, buffer, packedLight, packedOverlay, color);
    }

    @Override
    public Iterable<BasicModelPart> parts() {
        return (Iterable<BasicModelPart>) (Object) this.getAllParts();
    }

    @Override
    public void setupAnim(EntityNautilus entity, float f, float f1, float f2, float f3, float f4) {
        this.resetToDefaultPose();
        float speed = 0.2F;
        shell.rotateAngleY = (float) Math.toRadians(180);
        if (entity instanceof Mob && !((Mob) entity).isNoAi()) {
            if (!entity.isInWater()) {
                this.shell.rotateAngleZ = (float) Math.toRadians(90);
                this.shell.rotationPointY = 21.5F;
                this.shell.rotationPointZ = 5F;
            } else {
                this.bob(shell, -speed, 0.5F, true, f2, 1);
            }
            {
                float shellProgress = ((EntityNautilus) entity).shellProgress;
                sitAnimationRotation(flap, shellProgress, (float) Math.toRadians(75), 0, 0);
                sitAnimationRotation(tenticle_0, shellProgress, -(float) Math.toRadians(20), 0, 0);
                sitAnimationRotation(tenticle_1, shellProgress, -(float) Math.toRadians(25), 0, 0);
                sitAnimationRotation(tenticle_2, shellProgress, -(float) Math.toRadians(20), -(float) Math.toRadians(20), 0);
                sitAnimationRotation(tenticle_3, shellProgress, (float) Math.toRadians(20), 0, 0);
                sitAnimationRotation(tenticle_4, shellProgress, (float) Math.toRadians(25), 0, 0);
                sitAnimationRotation(tenticle_5, shellProgress, (float) Math.toRadians(20), (float) Math.toRadians(20), 0);

                sitAnimationOffset(tenticle_0, shellProgress, -0.1F, 0, -0.25F);
                sitAnimationOffset(tenticle_1, shellProgress, -0.1F, 0, -0.25F);
                sitAnimationOffset(tenticle_2, shellProgress, -0.1F, 0, -0.25F);
                sitAnimationOffset(tenticle_3, shellProgress, 0.1F, 0, -0.25F);
                sitAnimationOffset(tenticle_4, shellProgress, 0.1F, 0, -0.25F);
                sitAnimationOffset(tenticle_5, shellProgress, 0.1F, 0, -0.25F);
                sitAnimationOffset(head, shellProgress, 0, 0, -0.35F);
                if (shellProgress == 0) {
                    tenticle_0.swing(speed, 0.4F, false, 0, 0, f2, 1);
                    tenticle_1.swing(speed, 0.4F, false, 0, 0, f2, 1);
                    tenticle_2.swing(speed, 0.4F, false, 0, 0, f2, 1);
                    tenticle_3.swing(speed, 0.4F, true, 0, 0, f2, 1);
                    tenticle_4.swing(speed, 0.4F, true, 0, 0, f2, 1);
                    tenticle_5.swing(speed, 0.4F, true, 0, 0, f2, 1);
                }
            }
        }
    }

    public void sitAnimationOffset(AdvancedModelBox modelRenderer, float progress, float x, float y, float z) {
        modelRenderer.offsetX -= progress * x / 20.0F;
        modelRenderer.offsetY -= progress * y / 20.0F;
        modelRenderer.offsetZ -= progress * z / 20.0F;
    }

    public void sitAnimationRotation(AdvancedModelBox modelRenderer, float sitProgress, float rotX, float rotY, float rotZ) {
        modelRenderer.rotateAngleX = sitProgress * rotX / 20.0F;
        modelRenderer.rotateAngleY += sitProgress * rotY / 20.0F;
        modelRenderer.rotateAngleZ += sitProgress * rotZ / 20.0F;
    }

    public void setRotateAngle(AdvancedModelBox modelRenderer, float x, float y, float z) {
        modelRenderer.rotateAngleX = x;
        modelRenderer.rotateAngleY = y;
        modelRenderer.rotateAngleZ = z;
    }

    private List<AdvancedModelBox> cachedParts;

    @Override
    public Iterable<AdvancedModelBox> getAllParts() {
        if (cachedParts == null) {
            cachedParts = new ArrayList<>();
            cachedParts.addAll(ModelUtils.getAllAdvancedChildren(shell));
        }

        return cachedParts;
    }
}
