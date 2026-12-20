package dev.ogi.util.render.builder;

import dev.ogi.util.render.image.ImageQuad;
import dev.ogi.util.render.image.ImageRenderer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

import java.util.Objects;

public final class ImageBuilder {

    GuiGraphicsExtractor graphics;
    private Identifier texture;


    private float x;
    private float y;
    private float width;
    private float height;

    private float u0 = 0.0f;
    private float v0 = 0.0f;
    private float u1 = 1.0f;
    private float v1 = 1.0f;

    private float radius = 0.0f;
    private float smoothness = 1.0f;

    private int color = 0xFFFFFFFF;

    public ImageBuilder(GuiGraphicsExtractor graphics) {this.graphics=Objects.requireNonNull(graphics);}


    public ImageBuilder texture(Identifier texture) {
        this.texture = texture;
        return this;
    }

    public ImageBuilder position(float x, float y) {
        this.x = x;
        this.y = y;
        return this;
    }

    public ImageBuilder size(float width, float height) {
        this.width = width;
        this.height = height;
        return this;
    }

    public ImageBuilder uv(
            float u0, float v0,
            float u1, float v1
    ) {
        this.u0 = u0;
        this.v0 = v0;
        this.u1 = u1;
        this.v1 = v1;
        return this;
    }

    public ImageBuilder radius(float radius) {
        this.radius = radius;
        return this;
    }

    public ImageBuilder smoothness(float smoothness) {
        this.smoothness = smoothness;
        return this;
    }

    public ImageBuilder color(int color) {
        this.color = color;
        return this;
    }

    public ImageBuilder opacity(float opacity) {
        int alpha = Math.round(
                Math.clamp(opacity, 0.0f, 1.0f) * 255
        );

        this.color = (color & 0x00FFFFFF) | (alpha << 24);
        return this;
    }

    public ImageQuad build() {
        Objects.requireNonNull(texture, "Texture is null");

        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Invalid image size");
        }

        return new ImageQuad(
                texture,
                x, y,
                width, height,
                u0, v0, u1, v1,
                Math.clamp(radius, 0.0f,
                        Math.min(width, height) / 2.0f),
                Math.max(smoothness, 0.0f),
                color
        );
    }

    public void draw() {
        ImageRenderer.draw(this.graphics, build());
    }
}