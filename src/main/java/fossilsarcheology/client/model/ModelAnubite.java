package fossilsarcheology.client.model;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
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
                .addBox(-4F, -8F, -4F, 8, 8, 7)
                .texOffs(0, 0)
                .mirror(),
            PartPose.offset(0f, -2f, 0f)
        );

        partDefinition.addOrReplaceChild("nose",
            CubeListBuilder.create()
                .addBox(-2F, -5.5F, -8F, 4, 5, 5)
                .texOffs(31, 4)
                .mirror(),
            PartPose.offset(0f, -2f, -0f)
        );

        partDefinition.addOrReplaceChild("ear1",
            CubeListBuilder.create()
                .addBox(-3.5F, -13F, 0F, 2, 5, 1)
                .texOffs(58, 14),
            PartPose.offset(0f, -2f, 0f)
        );

        partDefinition.addOrReplaceChild("ear2",
            CubeListBuilder.create()
                .addBox(1.5F, -13F, 0F, 2, 5, 1)
                .texOffs(58, 14)
                .mirror(),
            PartPose.offset(0f, -2f, 0f)
        );

        partDefinition.addOrReplaceChild("body",
            CubeListBuilder.create()
                .addBox(-4F, 0F, -2F, 8, 13, 4)
                .texOffs(16, 15)
                .mirror(),
            PartPose.offset(0f, -2f, 0f)
        );

        partDefinition.addOrReplaceChild("right_leg",
            CubeListBuilder.create()
                .addBox(-2F, 1F, -2F, 4, 13, 4)
                .texOffs(0, 15)
                .mirror(),
            PartPose.offsetAndRotation(-2f, 10f, 0f, 0f, 0f, 0.0174533f)
        );

        partDefinition.addOrReplaceChild("left_leg",
            CubeListBuilder.create()
                .addBox(-2F, 1F, -2F, 4, 13, 4)
                .texOffs(0, 15),
            PartPose.offsetAndRotation(2f, 10f, 0f, 0f, 0f, -0.0174533f)
        );

        var rightArm = partDefinition.addOrReplaceChild("right_arm",
            CubeListBuilder.create()
                .addBox(-3F, -2F, -2F, 4, 13, 4)
                .texOffs(40, 15)
                .mirror(),
            PartPose.offsetAndRotation(-5f, 0f, 0f, 0f, 0f, 0.0349066f)
        );

        partDefinition.addOrReplaceChild("left_arm",
            CubeListBuilder.create()
                .addBox(-1F, -2F, -2F, 4, 13, 4)
                .texOffs(40, 15)
                .mirror(),
            PartPose.offsetAndRotation(5f, 0f, 0f, 0f, 0f, -0.0349066f)
        );

        rightArm.addOrReplaceChild("sword",
            CubeListBuilder.create()
                .addBox(0F, -16F, -16F, 0, 16, 16)
                .texOffs(0, 16)
                .mirror(),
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

    public void renderBlock(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        WolfHead.render(poseStack, bufferSource.getBuffer(RenderType.translucent()), packedLight, packedOverlay);
        Nose.render(poseStack, bufferSource.getBuffer(RenderType.translucent()), packedLight, packedOverlay);
        Ear1.render(poseStack, bufferSource.getBuffer(RenderType.translucent()), packedLight, packedOverlay);
        Ear2.render(poseStack, bufferSource.getBuffer(RenderType.translucent()), packedLight, packedOverlay);
        body.render(poseStack, bufferSource.getBuffer(RenderType.translucent()), packedLight, packedOverlay);
        rightleg.render(poseStack, bufferSource.getBuffer(RenderType.translucent()), packedLight, packedOverlay);
        leftleg.render(poseStack, bufferSource.getBuffer(RenderType.translucent()), packedLight, packedOverlay);
        poseStack.pushPose();
        RenderSystem.disableCull();
        rightarm.render(poseStack, bufferSource.getBuffer(RenderType.translucent()), packedLight, packedOverlay);
        RenderSystem.enableCull();
        poseStack.popPose();
        leftarm.render(poseStack, bufferSource.getBuffer(RenderType.translucent()), packedLight, packedOverlay);
    }
}
