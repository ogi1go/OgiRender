package dev.ogi.util.render.rectangle;

public record RectangleQuad(
        float x0,
        float y0,
        float x1,
        float y1,

        RectangleStyle style,
        float refraction,
        float blurRadius
) {
    public RectangleQuad(float x0, float y0, float x1, float y1, RectangleStyle style) {
        this(x0, y0, x1, y1, style, 0, 0);
    }

    public float width() {
        return x1 - x0;
    }

    public float height() {
        return y1 - y0;
    }
}
