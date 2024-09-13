package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.client.model.AdvancedEntityModel;
import com.github.alexthe666.citadel.client.model.AdvancedModelBox;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import fossilsarcheology.server.entity.utility.EntityToyScratchingPost;

import java.util.List;

public class ModelToyScratchingPost extends AdvancedEntityModel<EntityToyScratchingPost> {
    public final AdvancedModelBox Wool;
    public final AdvancedModelBox Post;
    public final AdvancedModelBox Base;

    public ModelToyScratchingPost() {
        this.textureWidth = this.texWidth = 64;
        this.textureHeight = this.texHeight = 64;
        this.Base = new AdvancedModelBox(this, 24, 0);
        this.Base.setRotationPoint(0.0F, 23.0F, 0.0F);
        this.Base.addBox(-5.0F, 0.0F, -5.0F, 10, 1, 10, 0.0F);
        this.Post = new AdvancedModelBox(this, 0, 4);
        this.Post.mirror = true;
        this.Post.setRotationPoint(0.0F, 24.2F, 0.0F);
        this.Post.addBox(-4.0F, -32.0F, -4.0F, 8, 32, 8, 0.0F);
        this.Wool = new AdvancedModelBox(this, 28, 35);
        this.Wool.setRotationPoint(0.0F, 24.2F, 0.0F);
        this.Wool.addBox(-4.5F, -30.6F, -4.5F, 9, 20, 9, 0.0F);
    }

    @Override
    public Iterable<AdvancedModelBox> getAllParts() {
        return List.of(Base, Post, Wool);
    }

    @Override
    public void setupAnim(EntityToyScratchingPost p_102618_, float p_102619_, float p_102620_, float p_102621_, float p_102622_, float p_102623_) {

    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        this.Base.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Post.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Wool.render(poseStack, buffer, packedLight, packedOverlay, color);
    }

    @Override
    public Iterable<BasicModelPart> parts() {
        return (Iterable<BasicModelPart>) (Object) this.getAllParts();
    }
}
