package dev.ogi.util.render.shadow;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import org.joml.Matrix3x2fc;
import org.jspecify.annotations.Nullable;

import java.util.List;

public record ShadowRenderState(
        RenderPipeline pipeline,
        Matrix3x2fc pose,
        List<ShadowQuad> quads,
        @Nullable ScreenRectangle scissorArea,
        ScreenRectangle bounds
) implements GuiElementRenderState {

    @Override
    public TextureSetup textureSetup() {
        return TextureSetup.noTexture();
    }

    @Override
    public void buildVertices(VertexConsumer consumer) {
        for (ShadowQuad quad : quads) {
            ShadowStyle style = quad.style();

            float spread = style.spread();
            float blur = Math.max(style.blur(), 0.0f);

            float x = quad.width() * 0.5f + spread;
            float y = quad.height() * 0.5f + spread;

            if (x <= 0 || y <= 0) {
                continue;
            }

            float padding = Math.max(blur * 3.0f, 1.0f);
            float expansion = padding + spread;

            float x0 = quad.x0() - expansion + style.offsetX();
            float y0 = quad.y0() - expansion + style.offsetY();

            float x1 = quad.x1() + expansion + style.offsetX();
            float y1 = quad.y1() + expansion + style.offsetY();

            float localX = x + padding;
            float localY = y + padding;

            float maxRadius = Math.min(x, y);

            int topLeft = encodeRadius(
                    style.topLeftRadius() + spread,
                    maxRadius
            );

            int topRight = encodeRadius(
                    style.topRightRadius() + spread,
                    maxRadius
            );

            int bottomRight = encodeRadius(
                    style.bottomRightRadius() + spread,
                    maxRadius
            );

            int bottomLeft = encodeRadius(
                    style.bottomLeftRadius() + spread,
                    maxRadius
            );

            vertex(consumer,
                    x0, y0,
                    -localX, -localY,
                    x, y,
                    topLeft, topRight,
                    bottomRight, bottomLeft,
                    blur, style.color());

            vertex(consumer,
                    x0, y1,
                    -localX, localY,
                    x, y,
                    topLeft, topRight,
                    bottomRight, bottomLeft,
                    blur, style.color());

            vertex(consumer,
                    x1, y1,
                    localX, localY,
                    x, y,
                    topLeft, topRight,
                    bottomRight, bottomLeft,
                    blur, style.color());

            vertex(consumer,
                    x1, y0,
                    localX, -localY,
                    x, y,
                    topLeft, topRight,
                    bottomRight, bottomLeft,
                    blur, style.color());
        }
    }

    private void vertex(
            VertexConsumer consumer,
            float x,
            float y,
            float localX,
            float localY,
            float halfWidth,
            float halfHeight,
            int topLeft,
            int topRight,
            int bottomRight,
            int bottomLeft,
            float blur,
            int color
    ) {
        consumer.addVertexWith2DPose(pose, x, y)
                .setUv(localX, localY)
                .setUv1(topLeft, topRight)
                .setUv2(bottomRight, bottomLeft)
                .setUv3(halfWidth, halfHeight)
                .setLineWidth(blur)
                .setColor(color);
    }

    private static int encodeRadius(
            float radius,
            float maxRadius
    ) {
        return Math.round(
                Math.clamp(radius, 0.0f, maxRadius)
                        / maxRadius * Short.MAX_VALUE
        );
    }
}