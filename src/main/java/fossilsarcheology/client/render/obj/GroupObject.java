package fossilsarcheology.client.render.obj;

import com.mojang.blaze3d.vertex.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

import java.util.ArrayList;

public class GroupObject {
    public String name;
    public ArrayList<Face> faces = new ArrayList<Face>();
    public int glDrawingMode;

    public GroupObject() {
        this("");
    }

    public GroupObject(String name) {
        this(name, -1);
    }

    public GroupObject(String name, int glDrawingMode) {
        this.name = name;
        this.glDrawingMode = glDrawingMode;
    }

    @Environment(EnvType.CLIENT)
    public void render() {
        if (faces.size() > 0) {
            var tesselator = Tesselator.getInstance();
            var buffer = tesselator.begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_TEX);
            render(buffer);
            var data = buffer.buildOrThrow();
            BufferUploader.draw(data);
        }
    }

    @Environment(EnvType.CLIENT)
    public void render(VertexConsumer tessellator) {
        if (faces.size() > 0) {
            for (Face face : faces) {
                face.addFaceForRender(tessellator);
            }
        }
    }
}