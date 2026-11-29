package com.jk_oh.client.renderer;

import com.jk_oh.Maximumcraft;
import com.jk_oh.client.model.DeerModel;
import com.jk_oh.entity.DeerEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class DeerRenderer extends MobEntityRenderer<DeerEntity, DeerModel<DeerEntity>> {
    public static final EntityModelLayer DEER_LAYER =
            new EntityModelLayer(Identifier.of(Maximumcraft.MOD_ID, "deer"), "main");

    private static final Identifier TEXTURE =
            Identifier.of(Maximumcraft.MOD_ID, "textures/entity/deer.png");

    public DeerRenderer(EntityRendererFactory.Context context) {
        super(context, new DeerModel<>(context.getPart(DEER_LAYER)), 0.6f);
    }

    @Override
    protected void scale(DeerEntity entity, MatrixStack matrices, float amount) {
        float s = entity.isBaby() ? 0.6f : 1.2f;
        matrices.scale(s, s, s);
        super.scale(entity, matrices, amount);
    }

    @Override
    public Identifier getTexture(DeerEntity entity) {
        return TEXTURE;
    }
}