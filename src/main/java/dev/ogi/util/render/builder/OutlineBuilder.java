package dev.ogi.util.render.builder;

import dev.ogi.util.render.rectangle.RectangleQuad;
import dev.ogi.util.render.rectangle.RectangleRenderer;
import dev.ogi.util.render.rectangle.RectangleType;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class OutlineBuilder {
    private final GuiGraphicsExtractor graphics;
    private final RectangleBuilder rectangle;

    public OutlineBuilder(GuiGraphicsExtractor graphics) {
        this.graphics = graphics;
        this.rectangle = new RectangleBuilder(graphics);
        thickness(1.0f);
    }

    public OutlineBuilder position(float x, float y) {
        rectangle.position(x, y);
        return this;
    }

    public OutlineBuilder size(float width, float height) {
        rectangle.size(width, height);
        return this;
    }

    public OutlineBuilder bounds(float x, float y, float width, float height) {
        rectangle.bounds(x, y, width, height);
        return this;
    }

    public OutlineBuilder radius(float radius) {
        rectangle.radius(radius);
        return this;
    }

    public OutlineBuilder radius(float topLeft, float topRight, float bottomRight, float bottomLeft) {
        rectangle.radius(topLeft, topRight, bottomRight, bottomLeft);
        return this;
    }

    public OutlineBuilder thickness(float thickness) {
        if (!Float.isFinite(thickness)) {
            throw new IllegalArgumentException("Outline thickness must be finite");
        }
        rectangle.border(thickness, 0xFFFFFFFF);
        return this;
    }

    public OutlineBuilder color(int color) {
        rectangle.color(color);
        return this;
    }

    public OutlineBuilder gradient(int topLeft, int topRight, int bottomRight, int bottomLeft) {
        rectangle.gradient(topLeft, topRight, bottomRight, bottomLeft);
        return this;
    }

    public OutlineBuilder horizontalGradient(int left, int right) {
        rectangle.horizontalGradient(left, right);
        return this;
    }

    public OutlineBuilder verticalGradient(int top, int bottom) {
        rectangle.verticalGradient(top, bottom);
        return this;
    }

    public OutlineBuilder smoothness(float smoothness) {
        rectangle.smoothness(smoothness);
        return this;
    }

    public RectangleQuad build() {
        return rectangle.build(RectangleType.OUTLINE, 0, 0);
    }

    public void draw() {
        RectangleRenderer.draw(graphics, build());
    }
}
