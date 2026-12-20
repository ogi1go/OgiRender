package dev.ogi.util.render.builder;

import dev.ogi.util.render.shadow.ShadowQuad;
import dev.ogi.util.render.shadow.ShadowRenderer;
import dev.ogi.util.render.shadow.ShadowStyle;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import java.util.Objects;

public class ShadowBuilder {

    private final GuiGraphicsExtractor graphics;

    private float x, y;
    private float width, height;

    private float radiusTL;
    private float radiusTR;
    private float radiusBR;
    private float radiusBL;

    private float blur = 10.0f;
    private float spread = 0.0f;

    private float offsetX = 0.0f;
    private float offsetY = 0.0f;

    private int color = 0x80000000;

    public ShadowBuilder(GuiGraphicsExtractor graphics) {
        this.graphics = Objects.requireNonNull(graphics);
    }

    public ShadowBuilder position(float x, float y) {
        this.x = x;
        this.y = y;
        return this;
    }

    public ShadowBuilder size(float width, float height) {
        this.width = width;
        this.height = height;
        return this;
    }

    public ShadowBuilder bounds(
            float x, float y,
            float width, float height
    ) {
        return position(x, y).size(width, height);
    }

    public ShadowBuilder radius(float radius) {
        return radius(radius, radius, radius, radius);
    }

    public ShadowBuilder radius(
            float topLeft,
            float topRight,
            float bottomRight,
            float bottomLeft
    ) {
        this.radiusTL = Math.max(0, topLeft);
        this.radiusTR = Math.max(0, topRight);
        this.radiusBR = Math.max(0, bottomRight);
        this.radiusBL = Math.max(0, bottomLeft);

        return this;
    }

    public ShadowBuilder blur(float blur) {
        this.blur = Math.max(0.0f, blur);
        return this;
    }

    public ShadowBuilder spread(float spread) {
        this.spread = spread;
        return this;
    }

    public ShadowBuilder offset(float x, float y) {
        this.offsetX = x;
        this.offsetY = y;
        return this;
    }

    public ShadowBuilder color(int color) {
        this.color = color;
        return this;
    }

    public ShadowQuad build() {
        if (!Float.isFinite(x)
                || !Float.isFinite(y)
                || !Float.isFinite(width)
                || !Float.isFinite(height)
                || !Float.isFinite(x + width)
                || !Float.isFinite(y + height)
                || width <= 0
                || height <= 0) {

            throw new IllegalStateException(
                    "Invalid shadow bounds"
            );
        }

        if (!Float.isFinite(blur)
                || !Float.isFinite(spread)
                || !Float.isFinite(offsetX)
                || !Float.isFinite(offsetY)
                || !Float.isFinite(radiusTL)
                || !Float.isFinite(radiusTR)
                || !Float.isFinite(radiusBR)
                || !Float.isFinite(radiusBL)) {

            throw new IllegalStateException(
                    "Invalid shadow style"
            );
        }

        float maxRadius = Math.min(width, height) * 0.5f;

        ShadowStyle style = new ShadowStyle(
                Math.min(radiusTL, maxRadius),
                Math.min(radiusTR, maxRadius),
                Math.min(radiusBR, maxRadius),
                Math.min(radiusBL, maxRadius),

                blur,
                spread,

                offsetX,
                offsetY,

                color
        );

        return new ShadowQuad(
                x,
                y,
                x + width,
                y + height,
                style
        );
    }

    public void draw() {
        ShadowRenderer.draw(graphics, build());
    }
}