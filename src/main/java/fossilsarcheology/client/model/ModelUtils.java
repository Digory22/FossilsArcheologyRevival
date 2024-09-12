package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.client.model.AdvancedModelBox;
import com.github.alexthe666.citadel.client.model.ModelAnimator;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import fossilsarcheology.mixin.BasicModelPartAccessor;
import net.minecraft.util.Mth;

import java.util.ArrayList;
import java.util.List;

public class ModelUtils {

    public static void rotate(ModelAnimator animator, AdvancedModelBox box, double x, double y, double z) {
        animator.rotate(box, (float) Math.toRadians(x), (float) Math.toRadians(y), (float) Math.toRadians(z));
    }

    public static void rotateToInit(ModelAnimator animator, AdvancedModelBox box) {
        animator.rotate(box, getDefaultRotationX(box) * Mth.DEG_TO_RAD, getDefaultRotationY(box) * Mth.DEG_TO_RAD, getDefaultRotationZ(box) * Mth.DEG_TO_RAD);
    }

    public static void faceTargetMod(AdvancedModelBox part, float f3, float f4, float multi) {
        part.rotateAngleY += f3 / (180F / (float) Math.PI) * multi;
        part.rotateAngleX += f4 / (180F / (float) Math.PI) * multi;

    }

    public static void setRotateAngle(AdvancedModelBox AdvancedModelRenderer, float x, float y, float z) {
        AdvancedModelRenderer.rotateAngleX = x;
        AdvancedModelRenderer.rotateAngleY = y;
        AdvancedModelRenderer.rotateAngleZ = z;
    }

    public static void setRotateAngleAlt(AdvancedModelBox AdvancedModelRenderer, float x, float y, float z) {
        AdvancedModelRenderer.rotateAngleX = (float) Math.toRadians(x);
        AdvancedModelRenderer.rotateAngleY = (float) Math.toRadians(y);
        AdvancedModelRenderer.rotateAngleZ = (float) Math.toRadians(z);
    }

    public static float getDefaultRotationX(AdvancedModelBox box) {
        return box.defaultRotationX;
    }

    public static float getDefaultRotationY(AdvancedModelBox box) {
        return box.defaultRotationY;

    }

    public static float getDefaultRotationZ(AdvancedModelBox box) {
        return box.defaultRotationZ;

    }

    public static float getDefaultPositionX(AdvancedModelBox box) {
        return box.defaultPositionX;

    }

    public static float getDefaultPositionY(AdvancedModelBox box) {
        return box.defaultPositionY;
    }

    public static float getDefaultPositionZ(AdvancedModelBox box) {
        return box.defaultPositionZ;
    }

    public static List<BasicModelPart> getAllBasicChildren(BasicModelPart parent) {
        var list = new ArrayList<BasicModelPart>();

        for (BasicModelPart child : ((BasicModelPartAccessor) parent).getChildModels()) {
            list.addAll(getAllBasicChildren(child));
            list.add(child);
        }

        return list;
    }

    public static List<AdvancedModelBox> getAllAdvancedChildren(AdvancedModelBox parent) {
        var list = new ArrayList<AdvancedModelBox>();

        for (BasicModelPart child : parent.childModels) {
            if (child instanceof AdvancedModelBox advanced) {
                list.addAll(getAllAdvancedChildren(advanced));
                list.add(advanced);
            }
        }

        return list;
    }
}
