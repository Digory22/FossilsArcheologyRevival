package fossilsarcheology.client.model;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.world.entity.Mob;

public class ModelAnubite extends HumanoidModel<Mob> {

    final ModelPart WolfHead;
    final ModelPart Nose;
    final ModelPart Ear1;
    final ModelPart Ear2;
    final ModelPart body;
    final ModelPart rightleg;
    final ModelPart leftleg;
    final ModelPart rightarm;
    final ModelPart leftarm;
    final ModelPart sword;

    public ModelAnubite(ModelPart root) {
        super(root);

        this.WolfHead = root.getChild("wolf_head");
        this.Nose = root.getChild("nose");
        this.Ear1 = root.getChild("ear1");
        this.Ear2 = root.getChild("ear2");
        this.body = root.getChild("body");
        this.rightleg = root.getChild("right_leg");
        this.leftleg = root.getChild("left_leg");
        this.rightarm = root.getChild("right_arm");
        this.leftarm = root.getChild("left_arm");
        this.sword = rightarm.getChild("sword");
    }

    public static ModelPart createMesh(CubeDeformation cubeDeformation) {
        var meshDefinition = HumanoidModel.createMesh(cubeDeformation, 0f);
        var partDefinition = meshDefinition.getRoot();

        partDefinition.addOrReplaceChild("wolf_head",
            CubeListBuilder.create()
                .texOffs(0, 0)
                .addBox(-4F, -8F, -4F, 8, 8, 7)
                .mirror(),
            PartPose.offset(0f, -2f, 0f)
        );

        partDefinition.addOrReplaceChild("nose",
            CubeListBuilder.create()
                .texOffs(31, 4)
                .addBox(-2F, -5.5F, -8F, 4, 5, 5)
                .mirror(),
            PartPose.offset(0f, -2f, -0f)
        );

        partDefinition.addOrReplaceChild("ear1",
            CubeListBuilder.create()
                .texOffs(58, 14)
                .addBox(-3.5F, -13F, 0F, 2, 5, 1),
            PartPose.offset(0f, -2f, 0f)
        );

        partDefinition.addOrReplaceChild("ear2",
            CubeListBuilder.create()
                .texOffs(58, 14)
                .addBox(1.5F, -13F, 0F, 2, 5, 1)
                .mirror(),
            PartPose.offset(0f, -2f, 0f)
        );

        partDefinition.addOrReplaceChild("body",
            CubeListBuilder.create()
                .texOffs(16, 15)
                .mirror()
                .addBox(-4F, 0F, -2F, 8, 13, 4),
            PartPose.offset(0f, -2f, 0f)
        );

        partDefinition.addOrReplaceChild("right_leg",
            CubeListBuilder.create()
                .texOffs(0, 15)
                .mirror()
                .addBox(-2F, 1F, -2F, 4, 13, 4),
            PartPose.offsetAndRotation(-2f, 10f, 0f, 0f, 0f, 0.0174533f)
        );

        partDefinition.addOrReplaceChild("left_leg",
            CubeListBuilder.create()
                .texOffs(0, 15)
                .addBox(-2F, 1F, -2F, 4, 13, 4),
            PartPose.offsetAndRotation(2f, 10f, 0f, 0f, 0f, -0.0174533f)
        );

        var rightArm = partDefinition.addOrReplaceChild("right_arm",
            CubeListBuilder.create()
                .texOffs(40, 15)
                .mirror()
                .addBox(-3F, -2F, -2F, 4, 13, 4),
            PartPose.offsetAndRotation(-5f, 0f, 0f, 0f, 0f, 0.0349066f)
        );

        partDefinition.addOrReplaceChild("left_arm",
            CubeListBuilder.create()
                .texOffs(40, 15)
                .mirror()
                .addBox(-1F, -2F, -2F, 4, 13, 4),
            PartPose.offsetAndRotation(5f, 0f, 0f, 0f, 0f, -0.0349066f)
        );

        rightArm.addOrReplaceChild("sword",
            CubeListBuilder.create()
                .texOffs(0, 16)
                .mirror()
                .addBox(0F, -16F, -16F, 0, 16, 16),
            PartPose.offsetAndRotation(-1f, 12f, 5f, 0.4712389f, 0f, 0f)
        );

        return partDefinition.bake(128, 64);
    }

    @Override
    public void setupAnim(Mob entity, float limbSwing, float limbSwingAmount, float age, float headYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, age, headYaw, headPitch);
        this.WolfHead.yRot = headYaw / (180F / (float) Math.PI);
        this.WolfHead.xRot = headPitch / (180F / (float) Math.PI);
        this.Nose.yRot = this.WolfHead.yRot;
        this.Nose.xRot = this.WolfHead.xRot;
        this.Ear1.yRot = this.WolfHead.yRot;
        this.Ear1.xRot = this.WolfHead.xRot;
        this.Ear2.yRot = this.WolfHead.yRot;
        this.Ear2.xRot = this.WolfHead.xRot;
        this.rightarm.xRot = this.rightArm.xRot;
        this.leftarm.xRot = this.leftArm.xRot;
        this.rightarm.yRot = this.rightArm.yRot;
        this.leftarm.yRot = this.leftArm.yRot;
        this.rightleg.xRot = this.rightLeg.xRot;
        this.leftleg.xRot = this.leftLeg.xRot;
    }

    public void renderBlock(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay) {
        WolfHead.render(poseStack, consumer, packedLight, packedOverlay);
        Nose.render(poseStack, consumer, packedLight, packedOverlay);
        Ear1.render(poseStack, consumer, packedLight, packedOverlay);
        Ear2.render(poseStack, consumer, packedLight, packedOverlay);
        body.render(poseStack, consumer, packedLight, packedOverlay);
        rightleg.render(poseStack, consumer, packedLight, packedOverlay);
        leftleg.render(poseStack, consumer, packedLight, packedOverlay);
        poseStack.pushPose();
        RenderSystem.disableCull();
        rightarm.render(poseStack, consumer, packedLight, packedOverlay);
        RenderSystem.enableCull();
        poseStack.popPose();
        leftarm.render(poseStack, consumer, packedLight, packedOverlay);
    }
}
