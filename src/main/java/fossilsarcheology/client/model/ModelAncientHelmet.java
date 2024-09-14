package fossilsarcheology.client.model;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;

public class ModelAncientHelmet<T extends LivingEntity> extends HumanoidModel<T> {
    public final ModelPart Snout;
    public final ModelPart Ear1;
    public final ModelPart Ear2;
    public final ModelPart Tooth1;
    public final ModelPart Tooth2;

    public ModelAncientHelmet(ModelPart root) {
        //super(f, 0, 64, 64);
        super(root);

        this.Snout = head.getChild("snout");
        this.Ear1 = Snout.getChild("ear1");
        this.Ear2 = Snout.getChild("ear2");
        this.Tooth1 = Snout.getChild("tooth1");
        this.Tooth2 = Snout.getChild("tooth2");
    }

    public static ModelPart createMesh(CubeDeformation f) {
        var meshDefinition = HumanoidModel.createMesh(f, 0f);
        var partDefinition = meshDefinition.getRoot();

        var snout = partDefinition.getChild("head")
            .addOrReplaceChild("snout",
            CubeListBuilder.create()
                .texOffs(0, 32)
                .addBox(-2.0F, -3.0F, -8.0F, 4, 3, 12, f),
            PartPose.offset(0f, -8f, 0f)
        );

        snout.addOrReplaceChild("ear2",
            CubeListBuilder.create()
                .texOffs(0, 32)
                .addBox(-1.0F, -6.0F, -0.5F, 2, 6, 1, f),
            PartPose.offset(-3f, 0, 3.5f)
        );

        snout.addOrReplaceChild("tooth2",
            CubeListBuilder.create()
                .texOffs(0, 0)
                .addBox(-0.5F, 0.0F, -0.5F, 1, 2, 1, f),
            PartPose.offset(-1.5f, 0.9f, -7.5f)
        );

        snout.addOrReplaceChild("ear1",
            CubeListBuilder.create()
                .texOffs(0, 32)
                .addBox(-1.0F, -6.0F, -0.5F, 2, 6, 1, f),
            PartPose.offset(3.0f, 0f, 3.5f)
        );

        snout.addOrReplaceChild("tooth1",
            CubeListBuilder.create()
                .texOffs(0, 0)
                .addBox(-0.5F, 0.0F, -0.5F, 1, 2, 1, f),
            PartPose.offset(1.5f, 0.9f, -7.5f)
        );

        return partDefinition.bake(64, 64);
    }

    /**
     * This is a helper function from Tabula to set the rotation of model parts
     */
    public void setRotateAngle(ModelPart modelRenderer, float x, float y, float z) {
        modelRenderer.xRot = x;
        modelRenderer.yRot = y;
        modelRenderer.zRot = z;
    }

    @Override
    public void setupAnim(T entityIn, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        if (entityIn instanceof ArmorStand entityarmorstand) {
            this.head.xRot = 0.017453292F * entityarmorstand.getHeadPose().getX();
            this.head.yRot = 0.017453292F * entityarmorstand.getHeadPose().getY();
            this.head.zRot = 0.017453292F * entityarmorstand.getHeadPose().getZ();
            this.head.setPos(0.0F, 1.0F, 0.0F);
            this.body.xRot = 0.017453292F * entityarmorstand.getBodyPose().getX();
            this.body.yRot = 0.017453292F * entityarmorstand.getBodyPose().getY();
            this.body.zRot = 0.017453292F * entityarmorstand.getBodyPose().getZ();
            this.leftArm.xRot = 0.017453292F * entityarmorstand.getLeftArmPose().getX();
            this.leftArm.yRot = 0.017453292F * entityarmorstand.getLeftArmPose().getY();
            this.leftArm.zRot = 0.017453292F * entityarmorstand.getLeftArmPose().getZ();
            this.rightArm.xRot = 0.017453292F * entityarmorstand.getRightArmPose().getX();
            this.rightArm.yRot = 0.017453292F * entityarmorstand.getRightArmPose().getY();
            this.rightArm.zRot = 0.017453292F * entityarmorstand.getRightArmPose().getZ();
            this.leftLeg.xRot = 0.017453292F * entityarmorstand.getLeftLegPose().getX();
            this.leftLeg.yRot = 0.017453292F * entityarmorstand.getLeftLegPose().getY();
            this.leftLeg.zRot = 0.017453292F * entityarmorstand.getLeftLegPose().getZ();
            this.leftLeg.setPos(1.9F, 11.0F, 0.0F);
            this.rightLeg.xRot = 0.017453292F * entityarmorstand.getRightLegPose().getX();
            this.rightLeg.yRot = 0.017453292F * entityarmorstand.getRightLegPose().getY();
            this.rightLeg.zRot = 0.017453292F * entityarmorstand.getRightLegPose().getZ();
            this.rightLeg.setPos(-1.9F, 11.0F, 0.0F);
            this.hat.copyFrom(this.head);
        } else {
            super.setupAnim(entityIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        }
    }
}
