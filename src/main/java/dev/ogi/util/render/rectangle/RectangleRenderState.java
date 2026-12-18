package dev.ogi.util.render.rectangle;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import org.joml.Matrix3x2fc;
import org.jspecify.annotations.Nullable;

import java.util.List;

public record RectangleRenderState(
        RenderPipeline pipeline,
        TextureSetup textureSetup,
        Matrix3x2fc pose,
        List<RectangleQuad> quads,
        @Nullable ScreenRectangle scissorArea,
        ScreenRectangle bounds
) implements GuiElementRenderState {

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

            consumer.addVertexWith2DPose(pose, quad.x0(), quad.y0())
                    .setUv(-x, -y).setUv1(topLeft, topRight).setUv2(bottomRight, bottomLeft)
                    .setLineWidth(style.smoothness()).setColor(style.topLeftColor());
            consumer.addVertexWith2DPose(pose, quad.x0(), quad.y1())
                    .setUv(-x, y).setUv1(topLeft, topRight).setUv2(bottomRight, bottomLeft)
                    .setLineWidth(style.smoothness()).setColor(style.bottomLeftColor());
            consumer.addVertexWith2DPose(pose, quad.x1(), quad.y1())
                    .setUv(x, y).setUv1(topLeft, topRight).setUv2(bottomRight, bottomLeft)
                    .setLineWidth(style.smoothness()).setColor(style.bottomRightColor());
            consumer.addVertexWith2DPose(pose, quad.x1(), quad.y0())
                    .setUv(x, -y).setUv1(topLeft, topRight).setUv2(bottomRight, bottomLeft)
                    .setLineWidth(style.smoothness()).setColor(style.topRightColor());
        }
    }
}
