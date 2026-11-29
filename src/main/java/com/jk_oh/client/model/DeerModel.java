package com.jk_oh.client.model;

import com.jk_oh.entity.DeerEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

public class DeerModel<T extends DeerEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart neck;
    private final ModelPart body;
    private final ModelPart rightHindLeg;
    private final ModelPart leftHindLeg;
    private final ModelPart rightFrontLeg;
    private final ModelPart leftFrontLeg;

    public DeerModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.neck = root.getChild("neck");
        this.body = root.getChild("body");
        this.rightHindLeg = root.getChild("right_hind_leg");
        this.leftHindLeg = root.getChild("left_hind_leg");
        this.rightFrontLeg = root.getChild("right_front_leg");
        this.leftFrontLeg = root.getChild("left_front_leg");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();

        root.addChild(
                "neck",
                ModelPartBuilder.create()
                        .uv(10, 19)
                        .cuboid(-2.0f, -8.0f, -2.0f, 4.0f, 9.0f, 4.0f),
                ModelTransform.of(0.0f, 11.0f, -5.0f, 0.35f, 0.0f, 0.0f)
        );

        ModelPartData head = root.addChild(
                "head",
                ModelPartBuilder.create()
                        .uv(0, 5)
                        .cuboid(-2.5f, -4.0f, -5.0f, 5.0f, 5.0f, 5.0f)
                        .uv(52, 0)
                        .cuboid(-1.5f, -1.5f, -8.0f, 3.0f, 3.0f, 3.0f),
                ModelTransform.pivot(0.0f, 5.0f, -6.5f)
        );

        head.addChild(
                "right_antler",
                ModelPartBuilder.create()
                        .uv(20, 0)
                        .cuboid(0.0f, -10.0f, -3.0f, 0.0f, 7.0f, 7.0f),
                ModelTransform.of(-1.5f, -3.5f, -2.0f, 0.0f, 0.0f, -0.25f)
        );
        head.addChild(
                "left_antler",
                ModelPartBuilder.create()
                        .uv(20, 0)
                        .cuboid(0.0f, -10.0f, -3.0f, 0.0f, 7.0f, 7.0f),
                ModelTransform.of(1.5f, -3.5f, -2.0f, 0.0f, 0.0f, 0.25f)
        );

        root.addChild(
                "body",
                ModelPartBuilder.create()
                        .uv(36, 6)
                        .cuboid(-3.5f, -4.0f, -7.0f, 7.0f, 8.0f, 14.0f),
                ModelTransform.pivot(0.0f, 11.0f, 0.0f)
        );

        ModelPartBuilder legBuilder = ModelPartBuilder.create()
                .uv(0, 17)
                .cuboid(-1.0f, 0.0f, -1.5f, 2.0f, 12.0f, 3.0f);

        root.addChild("right_hind_leg", legBuilder, ModelTransform.pivot(-2.0f, 12.0f, 5.0f));
        root.addChild("left_hind_leg", legBuilder, ModelTransform.pivot(2.0f, 12.0f, 5.0f));
        root.addChild("right_front_leg", legBuilder, ModelTransform.pivot(-2.0f, 12.0f, -4.5f));
        root.addChild("left_front_leg", legBuilder, ModelTransform.pivot(2.0f, 12.0f, -4.5f));

        return TexturedModelData.of(modelData, 64, 32);
    }

    @Override
    public void setAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        this.head.pitch = headPitch * ((float) Math.PI / 180.0f);
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f);

        float swing = MathHelper.cos(limbAngle * 0.6662f) * 1.1f * limbDistance;
        this.rightHindLeg.pitch = swing;
        this.leftHindLeg.pitch = -swing;
        this.rightFrontLeg.pitch = -swing;
        this.leftFrontLeg.pitch = swing;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.root.render(matrices, vertices, light, overlay, color);
    }
}