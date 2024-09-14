package fossilsarcheology.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.Revival;
import fossilsarcheology.server.item.FAItemRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.item.ArmorItem;

public class ArmorRenderHandler {
    public static <T extends ArmorItem> void register(T item) {
        ArmorRenderer.register(((matrices, vertexConsumers, stack, entity, slot, light, contextModel) -> {
            var model = slot == EquipmentSlot.LEGS ? Revival.PROXY.getArmorModel(1) : stack.getItem() == FAItemRegistry.ANCIENT_HELMET ? Revival.PROXY.getArmorModel(0) : Revival.PROXY.getArmorModel(1);

            if (model != null) {
                var texture = item.getMaterial().value().layers().getFirst().texture(slot == EquipmentSlot.LEGS);

                contextModel.copyPropertiesTo(model);
                setPartVisibility(model, slot);
                //setupAnim(matrices, entity, model);
                ArmorRenderer.renderPart(matrices, vertexConsumers, light, stack, model, texture);
                //matrices.popPose();
            }
        }), item);
    }

    private static void setupAnim(PoseStack poseStack, LivingEntity entity, HumanoidModel<LivingEntity> model) {
        float partialTicks = Minecraft.getInstance().getTimer().getGameTimeDeltaPartialTick(true);
        poseStack.pushPose();
        model.attackTime = entity.getAttackAnim(partialTicks);
        model.riding = entity.isPassenger();
        model.young = entity.isBaby();
        float f = Mth.rotLerp(partialTicks, entity.yBodyRotO, entity.yBodyRot);
        float g = Mth.rotLerp(partialTicks, entity.yHeadRotO, entity.yHeadRot);
        float h = g - f;
        float k = 0.0f;
        Direction direction;
        if (entity.hasPose(Pose.SLEEPING) && (direction = entity.getBedOrientation()) != null) {
            k = entity.getEyeHeight(Pose.STANDING) - 0.1f;
            poseStack.translate((float)(-direction.getStepX()) * k, 0.0f, (float)(-direction.getStepZ()) * k);
        }
        k = 0.0f;
        float j = Mth.lerp(partialTicks, entity.xRotO, entity.getXRot());
        float l = 0.0f;
        if (!entity.isPassenger() && entity.isAlive()) {
            k = entity.walkAnimation.speed(partialTicks);
            l = entity.walkAnimation.position(partialTicks);
            if (entity.isBaby()) {
                l *= 3.0f;
            }
            if (k > 1.0f) {
                k = 1.0f;
            }
        }

        float i = (float) (entity.tickCount) + partialTicks;

        model.prepareMobModel(entity, l, k, partialTicks);
        model.setupAnim(entity, l, k, i, h, j);
    }

    private static void setPartVisibility(HumanoidModel<LivingEntity> model, EquipmentSlot slot) {
        model.setAllVisible(false);
        switch (slot) {
            case HEAD:
                model.head.visible = true;
                model.hat.visible = true;
                break;
            case CHEST:
                model.body.visible = true;
                model.rightArm.visible = true;
                model.leftArm.visible = true;
                break;
            case LEGS:
                model.body.visible = true;
                model.rightLeg.visible = true;
                model.leftLeg.visible = true;
                break;
            case FEET:
                model.rightLeg.visible = true;
                model.leftLeg.visible = true;
        }
    }
}
