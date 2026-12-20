package dev.ogi.util.render.builder;

import dev.ogi.util.render.rectangle.RectangleQuad;
import dev.ogi.util.render.rectangle.RectangleStyle;
import dev.ogi.util.render.rectangle.RectangleRenderer;
import dev.ogi.util.render.rectangle.RectangleType;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import java.util.Objects;

public final class BlurBuilder {

    private final GuiGraphicsExtractor graphics;


    private float x, y;

    private float width, height;

    private float radiusTL;
    private float radiusTR;
    private float radiusBR;
    private float radiusBL;

    private int colorTL = 0xFFFFFFFF;
    private int colorTR = 0xFFFFFFFF;
    private int colorBR = 0xFFFFFFFF;
    private int colorBL = 0xFFFFFFFF;

    private float borderWidth = 0.0f;
    private int borderColor = 0xFFFFFFFF;

    private float smoothness = 1.0f;

    public BlurBuilder(GuiGraphicsExtractor graphics) {
        this.graphics = Objects.requireNonNull(graphics);
    }

    public BlurBuilder position(float x, float y) {
        this.x = x;
        this.y = y;
        return this;
    }

    public BlurBuilder size(float width, float height) {
        this.width = width;
        this.height = height;
        return this;
    }

    public BlurBuilder bounds(
            float x, float y,
            float width, float height
    ) {
        return position(x, y).size(width, height);
    }

    public BlurBuilder radius(float radius) {
        return radius(radius, radius, radius, radius);
    }

    public BlurBuilder radius(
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

    public BlurBuilder color(int color) {
        return gradient(color, color, color, color);
    }

    public BlurBuilder gradient(
            int topLeft,
            int topRight,
            int bottomRight,
            int bottomLeft
    ) {
        this.colorTL = topLeft;
        this.colorTR = topRight;
        this.colorBR = bottomRight;
        this.colorBL = bottomLeft;
        return this;
    }

    public BlurBuilder horizontalGradient(
            int left, int right
    ) {
        return gradient(left, right, right, left);
    }

    public BlurBuilder verticalGradient(
            int top, int bottom
    ) {
        return gradient(top, top, bottom, bottom);
    }

    public BlurBuilder border(float width, int color) {
        this.borderWidth = Math.max(0, width);
        this.borderColor = color;
        return this;
    }

    public BlurBuilder smoothness(float smoothness) {
        this.smoothness = Math.max(0, smoothness);
        return this;
    }

    public RectangleQuad build() {
        if (!Float.isFinite(x) || !Float.isFinite(y)
                || !Float.isFinite(width)
                || !Float.isFinite(height)
                || width <= 0 || height <= 0) {
            throw new IllegalStateException(
                    "Invalid rectangle bounds"
            );
        }

        float maxRadius = Math.min(width, height) * 0.5f;

        RectangleStyle style = new RectangleStyle(
                Math.min(radiusTL, maxRadius),
                Math.min(radiusTR, maxRadius),
                Math.min(radiusBR, maxRadius),
                Math.min(radiusBL, maxRadius),

                colorTL,
                colorTR,
                colorBR,
                colorBL,

                Math.min(borderWidth, maxRadius),
                borderColor,

                smoothness,
                RectangleType.BLUR
        );

        return new RectangleQuad(
                x,
                y,
                x + width,
                y + height,
                style
        );
    }

    public void draw() {
        RectangleRenderer.draw(graphics, build());
    }
}