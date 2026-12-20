
package dev.ogi.util.render.image;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import org.joml.Matrix3x2fc;
import org.jspecify.annotations.Nullable;

import java.util.List;

public record ImageRendererState(
        RenderPipeline pipeline,
        TextureSetup texture,
        Matrix3x2fc pose,
        List<ImageQuad> quads,
        @Nullable ScreenRectangle scissorArea,
        ScreenRectangle bounds
) implements GuiElementRenderState {

    @Override
    public TextureSetup textureSetup() {
        return texture;
    }

    @Override
    public void buildVertices(VertexConsumer consumer) {
        for (ImageQuad quad : quads) {

            float x0 = quad.x();
            float y0 = quad.y();

            float x1 = x0 + quad.width();
            float y1 = y0 + quad.height();

            float hw = quad.width() * 0.5f;
            float hh = quad.height() * 0.5f;

            float maxRadius = Math.min(hw, hh);

            int radius = Math.round(
                    Math.clamp(
                            quad.radius() / maxRadius,
                            0.0f,
                            1.0f
                    ) * Short.MAX_VALUE
            );

            vertex(consumer, quad,
                    x0, y0,
                    quad.u0(), quad.v0(),
                    -hw, -hh,
                    radius);

            vertex(consumer, quad,
                    x0, y1,
                    quad.u0(), quad.v1(),
                    -hw, hh,
                    radius);

            vertex(consumer, quad,
                    x1, y1,
                    quad.u1(), quad.v1(),
                    hw, hh,
                    radius);

            vertex(consumer, quad,
                    x1, y0,
                    quad.u1(), quad.v0(),
                    hw, -hh,
                    radius);
        }
    }

    private void vertex(
            VertexConsumer consumer,
            ImageQuad quad,
            float x,
            float y,
            float u,
            float v,
            float localX,
            float localY,
            int radius
    ) {
        consumer.addVertexWith2DPose(pose, x, y)
                .setUv(u, v)
                .setUv3(localX, localY)
                .setUv1(radius, 0)
                .setLineWidth(quad.smoothness())
                .setColor(quad.color());
    }
}
