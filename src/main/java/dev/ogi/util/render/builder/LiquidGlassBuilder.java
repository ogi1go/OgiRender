package dev.ogi.util.render.builder;

import dev.ogi.util.render.rectangle.RectangleQuad;
import dev.ogi.util.render.rectangle.RectangleRenderer;
import dev.ogi.util.render.rectangle.RectangleType;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class LiquidGlassBuilder {
    private final GuiGraphicsExtractor graphics;
    private final RectangleBuilder shape;
    private float refraction = 18.0f;
    private float blurRadius = 2.5f;

    public LiquidGlassBuilder(GuiGraphicsExtractor graphics) {
        this.graphics = graphics;
        this.shape = new RectangleBuilder(graphics);
    }

    public LiquidGlassBuilder position(float x, float y) {
        shape.position(x, y);
        return this;
    }

    public LiquidGlassBuilder size(float width, float height) {
        shape.size(width, height);
        return this;
    }

    public LiquidGlassBuilder bounds(float x, float y, float width, float height) {
        return position(x, y).size(width, height);
    }

    public LiquidGlassBuilder radius(float radius) {
        return radius(radius, radius, radius, radius);
    }

    public LiquidGlassBuilder radius(float tl, float tr, float br, float bl) {
        shape.radius(tl, tr, br, bl);
        return this;
    }

    public LiquidGlassBuilder smoothness(float smoothness) {
        shape.smoothness(smoothness);
        return this;
    }

    /** RGB tints the glass. Alpha controls the opacity of the entire effect. */
    public LiquidGlassBuilder color(int argb) {
        shape.color(argb);
        return this;
    }

    public LiquidGlassBuilder gradient(int tl, int tr, int br, int bl) {
        shape.gradient(tl, tr, br, bl);
        return this;
    }

    public LiquidGlassBuilder horizontalGradient(int left, int right) {
        return gradient(left, right, right, left);
    }

    public LiquidGlassBuilder verticalGradient(int top, int bottom) {
        return gradient(top, top, bottom, bottom);
    }

    /** Displacement at the rim in framebuffer pixels. */
    public LiquidGlassBuilder refraction(float pixels) {
        if (!Float.isFinite(pixels)) throw new IllegalArgumentException("Invalid refraction");
        refraction = pixels;
        return this;
    }

    /** Sampling radius in framebuffer pixels. */
    public LiquidGlassBuilder blurRadius(float pixels) {
        if (!Float.isFinite(pixels) || pixels < 0) throw new IllegalArgumentException("Invalid blur radius");
        blurRadius = pixels;
        return this;
    }

    public RectangleQuad build() {
        return shape.build(RectangleType.LIQUID_GLASS, refraction, blurRadius);
    }

    public void draw() {
        RectangleRenderer.draw(graphics, build());
    }
}
