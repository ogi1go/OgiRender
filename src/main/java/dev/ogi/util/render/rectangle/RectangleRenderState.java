package dev.ogi.util.render.rectangle;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import dev.ogi.util.render.rectangle.blur.BlurBackground;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import org.joml.Matrix3x2fc;
import org.jspecify.annotations.Nullable;

import java.util.List;

public record RectangleRenderState(
        RenderPipeline pipeline,
        Matrix3x2fc pose,
        List<RectangleQuad> quads,
        @Nullable ScreenRectangle scissorArea,
        ScreenRectangle bounds
) implements GuiElementRenderState {

    @Override
    public TextureSetup textureSetup() {
        return pipeline == RectanglePipeline.RECTANGLE || pipeline == RectanglePipeline.OUTLINE
                ? TextureSetup.noTexture() : BlurBackground.texture();
    }

    @Override
    public void buildVertices(VertexConsumer consumer) {
        for (RectangleQuad quad : quads) {
            RectangleStyle style = quad.style();
            float x = quad.width() * 0.5f;
            float y = quad.height() * 0.5f;
            float scale = Short.MAX_VALUE / Math.min(x, y);
            int topLeft = Math.round(style.topLeftRadius() * scale);
            int topRight = Math.round(style.topRightRadius() * scale);
            int bottomRight = Math.round(style.bottomRightRadius() * scale);
            int bottomLeft = Math.round(style.bottomLeftRadius() * scale);

            vertex(consumer, quad, quad.x0(), quad.y0())
                    .setUv(-x, -y).setUv1(topLeft, topRight).setUv2(bottomRight, bottomLeft)
                    .setLineWidth(style.smoothness()).setColor(style.topLeftColor());
            vertex(consumer, quad, quad.x0(), quad.y1())
                    .setUv(-x, y).setUv1(topLeft, topRight).setUv2(bottomRight, bottomLeft)
                    .setLineWidth(style.smoothness()).setColor(style.bottomLeftColor());
            vertex(consumer, quad, quad.x1(), quad.y1())
                    .setUv(x, y).setUv1(topLeft, topRight).setUv2(bottomRight, bottomLeft)
                    .setLineWidth(style.smoothness()).setColor(style.bottomRightColor());
            vertex(consumer, quad, quad.x1(), quad.y0())
                    .setUv(x, -y).setUv1(topLeft, topRight).setUv2(bottomRight, bottomLeft)
                    .setLineWidth(style.smoothness()).setColor(style.topRightColor());
        }
    }

    private VertexConsumer vertex(VertexConsumer consumer, RectangleQuad quad, float x, float y) {
        var vertex = consumer.addVertexWith2DPose(pose, x, y);
        if (pipeline == RectanglePipeline.LIQUID_GLASS) {
            vertex.setUv3(quad.refraction(), quad.blurRadius());
        } else if (pipeline == RectanglePipeline.OUTLINE) {
            vertex.setUv3(quad.style().borderWidth(), 0.0f);
        }
        return vertex;
    }
}
