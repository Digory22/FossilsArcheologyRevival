package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.client.model.AdvancedEntityModel;
import com.github.alexthe666.citadel.client.model.AdvancedModelBox;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

import java.util.ArrayList;
import java.util.List;

public abstract class ModelPrehistoric extends AdvancedEntityModel {
    private List<BasicModelPart> cachedAllPartsBasic;
    private List<AdvancedModelBox> cachedAllPartsAdvanced;

    public ModelPrehistoric() {
    }

    //Whoever made this doesnt realize these are passed by value
    public boolean blockMovement(float f, float f1, float f2, float f3, float f4, float f5, Entity entity) {
        return entity instanceof EntityPrehistoric && ((EntityPrehistoric) entity).isImmobile();
    }

    @Override
    public Iterable<AdvancedModelBox> getAllParts() {
        if (cachedAllPartsAdvanced == null) {
            cachedAllPartsAdvanced = new ArrayList<>();

            for (AdvancedModelBox root : this.getAdvancedRootParts()) {
                cachedAllPartsAdvanced.addAll(ModelUtils.getAllAdvancedChildren(root));
            }
        }

        return cachedAllPartsAdvanced;
    }

    @Override
    public Iterable<BasicModelPart> parts() {
        if (cachedAllPartsBasic == null) {
            cachedAllPartsBasic = new ArrayList<>();

            for (BasicModelPart root : this.getBasicRootParts()) {
                cachedAllPartsBasic.addAll(ModelUtils.getAllBasicChildren(root));
            }
        }

        return cachedAllPartsBasic;
    }

    protected List<BasicModelPart> getBasicRootParts() {
        // this technically still counts
        return (List<BasicModelPart>) (Object) this.getAdvancedRootParts();
    }

    protected abstract List<AdvancedModelBox> getAdvancedRootParts();

    public void setRotateAngle(AdvancedModelBox modelRenderer, float x, float y, float z) {
        modelRenderer.rotateAngleX = x * Mth.DEG_TO_RAD;
        modelRenderer.rotateAngleY = y * Mth.DEG_TO_RAD;
        modelRenderer.rotateAngleZ = z * Mth.DEG_TO_RAD;
    }

    public void sitAnimationRotation(AdvancedModelBox modelRenderer, float sitProgress, float rotX, float rotY, float rotZ) {
        modelRenderer.rotateAngleX += (sitProgress * rotX / 25.0F) * Mth.DEG_TO_RAD;
        modelRenderer.rotateAngleY += (sitProgress * rotY / 25.0F) * Mth.DEG_TO_RAD;
        modelRenderer.rotateAngleZ += (sitProgress * rotZ / 25.0F) * Mth.DEG_TO_RAD;
    }

    public void sitAnimationRotationPrev(AdvancedModelBox modelRenderer, float sitProgress, float rotX, float rotY, float rotZ) {
        modelRenderer.rotateAngleX += (sitProgress * (rotX - modelRenderer.defaultRotationX) / 20.0F) * Mth.DEG_TO_RAD;
        modelRenderer.rotateAngleY += (sitProgress * (rotY - modelRenderer.defaultRotationY) / 20.0F) * Mth.DEG_TO_RAD;
        modelRenderer.rotateAngleZ += (sitProgress * (rotZ - modelRenderer.defaultRotationZ) / 20.0F) * Mth.DEG_TO_RAD;
    }

    public void sitAnimationRotationMinDistance(AdvancedModelBox from, float sitProgress, float rotX, float rotY, float rotZ) {
        from.rotateAngleX += (((distance(from.rotateAngleX - from.defaultRotationX, rotX - from.defaultRotationX)) / 20.0F) * sitProgress) * Mth.DEG_TO_RAD;
        from.rotateAngleY += (((distance(from.rotateAngleY - from.defaultRotationX, rotY - from.defaultRotationX)) / 20.0F) * sitProgress) * Mth.DEG_TO_RAD;
        from.rotateAngleZ += (((distance(from.rotateAngleZ - from.defaultRotationX, rotZ - from.defaultRotationX)) / 20.0F) * sitProgress) * Mth.DEG_TO_RAD;
    }

    public void sitAnimationPos(AdvancedModelBox modelRenderer, float sitProgress, float x, float y, float z) {
        modelRenderer.rotationPointX += sitProgress * x / 20.0F;
        modelRenderer.rotationPointY += sitProgress * y / 20.0F;
        modelRenderer.rotationPointZ += sitProgress * z / 20.0F;
    }

    private float distance(float rotateAngleFrom, float rotateAngleTo) {
        return (float) Math.atan2(Math.sin(rotateAngleTo - rotateAngleFrom), Math.cos(rotateAngleTo - rotateAngleFrom));
    }
}
