package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.client.model.basic.BasicEntityModel;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import fossilsarcheology.server.entity.utility.EntityDebugTest;

import java.util.List;

public class ModelDebugTest extends BasicEntityModel<EntityDebugTest> {
    final BasicModelPart center;

    public ModelDebugTest() {
        this.textureWidth = 64;
        this.textureHeight = 32;
        this.center = new BasicModelPart(this, 0, 0);
        this.center.addBox(-16F, -16F, 0F, 32, 32, 0);
        this.center.setRotationPoint(0, 0, 0F);
        this.center.setTextureSize(32, 32);
        this.center.mirror = true;
    }

    @Override
    public Iterable<BasicModelPart> parts() {
        return List.of(this.center);
    }

    @Override
    public void setupAnim(EntityDebugTest p_102618_, float p_102619_, float p_102620_, float p_102621_, float p_102622_, float p_102623_) {
    }

    private void setRotation(BasicModelPart model, float x, float y, float z) {
        model.rotateAngleX = x;
        model.rotateAngleY = y;
        model.rotateAngleZ = z;
    }
}
